package com.yourcompany.aihybris.midlayer.dto;

import java.util.List;

public class PluginResponse {
    private String response_format_version;
    private String mode;
    private String explanation;
    private List<Diagnostic> diagnostics;
    private List<Edit> edits;
    private List<TestFile> extracted_tests;

    // Getters and setters omitted for brevity

    public static class Diagnostic {
        private String id;
        private String severity;
        private String message;
        private int start_line;
        private int end_line;
        private String suggested_fix;

        // Getters and setters
    }

    public static class Edit {
        private String type;
        private String diff;

        // Getters and setters
    }



    public static class TestFile {
        private String file_path;
        private String content;

        // Getters and setters
    }
}
