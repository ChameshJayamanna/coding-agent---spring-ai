package com.agent.agent.tool;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Component;

import java.nio.file.Files;
import java.nio.file.Path;

@Component
public class FileSaveTool {

    @Tool(name = "saveFile", description = "Save content to a file path")
    public String saveFile(String path, String content) {
        try {
            Files.createDirectories(Path.of(path).getParent());
            Files.writeString(Path.of(path), content);

            return "File saved successfully at: " + path;
        } catch (Exception e) {
            return "Error saving file: " + e.getMessage();
        }
    }
}