package com.yourcompany.aihybris.midlayer.chains;

import com.yourcompany.aihybris.midlayer.dto.PluginRequest;
import com.yourcompany.aihybris.midlayer.dto.PluginResponse;
import dev.langchain4j.model.chat.ChatLanguageModel;
import com.google.gson.Gson;

public class TestGenerationChain {

    private final ChatLanguageModel llm;
    private final Gson gson = new Gson();

    public TestGenerationChain(ChatLanguageModel llm) {
        this.llm = llm;
    }

    public PluginResponse execute(PluginRequest request) {
        // Create a prompt to generate JUnit 5 tests.
        String prompt = "SYSTEM: Generate JUnit 5 tests...\\nFILE:\\n" + request.toString(); // Simplified
        String responseJson = llm.generate(prompt);
        return gson.fromJson(responseJson, PluginResponse.class);
    }
}
