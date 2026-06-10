package com.sa2026.agent;

import com.sa2026.log.ConversationLogger;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class ReflectionLoop {

    private final ArchitectAgent agent;
    private final int maxRevisions;

    public ReflectionLoop(ArchitectAgent agent,
                          @Value("${agent.reflection.max-revisions:1}") int maxRevisions) {
        this.agent = agent;
        this.maxRevisions = maxRevisions;
    }

    /**
     * The role prompt already requires the agent to run the self-check inline
     * and produce a "## Revised Output" section when needed. This loop adds a
     * second-pass safety net: if the agent's response does NOT contain a
     * "## Self-Check" section, we explicitly demand one (up to maxRevisions).
     */
    public ArchitectAgent.AgentTurn ensureSelfChecked(String iteration, String step,
                                                      ArchitectAgent.AgentTurn turn,
                                                      ConversationLogger logger) {
        ArchitectAgent.AgentTurn current = turn;
        int revision = 0;
        while (revision < maxRevisions && !hasSelfCheck(current.text())) {
            revision++;
            String demand = """
                    Your previous response did not include a `## Self-Check`
                    section. Please re-emit ONLY the missing self-check
                    against the six rules (R1..R6) defined in the Self-Reflection
                    document, and append a `## Revised Output` section if any
                    rule FAILed. Do not repeat the original output.
                    """;
            current = agent.ask(iteration, step + "-reflect-" + revision, demand, logger);
        }
        return current;
    }

    private boolean hasSelfCheck(String text) {
        if (text == null) return false;
        String lower = text.toLowerCase();
        return lower.contains("## self-check") || lower.contains("##self-check");
    }
}
