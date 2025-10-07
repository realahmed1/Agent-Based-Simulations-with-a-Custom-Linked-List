/*
file name:      AgentSimulationTests.java
Authors:        Ike Lage (spec skeleton) + your implementation
last modified:  03/04/2025

How to run:     javac AgentSimulationTests.java
                java -ea AgentSimulationTests
*/

public class AgentSimulationTests {

    // Same as AgentSimulation.runExpt(N), but without any display code.
    public static int runExpt(int N) {
        return AgentSimulation.runExpt(N);
    }

    public static double agentSimulationTests() {

        double score = 0.;

        // Averages for N=50 and N=100 should be within ±100 of reference values
        {
            int[] nums = { 50 , 100 };
            int[] correctAnswers = { 234 , 541 };
            for (int i = 0; i < nums.length; i++) {
                int output = 0;
                for (int j = 0; j < 20; j++) {
                    output += runExpt(nums[i]);
                }
                output /= 20;
                System.out.println(output);
                if ( (output < correctAnswers[i] + 100) && (output > correctAnswers[i] - 100) ) {
                    score += 1.0;
                }
            }
        }

        // For N=250, the simulation should hit the cap at exactly 5000 iterations
        {
            int output = runExpt(250);
            if (output == 5000) {
                score += 1.0;
            }
        }

        return score;
    }

    public static void main(String[] args) {
        System.out.println(agentSimulationTests());
    }
}
