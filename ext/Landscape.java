/*
 * CS231 Project 3 — Landscape
 * Name: Ismaila Ahmed
 * Purpose: Holds a continuous 2D world of Agents using YOUR LinkedList<Agent>.
 * Notes:
 *  - addAgent inserts at the BEGINNING of the list (via your LinkedList.add).
 *  - getNeighbors returns all agents within a given Euclidean radius of (x0, y0).
 *  - draw calls each agent's draw(Graphics) method.
 *  - updateAgents implements the 3-step transformation described in the spec.
 */

import java.awt.Graphics;
import java.util.Random;

public class Landscape {
    private int width;
    private int height;
    private LinkedList<Agent> agents;
    private final Random rand = new Random();

    public Landscape(int w, int h) {
        this.width = w;
        this.height = h;
        this.agents = new LinkedList<Agent>();
    }

    public int getWidth() { return width; }
    public int getHeight() { return height; }

    // Insert at the beginning of the list (your LinkedList.add adds at head)
    public void addAgent(Agent a) {
        this.agents.add(a);
    }

    @Override
    public String toString() {
        return "Landscape with " + this.agents.size() + " agents";
    }

    // Return agents within radius of (x0, y0). Caller can filter out self if needed.
    public LinkedList<Agent> getNeighbors(double x0, double y0, double radius) {
        LinkedList<Agent> neighbors = new LinkedList<Agent>();
        double r2 = radius * radius;

        for (Agent a : this.agents) {
            double dx = a.getX() - x0;
            double dy = a.getY() - y0;
            if (dx * dx + dy * dy <= r2) {
                neighbors.add(a); // add at head (your add inserts at beginning)
            }
        }
        return neighbors;
    }

    // Ask every agent to draw itself
    public void draw(Graphics g) {
        for (Agent a : this.agents) {
            a.draw(g);
        }
    }

    /**
     * updateAgents()
     * 1) Randomly select an agent; store its x, y, radius; delete it from the list.
     * 2) Create a new AntiSocialAgent with those values; add it to the list.
     * 3) Update every agent's state; count how many moved; return that count.
     */
    public int updateAgents() {
        int movedCount = 0;

        // Step 1: randomly select and delete an agent, saving its attributes
        if (this.agents.size() > 0) {
            int idx = rand.nextInt(this.agents.size());
            Agent victim = this.agents.remove(idx);

            // Step 2: replace with AntiSocialAgent, same (x, y, radius)
            Agent replacement = new AntiSocialAgent(victim.getX(), victim.getY(), victim.getRadius());
            this.agents.add(replacement); // add at head
        }

        // Step 3: update all agents, count how many moved
        for (Agent a : this.agents) {
            a.updateState(this);
            if (a.getMoved()) {
                movedCount++;
            }
        }

        return movedCount;
    }
}
