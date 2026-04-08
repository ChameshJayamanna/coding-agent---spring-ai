package com.agent.agent.skills;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Component;

import java.nio.file.Files;
import java.nio.file.Path;

@Component
public class ControllerSkill {


    private final ChatClient chatClient;

    public ControllerSkill(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }

    public String execute(String userPrompt) {

        String systemPrompt = readSkillsFile();

        String finalPrompt = systemPrompt + "\n\nUser Request:\n" + userPrompt;

        return chatClient.prompt()
                .user(finalPrompt)
                .call()
                .content();
    }

    private String readSkillsFile() {
        try {
            return Files.readString(Path.of(".openai/skills/SKILLS.md"));
        } catch (Exception e) {
            return "You are a helpful AI assistant.";
        }
    }
}
