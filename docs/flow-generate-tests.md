```mermaid
sequenceDiagram
    participant User
    participant IntelliJPlugin as IntelliJ Plugin
    participant LangChain4j as LangChain4j Mid-layer
    participant LocalLLM as Local LLM API

    User->>IntelliJPlugin: Requests to generate JUnit tests
    activate IntelliJPlugin
    IntelliJPlugin->>LangChain4j: Sends request (mode: 'generate_tests', file: {...})
    activate LangChain4j
    LangChain4j->>LocalLLM: Sends prompt to generate tests
    activate LocalLLM
    LocalLLM-->>LangChain4j: Returns JSON with test file path and content
    deactivate LocalLLM
    LangChain4j-->>IntelliJPlugin: Returns structured test data
    deactivate LangChain4j
    IntelliJPlugin->>IntelliJPlugin: Creates new file in 'src/test/java/...'
    IntelliJPlugin-->>User: Shows generated test file and optionally runs it
    deactivate IntelliJPlugin
```
