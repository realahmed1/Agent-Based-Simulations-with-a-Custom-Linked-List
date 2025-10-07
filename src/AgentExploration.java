/*
 * CS231 Project 3 — AgentExploration
 * Name: Ismaila Ahmed
 * Purpose:
 *   Prints the two REQUIRED Exploration results:
 *   (1) Avg iterations to stop (or hit 5000) for N = 50, 100, 150, 200, 250
 *   (2) Avg iterations vs. agent radius (r = 15, 25, 35, 45) at fixed N = 100
 *
 * Notes:
 *   - Uses the same dynamics as AgentSimulation.runExpt, but includes a helper
 *     to vary radius/width/height for experiment (2) without touching your main code.
 */

import java.util.Random;

public class AgentExploration {

    // === Helper: run one experiment with adjustable radius and world size ===
    private static int runExptParam(int N, int radius, int width, int height) {
        Landscape scape = new Landscape(width, height);
        Random gen = new Random();

        // Spawn agents in the interior to avoid early edge pinning (matches our sim)
        double minX = 5.0, maxX = scape.getWidth() - 5.0;
        double minY = 5.0, maxY = scape.getHeight() - 5.0;

        for (int i = 0; i < N; i++) {
            double x = minX + gen.nextDouble() * (maxX - minX);
            double y = minY + gen.nextDouble() * (maxY - minY);
            scape.addAgent(new SocialAgent(x, y, radius));
        }

        int iterations = 0;
        int movedLastStep = 1; // non-zero to enter loop

        while (movedLastStep > 0 && iterations < 5000) {
            movedLastStep = scape.updateAgents();
            iterations++;
        }
        return iterations;
    }

    // === Required Element 1 ===
    // Average of AgentSimulation.runExpt(N) for several N values
    private static int averageIterationsForN(int N, int trials) {
        int sum = 0;
        for (int t = 0; t < trials; t++) {
            sum += AgentSimulation.runExpt(N);
        }
        return sum / trials;
    }

    // === Required Element 2 ===
    // Average of runExptParam at fixed N while varying radius
    private static int averageIterationsForRadius(int N, int radius, int trials, int width, int height) {
        int sum = 0;
        for (int t = 0; t < trials; t++) {
            sum += runExptParam(N, radius, width, height);
        }
        return sum / trials;
    }

    public static void main(String[] args) {
        // You can increase trials if you want more smoothing.
        final int trials = 10;

        // ---------------------------
        // Required Element 1 (Table)
        // ---------------------------
        int[] Ns = {50, 100, 150, 200, 250};
        System.out.println("Required Element 1 — Iterations vs. Number of Agents (avg of " + trials + " trials)");
        System.out.println("Landscape: 500x500, Initial radius: 25, Rules as implemented");
        System.out.println("-------------------------------------------------------------");
        System.out.printf("%-8s | %-12s%n", "Agents", "Avg Iters");
        System.out.println("-------------------------------------------------------------");
        for (int N : Ns) {
            int avg = averageIterationsForN(N, trials);
            System.out.printf("%-8d | %-12d%n", N, avg);
        }
        System.out.println("-------------------------------------------------------------");
        System.out.println("Note: 5000 indicates the run hit the iteration cap.\n");

        // -----------------------------------------
        // Required Element 2 (Second experiment)
        // Here we vary the neighborhood radius.
        // -----------------------------------------
        int fixedN = 100;
        int[] radii = {15, 25, 35, 45};
        int width = 500, height = 500;

        System.out.println("Required Element 2 — Iterations vs. Agent Radius (avg of " + trials + " trials)");
        System.out.println("Setup: N = " + fixedN + ", Landscape: " + width + "x" + height + ", Radius ∈ {15,25,35,45}");
        System.out.println("----------------------------------------------------------------");
        System.out.printf("%-8s | %-12s%n", "Radius", "Avg Iters");
        System.out.println("----------------------------------------------------------------");
        for (int r : radii) {
            int avg = averageIterationsForRadius(fixedN, r, trials, width, height);
            System.out.printf("%-8d | %-12d%n", r, avg);
        }
        System.out.println("----------------------------------------------------------------");
        System.out.println("Discussion hints: smaller radius -> fewer neighbors -> more random moves early; larger radius ->");
        System.out.println("more frequent moves for AntiSocialAgents and fewer for SocialAgents, which can change how long");
        System.out.println("the system keeps moving before stabilizing or hitting the cap.");
    }
}
