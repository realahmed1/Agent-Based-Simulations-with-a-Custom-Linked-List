/*
file name:      UpdateStateTests.java
Authors:        Ike Lage (spec skeleton) + your implementation
last modified:  03/04/2025

How to run:     javac UpdateStateTests.java
                java -ea UpdateStateTests
*/

public class UpdateStateTests {

    public static double updateStateTests() {

        double score = 0.;

        // case 1: SocialAgent should NOT move when it has many neighbors (>=4)
        {
            Landscape scape = new Landscape(100, 100);
            SocialAgent a1 = new SocialAgent(10, 10, 5);
            scape.addAgent(a1);

            // 4 neighbors within radius 5
            scape.addAgent(new SocialAgent(12, 10, 5));
            scape.addAgent(new SocialAgent(8, 10, 5));
            scape.addAgent(new SocialAgent(10, 12, 5));
            scape.addAgent(new SocialAgent(10, 8, 5));

            a1.updateState(scape);

            if ((a1.getX() == 10) && (a1.getY() == 10) && (a1.getMoved() == false)) {
                System.out.println("1");
                score += 0.75;
            }
        }

        // case 2: AntiSocialAgent SHOULD move when it has many neighbors (>1)
        {
            Landscape scape = new Landscape(100, 100);
            AntiSocialAgent a1 = new AntiSocialAgent(10, 10, 5);
            scape.addAgent(a1);

            // 3 neighbors within radius 5  => > 1
            scape.addAgent(new SocialAgent(12, 10, 5));
            scape.addAgent(new SocialAgent(8, 10, 5));
            scape.addAgent(new SocialAgent(10, 12, 5));

            a1.updateState(scape);

            if ((a1.getX() != 10) && (a1.getY() != 10) && (a1.getX() != a1.getY()) && (a1.getMoved() == true)) {
                System.out.println("2");
                score += 0.75;
            }
        }

        // case 3: SocialAgent SHOULD move when it has few neighbors (<4)
        {
            Landscape scape = new Landscape(100, 100);
            SocialAgent a1 = new SocialAgent(10, 10, 5);
            scape.addAgent(a1);

            // 0 neighbors → < 4
            a1.updateState(scape);

            if ((a1.getX() != 10) && (a1.getY() != 10) && (a1.getX() != a1.getY()) && (a1.getMoved() == true)) {
                System.out.println("3");
                score += 0.75;
            }
        }

        // case 4: AntiSocialAgent should NOT move when it has few neighbors (<=1)
        {
            Landscape scape = new Landscape(100, 100);
            AntiSocialAgent a1 = new AntiSocialAgent(10, 10, 5);
            scape.addAgent(a1);

            // 1 neighbor at distance > radius (so actually 0 within radius)
            scape.addAgent(new SocialAgent(20, 20, 5));

            a1.updateState(scape);

            if ((a1.getX() == 10) && (a1.getY() == 10) && (a1.getMoved() == false)) {
                System.out.println("4");
                score += 0.75;
            }
        }

        return score;
    }

    public static void main(String[] args) {
        System.out.println(updateStateTests());
    }
}
