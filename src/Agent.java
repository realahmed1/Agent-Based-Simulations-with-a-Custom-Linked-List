/*
 * CS231 Project 3 — Agent
 * Name: Ismaila Ahmed
 * Purpose: Abstract base class for agents on a continuous 2D landscape.
 * Fields x,y are private; radius and moved are protected per spec.
 */

public abstract class Agent {
    private double x;
    private double y;
    protected int radius;
    protected boolean moved;

    public Agent(double x0, double y0, int radius) {
        this.x = x0;
        this.y = y0;
        this.radius = radius;
        this.moved = false;
    }

    public double getX() { return x; }
    public double getY() { return y; }
    public int getRadius() { return radius; }
    public boolean getMoved() { return moved; }

    public void setX(double newX) { this.x = newX; }
    public void setY(double newY) { this.y = newY; }
    public void setRadius(int newRadius) { this.radius = newRadius; }

    @Override
    public String toString() {
        return String.format("(%.3f, %.3f)", x, y);
    }

    public abstract void updateState(Landscape scape);
    public abstract void draw(java.awt.Graphics g);
}
