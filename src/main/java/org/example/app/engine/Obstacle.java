package org.example.app.engine;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class Obstacle {
    private double x, y;
    private double width, height;
    private Color color;

    public Obstacle(double x, double y, double width, double height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.color = Color.rgb(
                (int)(Math.random() * 156) + 100,
                (int)(Math.random() * 100),
                (int)(Math.random() * 100)
        );
    }

    public void move(double speed) {
        y += speed;
    }

    public boolean isOffScreen(double screenHeight) {
        return y > screenHeight;
    }

    public void draw(GraphicsContext gc) {
        gc.setFill(color);
        gc.fillOval(x, y, width, height);

        gc.setStroke(Color.WHITE);
        gc.setLineWidth(2);
        gc.strokeOval(x, y, width, height);
    }

    public boolean intersects(double px, double py, double pw, double ph) {
        return !(px + pw < x || px > x + width ||
                py + ph < y || py > y + height);
    }
}
