# Understanding the Digital Twin with Tools — Beginner's Guide

This guide explains the notebook **`03_Build_a_Digital_Twin_with_Tools.ipynb`** from beginning to end. It follows the notebook's actual code and explains what each part does, why it is needed, and how the parts work together.

You do **not** need to understand the whole application at once. Think of it as a set of small pieces that connect together.

---

## 1. What are we building?

We are building a small web-based chatbot called **My Digital Twin**.

It has two main abilities:

1. **Answer questions about a person's professional background.** It uses information from a LinkedIn PDF and a summary text file.
2. **Save a visitor's email address.** If a visitor asks to be contacted and provides an email address, the AI can ask Python to run a function that saves that address in a text file.

The application has four main parts:

| Part | What it does |
|---|---|
| Profile files | Supply facts about the person represented by the Digital Twin |
| OpenAI model | Understands the visitor's message and writes a response |
| Python tool | Performs the email-saving action when requested by the model |
| Gradio | Displays the chatbot in a browser |

### A simple picture of the whole application

```text
Visitor
   |
   | types a message
   v
Gradio chat window
   |
   | calls chat(message, history)
   v
Python chat() function
   |
   | sends instructions + profile + conversation
   v
OpenAI model
   |
   +---- Can answer directly? ----------------------+
   |                                                 |
   | Yes                                             | No, needs email-saving tool
   v                                                 v
Final text answer                              Tool-call request
   |                                                 |
   |                                                 v
   |                                        Python handle_tool_calls()
   |                                                 |
   |                                                 v
   |                                        record_email(email)
   |                                                 |
   |                                                 v
   |                                         emails.txt is updated
   |                                                 |
   |                                                 v
   |                                  Tool result is sent to the model
   |                                                 |
   +<---------------- model writes final answer -----+
   |
   v
Gradio displays the answer to the visitor
```

**Important:** The AI model does not directly write to `emails.txt`. The model requests the tool; your Python code executes the function.

---

## 2. The files and folders the notebook expects

The notebook expects this structure:

```text
project/
├── this_notebook.ipynb
├── .env
└── twin/
    ├── linkedin.pdf
    └── summary.txt
```

What each item is for:

- `this_notebook.ipynb`: the notebook containing the Python code.
- `.env`: a text file that holds your OpenAI API key.
- `twin/linkedin.pdf`: the person's LinkedIn profile exported or saved as a PDF.
- `twin/summary.txt`: a short text summary of the person's role, experience, skills, and career highlights.
- `emails.txt`: this file is created automatically in the working directory when the first email is saved. It is not part of the initial folder structure.

The `.env` file should contain:

```text
OPENAI_API_KEY=your_api_key_here
```

Replace `your_api_key_here` with your actual API key. Do not share this key or upload it to GitHub.

**Working directory matters:** the notebook uses relative paths such as `twin/linkedin.pdf`. Python looks for those paths relative to the current working directory, not necessarily relative to the notebook file. Run the notebook with the `project` folder as the working directory.

---

## 3. Install the required packages

The first code cell runs:

```python
%pip install -q openai python-dotenv pypdf gradio
```

A **package** is reusable code written by someone else that you can install and use in your Python program.

| Package | Why this notebook needs it |
|---|---|
| `openai` | Sends messages to an OpenAI model and receives responses |
| `python-dotenv` | Reads the API key from the `.env` file |
| `pypdf` | Extracts text from the LinkedIn PDF |
| `gradio` | Creates the browser-based chat screen |

`%pip` is a Jupyter Notebook command that installs packages into the Python environment used by the notebook. `-q` means quiet mode, so installation output is reduced.

---

## 4. Import libraries and connect to OpenAI

The notebook imports the tools it needs:

```python
from dotenv import load_dotenv
from openai import OpenAI
from pypdf import PdfReader
import os
import json
import gradio as gr
```

Let's understand each line:

- `from dotenv import load_dotenv`: imports a function that reads values from the `.env` file.
- `from openai import OpenAI`: imports the OpenAI client class. The client sends requests to the OpenAI API.
- `from pypdf import PdfReader`: imports the PDF reader used to extract text.
- `import os`: gives Python functions for working with environment variables and operating-system paths.
- `import json`: gives Python functions for converting JSON text into Python objects.
- `import gradio as gr`: imports Gradio and gives it the shorter name `gr`. This is why the code later says `gr.ChatInterface(...)`.

### Load the API key

