package org.example.app.engine;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class PowerUp {
    private double x, y;
    private double width = 35;
    private double height = 35;
    private PowerUpType type;

    public enum PowerUpType {
        SHIELD,      // Invincibility
        SLOW_TIME,   // Slow down obstacles
        SCORE_BOOST, // Double score
        SPEED_BOOST  // Faster player movement
    }

    public PowerUp(double x, double y, PowerUpType type) {
        this.x = x;
        this.y = y;
        this.type = type;
    }

    public void move(double speed) {
        y += speed * 0.7; // Power-ups fall slower
    }

    public boolean isOffScreen(double screenHeight) {
        return y > screenHeight;
    }

    public void draw(GraphicsContext gc) {
        Color color;
        String symbol;

        switch(type) {
            case SHIELD:
                color = Color.LIGHTBLUE;
                symbol = "S";
                break;
            case SLOW_TIME:
                color = Color.LIGHTGREEN;
                symbol = "T";
                break;
            case SCORE_BOOST:
                color = Color.GOLD;
                symbol = "2X";
                break;
            case SPEED_BOOST:
                color = Color.ORANGE;
                symbol = "F";
                break;
            default:
                color = Color.WHITE;
                symbol = "?";
        }

        // Draw power-up
        gc.setFill(color);
        gc.fillOval(x, y, width, height);

        gc.setStroke(Color.WHITE);
        gc.setLineWidth(2);
        gc.strokeOval(x, y, width, height);

        // Draw symbol
        gc.setFill(Color.BLACK);
        gc.setFont(javafx.scene.text.Font.font("Arial", javafx.scene.text.FontWeight.BOLD, 14));
        gc.fillText(symbol, x + 8, y + 22);
    }

    public boolean intersects(double px, double py, double pw, double ph) {
        return !(px + pw < x || px > x + width ||
                py + ph < y || py > y + height);
    }

    public PowerUpType getType() {
        return type;
    }
}
