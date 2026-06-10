package com.sa2026.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.Resource;
import org.springframework.core.io.ResourceLoader;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

@Configuration
public class AgentConfig {

    @Value("${agent.prompts-path}")
    private String promptsPath;

    private final ResourceLoader resourceLoader;

    public AgentConfig(ResourceLoader resourceLoader) {
        this.resourceLoader = resourceLoader;
    }

    @Bean
    public ChatClient chatClient(ChatModel chatModel) {
        return ChatClient.builder(chatModel).build();
    }

    @Bean
    public ObjectMapper objectMapper() {
        return new ObjectMapper();
    }

    @Bean("priorKnowledge")
    public String priorKnowledge() throws IOException {
        return load("prior_knowledge.md");
    }

    @Bean("rolePrompt")
    public String rolePrompt() throws IOException {
        return load("role_prompt.md");
    }

    @Bean("selfReflection")
    public String selfReflection() throws IOException {
        return load("self_reflection.md");
    }

    @Bean("systemPrompt")
    public String systemPrompt(String priorKnowledge, String rolePrompt, String selfReflection) {
        return String.join("\n\n---\n\n",
                "# SYSTEM INSTRUCTIONS",
                priorKnowledge,
                rolePrompt,
                selfReflection);
    }

    private String load(String name) throws IOException {
        Resource r = resourceLoader.getResource(promptsPath + "/" + name);
        return new String(r.getInputStream().readAllBytes(), StandardCharsets.UTF_8);
    }
}
