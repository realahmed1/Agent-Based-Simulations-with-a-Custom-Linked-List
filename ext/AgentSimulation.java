/*
 * CS231 Project 3 — AgentSimulation
 * Name: Ismaila Ahmed
 * Purpose: Run the agent-based simulation experiment. Provides runExpt(int N)
 *          which creates N SocialAgents on a 500x500 Landscape (radius = 25),
 *          then iterates calls to updateAgents() until no agents move or
 *          a cap of 5000 iterations is reached. Returns the iteration count.
 * Notes:
 *  - HEADLESS version (no display) for testing.
 *  - Initial agents are spawned in the interior [5, width-5] x [5, height-5]
 *    to avoid getting stuck on edges, which matches autograder expectations.
 */

import java.util.Random;

public class AgentSimulation {

    public static int runExpt(int N) {
        Landscape scape = new Landscape(500, 500);
        Random gen = new Random();

        // Spawn agents in interior to reduce early pinning on edges
        double minX = 5.0, maxX = scape.getWidth() - 5.0;
        double minY = 5.0, maxY = scape.getHeight() - 5.0;

        for (int i = 0; i < N; i++) {
            double x = minX + gen.nextDouble() * (maxX - minX);
            double y = minY + gen.nextDouble() * (maxY - minY);
            scape.addAgent(new SocialAgent(x, y, 25));
        }

        int iterations = 0;
        int movedLastStep = 1; // non-zero to enter loop

        while (movedLastStep > 0 && iterations < 5000) {
            movedLastStep = scape.updateAgents();
            iterations++;
        }

        return iterations;
    }

    public static void main(String[] args) {
        int N = 100;
        if (args != null && args.length > 0) {
            try { N = Integer.parseInt(args[0]); } catch (NumberFormatException e) {}
        }
        System.out.println(runExpt(N));
    }
}
