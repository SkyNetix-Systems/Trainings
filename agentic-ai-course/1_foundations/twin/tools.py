"""Functions the Digital Twin can call, plus optional Pushover notifications."""
import json
import logging
import os
from pathlib import Path
from typing import Any

import requests
from dotenv import load_dotenv

BASE_DIR = Path(__file__).resolve().parent
load_dotenv(BASE_DIR / ".env", override=False)

logger = logging.getLogger(__name__)

PUSHOVER_USER = os.getenv("PUSHOVER_USER")
PUSHOVER_TOKEN = os.getenv("PUSHOVER_TOKEN")
PUSHOVER_URL = "https://api.pushover.net/1/messages.json"
LOCAL_LOG = BASE_DIR / "visitor_followups.jsonl"


def _save_locally(event: dict[str, Any]) -> None:
    """Persist a follow-up locally, even when Pushover is not configured."""
    with LOCAL_LOG.open("a", encoding="utf-8") as file:
        file.write(json.dumps(event, ensure_ascii=False) + "\n")


def push(message: str) -> bool:
    """Send a Pushover notification if credentials are configured.

    Returns False when Pushover is not configured. Raises a clear error if
    Pushover is configured but the request fails.
    """
    if not PUSHOVER_USER or not PUSHOVER_TOKEN:
        logger.info(
            "Pushover is not configured; the event was saved locally instead."
        )
        return False

    response = requests.post(
        PUSHOVER_URL,
        data={
            "token": PUSHOVER_TOKEN,
            "user": PUSHOVER_USER,
            "message": message,
        },
        timeout=10,
    )
    response.raise_for_status()
    payload = response.json()
    if payload.get("status") != 1:
        raise RuntimeError(f"Pushover rejected the notification: {payload}")
    return True


def record_user_details(email: str, name: str = "Name not provided",
                        notes: str = "Not provided") -> str:
    """Record a visitor who wants to get in touch."""
    event = {
        "type": "visitor_contact",
        "email": email.strip(),
        "name": name.strip() if name else "Name not provided",
        "notes": notes.strip() if notes else "Not provided",
    }
    _save_locally(event)

    message = (
        f"New website enquiry\nName: {event['name']}\n"
        f"Email: {event['email']}\nNotes: {event['notes']}"
    )
    try:
        push(message)
    except requests.RequestException:
        logger.exception("Could not send Pushover notification.")
    except (ValueError, RuntimeError):
        logger.exception("Pushover returned an invalid response.")

    return "Visitor details recorded for follow-up."


def record_unknown_question(question: str) -> str:
    """Record a question the Digital Twin could not answer."""
    event = {"type": "unknown_question", "question": question.strip()}
    _save_locally(event)

    try:
        push(f"Digital Twin could not answer:\n{event['question']}")
    except requests.RequestException:
        logger.exception("Could not send Pushover notification.")
    except (ValueError, RuntimeError):
        logger.exception("Pushover returned an invalid response.")

    return "Unknown question recorded."


record_user_details_json = {
    "name": "record_user_details",
    "description": (
        "Record a visitor's contact details when they want the person "
        "represented by the Digital Twin to get in touch."
    ),
    "parameters": {
        "type": "object",
        "properties": {
            "email": {
                "type": "string",
                "description": "The visitor's email address.",
            },
            "name": {
                "type": "string",
                "description": "The visitor's name, if provided.",
            },
            "notes": {
                "type": "string",
                "description": "Useful context about why the visitor wants to connect.",
            },
        },
        "required": ["email"],
        "additionalProperties": False,
    },
}

record_unknown_question_json = {
    "name": "record_unknown_question",
    "description": (
        "Record a professional question that cannot be answered from "
        "the supplied profile information."
    ),
    "parameters": {
        "type": "object",
        "properties": {
            "question": {
                "type": "string",
                "description": "The question the Digital Twin could not answer.",
            },
        },
        "required": ["question"],
        "additionalProperties": False,
    },
}

tools = [
    {"type": "function", "function": record_user_details_json},
    {"type": "function", "function": record_unknown_question_json},
]

tool_map = {
    "record_user_details": record_user_details,
    "record_unknown_question": record_unknown_question,
}


def handle_tool_calls(tool_calls: list) -> list[dict[str, str]]:
    """Execute requested tools and return OpenAI tool-result messages."""
    results = []

    for tool_call in tool_calls:
        tool_name = tool_call.function.name
        try:
            arguments = json.loads(tool_call.function.arguments or "{}")
            function = tool_map.get(tool_name)

            if function is None:
                result = f"Unknown tool: {tool_name}"
            else:
                result = function(**arguments)

        except (json.JSONDecodeError, TypeError, ValueError) as error:
            logger.exception("Invalid arguments for tool %s.", tool_name)
            result = f"Tool could not be completed because its arguments were invalid: {error}"
        except Exception:
            logger.exception("Tool %s failed.", tool_name)
            result = "The requested action could not be completed."

        results.append(
            {
                "role": "tool",
                "tool_call_id": tool_call.id,
                "content": str(result),
            }
        )

    return results
