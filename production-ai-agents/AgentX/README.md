# AgentX --- Build Intelligent AI Agents

**A production-oriented Python project for building, orchestrating,
evaluating, securing, and deploying AI agents.**

> RAG • LangChain • LangGraph • Multi-Agent Systems • FastAPI •
> LangSmith • Docker

AgentX is a hands-on learning and portfolio project focused on moving
beyond simple LLM demos toward reliable AI applications. It brings
together retrieval-augmented generation (RAG), stateful agent workflows,
multi-agent orchestration, API development, testing, security controls,
observability, and deployment.

------------------------------------------------------------------------

## Project goals

-   Build composable LLM workflows with LangChain and LCEL.
-   Create RAG pipelines that answer questions using an external
    knowledge base.
-   Design stateful agents and workflows with LangGraph.
-   Coordinate specialist agents using supervisor, handoff, and
    parallel-execution patterns.
-   Expose agent capabilities through production-minded FastAPI
    endpoints.
-   Add validation, security controls, testing, tracing, logging, and
    operational metrics.
-   Package the application for deployment with Docker.

## Technology stack

  -----------------------------------------------------------------------
  Area                                Technologies
  ----------------------------------- -----------------------------------
  Language                            Python

  LLM orchestration                   LangChain, LCEL

  Agent workflows                     LangGraph

  API layer                           FastAPI, Pydantic

  Retrieval                           Embeddings, Chroma vector store,
                                      retrievers

  Model providers                     OpenAI; provider integrations can
                                      be extended

  Evaluation and tracing              LangSmith, automated tests,
                                      semantic evaluation

  API reliability                     Rate limiting, response caching,
                                      structured logging

  Packaging and deployment            Docker
  -----------------------------------------------------------------------

> Model names, package versions, and provider capabilities change. Pin
> tested versions in the project dependency file and consult official
> documentation before upgrading.

## Core capabilities

### 1. RAG knowledge assistant

-   Load and process source documents.
-   Split documents into searchable chunks.
-   Generate embeddings and store them in a vector database.
-   Retrieve relevant context for a user query.
-   Generate grounded responses with source context.
-   Experiment with multi-query retrieval, contextual compression,
    hybrid search, and parent-document retrieval.

### 2. Stateful agents with LangGraph

-   Model an agent workflow as a graph of stateful steps.
-   Route execution conditionally based on state and model output.
-   Implement tool execution and multi-step workflows.
-   Add retry and self-correction loops where appropriate.
-   Persist workflow state and introduce human approval for sensitive
    actions.

### 3. Multi-agent orchestration

-   Split complex tasks among specialist agents.
-   Coordinate agents with a supervisor pattern.
-   Support agent handoffs and shared workflow state.
-   Run independent tasks in parallel and combine their results.
-   Add quality checks before returning a final response.

### 4. Production API

-   Provide REST endpoints using FastAPI.
-   Validate requests and responses with Pydantic.
-   Add consistent error handling.
-   Apply rate limits and response caching.
-   Emit structured logs and operational metrics.
-   Trace model and agent execution with LangSmith.

### 5. Security and quality

-   Treat retrieved documents and tool output as untrusted input.
-   Defend against prompt injection and unsafe tool instructions.
-   Detect and protect personally identifiable information (PII).
-   Validate structured model output before using it.
-   Keep secrets outside source control.
-   Test normal, edge, failure, and adversarial scenarios.
-   Evaluate answer correctness, relevance, coherence, and helpfulness.

## Example applications

  -----------------------------------------------------------------------
  Application                         What it demonstrates
  ----------------------------------- -----------------------------------
  **Customer Support Agent**          RAG over a support knowledge base,
                                      issue classification, structured
                                      responses, and escalation

  **Multi-Agent Research System**     Specialist agents, parallel
                                      research, shared state, synthesis,
                                      and quality checks

  **Code Review Agent**               Code analysis, review findings,
                                      structured feedback, and validation
  -----------------------------------------------------------------------

These are suggested project modules for the AgentX learning repository,
based on the referenced course's advertised project themes.

## High-level architecture

``` text
                  Client / Frontend
                         |
                         v
                       FastAPI
                         |
                Request Validation
                    (Pydantic)
                         |
                         v
                LangGraph Workflow
                         |
          +--------------+--------------+
          |              |              |
          v              v              v
      RAG Agent     Research Agent   Code Review Agent
          |              |              |
          v              v              v
     Chroma Store    Tools / APIs    Code Context
          |              |              |
          +--------------+--------------+
                         |
                         v
                 LLM Provider Layer
                         |
                         v
                 Validated Response
                         |
                         v
             Logs / Metrics / LangSmith
```

## Suggested repository structure

``` text
agentx/
├── app/
│   ├── main.py
│   ├── api/routes/
│   ├── agents/
│   │   ├── customer_support/
│   │   ├── research/
│   │   └── code_review/
│   ├── graphs/
│   ├── chains/
│   ├── rag/
│   │   ├── ingestion/
│   │   ├── retrieval/
│   │   └── vector_store/
│   ├── tools/
│   ├── schemas/
│   ├── security/
│   ├── evaluation/
│   └── observability/
├── data/knowledge_base/
├── tests/
│   ├── unit/
│   ├── integration/
│   └── evaluation/
├── scripts/
├── Dockerfile
├── docker-compose.yml
├── .env.example
├── .gitignore
├── requirements.txt
└── README.md
```

