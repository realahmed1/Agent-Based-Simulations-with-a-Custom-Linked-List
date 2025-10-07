/*
file name:      AgentTests.java
Authors:        Ike Lage (spec skeleton) + your implementation
last modified:  03/04/2025

How to run:     javac AgentTests.java
                java -ea AgentTests
*/

public class AgentTests {

    public static double agentTests() {

        double score = 0. ;

        // case 1: testing SocialAgent(double,double,int) and AntiSocialAgent(double,double,int)
        {
            SocialAgent s = new SocialAgent(3.0, 4.0, 25);
            AntiSocialAgent a = new AntiSocialAgent(10.5, 20.5, 50);

            assert s != null : "SocialAgent constructor returned null";
            assert a != null : "AntiSocialAgent constructor returned null";
            score += 0.5;
        }

        // case 2: testing getX() for both SocialAgent and AntiSocialAgent
        {
            SocialAgent s = new SocialAgent(3.0, 4.0, 25);
            AntiSocialAgent a = new AntiSocialAgent(10.5, 20.5, 50);

            assert Math.abs(s.getX() - 3.0) < 1e-9 : "SocialAgent getX incorrect";
            assert Math.abs(a.getX() - 10.5) < 1e-9 : "AntiSocialAgent getX incorrect";
            score += 0.5;
        }

        // case 3: testing getY() for both SocialAgent and AntiSocialAgent
        {
            SocialAgent s = new SocialAgent(3.0, 4.0, 25);
            AntiSocialAgent a = new AntiSocialAgent(10.5, 20.5, 50);

            assert Math.abs(s.getY() - 4.0) < 1e-9 : "SocialAgent getY incorrect";
            assert Math.abs(a.getY() - 20.5) < 1e-9 : "AntiSocialAgent getY incorrect";
            score += 0.5;
        }

        // case 4: testing getRadius() for both SocialAgent and AntiSocialAgent
        {
            SocialAgent s = new SocialAgent(0.0, 0.0, 25);
            AntiSocialAgent a = new AntiSocialAgent(0.0, 0.0, 50);

            assert s.getRadius() == 25 : "SocialAgent getRadius incorrect";
            assert a.getRadius() == 50 : "AntiSocialAgent getRadius incorrect";
            score += 0.5;
        }

        // case 5: testing setX() for both SocialAgent and AntiSocialAgent
        {
            SocialAgent s = new SocialAgent(0.0, 0.0, 10);
            AntiSocialAgent a = new AntiSocialAgent(0.0, 0.0, 10);

            s.setX(12.25);
            a.setX(-7.5);

            assert Math.abs(s.getX() - 12.25) < 1e-9 : "SocialAgent setX/getX incorrect";
            assert Math.abs(a.getX() - (-7.5)) < 1e-9 : "AntiSocialAgent setX/getX incorrect";
            score += 0.5;
        }

        // case 6: testing setY() for both SocialAgent and AntiSocialAgent
        {
            SocialAgent s = new SocialAgent(0.0, 0.0, 10);
            AntiSocialAgent a = new AntiSocialAgent(0.0, 0.0, 10);

            s.setY(8.75);
            a.setY(100.0);

            assert Math.abs(s.getY() - 8.75) < 1e-9 : "SocialAgent setY/getY incorrect";
            assert Math.abs(a.getY() - 100.0) < 1e-9 : "AntiSocialAgent setY/getY incorrect";
            score += 0.5;
        }

        // case 7: testing setRadius() for both SocialAgent and AntiSocialAgent
        {
            SocialAgent s = new SocialAgent(0.0, 0.0, 10);
            AntiSocialAgent a = new AntiSocialAgent(0.0, 0.0, 10);

            s.setRadius(33);
            a.setRadius(77);

            assert s.getRadius() == 33 : "SocialAgent setRadius/getRadius incorrect";
            assert a.getRadius() == 77 : "AntiSocialAgent setRadius/getRadius incorrect";
            score += 0.5;
        }

        // case 8: testing getMoved() default for both SocialAgent and AntiSocialAgent
        {
            SocialAgent s = new SocialAgent(0.0, 0.0, 10);
            AntiSocialAgent a = new AntiSocialAgent(0.0, 0.0, 10);

            assert s.getMoved() == false : "SocialAgent moved should default to false";
            assert a.getMoved() == false : "AntiSocialAgent moved should default to false";
            score += 0.5;
        }

        return score ;
    }

    public static void main(String[] args) {
        System.out.println( agentTests() );
    }
}
