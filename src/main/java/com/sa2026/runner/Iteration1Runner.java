package com.sa2026.runner;

import com.sa2026.agent.ArchitectAgent;
import com.sa2026.agent.ReflectionLoop;
import com.sa2026.log.ConversationLogger;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.core.io.ResourceLoader;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.List;

@Component
public class Iteration1Runner extends IterationRunner {

    private final ResourceLoader resourceLoader;
    private final String promptsPath;

    public Iteration1Runner(ArchitectAgent agent,
                            ReflectionLoop reflectionLoop,
                            ConversationLogger logger,
                            ResourceLoader resourceLoader,
                            @Value("${agent.prompts-path}") String promptsPath) {
        super(agent, reflectionLoop, logger);
        this.resourceLoader = resourceLoader;
        this.promptsPath = promptsPath;
    }

    @Override
    protected int iterationNumber() {
        return 1;
    }

    @Override
    protected String iterationTitle() {
        return "Establishing an Overall System Structure";
    }

    @Override
    protected List<StepDefinition> steps() {
        return List.of(
                step("Step1-ReviewInputs",      "01_step1_review_inputs.md"),
                step("Step2-IterationGoal",     "02_step2_iteration_goal.md"),
                step("Step3-ChooseElements",    "03_step3_choose_elements.md"),
                step("Step4-DesignConcepts",    "04_step4_design_concepts.md"),
                step("Step5-Instantiate",       "05_step5_instantiate.md"),
                step("Step6-Views",             "06_step6_views.md"),
                step("Step7-Analysis",          "07_step7_analysis.md")
        );
    }

    private StepDefinition step(String stepId, String file) {
        Resource r = resourceLoader.getResource(promptsPath + "/iteration1/" + file);
        try {
            String body = new String(r.getInputStream().readAllBytes(), StandardCharsets.UTF_8);
            return new StepDefinition(stepId, stepId, body);
        } catch (IOException ex) {
            throw new RuntimeException("Cannot load prompt: " + file, ex);
        }
    }
}
