package com.yourcompany.aihybris.midlayer.dto;

import java.util.List;
import java.util.Map;

public class PluginRequest {
    private String mode;
    private FileContext file;
    private ProjectContext project_context;
    private Config config;
    private String user_instruction;

    // Getters and setters omitted for brevity

    public static class FileContext {
        private String path;
        private String language;
        private String text;
        private int caret_line;
        private Map<String, Integer> selected_range;

        // Getters and setters
    }

    public static class ProjectContext {
        private String module_name;
        private List<String> deps;
        private String java_version;

        // Getters and setters
    }

    public static class Config {
        private int max_tokens;
        private double temperature;
        private boolean apply_auto_fix;
        private boolean return_unified_diff;

        // Getters and setters
    }
}
