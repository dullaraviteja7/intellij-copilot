```mermaid
graph TD;
    subgraph User Interface
        A[IntelliJ Plugin UI]
    end

    subgraph Business Logic
        B[IntelliJ Plugin Core]
        C[LangChain4j Mid-layer]
    end

    subgraph Data Layer
        D[PSI Tree / File Content]
        E[Local LLM API]
    end

    A -- User Actions --> B;
    B -- Extracts File Info --> D;
    B -- Sends Request --> C;
    C -- Formats & Sends Prompt --> E;
    E -- Returns JSON --> C;
    C -- Parses & Returns --> B;
    B -- Displays Results --> A;

    style A fill:#f9f,stroke:#333,stroke-width:2px;
    style B fill:#ccf,stroke:#333,stroke-width:2px;
    style C fill:#ccf,stroke:#333,stroke-width:2px;
    style D fill:#f99,stroke:#333,stroke-width:2px;
    style E fill:#f99,stroke:#333,stroke-width:2px;
```
