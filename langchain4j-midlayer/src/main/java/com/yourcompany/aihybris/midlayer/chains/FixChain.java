package com.yourcompany.aihybris.midlayer.chains;

import com.yourcompany.aihybris.midlayer.dto.PluginRequest;
import com.yourcompany.aihybris.midlayer.dto.PluginResponse;
import dev.langchain4j.model.chat.ChatLanguageModel;
import com.google.gson.Gson;

public class FixChain {

    private final ChatLanguageModel llm;
    private final Gson gson = new Gson();

    public FixChain(ChatLanguageModel llm) {
        this.llm = llm;
    }

    public PluginResponse execute(PluginRequest request) {
        // Construct a prompt with diagnostics and request fixes.
        String prompt = "SYSTEM: You are an automated Java patch generator...\\nFILE:\\n" + request.toString(); // Simplified
        String responseJson = llm.generate(prompt);
        return gson.fromJson(responseJson, PluginResponse.class);
    }
}
