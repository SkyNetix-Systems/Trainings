import Search from './components/Search';
import MovieCard from './components/MovieCard';
import {useCallback, useEffect, useState} from 'react';
import {useDebounce} from 'react-use';
import {getTrendingMovies, type TrendingMovie, updateSearchCount} from './appwrite';

// TMDB API configuration and artificial pacing delay for debounced searches
const API_BASE_URL = 'https://api.themoviedb.org/3';
const API_KEY = import.meta.env.VITE_TMDB_API_KEY;
const ARTIFICIAL_DELAY_MS = 1500;

/** Shape of a movie object returned by TMDB discover/search endpoints. */
export type Movie = {
    id: number;
    title: string;
    poster_path: string | null;
    vote_average: number;
    release_date: string;
    original_language: string;
};

/** Subset of the TMDB response payload used by this view. */
type TmdbDiscoverResponse = {
    results?: Movie[];
    status_message?: string;
};

// Bearer token header required by TMDB v3/v4 read endpoints
const API_OPTIONS: RequestInit = {
    method: 'GET',
    headers: {
        accept: 'application/json',
        Authorization: `Bearer ${API_KEY}`,
    },
};

/**
 * Cancellable delay helper so in-flight debounced fetches respect AbortController.
 */
const sleep = (ms: number, signal?: AbortSignal) =>
    new Promise<void>((resolve, reject) => {
        if (signal?.aborted) {
            reject(new DOMException('Aborted', 'AbortError'));
            return;
        }
        const timer = window.setTimeout(() => resolve(), ms);
        signal?.addEventListener('abort', () => {
            window.clearTimeout(timer);
            reject(new DOMException('Aborted', 'AbortError'));
        }, {once: true});
    });

/** Accessible loading indicator shown while movies are being fetched. */
const Spinner = () => (
    <div
        className="flex justify-center py-8"
        role="status"
        aria-label="Loading movies"
    >
        <div className="h-10 w-10 animate-spin rounded-full border-4 border-white/20 border-t-indigo-400"/>
    </div>
);

