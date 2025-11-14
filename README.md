# AI for Hybris IntelliJ Plugin

This project is a proof-of-concept for an AI-powered IntelliJ plugin designed to assist with SAP Hybris development. It provides features like code explanation, automated linting and fixing, and JUnit test generation.

## Architecture

The system is composed of three main components:

1.  **IntelliJ Plugin (`intellij-plugin`)**: The user-facing component that integrates with the IntelliJ IDEA editor. It provides the UI (chat windows, gutter icons) and extracts context from the current file (code, PSI tree).
2.  **LangChain4j Mid-layer (`langchain4j-midlayer`)**: An orchestration layer that manages communication with a local Large Language Model (LLM). It builds prompts, parses the LLM's structured responses, and contains the core logic for the different AI-powered features.
3.  **Local LLM**: A local LLM instance (e.g., Mistral GGUF) that exposes a REST API. This component is responsible for the actual code analysis and generation.

For detailed architecture and flow diagrams, please see the `docs` directory.

## Getting Started

### Prerequisites

*   Java 11 SDK
*   A local LLM instance running and accessible via a REST API (e.g., using `ollama`).

### Building the Project

The project uses Gradle for dependency management and building.

1.  **Build the entire project**:
    ```bash
    ./gradlew build
    ```
2.  **Build the IntelliJ plugin distribution**:
    ```bash
    ./gradlew :intellij-plugin:buildPlugin
    ```
    The plugin `.zip` file will be located in `intellij-plugin/build/distributions/`.

### Running the Plugin

1.  **Run the IntelliJ Plugin in a sandbox environment**:
    ```bash
    ./gradlew :intellij-plugin:runIde
    ```
    This will start a new instance of IntelliJ with the plugin installed.

2.  **Run the LangChain4j mid-layer**:
    The mid-layer is designed to be run as a separate service. You would typically create a simple Java application to start the service and expose a REST API.

    *Note: The current skeleton does not include a runnable server for the mid-layer. This would need to be implemented (e.g., using Spring Boot or a simple HTTP server).*

## How to Use

1.  Open a Java file in the sandbox IntelliJ instance.
2.  Right-click in the editor and select "AI: Explain This Class".
3.  The AI Assistant tool window will open with the explanation of the class.

Other features (linting, fixing, test generation) can be implemented by adding more `AnAction` classes and corresponding UI elements.
