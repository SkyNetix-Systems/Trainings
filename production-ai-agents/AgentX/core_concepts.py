
"""
LangChain Core Concepts - LCEL and Runnables

This program demonstrates:
1. Basic LCEL chain creation
2. Batch execution
3. Streaming responses
4. Input and output schema inspection
5. Building a custom chain
6. Initializing models using init_chat_model()
"""

# Load environment variables from the .env file.
# This is where API keys such as OPENAI_API_KEY are configured.
from dotenv import load_dotenv

# Import OpenAI chat model integration for LangChain.
from langchain_openai import ChatOpenAI

# ChatPromptTemplate helps create reusable chat prompts
# containing placeholders such as {question}, {text}, etc.
from langchain_core.prompts import ChatPromptTemplate

# StrOutputParser converts the model's AIMessage response
# into a simple Python string.
from langchain_core.output_parsers import StrOutputParser

# init_chat_model provides a universal way to initialize
# chat models from different providers.
from langchain.chat_models import init_chat_model


# Load environment variables into the application.
# For example, OPENAI_API_KEY will be read from the .env file.
load_dotenv()


# --------------------------------------------------
# 1. BASIC LCEL CHAIN
# --------------------------------------------------

def demo_basic_chain():
    """
    Demonstrates a basic chain using LCEL and Runnables.

    LCEL = LangChain Expression Language.

    It allows us to combine different components using
    the pipe (|) operator.
    """

    # COMPONENT 1: PROMPT TEMPLATE

    # Create a reusable prompt with a variable named {question}.
    # The actual question will be supplied when invoking the chain.
    prompt = ChatPromptTemplate.from_template(
        "You are a helpful assistant. Answer in one sentence: {question}"
    )

    # COMPONENT 2: LLM MODEL

    # Initialize OpenAI GPT-4o-mini.
    # temperature controls response randomness.
    # Lower values generally produce more predictable responses.
    model = ChatOpenAI(
        model="gpt-4o-mini",
        temperature=0.7
    )

    # COMPONENT 3: OUTPUT PARSER

    # Converts the model's AIMessage response into a plain string.
    parser = StrOutputParser()

    # LCEL CHAIN COMPOSITION

    # The | symbol is called the pipe operator.
    # It connects the components sequentially.
    #
    # Data flows as follows:
    # Input -> Prompt -> OpenAI Model -> Output Parser -> Final Output
    chain = prompt | model | parser

    # EXECUTE THE CHAIN

    # invoke() executes the complete chain synchronously.
    # The dictionary supplies the value for the {question} placeholder.
    result = chain.invoke(
        {"question": "What is LangChain?"}
    )

    # Display the final string response.
    print(f"Response: {result}")

    # Return the chain so it can be reused elsewhere.
    return chain


# --------------------------------------------------
# 2. BATCH EXECUTION
# --------------------------------------------------

def demo_batch_execution():
    """
    Demonstrates batch execution for multiple inputs.

    batch() processes multiple inputs using the same chain.
    """

    # Create a prompt that translates the supplied text into French.
    # {text} is a dynamic placeholder.
    prompt = ChatPromptTemplate.from_template(
        "Translate to French: {text}"
    )

    # Initialize the OpenAI model.
    model = ChatOpenAI(
        model="gpt-4o-mini",
        temperature=0.7
    )

    # Convert AIMessage responses into plain strings.
    parser = StrOutputParser()

    # Compose the LCEL chain.
    # Prompt -> Model -> Parser
    chain = prompt | model | parser

    # Prepare multiple inputs.
    # Each dictionary represents one independent request.
    inputs = [
        {"text": "Hello, how are you?"},
        {"text": "What is your name?"},
        {"text": "Where is the nearest restaurant?"},
    ]

    # batch() executes the chain for all supplied inputs.
    # It returns a list containing the corresponding results.
    #
    # Example:
    # results = [
    #     "Bonjour, comment allez-vous ?",
    #     "Comment vous appelez-vous ?",
    #     "Où se trouve le restaurant le plus proche ?"
    # ]
    results = chain.batch(inputs)

    # zip() combines corresponding elements from inputs and results.
    #
    # It creates pairs such as:
    # (inputs[0], results[0])
    # (inputs[1], results[1])
    # (inputs[2], results[2])
    #
    # The loop processes each input and its matching output.
    # results is the list; result is one item from that list during each loop iteration.
    for input_item, result in zip(inputs, results):

        # input_item['text'] retrieves the original input text.
        # result contains the corresponding translated response.
        print(f"Input: {input_item['text']} => Output: {result}")


# --------------------------------------------------
# 3. STREAMING RESPONSES
# --------------------------------------------------

def demo_streaming():
    """
    Demonstrates streaming for real-time output.

    stream() yields response chunks as they become available,
    instead of waiting for the complete response.
    """

    # Create a prompt for generating a haiku about a given topic.
    # {topic} will be replaced with the actual topic.
    prompt = ChatPromptTemplate.from_template(
        "Write a haiku about: {topic}"
    )

    # Initialize the OpenAI model.
    model = ChatOpenAI(
        model="gpt-4o-mini",
        temperature=0.7
    )

    # Convert the response into plain text.
    parser = StrOutputParser()

    # Compose the LCEL chain.
    chain = prompt | model | parser

    # Display a heading before streaming starts.
    print("Streaming output:")

    # stream() returns an iterator of response chunks.
    # Each chunk is printed as it becomes available.
    for chunk in chain.stream({"topic": "nature"}):

        # end="" prevents print() from adding a newline
        # after every individual chunk.
        #
        # flush=True immediately displays buffered output.
        print(chunk, end="", flush=True)

    # Print a newline after all chunks have been displayed.
    print()


