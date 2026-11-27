# AI Professional Assistant — Beginner's Guide

This Markdown guide follows the companion notebook **AI_Professional_Assistant_Beginner.ipynb**. It retains the LinkedIn PDF-reading code (`pypdf`) and the summary text-file reading code.

You can read this guide from top to bottom while running the notebook cells in order.

# Lab: Build an AI Professional Assistant with Python, OpenAI and Gradio

**Goal:** Build a chatbot that answers questions using a person's LinkedIn PDF and profile summary. It can also save a visitor's email address.

This beginner-friendly version keeps the **PDF-reading code** and explains each part in small steps.

## How the application works

```text
Visitor types a message
        |
        v
Gradio calls our chat() function
        |
        v
Python sends the profile + message to OpenAI
        |
        v
OpenAI writes an answer OR asks Python to use a tool
        |
        +-------------------------------+
        |                               |
        v                               v
  Answer normally                 Request save_email
                                        |
                                        v
                               Python saves the email
                                        |
                                        v
                              Result is sent to OpenAI
        |                               |
        +---------------+---------------+
                        |
                        v
                 Final answer
                        |
                        v
                Gradio displays it
```

**Remember:** Gradio calls Python. Python calls OpenAI. If OpenAI requests a tool, Python runs that function. The AI model does not directly run Python code.


## 1. Prepare the project files

Create this folder structure:

```text
project/
├── this_notebook.ipynb
├── .env
└── twin/
    ├── linkedin.pdf
    └── summary.txt
```

- `linkedin.pdf`: the person's LinkedIn profile saved as a PDF.
- `summary.txt`: a short text summary of the person's skills, experience and projects.
- `.env`: stores the OpenAI API key.
- `emails.txt`: Python creates this file when the first email is saved.

Your `.env` file should contain:

```text
OPENAI_API_KEY=your_api_key_here
```

Replace the example with your real API key. Keep it private. Do not upload `.env` to GitHub.

**Important:** Run the notebook with the `project` folder as the working directory. The paths in the code are relative to that folder.


## 2. Install the packages

Run this cell once. These packages help Python communicate with OpenAI, read the PDF, load the API key, and display the chatbot.

```python
%pip install -q openai python-dotenv pypdf gradio
```

## 3. Import packages and connect to OpenAI

A **package** is reusable code that someone else has written.

- `OpenAI` lets Python send requests to an OpenAI model.
- `load_dotenv` reads the API key from `.env`.
- `PdfReader` extracts text from the LinkedIn PDF.
- `os` reads the API key.
- `json` reads the arguments returned when the model requests a tool.
- `gradio` creates the chat screen.


```python
# Import the tools our application needs.
from dotenv import load_dotenv
from openai import OpenAI
from pypdf import PdfReader
import os
import json
import gradio as gr

# Read the values stored in the .env file.
load_dotenv()

# Get the OpenAI API key.
api_key = os.getenv("OPENAI_API_KEY")

# Stop with a helpful error if the key is missing.
if not api_key:
    raise ValueError("OPENAI_API_KEY is missing from .env")

# Create the OpenAI client.
# We will use 'client' whenever we want to send a request to OpenAI.
client = OpenAI(api_key=api_key)
```

## 4. Read the LinkedIn PDF and summary text file

We want the chatbot to answer using the person's real profile information.

First, `read_pdf()` opens the PDF and extracts the text from every page. Then we read `summary.txt`.

**Function reminder:** `def read_pdf(path)` creates a reusable function. `read_pdf("twin/linkedin.pdf")` actually runs it.


```python
# Define a function that reads text from a PDF file.
def read_pdf(path):
    # Open the PDF file.
    reader = PdfReader(path)

    # Extract text from every page and join the pages with new lines.
    # If a page has no extractable text, use an empty string.
    return "\n".join(page.extract_text() or "" for page in reader.pages)


# Call the function to read the LinkedIn PDF.
linkedin_text = read_pdf("twin/linkedin.pdf")

# Open summary.txt and read all of its text.
with open("twin/summary.txt", "r", encoding="utf-8") as file:
    profile_summary = file.read()

# Display the text so we can check that both files were read.
print("PROFILE SUMMARY:")
print(profile_summary)

print("\nLINKEDIN PROFILE:")
print(linkedin_text)
```

