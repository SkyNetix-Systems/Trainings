"""Run the Digital Twin Gradio application."""
import logging
import os

import gradio as gr
from dotenv import load_dotenv
from openai import OpenAI

from context import TWIN_SYSTEM_PROMPT
from styles import CSS, JS, EXAMPLES
from tools import handle_tool_calls, tools

BASE_DIR = os.path.dirname(os.path.abspath(__file__))
load_dotenv(os.path.join(BASE_DIR, ".env"), override=False)

logging.basicConfig(level=logging.INFO)
logger = logging.getLogger(__name__)

MODEL_NAME = os.getenv("OPENAI_MODEL", "gpt-5.4-mini")
MAX_TOOL_ROUNDS = 5

# OpenAI() reads OPENAI_API_KEY from the environment.
client = OpenAI()

SYSTEM_MESSAGE = {"role": "system", "content": TWIN_SYSTEM_PROMPT}


def normalize_history(history):
    """Convert Gradio history (message dicts or old tuples) to API messages."""
    normalized = []

    for item in history or []:
        # New Gradio message format: {"role": "...", "content": "..."}
        if isinstance(item, dict):
            role = item.get("role")
            content = item.get("content")
            if role in ("user", "assistant") and isinstance(content, str):
                normalized.append({"role": role, "content": content})

        # Older Gradio ChatInterface format: (user_message, assistant_message)
        elif isinstance(item, (tuple, list)) and len(item) == 2:
            user_message, assistant_message = item
            if isinstance(user_message, str) and user_message:
                normalized.append({"role": "user", "content": user_message})
            if isinstance(assistant_message, str) and assistant_message:
                normalized.append({"role": "assistant", "content": assistant_message})

    return normalized


def chat(message, history):
    """Respond to one visitor message, handling any requested tool calls."""
    if not isinstance(message, str) or not message.strip():
        return "Please enter a message."

    messages = (
        [SYSTEM_MESSAGE]
        + normalize_history(history)
        + [{"role": "user", "content": message.strip()}]
    )

    try:
        for _ in range(MAX_TOOL_ROUNDS + 1):
            response = client.chat.completions.create(
                model=MODEL_NAME,
                messages=messages,
                tools=tools,
                tool_choice="auto",
            )

            assistant_message = response.choices[0].message
            finish_reason = response.choices[0].finish_reason

            if finish_reason != "tool_calls":
                return assistant_message.content or (
                    "I couldn't generate a text response. Please try again."
                )

            # Add the assistant tool-call message before adding tool results.
            messages.append(assistant_message.model_dump(exclude_none=True))
            messages.extend(handle_tool_calls(assistant_message.tool_calls or []))

        logger.error("Stopped after reaching the maximum number of tool rounds.")
        return "I couldn't complete that request. Please try again."

    except Exception:
        logger.exception("The Digital Twin request failed.")
        return (
            "Sorry, something went wrong while processing your message. "
            "Please try again in a moment."
        )


if __name__ == "__main__":
    demo = gr.ChatInterface(
        fn=chat,
        examples=EXAMPLES,
        title="Digital Twin",
        description="Talk to my AI twin about my career",
        chatbot=gr.Chatbot(show_label=False, height=460),
    )

    demo.launch(
        css=CSS,
        js=JS,
        theme=gr.themes.Base(),
    )
