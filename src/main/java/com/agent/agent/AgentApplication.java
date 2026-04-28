package com.agent.agent;

import com.agent.agent.tool.FileSaveTool;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.ToolCallAdvisor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Scanner;

@SpringBootApplication
public class AgentApplication {

	public static void main(String[] args) {
		SpringApplication.run(AgentApplication.class, args);
	}


	@Bean
	CommandLineRunner run(ChatClient.Builder builder, FileSaveTool fileSaveTool) {
		return args -> {

			String skills = Files.readString(
					Path.of(".openai/skills/SKILLS.md")
			);

			ChatClient chatClient = builder
					.defaultSystem(skills)
					.defaultTools(fileSaveTool)
					.defaultAdvisors(
							ToolCallAdvisor.builder().build()
					)
					.build();

			Scanner scanner = new Scanner(System.in);
			System.out.println("AI Coding Agent is Ready...");

			while (true) {
				System.out.print("\nEnter prompt: ");
				String input = scanner.nextLine();

				if ("exit".equalsIgnoreCase(input)) break;

				String response = chatClient.prompt()
						.user(input)
						.call()
						.content();

				System.out.println("\n" + response);
			}
		};
	}
}