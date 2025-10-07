/*
 * CS231 Project 3 — CohesiveAgent (Extension)
 * Name: Ismaila Ahmed
 * Purpose: An agent that moves TOWARD the centroid of its neighbors
 *          when it has at least 1 neighbor within its radius.
 * Behavior:
 *   - If has ≥1 neighbors: step toward neighbor centroid (bounded step).
 *   - Else: small random jitter.
 * Rendering:
 *   - Green circle (10x10). Dark if not moved last step, light if moved.
 */

import java.awt.Color;
import java.awt.Graphics;

public class CohesiveAgent extends Agent {

    // Max step length when moving toward centroid (pixels per tick)
    private static final double MAX_STEP = 6.0;

    // Small jitter when isolated
    private static final double ISOLATED_JITTER = 3.0;

    public CohesiveAgent(double x0, double y0, int radius) {
        super(x0, y0, radius);
        this.moved = false;
    }

    @Override
    public void draw(Graphics g) {
        if (!this.moved) {
            g.setColor(new Color(0, 128, 0));      // darker green
        } else {
            g.setColor(new Color(120, 200, 120));  // lighter green
        }
        g.fillOval((int) getX(), (int) getY(), 10, 10);
    }

    @Override
    public void updateState(Landscape scape) {
        // Collect neighbors (exclude self) and compute centroid
        double cx = 0.0, cy = 0.0;
        int count = 0;

        for (Agent a : scape.getNeighbors(getX(), getY(), getRadius())) {
            if (a != this) {
                cx += a.getX();
                cy += a.getY();
                count++;
            }
        }

        double oldX = getX();
        double oldY = getY();
        double nx = oldX;
        double ny = oldY;

        if (count >= 1) {
            // Move toward centroid
            cx /= count;
            cy /= count;

            double vx = cx - oldX;
            double vy = cy - oldY;
            double len = Math.sqrt(vx * vx + vy * vy);

            if (len > 1e-9) {
                // Bounded step toward centroid
                double step = Math.min(MAX_STEP, len);
                vx = (vx / len) * step;
                vy = (vy / len) * step;
                nx = oldX + vx;
                ny = oldY + vy;
            }
        } else {
            // Isolated: small random jitter to explore
            double dx, dy;
            do {
                dx = (Math.random() * 2.0 * ISOLATED_JITTER) - ISOLATED_JITTER;
                dy = (Math.random() * 2.0 * ISOLATED_JITTER) - ISOLATED_JITTER;
            } while (Math.abs(dx) < 0.25 && Math.abs(dy) < 0.25); // avoid zero-ish moves
            nx = oldX + dx;
            ny = oldY + dy;
        }

        // Keep center inside interior so dots don’t pin on edges
        double minX = 5.0, maxX = scape.getWidth() - 5.0;
        double minY = 5.0, maxY = scape.getHeight() - 5.0;
        nx = Math.max(minX, Math.min(nx, maxX));
        ny = Math.max(minY, Math.min(ny, maxY));

        setX(nx);
        setY(ny);

        this.moved = (Math.abs(getX() - oldX) > 1e-9) || (Math.abs(getY() - oldY) > 1e-9);
    }
}
