# coding-agent---spring-ai
coding agent with spring ai

# Spring AI Coding Assistant

A simple AI-powered coding assistant built with Spring Boot and Spring AI.  
This project demonstrates how to integrate an LLM into a backend application and use it as a lightweight coding agent inside the project itself.

Instead of switching between external AI tools and your IDE, the assistant works directly within the application through a CLI interface.

---

## Project Overview

This project explores one practical use case of Spring AI in backend development: building a coding assistant that can generate structured Spring Boot code and help developers with repetitive tasks.

The assistant can:

- Generate boilerplate Spring Boot code (REST controllers in this project)
- Follow project-specific structure and naming conventions
- Automatically save generated files into the correct directory
- Explain generated code through prompts
- Provide an interactive AI-assisted development experience

---

## Tech Stack

- Java
- Spring Boot
- Spring AI
- OpenRouter API (Free LLM Provider)
- Maven

---

## Use Case

The goal was to simulate a mini developer assistant inside a Spring Boot project.

Example workflow:

1. Enter a prompt in the terminal  
2. AI generates a Spring Boot controller  
3. File is automatically saved in the correct package  
4. Developer can ask the AI to explain the generated code

This reduces the need to copy code manually from external AI tools.

---

## Features Implemented

### Controller Generation
Generate Spring Boot REST controllers using prompts.

Example prompt:

```text
Create a simple Spring Boot REST controller with one GET endpoint that returns "Hello Agent"