```python
load_dotenv()
api_key = os.getenv("OPENAI_API_KEY")

if not api_key:
    raise ValueError("OPENAI_API_KEY is missing from .env")

client = OpenAI(api_key=api_key)
```

Step by step:

1. `load_dotenv()` reads the `.env` file and makes its values available as environment variables.
2. `os.getenv("OPENAI_API_KEY")` retrieves the value associated with that name.
3. `if not api_key:` checks whether the value is missing or empty.
4. `raise ValueError(...)` stops the notebook with a clear error if the key is missing.
5. `OpenAI(api_key=api_key)` creates the API client.

The variable `client` is now the object the notebook will use whenever it calls the model.

**Analogy:** The API key is like a key to a service. The `client` is the tool your Python program uses to communicate with that service.

---

## 5. Read the LinkedIn PDF

The notebook defines this helper function:

```python
def read_pdf(path):
    reader = PdfReader(path)
    return "\n".join(page.extract_text() or "" for page in reader.pages)
```

A **function** is a reusable block of code. It runs when you call it.

Let's break this function down:

### `def read_pdf(path):`

- `def` tells Python that you are defining a function.
- `read_pdf` is the function's name.
- `path` is an input parameter. It tells the function which PDF file to open.

### `reader = PdfReader(path)`

Creates a PDF reader for the file at the supplied path.

### `reader.pages`

Represents the pages in the PDF.

### `page.extract_text()`

Attempts to extract readable text from one page.

### `page.extract_text() or ""`

If text extraction returns an empty value, use an empty string instead. This prevents a page with no extractable text from causing the join operation to fail.

### `"\n".join(...)`

Combines the extracted text from all pages into one string. `\n` means a new line, so page text is separated by line breaks.

The notebook then calls the function:

```python
linkedin_text = read_pdf("twin/linkedin.pdf")
```

This means:

- Open `twin/linkedin.pdf`.
- Extract text from its pages.
- Store the combined text in the variable `linkedin_text`.

**Remember the difference:**

- Defining `read_pdf()` creates the function.
- Calling `read_pdf("twin/linkedin.pdf")` actually runs it.

A scanned PDF that contains only page images may not have extractable text. Such a PDF may need OCR (optical character recognition) before this code can read its contents.

---

## 6. Read the summary text file

The notebook also reads `summary.txt`:

```python
with open("twin/summary.txt", "r", encoding="utf-8") as file:
    profile_summary = file.read()
```

Breakdown:

- `open(...)` opens the file.
- `"twin/summary.txt"` is the file path.
- `"r"` means read mode. The code wants to read the file, not modify it.
- `encoding="utf-8"` tells Python how to interpret the file's text.
- `as file` gives the opened file a variable name: `file`.
- `file.read()` reads the complete file contents.
- The result is stored in `profile_summary`.

The `with` statement manages the file for you and closes it when the indented block finishes.

The notebook prints both pieces of information:

```python
print(profile_summary)
print("\n\nLinkedIn: ", linkedin_text)
```

This is a useful check. You can see whether the files were found and whether the expected text was extracted.

At this point, the program has two Python string variables:

- `profile_summary`: text from `summary.txt`.
- `linkedin_text`: extracted text from the PDF.

A **string** is text stored in a Python variable.

---

## 7. Create the system prompt — the AI's instructions

Next, the notebook creates:

```python
system_prompt = f'''
You are an AI digital twin representing the person described below.
Answer questions about their career, skills, projects, and experience.
Be friendly, clear, and professional.
Do not invent facts. If the information is missing, say you do not know.
If asked, explain that you are an AI digital twin.

PROFILE SUMMARY:
{profile_summary}

LINKEDIN PROFILE TEXT:
{linkedin_text}
'''
```

A **prompt** is the text sent to an AI model to guide its response.

A **system prompt** is the instruction message that establishes the assistant's role and behaviour.

This prompt tells the model:

- Who it represents.
- What subjects it should answer about.
- What tone to use.
- Not to invent missing facts.
- To be transparent that it is an AI digital twin if asked.

### Why is there an `f` before the triple quotes?

The `f` makes this an **f-string** (formatted string). It allows Python to insert variable values into the text.

For example:

```python
name = "Akhilesh"
message = f"Hello, {name}"
print(message)
```

Output:

```text
Hello, Akhilesh
```

In the notebook, `{profile_summary}` is replaced with the actual summary text, and `{linkedin_text}` is replaced with the extracted LinkedIn text.

