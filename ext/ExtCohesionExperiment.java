/*
 * CS231 Project 3 — Extension Experiment
 * Name: Ismaila Ahmed
 * Purpose:
 *   Compare baseline (all SocialAgents) vs. mixed (50% Social, 50% Cohesive)
 *   in terms of average iterations until stop (or 5000 cap).
 *
 * How to run:
 *   javac ExtCohesionExperiment.java
 *   java ExtCohesionExperiment
 */

import java.util.Random;

public class ExtCohesionExperiment {

    private static final int WIDTH = 500;
    private static final int HEIGHT = 500;
    private static final int SOCIAL_RADIUS = 25;
    private static final int COHESIVE_RADIUS = 25;

    // Spawn inside interior so agents don't pin on edges
    private static void addRandomSocials(Landscape scape, int count, Random gen) {
        double minX = 5.0, maxX = scape.getWidth() - 5.0;
        double minY = 5.0, maxY = scape.getHeight() - 5.0;
        for (int i = 0; i < count; i++) {
            double x = minX + gen.nextDouble() * (maxX - minX);
            double y = minY + gen.nextDouble() * (maxY - minY);
            scape.addAgent(new SocialAgent(x, y, SOCIAL_RADIUS));
        }
    }

    private static void addRandomCohesives(Landscape scape, int count, Random gen) {
        double minX = 5.0, maxX = scape.getWidth() - 5.0;
        double minY = 5.0, maxY = scape.getHeight() - 5.0;
        for (int i = 0; i < count; i++) {
            double x = minX + gen.nextDouble() * (maxX - minX);
            double y = minY + gen.nextDouble() * (maxY - minY);
            scape.addAgent(new CohesiveAgent(x, y, COHESIVE_RADIUS));
        }
    }

    // Baseline: N SocialAgents (same logic as AgentSimulation.runExpt, but local)
    private static int runBaseline(int N) {
        Landscape scape = new Landscape(WIDTH, HEIGHT);
        Random gen = new Random();
        addRandomSocials(scape, N, gen);

        int iterations = 0;
        int movedLastStep = 1;
        while (movedLastStep > 0 && iterations < 5000) {
            movedLastStep = scape.updateAgents();
            iterations++;
        }
        return iterations;
    }

    // Mixed: N/2 Social + N/2 Cohesive
    private static int runMixed(int N) {
        Landscape scape = new Landscape(WIDTH, HEIGHT);
        Random gen = new Random();
        addRandomSocials(scape, N / 2, gen);
        addRandomCohesives(scape, N - (N / 2), gen);

        int iterations = 0;
        int movedLastStep = 1;
        while (movedLastStep > 0 && iterations < 5000) {
            movedLastStep = scape.updateAgents();
            iterations++;
        }
        return iterations;
    }

    private static int avgBaseline(int N, int trials) {
        int sum = 0;
        for (int t = 0; t < trials; t++) sum += runBaseline(N);
        return sum / trials;
    }

    private static int avgMixed(int N, int trials) {
        int sum = 0;
        for (int t = 0; t < trials; t++) sum += runMixed(N);
        return sum / trials;
    }

    public static void main(String[] args) {
        int[] Ns = {50, 100, 150, 200, 250};
        int trials = 10; // adjust if you want faster runs

        System.out.println("Extension: CohesiveAgent — Baseline vs Mixed (avg of " + trials + " trials)");
        System.out.println("Landscape: " + WIDTH + "x" + HEIGHT + ", Social r=" + SOCIAL_RADIUS + ", Cohesive r=" + COHESIVE_RADIUS);
        System.out.println("--------------------------------------------------------------------------------");
        System.out.printf("%-8s | %-12s | %-12s%n", "Agents", "Baseline", "Mixed (50/50)");
        System.out.println("--------------------------------------------------------------------------------");

        for (int N : Ns) {
            int b = avgBaseline(N, trials);
            int m = avgMixed(N, trials);
            System.out.printf("%-8d | %-12d | %-12d%n", N, b, m);
        }

        System.out.println("--------------------------------------------------------------------------------");
        System.out.println("Interpretation tips for report:");
        System.out.println("- If Mixed > Baseline: adding cohesion may sustain movement longer (clusters form/move).");
        System.out.println("- If Mixed < Baseline: cohesion may speed convergence by drawing agents into stable groups.");
    }
}
