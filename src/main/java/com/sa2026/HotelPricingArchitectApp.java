package com.sa2026;

import com.sa2026.agent.ArchitectAgent;
import com.sa2026.runner.Iteration1Runner;
import com.sa2026.runner.Iteration2Runner;
import com.sa2026.runner.Iteration3Runner;
import com.sa2026.runner.IterationRunner;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import java.util.List;

@SpringBootApplication
public class HotelPricingArchitectApp implements CommandLineRunner {

    private final ApplicationContext ctx;

    public HotelPricingArchitectApp(ApplicationContext ctx) {
        this.ctx = ctx;
    }

    public static void main(String[] args) {
        SpringApplication.run(HotelPricingArchitectApp.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        List<Integer> iterations = parseIterations(args);
        // Reset agent history once per process; iterations within a single
        // invocation share context, which is required by ADD 3.0 (later
        // iterations build on artefacts from earlier ones).
        ctx.getBean(ArchitectAgent.class).resetHistory();
        for (int n : iterations) {
            IterationRunner runner = switch (n) {
                case 1 -> ctx.getBean(Iteration1Runner.class);
                case 2 -> ctx.getBean(Iteration2Runner.class);
                case 3 -> ctx.getBean(Iteration3Runner.class);
                default -> throw new IllegalArgumentException(
                        "Iteration " + n + " not yet implemented");
            };
            runner.run();
        }
    }

    private static List<Integer> parseIterations(String[] args) {
        for (String a : args) {
            if (a.startsWith("--iterations=")) {
                String[] parts = a.substring("--iterations=".length()).split(",");
                return java.util.Arrays.stream(parts).map(String::trim)
                        .map(Integer::parseInt).toList();
            }
        }
        return List.of(1);
    }
}