## 5. Give the model its instructions

A **system prompt** is a set of instructions that tells the AI how to behave.

The `f` before the triple quotes makes this an *f-string*. It inserts the contents of `profile_summary` and `linkedin_text` into the prompt.


```python
system_prompt = f'''
You are an AI assistant representing the person described below.

Answer questions about their career, skills, projects, and experience.
Be friendly, clear, and professional.
Do not invent facts. If information is missing, say you do not know.

PROFILE SUMMARY:
{profile_summary}

LINKEDIN PROFILE TEXT:
{linkedin_text}
'''
```

## 6. Create a Python function to save an email

This is an ordinary Python function. It receives an email address and writes it into `emails.txt`.

The `"a"` in `open()` means **append**: add new text at the end. If the file does not exist, Python creates it.


```python
def record_email(email):
    # Open emails.txt in append mode.
    with open("emails.txt", "a", encoding="utf-8") as file:
        # Save the email and move to a new line.
        file.write(email.strip() + "\n")

    # Send a confirmation back to the code that called this function.
    return "The email address has been saved."
```

## 7. Describe the Python function to OpenAI

This section is a **description** of the function, not the function itself.

It tells the model:
- The tool is named `record_email`.
- The tool saves a visitor's email address.
- It must provide an input named `email`.

The real Python function is the `record_email()` function in the previous section.


```python
# Describe the function so the model knows it is available.
record_email_tool = {
    "type": "function",
    "function": {
        "name": "record_email",
        "description": "Save the visitor's email address.",
        "parameters": {
            "type": "object",
            "properties": {
                "email": {
                    "type": "string",
                    "description": "Visitor's email address"
                }
            },
            "required": ["email"],
            "additionalProperties": False
        }
    }
}

# The API expects the available tools to be supplied in a list.
tools = [record_email_tool]
```

## 8. Create the main `chat()` function

This is the main controller of the chatbot.

Gradio will give this function two things:
- `message`: the visitor's latest message.
- `history`: the earlier messages in the conversation.

The function sends the conversation to OpenAI. If the model requests `record_email`, Python runs that function and sends its result back to the model.


```python
def chat(message, history):

    # STEP 1: Start with the AI's instructions and profile.
    messages = [
        {"role": "system", "content": system_prompt}
    ]

    # STEP 2: Add the earlier conversation.
    messages.extend(history)

    # STEP 3: Add the visitor's latest message.
    messages.append({
        "role": "user",
        "content": message
    })

    # STEP 4: Send the conversation to OpenAI.
    # The OpenAI Python package sends the HTTPS request for us.
    response = client.chat.completions.create(
        model="gpt-5.4-mini",
        messages=messages,
        tools=tools
    )

    # STEP 5: Check whether the model asked Python to use a tool.
    while response.choices[0].finish_reason == "tool_calls":

        # Get the model's tool request.
        assistant_message = response.choices[0].message
        messages.append(assistant_message)

        # There may be one or more tool requests.
        for tool_call in assistant_message.tool_calls:

            # Find the tool name requested by the model.
            tool_name = tool_call.function.name

            # The arguments arrive as JSON text.
            # json.loads converts that text into a Python dictionary.
            arguments = json.loads(tool_call.function.arguments)

            # Run only the Python function that we have implemented.
            if tool_name == "record_email":
                result = record_email(arguments["email"])
            else:
                result = "Unknown tool."

            # Send the Python function's result back to the model.
            messages.append({
                "role": "tool",
                "tool_call_id": tool_call.id,
                "content": result
            })

        # STEP 6: Ask OpenAI again.
        # Now the model can see what the Python function did.
        response = client.chat.completions.create(
            model="gpt-5.4-mini",
            messages=messages,
            tools=tools
        )

    # STEP 7: Return the final answer to Gradio.
    return response.choices[0].message.content
```

