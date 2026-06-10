package com.sa2026.log;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.Instant;
import java.util.LinkedHashMap;
import java.util.Map;

@Component
public class ConversationLogger {

    private final ObjectMapper mapper;
    private final Path logsDir;

    public ConversationLogger(ObjectMapper mapper,
                              @Value("${agent.logs-dir:./logs}") String logsDir) {
        this.mapper = mapper;
        this.logsDir = Path.of(logsDir);
    }

    @PostConstruct
    void ensureDir() throws IOException {
        Files.createDirectories(logsDir);
    }

    public void logSystem(String iteration, String content) {
        write(iteration, entry("system", iteration, "system-prompt", content, null, null, null, null));
        appendMd(iteration, "## SYSTEM PROMPT\n\n```\n" + content + "\n```\n");
    }

    public void logUser(String iteration, String step, String content) {
        write(iteration, entry("user", iteration, step, content, null, null, null, null));
        appendMd(iteration, "\n---\n\n### USER  ·  iteration=" + iteration + "  step=" + step + "  ts=" + Instant.now() + "\n\n" + content + "\n");
    }

    public void logAssistant(String iteration, String step, String content,
                             Integer promptTokens, Integer completionTokens, Integer totalTokens,
                             Long elapsedMs) {
        write(iteration, entry("assistant", iteration, step, content,
                promptTokens, completionTokens, totalTokens, elapsedMs));
        StringBuilder header = new StringBuilder()
                .append("\n### ASSISTANT  ·  iteration=").append(iteration)
                .append("  step=").append(step)
                .append("  ts=").append(Instant.now());
        if (totalTokens != null) header.append("  tokens=").append(totalTokens);
        if (elapsedMs != null) header.append("  elapsed_ms=").append(elapsedMs);
        appendMd(iteration, header + "\n\n" + content + "\n");
    }

    private Map<String, Object> entry(String role, String iteration, String step, String content,
                                      Integer pt, Integer ct, Integer tt, Long elapsedMs) {
        Map<String, Object> e = new LinkedHashMap<>();
        e.put("timestamp", Instant.now().toString());
        e.put("iteration", iteration);
        e.put("step", step);
        e.put("role", role);
        e.put("content", content);
        if (pt != null) e.put("prompt_tokens", pt);
        if (ct != null) e.put("completion_tokens", ct);
        if (tt != null) e.put("total_tokens", tt);
        if (elapsedMs != null) e.put("elapsed_ms", elapsedMs);
        return e;
    }

    private void write(String iteration, Map<String, Object> e) {
        Path file = logsDir.resolve("iteration" + iteration + ".jsonl");
        try {
            String line = mapper.writeValueAsString(e) + System.lineSeparator();
            Files.writeString(file, line, StandardCharsets.UTF_8,
                    StandardOpenOption.CREATE, StandardOpenOption.APPEND);
        } catch (IOException ex) {
            throw new RuntimeException("Failed to write log entry", ex);
        }
    }

    private void appendMd(String iteration, String content) {
        Path file = logsDir.resolve("iteration" + iteration + ".md");
        try {
            Files.writeString(file, content, StandardCharsets.UTF_8,
                    StandardOpenOption.CREATE, StandardOpenOption.APPEND);
        } catch (IOException ex) {
            throw new RuntimeException("Failed to write md log", ex);
        }
    }
}
