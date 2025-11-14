# Hybris Copilot

An IntelliJ plugin similar to GitHub Copilot, tailored for SAP Hybris projects. This plugin assists developers by providing chat-based code explanation, identifying coding standard violations, and offering agent-like capabilities for auto-correction, test generation, and code modification.

## Features

- **Chat Mode:**
    - Explain the logic of the current Java class.
    - Identify and highlight violations of coding standards and best practices at the line level.
- **Agent Mode (Future):**
    - Automatically correct identified issues.
    - Generate JUnit test cases for the current class.
    - Modify the current file based on natural language instructions.

## Tech Stack

- **Plugin Framework:** Java (IntelliJ Platform SDK)
- **AI/LLM Orchestration:** LangChain4j
- **LLM:** Mistral-7B-Instruct-v0.3-GGUF (running locally)

## Architecture

The plugin operates in three main layers: the IntelliJ Plugin UI, a middle layer powered by LangChain4j, and the local LLM.

```mermaid
graph TD
    subgraph IntelliJ IDE
        A[Plugin UI] -- User Interaction --> B{Plugin Logic};
    end

    subgraph Middle Layer
        B -- Java Code & Context --> C[LangChain4j Service];
    end

    subgraph Local LLM
        C -- Formatted Prompt --> D[Mistral-7B GGUF];
        D -- LLM Response --> C;
    end

    C -- Processed Response --> B;
    B -- Display to User/Apply Changes --> A;
```

## Flow Diagram

Here is a typical workflow for the "Explain this class" feature:

```mermaid
sequenceDiagram
    participant User
    participant Plugin UI
    participant Plugin Logic
    participant LangChain4j Service
    participant Mistral-7B LLM

    User->>Plugin UI: Opens chat and asks "Explain this class"
    Plugin UI->>Plugin Logic: Get active editor content
    Plugin Logic->>LangChain4j Service: Send class content with prompt
    LangChain4j Service->>Mistral-7B LLM: Format and send prompt
    Mistral-7B LLM-->>LangChain4j Service: Generate explanation
    LangChain4j Service-->>Plugin Logic: Return explanation
    Plugin Logic-->>Plugin UI: Display explanation
    Plugin UI-->>User: Show explanation in chat window
```

## Getting Started

### Prerequisites

- IntelliJ IDEA 2023.2 or newer
- Java 17
- A running instance of the Mistral-7B-Instruct-v0.3-GGUF model accessible via an API endpoint.

### Build and Run

1.  **Clone the repository:**
    ```bash
    git clone <repository-url>
    ```
2.  **Open the project in IntelliJ IDEA.**
    - The project uses Gradle, so it will configure itself automatically.
3.  **Build the plugin:**
    ```bash
    ./gradlew buildPlugin
    ```
    This will create a distributable `.zip` archive in the `build/distributions` directory.
4.  **Run the plugin in a sandbox environment:**
    ```bash
    ./gradlew runIde
    ```
    This will launch a separate instance of IntelliJ IDEA with the plugin installed.

### Usage

1.  Install the plugin from the `build/distributions` directory or the JetBrains Marketplace (once published).
2.  A new tool window named "Hybris Copilot" will be available.
3.  Open any Java file within an SAP Hybris project.
4.  Use the chat interface in the tool window to interact with the plugin.

---
*This README is a living document and will be updated as the project evolves.*