This is a suggested starting structure; adapt it as implementation
grows.

## Getting started

### Prerequisites

-   Python 3.10+ (use a version supported by the selected package
    releases).
-   Git and a code editor such as VS Code.
-   An API key for the model provider you choose.
-   Docker Desktop for container-based execution.

### 1. Clone the repository

``` bash
git clone <your-repository-url>
cd agentx
```

### 2. Create and activate a virtual environment

**Windows PowerShell**

``` powershell
py -m venv .venv
.venv\\Scripts\\Activate.ps1
```

**macOS / Linux**

``` bash
python3 -m venv .venv
source .venv/bin/activate
```

### 3. Install dependencies

``` bash
python -m pip install --upgrade pip
pip install -r requirements.txt
```

### 4. Configure environment variables

Create a local `.env` file from `.env.example`. Add only the credentials
required by the providers and services you configure.

``` dotenv
OPENAI_API_KEY=replace_me
LANGCHAIN_API_KEY=replace_me
LANGCHAIN_TRACING_V2=true
LANGCHAIN_PROJECT=agentx
```

Never commit `.env` or real API keys to Git. Keep `.env.example` limited
to placeholder values.

### 5. Run the API

Once the FastAPI application entry point is implemented:

``` bash
uvicorn app.main:app --reload
```

Open the interactive API documentation at `http://127.0.0.1:8000/docs`.

### 6. Run tests

``` bash
pytest
```

## Example API design

The following endpoints are a suggested interface for the project:

  Method   Endpoint                       Purpose
  -------- ------------------------------ --------------------------------
  `GET`    `/health`                      Health check
  `POST`   `/api/v1/rag/query`            Ask the knowledge assistant
  `POST`   `/api/v1/agents/support`       Run the customer support agent
  `POST`   `/api/v1/agents/research`      Start a research workflow
  `POST`   `/api/v1/agents/code-review`   Review submitted code

Endpoint names are illustrative; implement and document the actual
routes.

## Development roadmap

-   [ ] Set up Python project, configuration, and dependency management.
-   [ ] Connect an LLM provider and build a basic LangChain workflow.
-   [ ] Add structured output, streaming, and batch execution.
-   [ ] Build document ingestion, chunking, embeddings, and Chroma
    retrieval.
-   [ ] Implement and compare advanced retrieval patterns.
-   [ ] Build a stateful LangGraph agent with conditional routing.
-   [ ] Add checkpoints and human-in-the-loop approval.
-   [ ] Implement supervisor-based multi-agent orchestration.
-   [ ] Build the customer support, research, and code review
    applications.
-   [ ] Add prompt-injection defenses, PII protection, and output
    validation.
-   [ ] Add unit, integration, regression, and semantic evaluation
    tests.
-   [ ] Expose workflows through FastAPI.
-   [ ] Add rate limiting, caching, structured logs, and metrics.
-   [ ] Add LangSmith tracing and inspect agent execution.
-   [ ] Containerize with Docker and document deployment.

## Engineering principles

1.  **Ground answers in evidence:** use retrieval and clear context
    boundaries when factual grounding is required.
2.  **Keep humans in control:** require approval before consequential or
    irreversible actions.
3.  **Treat tools as security boundaries:** validate inputs, restrict
    permissions, and record tool activity.
4.  **Design for failure:** use timeouts, retries, fallbacks, and clear
    error responses.
5.  **Measure quality:** evaluate outputs with repeatable test cases
    rather than relying only on demos.
6.  **Observe the full workflow:** capture latency, failures, token
    usage, and execution traces.
7.  **Protect data and secrets:** minimize sensitive data exposure and
    never commit credentials.

## Learning outcomes

By completing the implementation, you should be able to explain and
demonstrate:

-   How to compose LLM applications with LangChain.
-   How RAG ingestion and retrieval work.
-   How LangGraph models stateful, conditional agent workflows.
-   How multiple agents can collaborate on a complex task.
-   How to expose AI workflows as APIs with FastAPI.
-   How to test, evaluate, secure, trace, and deploy an AI application.

## References

-   [Udemy --- Production AI Agents with LangChain +
    LangGraph](https://www.udemy.com/course/production-ai-agents/)
-   [LangChain documentation](https://python.langchain.com/docs/)
-   [LangGraph documentation](https://langchain-ai.github.io/langgraph/)
-   [FastAPI documentation](https://fastapi.tiangolo.com/)
-   [Chroma documentation](https://docs.trychroma.com/)
-   [LangSmith documentation](https://docs.smith.langchain.com/)
-   [Docker documentation](https://docs.docker.com/)

## License and attribution

This is an independent learning and implementation project, not an
official repository of Udemy or the course instructor. Implement
concepts in your own code; do not copy or redistribute paid course
videos, source files, or other copyrighted materials.

------------------------------------------------------------------------

**AgentX --- Build. Orchestrate. Deploy.**
