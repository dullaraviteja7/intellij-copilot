```mermaid
sequenceDiagram
    participant User
    participant IntelliJPlugin as IntelliJ Plugin
    participant LangChain4j as LangChain4j Mid-layer
    participant LocalLLM as Local LLM API

    User->>IntelliJPlugin: Requests to lint the current file
    activate IntelliJPlugin
    IntelliJPlugin->>IntelliJPlugin: Gathers file context
    IntelliJPlugin->>LangChain4j: Sends request (mode: 'lint', file: {...})
    activate LangChain4j
    LangChain4j->>LangChain4j: Uses 'lint-chain'
    LangChain4j->>LocalLLM: Sends prompt to detect issues
    activate LocalLLM
    LocalLLM-->>LangChain4j: Returns JSON with diagnostics array
    deactivate LocalLLM
    LangChain4j-->>IntelliJPlugin: Returns structured diagnostics
    deactivate LangChain4j
    IntelliJPlugin->>IntelliJPlugin: Creates gutter markers and inline annotations
    IntelliJPlugin-->>User: Shows diagnostics in the editor
    deactivate IntelliJPlugin
```