So the system prompt contains both the instructions and the person's profile information.

**Key idea:** The model does not automatically know the person's career history. This notebook supplies that information in the system prompt.

---

## 8. Create the Python function that saves an email

The notebook defines:

```python
def record_email(email):
    with open("emails.txt", "a", encoding="utf-8") as file:
        file.write(email.strip() + "\n")

    return "The email address has been saved."
```

This is the actual Python function that performs the email-saving action.

### `def record_email(email):`

Defines a function named `record_email`. It accepts one input called `email`.

### `open("emails.txt", "a", encoding="utf-8")`

Opens `emails.txt` in append mode:

- `"a"` means append.
- If the file does not exist, Python creates it.
- If it already exists, new text is added at the end. Existing contents are preserved.

### `email.strip()`

Removes spaces and other whitespace from the beginning and end of the supplied email string.

For example:

```python
"  person@example.com  ".strip()
```

becomes:

```text
person@example.com
```

### `+ "\n"`

Adds a new line after the email address. Each saved address therefore appears on its own line.

### `return`

Sends a result back to the code that called the function. Here, it returns a confirmation message.

If you call the function manually:

```python
result = record_email("person@example.com")
print(result)
```

The function writes the address to `emails.txt` and returns:

```text
The email address has been saved.
```

**Important:** This example is for learning. Before collecting real visitors' email addresses, add clear consent, email validation, appropriate access controls, secure storage, and a privacy notice. The example does not implement those protections.

---

## 9. Describe the Python function to the AI model

This is one of the most important concepts in the notebook.

The code creates a tool description:

```python
record_email_tool = {
    "type": "function",
    "function": {
        "name": "record_email",
        "description": "Save a visitor's email address when they ask to be contacted.",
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

tools = [record_email_tool]
```

This dictionary describes the function to the OpenAI API. It does **not** execute the function.

Think of it as giving the model a menu:

- Tool name: `record_email`
- Purpose: save a visitor's email address.
- Required input: `email`
- Input type: text (`string`).

### Why do we need this description?

The model needs to know what tools are available and what information it must provide to use one.

The tool definition and the Python function have different jobs:

| Item | Job |
|---|---|
| `record_email()` | Actually writes the email to the file |
| `record_email_tool` | Describes the function and its input to the model |
| `tools` | List of tool descriptions sent with the model request |

The name in the tool description, `"record_email"`, must match the Python function the code intends to execute.

### What does the schema mean?

- `"type": "function"`: this tool represents a function.
- `"name": "record_email"`: the name the model uses to request it.
- `"description"`: explains when the tool should be used.
- `"type": "object"`: the inputs are grouped as an object.
- `"properties"`: lists the accepted input fields.
- `"email"`: the name of the input field.
- `"type": "string"`: the email value must be text.
- `"required": ["email"]`: the email field must be provided.
- `"additionalProperties": False`: do not accept extra, undeclared input fields.

Finally, `tools = [record_email_tool]` puts the dictionary inside a list because the API expects a list of available tools.

---

## 10. Understand `handle_tool_calls()` — the tool executor

The model can request a tool, but Python must execute it. This function is the bridge between the model's request and your Python function.

```python
def handle_tool_calls(tool_calls):
    tool_results = []

    for tool_call in tool_calls:
        tool_name = tool_call.function.name
        arguments = json.loads(tool_call.function.arguments)
        print(f"Tool call: {tool_name} with arguments: {arguments}")

        if tool_name == "record_email":
            result = record_email(**arguments)
        else:
            result = "Unknown tool."

        tool_results.append({
            "role": "tool",
            "tool_call_id": tool_call.id,
            "content": result
        })

    return tool_results
```

Let's go line by line.

### A. `def handle_tool_calls(tool_calls):`

Defines a function that receives the tool-call requests returned by the model.

`tool_calls` can contain one or more tool requests.

### B. `tool_results = []`

Creates an empty Python list. The function will put the result of each executed tool into this list.

A **list** stores multiple items in order.

### C. `for tool_call in tool_calls:`

A `for` loop processes each tool request, one at a time.

### D. Find the requested tool name

```python
tool_name = tool_call.function.name
```

Reads the name of the function requested by the model.

For this notebook, it should be:

```text
record_email
```

### E. Read and convert the arguments

```python
arguments = json.loads(tool_call.function.arguments)
```