const App = () => {
    const [searchTerm, setSearchTerm] = useState<string>('');
    const [errorMessage, setErrorMessage] = useState<string>('');
    const [movieList, setMovieList] = useState<Movie[]>([]);
    const [trendingMovies, setTrendingMovies] = useState<TrendingMovie[]>([]);
    const [loading, setLoading] = useState<boolean>(false);
    const [debouncedSearchTerm, setDebouncedSearchTerm] = useState<string>('');

    // Delay updating the query used for fetching until the user pauses typing
    useDebounce(
        () => setDebouncedSearchTerm(searchTerm),
        500,
        [searchTerm]
    );

    // Pull top search-backed rows from Appwrite METRICS for the Trending section
    const loadTrendingMovies = useCallback(async () => {
        try {
            const trending = await getTrendingMovies();
            setTrendingMovies(trending ?? []);
        } catch (error) {
            console.error('Error fetching trending movies:', error);
            setTrendingMovies([]);
        }
    }, []);

    // Fetch either search results or default popular movies, aborting stale requests
    const fetchMovies = useCallback(async (query: string, signal: AbortSignal) => {
        if (!API_KEY) {
            setErrorMessage('Missing VITE_TMDB_API_KEY in .env.local');
            setMovieList([]);
            return;
        }

        setLoading(true);
        setErrorMessage('');

        try {
            await sleep(ARTIFICIAL_DELAY_MS, signal);

            const trimmedQuery = query.trim();
            const endpoint = trimmedQuery
                ? `${API_BASE_URL}/search/movie?query=${encodeURIComponent(trimmedQuery)}`
                : `${API_BASE_URL}/discover/movie?sort_by=popularity.desc`;

            const response = await fetch(endpoint, {
                ...API_OPTIONS,
                signal,
            });
            const data = (await response.json()) as TmdbDiscoverResponse;

            if (!response.ok) {
                throw new Error(data.status_message || 'Failed to fetch movies');
            }

            const results = data.results ?? [];
            setMovieList(results);

            // Record non-empty searches in Appwrite and refresh the trending strip
            if (trimmedQuery && results.length > 0) {
                await updateSearchCount(trimmedQuery, results[0]);
                await loadTrendingMovies();
            }

            if (results.length === 0) {
                setErrorMessage('Could not find movies.');
            }
        } catch (error: unknown) {
            // Expected when a newer keystroke or unmount cancels the previous request
            if (error instanceof DOMException && error.name === 'AbortError') {
                return;
            }
            console.error('Error fetching movies:', error);
            setErrorMessage(
                error instanceof Error
                    ? `Error fetching movies: ${error.message}`
                    : 'Error fetching movies. Please try again later.'
            );
            setMovieList([]);
        } finally {
            // Avoid clobbering loading state of a newer active request
            if (!signal.aborted) {
                setLoading(false);
            }
        }
    }, [loadTrendingMovies]);

    // Initial load of trending movies on mount
    useEffect(() => {
        loadTrendingMovies();
    }, [loadTrendingMovies]);

    // Re-fetch movies whenever the debounced search term changes; cancel on cleanup
    useEffect(() => {
        const controller = new AbortController();
        fetchMovies(debouncedSearchTerm, controller.signal);
        return () => controller.abort();
    }, [debouncedSearchTerm, fetchMovies]);

    return (
        <main className="min-h-screen bg-[#030014] text-white">
            <div className="pattern" aria-hidden="true"/>

            <div className="wrapper mx-auto max-w-7xl px-4 py-10">
                <header>
                    <img
                        src="/hero.png"
                        alt="Featured movies showcase"
                    />

                    <h1 className="text-center">
                        Find <span className="text-gradient">Movies</span>{' '}
                        You&apos;ll Enjoy Without Hassle!
                    </h1>

                    <Search
                        searchTerm={searchTerm}
                        setSearchTerm={setSearchTerm}
                    />
                </header>

                {/* Outlined 1–5 top-trending rail matching reference layout */}
                {trendingMovies.length > 0 && (
                    <section className="trending mt-10">
                        <h2 className="text-2xl font-bold text-white">
                            Trending Movies
                        </h2>

                        <ul className="mt-6 grid grid-cols-2 gap-x-6 gap-y-8 sm:grid-cols-3 lg:grid-cols-5">
                            {trendingMovies.slice(0, 5).map((movie, index) => (
                                <li key={movie.$id} className="relative flex items-end pl-6 sm:pl-8">
                                    <span
                                        aria-hidden="true"
                                        className="trending-rank pointer-events-none absolute -left-1 bottom-0 z-0 select-none"
                                    >
                                        {index + 1}
                                    </span>

                                    <button
                                        type="button"
                                        onClick={() => setSearchTerm(movie.SEARCH_TERM)}
                                        title={`${movie.SEARCH_TERM} (${movie.COUNT} searches)`}
                                        className="group relative z-10 w-full overflow-hidden rounded-xl bg-slate-900 shadow-lg focus:outline-none focus:ring-2 focus:ring-indigo-400"
                                    >
                                        <img
                                            src={movie.POSTER_URL || 'https://placehold.co/500x750?text=No+Poster'}
                                            alt={movie.SEARCH_TERM}
                                            className="aspect-[2/3] w-full object-cover transition duration-300 group-hover:scale-[1.03]"
                                        />
                                    </button>
                                </li>
                            ))}
                        </ul>
                    </section>
                )}

                {/* Main discovery/search results list */}
                <section className="all-movies">
                    <h2 className="mt-[40px] text-2xl font-bold text-white">
                        All Movies
                    </h2>

                    {loading ? (
                        <Spinner/>
                    ) : errorMessage ? (
                        <p className="text-red-500">{errorMessage}</p>
                    ) : (
                        <ul className="mt-5 grid grid-cols-2 gap-5 sm:grid-cols-3 md:grid-cols-4 lg:grid-cols-5">
                            {movieList.map((movie) => (
                                <MovieCard
                                    key={movie.id}
                                    movie={movie}
                                />
                            ))}
                        </ul>
                    )}
                </section>
            </div>
        </main>
    );
};

export default App;