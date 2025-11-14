package com.yourcompany.aihybris.midlayer.service;

import com.yourcompany.aihybris.midlayer.chains.ExplainChain;
import com.yourcompany.aihybris.midlayer.chains.FixChain;
import com.yourcompany.aihybris.midlayer.chains.LintChain;
import com.yourcompany.aihybris.midlayer.chains.TestGenerationChain;
import com.yourcompany.aihybris.midlayer.dto.PluginRequest;
import com.yourcompany.aihybris.midlayer.dto.PluginResponse;
import dev.langchain4j.model.chat.ChatLanguageModel;

public class OrchestrationService {

    private final ExplainChain explainChain;
    private final LintChain lintChain;
    private final FixChain fixChain;
    private final TestGenerationChain testGenerationChain;

    public OrchestrationService(ChatLanguageModel llm) {
        this.explainChain = new ExplainChain(llm);
        this.lintChain = new LintChain(llm);
        this.fixChain = new FixChain(llm);
        this.testGenerationChain = new TestGenerationChain(llm);
    }

    public PluginResponse processRequest(PluginRequest request) {
        switch (request.toString()) { // Simplified, should be request.getMode()
            case "chat":
                return explainChain.execute(request);
            case "lint":
                return lintChain.execute(request);
            case "fix":
                return fixChain.execute(request);
            case "generate_tests":
                return testGenerationChain.execute(request);
            default:
                throw new IllegalArgumentException("Unknown mode: " + request.toString()); // Simplified
        }
    }
}
