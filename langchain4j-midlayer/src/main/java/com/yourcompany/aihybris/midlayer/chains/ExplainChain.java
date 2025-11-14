package com.yourcompany.aihybris.midlayer.chains;

import com.yourcompany.aihybris.midlayer.dto.PluginRequest;
import com.yourcompany.aihybris.midlayer.dto.PluginResponse;
import dev.langchain4j.model.chat.ChatLanguageModel;
import com.google.gson.Gson;

public class ExplainChain {

    private final ChatLanguageModel llm;
    private final Gson gson = new Gson();

    public ExplainChain(ChatLanguageModel llm) {
        this.llm = llm;
    }

    public PluginResponse execute(PluginRequest request) {
        // In a real implementation, you would use a prompt template
        // and few-shot examples as described in the design document.
        String prompt = "SYSTEM: You are a Java code summarizer...\\nFILE:\\n" + request.toString(); // Simplified
        String responseJson = llm.generate(prompt);
        return gson.fromJson(responseJson, PluginResponse.class);
    }
}
