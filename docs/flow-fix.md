```mermaid
sequenceDiagram
    participant User
    participant IntelliJPlugin as IntelliJ Plugin
    participant LangChain4j as LangChain4j Mid-layer
    participant LocalLLM as Local LLM API
    participant Git

    User->>IntelliJPlugin: Requests to fix issues in the file
    activate IntelliJPlugin
    IntelliJPlugin->>LangChain4j: Sends request (mode: 'fix', file: {...})
    activate LangChain4j
    LangChain4j->>LocalLLM: Sends prompt to generate fixes
    activate LocalLLM
    LocalLLM-->>LangChain4j: Returns JSON with unified diffs
    deactivate LocalLLM
    LangChain4j-->>IntelliJPlugin: Returns structured edits
    deactivate LangChain4j
    IntelliJPlugin->>User: Shows diff preview (if auto-apply is off)
    User->>IntelliJPlugin: Approves changes
    IntelliJPlugin->>Git: Creates new branch 'ai-fix/...'
    activate Git
    Git-->>IntelliJPlugin: Branch created
    deactivate Git
    IntelliJPlugin->>IntelliJPlugin: Applies edits to the document
    IntelliJPlugin->>Git: Commits the changes
    activate Git
    Git-->>IntelliJPlugin: Commit successful
    deactivate Git
    IntelliJPlugin-->>User: Notifies of successful fix application
    deactivate IntelliJPlugin
```
