package com.yourcompany.aihybris.midlayer.service;

import com.yourcompany.aihybris.midlayer.dto.PluginRequest;
import dev.langchain4j.model.chat.ChatLanguageModel;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

class OrchestrationServiceTest {

    @Mock
    private ChatLanguageModel llm;

    private OrchestrationService orchestrationService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        orchestrationService = new OrchestrationService(llm);
    }

    @Test
    void testProcessRequest_whenModeIsUnknown_throwsIllegalArgumentException() {
        PluginRequest request = new PluginRequest();
        // request.setMode("unknown"); // This will be the proper way

        assertThrows(IllegalArgumentException.class, () -> {
            orchestrationService.processRequest(request);
        });
    }

    // Add more tests for each mode to verify the correct chain is called.
}
