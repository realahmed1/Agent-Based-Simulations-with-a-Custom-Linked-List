/*
 * CS231 Project 3 — SocialAgent
 * Name: Ismaila Ahmed
 * Purpose: An agent that moves randomly only when it has fewer than 4 neighbors
 *          within its own radius on a continuous 2D Landscape.
 * Notes:
 *  - Draws as a 10x10 filled circle (visual radius ≈ 5).
 *  - Color indicates motion in the last update: darker if not moved, lighter if moved.
 */

import java.awt.Color;
import java.awt.Graphics;

public class SocialAgent extends Agent {

    public SocialAgent(double x0, double y0, int radius) {
        super(x0, y0, radius);
        this.moved = false;
    }

    @Override
    public void draw(Graphics g) {
        if (!this.moved) {
            g.setColor(new Color(0, 0, 255));
        } else {
            g.setColor(new Color(125, 125, 255));
        }
        g.fillOval((int) getX(), (int) getY(), 10, 10);
    }

    @Override
    public void updateState(Landscape scape) {
        int neighborCount = 0;
        for (Agent a : scape.getNeighbors(getX(), getY(), getRadius())) {
            if (a != this) {
                neighborCount++;
            }
        }

        double oldX = getX();
        double oldY = getY();

        if (neighborCount < 4) {
            double dx = (Math.random() * 20.0) - 10.0;
            double dy = (Math.random() * 20.0) - 10.0;

            double nx = oldX + dx;
            double ny = oldY + dy;

            // Keep center inside drawable interior so agents don’t get pinned on edges.
            double minX = 5.0, maxX = scape.getWidth() - 5.0;
            double minY = 5.0, maxY = scape.getHeight() - 5.0;
            nx = Math.max(minX, Math.min(nx, maxX));
            ny = Math.max(minY, Math.min(ny, maxY));

            setX(nx);
            setY(ny);
        }

        this.moved = (Math.abs(getX() - oldX) > 1e-9) || (Math.abs(getY() - oldY) > 1e-9);
    }
}
