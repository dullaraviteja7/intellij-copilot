package com.yourcompany.aihybris.plugin.util;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertNull;

class PsiUtilsTest {

    @Test
    void testExtractFileContext_whenEditorIsNull_returnsNull() {
        // This is a basic test that doesn't require the IntelliJ test framework.
        // More advanced tests would need a running IntelliJ instance.
        assertNull(PsiUtils.extractFileContext(null, null));
    }
}
