package com.yourcompany.aihybris.midlayer.llm;

import dev.langchain4j.model.chat.ChatLanguageModel;
import dev.langchain4j.model.ollama.OllamaChatModel;

public class LocalLlmClient {

    private final ChatLanguageModel model;

    public LocalLlmClient(String baseUrl) {
        this.model = OllamaChatModel.builder()
                .baseUrl(baseUrl)
                .modelName("mistral")
                .build();
    }

    public ChatLanguageModel getModel() {
        return model;
    }
}
