import json
import os
import random
import socket
import time
import urllib.error
import urllib.request
from concurrent.futures import ThreadPoolExecutor, as_completed

BEARER_TOKEN = "eyJhbGciOiJIUzI1NiJ9.eyJhdWQiOiIwNDFmMjVmMTViZGUzNjc4NGYyNmIxOWI4N2QxMDA1ZSIsIm5iZiI6MTc5NzgxNDQ1My45NCwic3ViIjoiNmIyODc4YjU3NWNkODUxNTJmYzkzZjhhIiwic2NvcGVzIjpbImFwaV9yZWFkIl0sInZlcnNpb24iOjF9.iLvEvEN55q1nsDKzHuvPW1CbvnJYD-MaUG-87aTt3x4"
HEADERS = {"Authorization": f"Bearer {BEARER_TOKEN}", "accept": "application/json"}
BASE_URL = "https://api.themoviedb.org/3"

TARGET_COUNT = 500
DISCOVER_PAGES = 28        # ~20/page; buffer for dedup/skips
MAX_WORKERS = 6
IDS_FILE = "discover_ids_500.json"
CHECKPOINT_FILE = "movies_checkpoint_500.jsonl"
OUTPUT_FILE = "movies.json"

# Force IPv4 to avoid broken dual-stack resets on this network
_orig_getaddrinfo = socket.getaddrinfo


def _ipv4_only_getaddrinfo(host, port, family=0, type=0, proto=0, flags=0):
    return _orig_getaddrinfo(host, port, socket.AF_INET, type, proto, flags)


socket.getaddrinfo = _ipv4_only_getaddrinfo


def get_json(url: str, retries: int = 6) -> dict:
    headers = {
        **HEADERS,
        "User-Agent": "Mozilla/5.0 (Windows NT 10.0; Win64; x64)",
        "Connection": "close",
    }
    for attempt in range(retries):
        try:
            req = urllib.request.Request(url, headers=headers)
            with urllib.request.urlopen(req, timeout=30) as resp:
                return json.loads(resp.read().decode("utf-8"))
        except urllib.error.HTTPError as exc:
            if exc.code == 429:
                retry_after = float(exc.headers.get("Retry-After", 2))
                time.sleep(retry_after + random.uniform(0.3, 0.9))
                continue
            if attempt == retries - 1 or exc.code in (401, 404):
                raise
            time.sleep((2 ** attempt) + random.uniform(0.3, 1.0))
        except (urllib.error.URLError, ConnectionResetError, TimeoutError, OSError):
            if attempt == retries - 1:
                raise
            time.sleep((1.5 ** attempt) + random.uniform(0.5, 1.5))
    return {}


def collect_ids(pages: int) -> list[int]:
    if os.path.exists(IDS_FILE):
        with open(IDS_FILE, "r", encoding="utf-8") as f:
            cached = json.load(f)
        if cached:
            print(f"Loaded {len(cached)} cached IDs from {IDS_FILE}")
            return cached

    seen = set()
    ordered = []
    for page in range(1, pages + 1):
        data = get_json(f"{BASE_URL}/discover/movie?page={page}&include_adult=false")
        results = data.get("results", [])
        if not results:
            break
        for item in results:
            tmdb_id = item.get("id")
            if tmdb_id and tmdb_id not in seen:
                seen.add(tmdb_id)
                ordered.append(tmdb_id)
        if page % 5 == 0 or page == pages:
            print(f"Discovered {len(ordered)} IDs (page {page}/{pages})")
        if page >= data.get("total_pages", page):
            break
        time.sleep(0.15)

    with open(IDS_FILE, "w", encoding="utf-8") as f:
        json.dump(ordered, f)
    return ordered


def pick_youtube_trailer(videos: dict) -> str:
    results = videos.get("results", [])
    for predicate in (
        lambda v: v.get("site") == "YouTube" and v.get("type") == "Trailer" and v.get("official"),
        lambda v: v.get("site") == "YouTube" and v.get("type") == "Trailer",
        lambda v: v.get("site") == "YouTube",
    ):
        match = next((v for v in results if predicate(v)), None)
        if match and match.get("key"):
            return f"https://www.youtube.com/watch?v={match['key']}"
    return ""


def fetch_and_transform(tmdb_id: int) -> dict | None:
    detail = get_json(
        f"{BASE_URL}/movie/{tmdb_id}?append_to_response=videos,images&include_image_language=en,null"
    )
    if not detail.get("id"):
        return None

    poster_path = detail.get("poster_path")
    backdrops = [
        f"https://image.tmdb.org/t/p/original{img['file_path']}"
        for img in detail.get("images", {}).get("backdrops", [])[:10]
        if img.get("file_path")
    ]

    return {
        "tmdbId": detail["id"],
        "imdbId": detail.get("imdb_id") or "",
        "title": detail.get("title") or "",
        "releaseDate": detail.get("release_date") or "",
        "trailerLink": pick_youtube_trailer(detail.get("videos", {})),
        "genres": [g["name"] for g in detail.get("genres", []) if g.get("name")],
        "poster": f"https://image.tmdb.org/t/p/w500{poster_path}" if poster_path else "",
        "backdrops": backdrops,
        "reviewIds": [],
    }


def load_existing_checkpoint() -> dict[int, dict]:
    records = {}
    if not os.path.exists(CHECKPOINT_FILE):
        return records
    with open(CHECKPOINT_FILE, "r", encoding="utf-8") as f:
        for line in f:
            line = line.strip()
            if not line:
                continue
            doc = json.loads(line)
            if "tmdbId" in doc:
                records[doc["tmdbId"]] = doc
    return records


def main():
    existing = load_existing_checkpoint()
    print(f"Resuming with {len(existing)} cached movies")

    candidate_ids = collect_ids(DISCOVER_PAGES)
    todo_ids = [mid for mid in candidate_ids if mid not in existing]
    needed = max(0, TARGET_COUNT - len(existing))
    todo_ids = todo_ids[: needed + 50]

    if needed > 0:
        with open(CHECKPOINT_FILE, "a", encoding="utf-8") as ckpt:
            with ThreadPoolExecutor(max_workers=MAX_WORKERS) as pool:
                futures = {pool.submit(fetch_and_transform, mid): mid for mid in todo_ids}
                for fut in as_completed(futures):
                    mid = futures[fut]
                    try:
                        doc = fut.result()
                    except Exception as exc:
                        print(f"Skip {mid}: {exc}")
                        continue
                    if not doc:
                        continue
                    existing[doc["tmdbId"]] = doc
                    ckpt.write(json.dumps(doc, ensure_ascii=False) + "\n")
                    if len(existing) % 100 == 0:
                        ckpt.flush()
                        print(f"Saved {len(existing)}/{TARGET_COUNT}")
                    if len(existing) >= TARGET_COUNT:
                        break

    final_docs = list(existing.values())[:TARGET_COUNT]
    cleaned = [{k: v for k, v in d.items() if k != "tmdbId"} for d in final_docs]

    with open(OUTPUT_FILE, "w", encoding="utf-8") as f:
        json.dump(cleaned, f, ensure_ascii=False, indent=2)

    print(f"Wrote {len(cleaned)} movies to {OUTPUT_FILE}")


if __name__ == "__main__":
    main()