The model's tool arguments arrive as JSON text. `json.loads()` converts that JSON text into a Python object, usually a dictionary in this example.

For example, the JSON text:

```json
{"email": "person@example.com"}
```

becomes the Python dictionary:

```python
{"email": "person@example.com"}
```

### F. Print a debugging message

```python
print(f"Tool call: {tool_name} with arguments: {arguments}")
```

Displays the requested tool name and arguments in the notebook or terminal. This helps you check whether the tool handler is being reached.

### G. Execute the approved Python function

```python
if tool_name == "record_email":
    result = record_email(**arguments)
else:
    result = "Unknown tool."
```

The `if` statement checks the requested function name.

If it is `record_email`, Python executes your `record_email()` function. Otherwise, the code returns `"Unknown tool."`.

#### What does `**arguments` mean here?

The double asterisk (`**`) unpacks a dictionary into keyword arguments.

Suppose:

```python
arguments = {"email": "person@example.com"}
```

Then:

```python
record_email(**arguments)
```

is equivalent to writing:

```python
record_email(email="person@example.com")
```

The function receives the email value through its `email` parameter.

### H. Prepare the result for the model

```python
tool_results.append({
    "role": "tool",
    "tool_call_id": tool_call.id,
    "content": result
})
```

This creates a dictionary describing the tool's result:

- `"role": "tool"` identifies this message as a tool result.
- `"tool_call_id"` connects the result to the specific tool request.
- `"content"` contains the result returned by the Python function.

The dictionary is added to `tool_results`.

### I. Return all results

```python
return tool_results
```

The function returns the list of tool results to the main `chat()` function.

**The key distinction:** `handle_tool_calls()` receives the model's request, decides which approved Python function to run, executes it, and packages the result so the model can see what happened.

---

## 11. Understand `chat(message, history)` — the main brain of the application

This is the main function connected to Gradio.

```python
def chat(message, history):
    messages = [{"role": "system", "content": system_prompt}]
    messages.extend(history)
    messages.append({"role": "user", "content": message})

    response = client.chat.completions.create(
        model="gpt-5.4-mini",
        messages=messages,
        tools=tools
    )

    while response.choices[0].finish_reason == "tool_calls":
        assistant_message = response.choices[0].message
        messages.append(assistant_message)

        results = handle_tool_calls(assistant_message.tool_calls)
        messages.extend(results)

        response = client.chat.completions.create(
            model="gpt-5.4-mini",
            messages=messages,
            tools=tools
        )

    return response.choices[0].message.content
```

This function coordinates the complete conversation.

### What are `message` and `history`?

Gradio calls the function when a visitor sends a message.

- `message`: the latest message typed by the visitor.
- `history`: the earlier messages in the conversation.

For example, imagine this conversation:

```text
Visitor: What is your Java experience?
Digital Twin: The profile says ...
Visitor: Which cloud platforms have you used?
```

When the visitor sends the second question:

- `message` contains `"Which cloud platforms have you used?"`.
- `history` contains the earlier user and assistant messages.

### Step 1: Start with the system prompt

```python
messages = [{"role": "system", "content": system_prompt}]
```

Creates a list containing the system instructions and profile information.

The API uses message roles to understand who is speaking:

| Role | Meaning |
|---|---|
| `system` | Instructions for the assistant |
| `user` | Message from the visitor |
| `assistant` | Message from the AI model |
| `tool` | Result returned by a Python tool |

### Step 2: Add previous conversation messages

```python
messages.extend(history)
```

`extend()` adds the items from another list to the end of the current list.

This gives the model earlier conversation context.

### Step 3: Add the visitor's latest message

```python
messages.append({"role": "user", "content": message})
```

`append()` adds one item to the list.

Now `messages` contains:

1. The system prompt.
2. Previous conversation messages.
3. The latest visitor message.

### Step 4: Send the conversation to the model

```python
response = client.chat.completions.create(
    model="gpt-5.4-mini",
    messages=messages,
    tools=tools
)
```

This sends a request to the OpenAI API.

- `model` selects the model used by this notebook.
- `messages` supplies the instructions and conversation.
- `tools` tells the model which tool it may request.

The model may do one of two things:

**Option A — Answer directly**

For example, the visitor asks:

> What technologies are listed in your profile?

The model can use the supplied profile information and return a normal text answer.

**Option B — Request a tool**

For example, the visitor says:

> Please contact me at person@example.com.

