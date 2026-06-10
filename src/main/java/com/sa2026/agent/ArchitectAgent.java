package com.sa2026.agent;

import com.sa2026.log.ConversationLogger;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.messages.AssistantMessage;
import org.springframework.ai.chat.messages.Message;
import org.springframework.ai.chat.messages.SystemMessage;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class ArchitectAgent {

    private final ChatClient chatClient;
    private final String systemPrompt;
    private final List<Message> history = new ArrayList<>();

    public ArchitectAgent(ChatClient chatClient,
                          @Qualifier("systemPrompt") String systemPrompt) {
        this.chatClient = chatClient;
        this.systemPrompt = systemPrompt;
    }

    public AgentTurn ask(String iteration, String step, String userPrompt,
                         ConversationLogger logger) {
        logger.logUser(iteration, step, userPrompt);
        history.add(new UserMessage(userPrompt));

        List<Message> messages = new ArrayList<>();
        messages.add(new SystemMessage(systemPrompt));
        messages.addAll(history);

        long started = System.currentTimeMillis();
        ChatResponse response = chatClient.prompt(new Prompt(messages))
                .call()
                .chatResponse();
        long elapsedMs = System.currentTimeMillis() - started;

        AssistantMessage assistant = response.getResult().getOutput();
        history.add(assistant);

        Integer promptTokens = response.getMetadata().getUsage().getPromptTokens();
        Integer completionTokens = response.getMetadata().getUsage().getCompletionTokens();
        Integer totalTokens = response.getMetadata().getUsage().getTotalTokens();

        logger.logAssistant(iteration, step, assistant.getText(),
                promptTokens, completionTokens, totalTokens, elapsedMs);

        return new AgentTurn(assistant.getText(), promptTokens, completionTokens,
                totalTokens, elapsedMs);
    }

    public void resetHistory() {
        history.clear();
    }

    public int historySize() {
        return history.size();
    }

    public record AgentTurn(String text, Integer promptTokens, Integer completionTokens,
                            Integer totalTokens, long elapsedMs) {
    }
}
