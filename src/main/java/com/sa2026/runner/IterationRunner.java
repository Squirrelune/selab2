package com.sa2026.runner;

import com.sa2026.agent.ArchitectAgent;
import com.sa2026.agent.ReflectionLoop;
import com.sa2026.log.ConversationLogger;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

public abstract class IterationRunner {

    private static final Logger log = LoggerFactory.getLogger(IterationRunner.class);

    protected final ArchitectAgent agent;
    protected final ReflectionLoop reflectionLoop;
    protected final ConversationLogger logger;

    protected IterationRunner(ArchitectAgent agent, ReflectionLoop reflectionLoop,
                              ConversationLogger logger) {
        this.agent = agent;
        this.reflectionLoop = reflectionLoop;
        this.logger = logger;
    }

    public final void run() {
        String iter = String.valueOf(iterationNumber());
        log.info("=== Starting Iteration {} ({}) — agent history size on entry={} ===",
                iter, iterationTitle(), agent.historySize());
        logger.logSystem(iter, "Iteration " + iter + " — " + iterationTitle());

        for (StepDefinition step : steps()) {
            log.info("--> {} {}", step.stepId(), step.title());
            ArchitectAgent.AgentTurn turn = agent.ask(iter, step.stepId(),
                    step.userPrompt(), logger);
            reflectionLoop.ensureSelfChecked(iter, step.stepId(), turn, logger);
        }

        log.info("=== Finished Iteration {} (history size={}) ===", iter, agent.historySize());
    }

    protected abstract int iterationNumber();

    protected abstract String iterationTitle();

    protected abstract List<StepDefinition> steps();
}