If the model decides the email-saving tool is appropriate, it can return a tool-call request instead of a final answer.

### Step 5: Check whether the model requested a tool

```python
while response.choices[0].finish_reason == "tool_calls":
```

This is a `while` loop. It continues as long as the model's response says that tool calls need to be handled.

`response.choices[0]` accesses the first response choice.

`finish_reason` tells the code why the model's response finished. In this notebook, the loop checks whether that reason is `"tool_calls"`.

If the model answered normally, the loop is skipped.

### Step 6: Get the assistant's tool-call message

```python
assistant_message = response.choices[0].message
messages.append(assistant_message)
```

The assistant message contains the tool request. The code adds it to the conversation so the API can see the request as part of the message sequence.

### Step 7: Execute the requested tool

```python
results = handle_tool_calls(assistant_message.tool_calls)
```

This passes the model's tool-call requests to the Python function explained in the previous section.

That handler calls `record_email()` when the requested tool name matches.

### Step 8: Add the tool results to the conversation

```python
messages.extend(results)
```

The model needs to know what happened after Python executed the function. This line adds the tool result messages to the conversation.

### Step 9: Ask the model again

```python
response = client.chat.completions.create(
    model="gpt-5.4-mini",
    messages=messages,
    tools=tools
)
```

The notebook sends the updated conversation to the model again.

Now the model can read the tool result and write a natural-language response, such as:

> Thanks! Your email address has been saved.

If the model requests another tool, the `while` loop can process that request too.

### Step 10: Return the final answer

```python
return response.choices[0].message.content
```

When no more tool calls are required, the function returns the assistant's final text response.

Gradio then displays that text in the chat window.

---

## 12. Understand the agent loop with a real example

Suppose a visitor types:

> Please contact me at sam@example.com.

The sequence is:

1. Gradio receives the message.
2. Gradio calls `chat(message, history)`.
3. `chat()` builds the message list using the system prompt, conversation history, and latest message.
4. Python sends the messages and available tool description to the OpenAI model.
5. The model decides to request `record_email` and supplies the email argument.
6. `chat()` detects `finish_reason == "tool_calls"`.
7. `handle_tool_calls()` reads the tool name and JSON arguments.
8. `handle_tool_calls()` calls `record_email(email="sam@example.com")`.
9. `record_email()` appends the address to `emails.txt`.
10. Python sends the tool result back to the model.
11. The model writes a final response.
12. `chat()` returns the response.
13. Gradio displays it to the visitor.

This repeated exchange — model requests an action, Python performs it, and the result goes back to the model — is the **agent loop** in this notebook.

The model decides whether to request the tool. Your Python code controls what actually executes.

---

## 13. Understand the final Gradio code

The last code cell is:

```python
gr.ChatInterface(
    fn=chat,
    title="My Digital Twin",
    description="Ask me about my professional background."
).launch()
```

This creates and starts the web-based chat interface.

### `gr.ChatInterface(...)`

Creates a chat interface using Gradio.

### `fn=chat`

Connects the interface to your existing Python function named `chat`.

Notice that it is `fn=chat`, not `fn=chat()`.

- `chat` passes the function itself to Gradio.
- `chat()` would call the function immediately.

Gradio calls the function when the visitor sends a message and supplies the message and conversation history.

### `title=...`

Sets the title shown above the chat window.

### `description=...`

Displays a short explanation below the title.

### `.launch()`

Starts the Gradio web application and displays a local URL in the notebook output or terminal. Open that URL in your browser to use the chatbot.

You can also write the same code in two steps:

```python
demo = gr.ChatInterface(
    fn=chat,
    title="My Digital Twin",
    description="Ask me about my professional background."
)

demo.launch()
```

This version stores the interface in a variable called `demo` and launches it on the next line. It has the same purpose.

---

## 14. The most important Python concepts used in this notebook

