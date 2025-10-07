/*
file name:      LandscapeTests.java
Authors:        Ike Lage (spec skeleton) + your implementation
last modified:  03/04/2025

How to run:     javac LandscapeTests.java
                java -ea LandscapeTests
*/

public class LandscapeTests {

    public static double landscapeTests() {

        double score = 0.;

        // case 1: testing Landscape(int, int) constructor
        {
            Landscape scape = new Landscape(500, 300);
            assert scape != null : "Landscape constructor returned null";
            score += 0.5;
        }

        // case 2: testing getWidth()
        {
            Landscape scape = new Landscape(640, 480);
            assert scape.getWidth() == 640 : "getWidth() incorrect";
            score += 0.5;
        }

        // case 3: testing getHeight()
        {
            Landscape scape = new Landscape(640, 480);
            assert scape.getHeight() == 480 : "getHeight() incorrect";
            score += 0.5;
        }

        return score;
    }

    public static void main(String[] args) {
        System.out.println( landscapeTests() );
    }
}
