```mermaid
sequenceDiagram
    participant User
    participant IntelliJPlugin as IntelliJ Plugin
    participant LangChain4j as LangChain4j Mid-layer
    participant LocalLLM as Local LLM API

    User->>IntelliJPlugin: Requests explanation of current class
    activate IntelliJPlugin
    IntelliJPlugin->>IntelliJPlugin: Extracts file text and PSI info
    IntelliJPlugin->>LangChain4j: Sends request (mode: 'chat', file: {...})
    activate LangChain4j
    LangChain4j->>LangChain4j: Selects 'explain-chain'
    LangChain4j->>LocalLLM: Sends formatted prompt to /v1/chat
    activate LocalLLM
    LocalLLM-->>LangChain4j: Returns JSON with summary and methods
    deactivate LocalLLM
    LangChain4j-->>IntelliJPlugin: Returns parsed explanation data
    deactivate LangChain4j
    IntelliJPlugin->>IntelliJPlugin: Renders explanation in chat window
    IntelliJPlugin-->>User: Displays summary and method details
    deactivate IntelliJPlugin
```