| Concept | Example from the notebook | Meaning |
|---|---|---|
| Import | `import json` | Bring a library into the program |
| Variable | `linkedin_text = ...` | Store a value |
| Function definition | `def record_email(email):` | Create reusable code |
| Function call | `record_email("a@example.com")` | Run a function |
| Parameter | `email` | Input accepted by a function |
| String | `"Hello"` | Text value |
| List | `tools = [record_email_tool]` | Ordered collection of items |
| Dictionary | `{"role": "user"}` | Key-value data structure |
| `append()` | `messages.append(...)` | Add one item to a list |
| `extend()` | `messages.extend(history)` | Add multiple items from another collection |
| `for` loop | `for tool_call in tool_calls:` | Process each item |
| `while` loop | `while ... == "tool_calls":` | Repeat while a condition is true |
| `if` statement | `if tool_name == "record_email":` | Run code conditionally |
| `return` | `return result` | Send a value back from a function |
| f-string | `f"Hello {name}"` | Insert variable values into text |
| JSON parsing | `json.loads(...)` | Convert JSON text into Python data |
| `**` unpacking | `record_email(**arguments)` | Pass dictionary entries as named function arguments |
| File writing | `open("emails.txt", "a")` | Append text to a file |

---

## 15. How to run the notebook

1. Check that the required folder structure exists.
2. Put your actual API key in `.env`.
3. Make sure `twin/linkedin.pdf` and `twin/summary.txt` exist.
4. Open the notebook in Jupyter.
5. Run the cells from top to bottom, in order.
6. Check the printed profile text after the file-reading cell.
7. Run the final Gradio cell.
8. Open the local URL displayed by Gradio.
9. Ask a question about the profile.
10. Test the email tool with an email address you control, then check `emails.txt`.

If you change the PDF or summary file, rerun the cells that read those files and create `system_prompt`, then rerun the later cells as needed. If you change a function definition, rerun its cell before testing it.

---

## 16. Common problems and what they mean

| Problem | Likely explanation |
|---|---|
| `OPENAI_API_KEY is missing from .env` | The `.env` file is missing, in the wrong folder, or does not contain the expected variable name |
| `FileNotFoundError` for `twin/linkedin.pdf` | The PDF path is wrong or the notebook is running from a different working directory |
| `FileNotFoundError` for `twin/summary.txt` | The summary file is missing or the path is wrong |
| `ModuleNotFoundError` | A required package is not installed in the Python environment running the notebook |
| PDF text is empty | The PDF may be scanned/image-based or may not contain extractable text |
| `emails.txt` is not visible where expected | It is created relative to the program's current working directory |
| No `Tool call:` message appears | The model may have answered directly instead of requesting the tool; the handler prints only when it is called |
| Gradio URL does not appear | The final cell may not have run successfully; inspect the error shown in the notebook |

A tool is not guaranteed to run just because it is available. The model chooses whether to request it based on the visitor's message and the tool description.

---

## 17. What this example does not do

It is useful to understand the limits of this learning project:

- It does not train or fine-tune a new AI model. It sends profile information to an existing model.
- It does not automatically update the profile when a LinkedIn profile changes. The files are read when the relevant notebook cells run.
- It does not provide a production-grade database for email addresses. It appends them to a local text file.
- It does not include email verification, consent collection, spam protection, or a privacy notice.
- It does not guarantee that the model will always choose the email tool. The model decides whether to request it.
- It does not make the local Gradio app publicly accessible by itself. The notebook launches a local web interface; public hosting is a separate deployment task.

---

## 18. Practice exercises

Try these one at a time. Run your code and observe what changes.

### Exercise 1 — Change the chatbot's title

Change:

```python
title="My Digital Twin"
```

to:

```python
title="Akhilesh's Professional Assistant"
```

Run the Gradio cell again and observe the title.

### Exercise 2 — Add more profile information

Add a project or skill to `twin/summary.txt`. Rerun the file-reading cell, the system-prompt cell, and the later cells. Ask the chatbot about the new information.

### Exercise 3 — Test the email function without AI

Run:

```python
result = record_email("student@example.com")
print(result)
```

Open `emails.txt` and check the result.

### Exercise 4 — Understand dictionary unpacking

Run:

```python
arguments = {"email": "student@example.com"}

record_email(**arguments)
```

Then compare it with:

```python
record_email(email="student@example.com")
```

They pass the same named argument.

### Exercise 5 — Observe the tool handler

Ask the chatbot to save an email address. Look for a line similar to this in the notebook output:

```text
Tool call: record_email with arguments: {'email': 'student@example.com'}
```

If the model does not request the tool, try wording the request clearly: "Please save my email address so I can be contacted."

---

## 19. The whole application in one sentence

**Gradio collects the visitor's message, Python sends it with the profile and instructions to the OpenAI model, the model either answers or requests a tool, Python executes an approved tool and returns its result to the model, and Gradio displays the final answer.**

If you understand that sentence, you understand the architecture of this notebook. The rest is learning what each Python statement contributes to that flow.
