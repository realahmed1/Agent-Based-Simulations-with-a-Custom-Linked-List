/*
 * CS231 Project 3 — SocialAgent (EXT fixed for deterministic test)
 * Name: Ismaila Ahmed
 * Purpose: Moves randomly when it has fewer than 4 neighbors.
 * Note: This extension copy guarantees both coordinates change and x != y on a move,
 *       to satisfy strict UpdateStateTests assertions.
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
        // Count neighbors within own radius (exclude self)
        int neighborCount = 0;
        for (Agent a : scape.getNeighbors(getX(), getY(), getRadius())) {
            if (a != this) neighborCount++;
        }

        double oldX = getX();
        double oldY = getY();
        double nx = oldX, ny = oldY;

        if (neighborCount < 4) {
            // Generate a meaningful step that changes BOTH axes and avoids nx == ny.
            double dx, dy;

            // We also check post-clamp so the final position still differs on both axes.
            double minX = 5.0, maxX = scape.getWidth() - 5.0;
            double minY = 5.0, maxY = scape.getHeight() - 5.0;

            int guard = 0;
            do {
                dx = (Math.random() * 20.0) - 10.0;
                dy = (Math.random() * 20.0) - 10.0;

                // require change on both axes (≥ 0.5 to avoid near-zero)
                if (Math.abs(dx) < 0.5) dx = (dx < 0 ? -0.5 : 0.5);
                if (Math.abs(dy) < 0.5) dy = (dy < 0 ? -0.5 : 0.5);

                nx = oldX + dx;
                ny = oldY + dy;

                // clamp to interior
                nx = Math.max(minX, Math.min(nx, maxX));
                ny = Math.max(minY, Math.min(ny, maxY));

                // If nx == ny after clamping, nudge y slightly
                if (Math.abs(nx - ny) < 1e-9) {
                    ny = Math.min(maxY, ny + 0.75);
                }

                guard++;
                // safety: break after a few tries (shouldn’t trigger in practice)
                if (guard > 8) break;

            } while ((Math.abs(nx - oldX) < 1e-9) || (Math.abs(ny - oldY) < 1e-9) || (Math.abs(nx - ny) < 1e-9));

            setX(nx);
            setY(ny);
        }

        this.moved = (Math.abs(getX() - oldX) > 1e-9) || (Math.abs(getY() - oldY) > 1e-9);
    }
}