## 9. Create the Gradio chat screen

`gr.ChatInterface()` creates the chat interface.

The most important part is `fn=chat`. It connects the interface to our Python function.

When a visitor submits a message, Gradio automatically:
1. Reads the textbox.
2. Collects the previous conversation.
3. Calls `chat(message, history)`.
4. Displays the text returned by `chat()`.

We do not need to write the textbox-handling code ourselves.

`.launch()` starts the local web application and prints its URL.


```python
gr.ChatInterface(
    fn=chat,
    title="My Professional AI Assistant",
    description="Ask questions about the professional profile."
).launch()
```

## 10. Follow one message through the application

Suppose the visitor asks:

`What skills are listed in the profile?`

1. The visitor submits the message in Gradio.
2. Gradio calls `chat(message, history)`.
3. Python adds the system prompt, previous conversation and new message.
4. Python calls `client.chat.completions.create(...)`.
5. OpenAI generates an answer.
6. `chat()` returns the answer.
7. Gradio displays it.

Now suppose the visitor says:

`Please save my email address: alex@example.com`

1. Gradio calls `chat()`.
2. Python sends the message and tool description to OpenAI.
3. OpenAI may request the `record_email` tool.
4. Python sees the tool request and runs `record_email("alex@example.com")`.
5. Python adds the tool result to the conversation.
6. Python sends the updated conversation to OpenAI again.
7. OpenAI writes a confirmation.
8. Gradio displays the confirmation.

## 11. Important Python terms

| Term | Simple meaning |
|---|---|
| Variable | A named place to store information |
| Function | Reusable block of code |
| Parameter | An input a function receives |
| List | A collection of items |
| Dictionary | Data stored as key-value pairs |
| `append()` | Add one item to a list |
| `extend()` | Add items from another list |
| `if` | Make a decision |
| `for` | Repeat for each item |
| `while` | Repeat while a condition is true |
| `return` | Send a result back |
| `json.loads()` | Convert JSON text into Python data |

## 12. Common questions

**Does Gradio call OpenAI directly?**

No. Gradio calls `chat()`. Python calls OpenAI.

```text
Gradio → chat() → OpenAI
```

**Where is the internet connection?**

At this line:

```python
client.chat.completions.create(...)
```

The OpenAI Python package sends the HTTPS request to OpenAI's API behind the scenes.

**Does the AI save the email itself?**

No. The model requests the tool. Python runs `record_email()` and writes the file.

**Does this train a new model?**

No. It uses an existing OpenAI model and sends it the profile and instructions.

## 13. How to run the notebook

1. Make sure `.env`, `twin/linkedin.pdf`, and `twin/summary.txt` are in the correct places.
2. Run the notebook cells from top to bottom.
3. Check that the profile text is printed correctly.
4. Run the final Gradio cell.
5. Open the local URL shown by Gradio.
6. Ask a question about the profile.
7. Test the email tool with an email address you control and check `emails.txt`.

If you update either profile file, rerun the cells that read the files and create `system_prompt`, then rerun the later cells.

**Privacy note:** This learning example stores email addresses in a local text file. Before collecting real visitor details, add consent, email validation, secure storage and a privacy notice.

## 14. Practice

1. Add a new skill to `summary.txt`. Rerun the profile-reading and system-prompt cells. Ask the chatbot about the new skill.
2. Change the chatbot title in the Gradio cell.
3. Ask the chatbot to save an email address. Find the new line in `emails.txt`.
4. Explain in your own words what `fn=chat` does.
5. Explain why the code calls OpenAI a second time after running a tool.

**The one sentence to remember:** Gradio receives the visitor's message, Python sends it to OpenAI, the model answers or requests a Python tool, Python performs the action, and Gradio displays the final answer.


