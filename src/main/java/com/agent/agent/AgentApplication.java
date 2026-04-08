package com.agent.agent;

import com.agent.agent.skills.ControllerSkill;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.reactive.function.client.WebClient;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@SpringBootApplication
public class AgentApplication {

	public static void main(String[] args) {
		SpringApplication.run(AgentApplication.class, args);
	}


	private void saveToFile(String className, String code) {
		try {
			String basePath = "src/main/java/com/agent/agent/controller/";
			Path path = Paths.get(basePath + className + ".java");

			Files.createDirectories(path.getParent());
			Files.writeString(path, code);

			System.out.println("File saved: " + path.toAbsolutePath());

		} catch (IOException e) {
			System.out.println("Error saving file: " + e.getMessage());
		}
	}

	private String cleanCode(String response) {
		return response
				.replace("```java", "")
				.replace("```", "")
				.trim();
	}

	private String extractClassName(String code) {
		Pattern pattern = Pattern.compile("class\\s+(\\w+)");
		Matcher matcher = pattern.matcher(code);

		if (matcher.find()) {
			return matcher.group(1);
		}
		return "GeneratedController";
	}

	// CommandLineRunner for CLI input
	@Bean
	CommandLineRunner run(ControllerSkill controllerSkill) {
		return args -> {

			Scanner scanner = new Scanner(System.in);
			System.out.println("=== AI Code Generator (Controller) ===");

			while (true) {
				System.out.print("\nEnter prompt (or 'exit'): ");
				String input = scanner.nextLine();

				if ("exit".equalsIgnoreCase(input)) break;

				// Use the ControllerSkill
				String response = controllerSkill.execute(input);

				System.out.println("\nGenerated Code:\n");
				System.out.println(response);

				String cleaned = cleanCode(response);
				String className = extractClassName(cleaned);

				saveToFile(className, cleaned);
			}
		};
	}
}
