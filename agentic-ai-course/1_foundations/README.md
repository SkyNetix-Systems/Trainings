# Agentic AI Labs

These five beginner-friendly notebooks.

## Recommended order

1. `1_Lab1_First_API_Call_.ipynb` — API basics and first AI request.
2. `2_Lab2_Compare_AI_Models_.ipynb` — compare model outputs.
3. `3_Lab3_Digital_Twin_and_Tools_.ipynb` — build a profile chatbot and understand tool calling.
4. `4_Lab4_Digital_Twin_Pushover_.ipynb` — send phone notifications from Python tools.
5. `5_Extra_Visible_Agent_Loop_.ipynb` — plan and complete checklist steps using an agent loop.

## Setup

Install packages in the terminal as needed:

```bash
pip install openai python-dotenv pypdf gradio requests rich
```

Create a `.env` file in your project root. Add only the credentials you actually use:

```text
OPENAI_API_KEY=your_key
PUSHOVER_USER=your_user_key
PUSHOVER_TOKEN=your_application_token
```

Never share `.env`, API keys, user keys, or application tokens. Do not commit `.env` to Git.

For Lab 3 and Lab 4, create a `twin` folder containing:

- `linkedin.pdf`
- `summary.txt`

The notebooks explain each section with beginner-level notes and comments. Provider model names, API availability, and prices can change, so check each provider's current documentation if a model name is rejected.

## Important

These are educational examples, not production-ready applications. Before using them with real visitors, add validation, privacy/consent handling, secure logging, rate limits, error handling, and protection against unauthorized tool execution.
