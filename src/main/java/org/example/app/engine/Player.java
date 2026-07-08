package org.example.app.engine;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.KeyCode;
import javafx.scene.paint.Color;

public class Player {
    private double x, y;
    private double width, height;
    private double baseSpeed = 5;
    private boolean movingLeft = false;
    private boolean movingRight = false;
    private boolean movingUp = false;
    private boolean movingDown = false;

    public Player(double x, double y, double width, double height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    public void update(double canvasWidth, boolean speedBoost) {
        double speed = speedBoost ? baseSpeed * 1.5 : baseSpeed;

        if (movingLeft) {
            x -= speed;
        }
        if (movingRight) {
            x += speed;
        }
        if (movingUp) {
            y -= speed;
        }
        if (movingDown) {
            y += speed;
        }

        // Boundary checking
        if (x < 0) x = 0;
        if (x + width > canvasWidth) x = canvasWidth - width;
        if (y < 0) y = 0;
        if (y + height > 600) y = 600 - height;
    }

    public void draw(GraphicsContext gc, boolean hasShield) {
        // Draw shield effect
        if (hasShield) {
            gc.setFill(Color.rgb(173, 216, 230, 0.3));
            gc.fillOval(x - 10, y - 10, width + 20, height + 20);
            gc.setStroke(Color.LIGHTBLUE);
            gc.setLineWidth(3);
            gc.strokeOval(x - 10, y - 10, width + 20, height + 20);
        }

        // Draw player
        gc.setFill(Color.CYAN);
        gc.fillRect(x, y, width, height);

        gc.setStroke(Color.WHITE);
        gc.setLineWidth(3);
        gc.strokeRect(x, y, width, height);
    }

    public void handleKeyPress(KeyCode code) {
        switch (code) {
            case LEFT:
            case A:
                movingLeft = true;
                break;
            case RIGHT:
            case D:
                movingRight = true;
                break;
            case UP:
            case W:
                movingUp = true;
                break;
            case DOWN:
            case S:
                movingDown = true;
                break;
        }
    }

    public void handleKeyRelease(KeyCode code) {
        switch (code) {
            case LEFT:
            case A:
                movingLeft = false;
                break;
            case RIGHT:
            case D:
                movingRight = false;
                break;
            case UP:
            case W:
                movingUp = false;
                break;
            case DOWN:
            case S:
                movingDown = false;
                break;
        }
    }

    public double getX() { return x; }
    public double getY() { return y; }
    public double getWidth() { return width; }
    public double getHeight() { return height; }
}
