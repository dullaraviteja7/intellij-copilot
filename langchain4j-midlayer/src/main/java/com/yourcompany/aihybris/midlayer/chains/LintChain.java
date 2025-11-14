package com.yourcompany.aihybris.midlayer.chains;

import com.yourcompany.aihybris.midlayer.dto.PluginRequest;
import com.yourcompany.aihybris.midlayer.dto.PluginResponse;
import dev.langchain4j.model.chat.ChatLanguageModel;
import com.google.gson.Gson;

public class LintChain {

    private final ChatLanguageModel llm;
    private final Gson gson = new Gson();

    public LintChain(ChatLanguageModel llm) {
        this.llm = llm;
    }

    public PluginResponse execute(PluginRequest request) {
        // Build a detailed prompt with few-shot examples here.
        String prompt = "SYSTEM: You are a Java static-code-review assistant...\\nFILE:\\n" + request.toString(); // Simplified
        String responseJson = llm.generate(prompt);
        return gson.fromJson(responseJson, PluginResponse.class);
    }
}
