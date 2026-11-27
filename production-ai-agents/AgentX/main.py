
from dotenv import load_dotenv
from importlib.metadata import version

from langchain_openai import ChatOpenAI
from langchain_anthropic import ChatAnthropic
from langchain_google_genai import ChatGoogleGenerativeAI

load_dotenv()

core_version = version("langchain-core")
lg_version = version("langgraph")


def main():

    print(f"langchain-core version: {core_version}")
    print(f"langgraph version: {lg_version}")

    # 1. Test OpenAI
    try:
        llm_openai = ChatOpenAI(
            model="gpt-4o-mini",
            temperature=0
        )

        response = llm_openai.invoke(
            "Say 'setup complete!' in one word"
        )

        print("\n[OPENAI]")
        print(response.content)

    except Exception as e:
        print(f"\n[OPENAI ERROR] {e}")

    # 2. Test Anthropic Claude
    try:
        llm_anthropic = ChatAnthropic(
            model="claude-opus-5-5"
        )

        response = llm_anthropic.invoke(
            "Say 'setup complete!' in one word"
        )

        print("\n[ANTHROPIC]")
        print(response.content)

    except Exception as e:
        print(f"\n[ANTHROPIC ERROR] {e}")

    # 3. Test Google Gemini
    try:
        llm_gemini = ChatGoogleGenerativeAI(
            model="gemini-2.5-flash",
            temperature=0
        )

        response = llm_gemini.invoke(
            "Say 'setup complete!' in one word"
        )

        print("\n[GEMINI]")
        print(response.content)

    except Exception as e:
        print(f"\n[GEMINI ERROR] {e}")

    print("\nAgentX - All LLM provider tests completed!")


if __name__ == "__main__":
    main()