# --------------------------------------------------
# 4. INPUT AND OUTPUT SCHEMA INSPECTION
# --------------------------------------------------

def demo_schema_inspection():
    """
    Demonstrates input/output schema inspection.

    Schemas describe the structure of data expected
    by the chain and returned from the chain.
    """

    # Define a prompt that expects a variable named {text}.
    prompt = ChatPromptTemplate.from_template(
        "Summarize the following text: {text}"
    )

    # Initialize the OpenAI model.
    model = ChatOpenAI(
        model="gpt-4o-mini",
        temperature=0.7
    )

    # Convert the model response into a string.
    parser = StrOutputParser()

    # Compose the complete chain.
    chain = prompt | model | parser

    # input_schema describes the expected input structure.
    # model_json_schema() converts it into JSON Schema format.
    input_schema = chain.input_schema.model_json_schema()

    # output_schema describes the chain's output structure.
    # model_json_schema() converts it into JSON Schema format.
    output_schema = chain.output_schema.model_json_schema()

    # Display both schemas.
    print("Input Schema:")
    print(input_schema)

    print("\nOutput Schema:")
    print(output_schema)


# --------------------------------------------------
# 5. EXERCISE: BUILD YOUR FIRST LCEL CHAIN
# --------------------------------------------------

def exercise_first_chain():
    """
    EXERCISE: Create a chain that:

    1. Takes a product name and target audience.
    2. Generates a marketing tagline.
    3. Returns just the tagline as a string.

    Test with:
    product="AI Course"
    audience="developers"
    """

    # COMPONENT 1: PROMPT TEMPLATE

    # {product} and {audience} are dynamic placeholders.
    # Their values will be supplied through invoke().
    prompt = ChatPromptTemplate.from_template(
        "Create a marketing tagline for a product named "
        "'{product}' targeting '{audience}'."
    )

    # COMPONENT 2: OPENAI MODEL

    # Initialize GPT-4o-mini to generate the tagline.
    model = ChatOpenAI(
        model="gpt-4o-mini",
        temperature=0.7
    )

    # COMPONENT 3: OUTPUT PARSER

    # Extract the generated text as a plain Python string.
    parser = StrOutputParser()

    # Combine all three components into an LCEL chain.
    chain = prompt | model | parser

    # Execute the chain by supplying values for both placeholders.
    result = chain.invoke({
        "product": "AI Course",
        "audience": "developers"
    })

    # Display the generated marketing tagline.
    print(f"Marketing Tagline: {result}")


# --------------------------------------------------
# 6. UNIVERSAL MODEL INITIALIZATION
# --------------------------------------------------

def new_way():
    """
    Demonstrates two approaches to initializing chat models:

    1. Universal initialization using init_chat_model().
    2. Provider-specific initialization using ChatOpenAI
       and ChatAnthropic.
    """

    # UNIVERSAL MODEL INITIALIZATION

    # init_chat_model() provides a provider-independent
    # interface for initializing supported chat models.
    #
    # Here, GPT-4o-mini is selected as the model.
    # temperature controls response randomness.
    # max_tokens limits the generated output length.
    model = init_chat_model(
        "gpt-4o-mini",
        temperature=0.7,
        max_tokens=1500
    )

    # You can also initialize individual providers directly.
    # This approach gives access to provider-specific settings.

    # Import provider-specific integrations.
    from langchain_openai import ChatOpenAI
    from langchain_anthropic import ChatAnthropic

    # OPENAI-SPECIFIC MODEL INITIALIZATION

    # timeout: maximum time to wait for a response.
    # max_retries: number of retries for eligible failures.
    openai_model = ChatOpenAI(
        model="gpt-4o-mini",
        temperature=0.7,
        max_tokens=1500,
        timeout=30,
        max_retries=3
    )

    # ANTHROPIC-SPECIFIC MODEL INITIALIZATION

    # Initialize Claude using its model identifier.
    # The model ID must be available to your Anthropic account.
    anthropic_model = ChatAnthropic(
        model="claude-sonnet-4-5-20250929"
    )

    # Print the initialized model objects.
    print("Universal model:", model)
    print("OpenAI model:", openai_model)
    print("Anthropic model:", anthropic_model)


# --------------------------------------------------
# PROGRAM ENTRY POINT
# --------------------------------------------------

if __name__ == "__main__":

    # Uncomment the demo you want to execute.
    # Only the uncommented function will run.

    # 1. Basic LCEL chain
    # demo_basic_chain()

    # 2. Batch execution
    demo_batch_execution()

    # 3. Streaming responses
    # demo_streaming()

    # 4. Input and output schema inspection
    # demo_schema_inspection()

    # 5. Build your first custom LCEL chain
    # exercise_first_chain()

    # 6. Universal and provider-specific model initialization
    # new_way()
