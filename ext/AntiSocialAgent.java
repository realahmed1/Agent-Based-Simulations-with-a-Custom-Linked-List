/*
 * CS231 Project 3 — AntiSocialAgent
 * Name: Ismaila Ahmed
 * Purpose: An agent that moves randomly when surrounded (at least one neighbor)
 *          within its own radius on a continuous 2D Landscape.
 * Notes:
 *  - Draws as a 10x10 filled circle (visual radius ≈ 5).
 *  - Color indicates motion in the last update: darker if not moved, lighter if moved.
 */

import java.awt.Color;
import java.awt.Graphics;

public class AntiSocialAgent extends Agent {

    public AntiSocialAgent(double x0, double y0, int radius) {
        super(x0, y0, radius);
        this.moved = false;
    }

    @Override
    public void draw(Graphics g) {
        if (!this.moved) {
            g.setColor(new Color(255, 0, 0));
        } else {
            g.setColor(new Color(255, 125, 125));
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

        // Tweak: move if there is at least one neighbor (>= 1)
        if (neighborCount >= 1) {
            double dx = (Math.random() * 20.0) - 10.0;
            double dy = (Math.random() * 20.0) - 10.0;

            double nx = oldX + dx;
            double ny = oldY + dy;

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
