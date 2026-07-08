package org.example.app.engine;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.paint.LinearGradient;
import javafx.scene.paint.CycleMethod;
import javafx.scene.paint.Stop;

public class ScrollingBackground {
    private double bgY1 = 0;
    private double bgY2;
    private double scrollSpeed = 2;
    private double canvasWidth;
    private double canvasHeight;
    private LinearGradient gradient;

    public ScrollingBackground(double canvasWidth, double canvasHeight) {
        this.canvasWidth = canvasWidth;
        this.canvasHeight = canvasHeight;
        this.bgY2 = -canvasHeight;

        // Create gradient background
        gradient = new LinearGradient(0, 0, 0, 1, true, CycleMethod.NO_CYCLE,
                new Stop(0, Color.rgb(10, 10, 40)),
                new Stop(0.5, Color.rgb(20, 20, 80)),
                new Stop(1, Color.rgb(40, 10, 60))
        );
    }

    public void update() {
        bgY1 += scrollSpeed;
        bgY2 += scrollSpeed;

        if (bgY1 >= canvasHeight) {
            bgY1 = bgY2 - canvasHeight;
        }
        if (bgY2 >= canvasHeight) {
            bgY2 = bgY1 - canvasHeight;
        }
    }

    public void draw(GraphicsContext gc) {
        gc.setFill(gradient);
        gc.fillRect(0, bgY1, canvasWidth, canvasHeight);
        gc.fillRect(0, bgY2, canvasWidth, canvasHeight);

        // Draw stars
        drawStars(gc, bgY1);
        drawStars(gc, bgY2);
    }

    private void drawStars(GraphicsContext gc, double offsetY) {
        gc.setFill(Color.WHITE);
        for (int i = 0; i < 50; i++) {
            double x = (i * 73) % canvasWidth;
            double y = ((i * 97) % canvasHeight + offsetY) % canvasHeight;
            double size = (i % 3) + 1;
            gc.fillOval(x, y, size, size);
        }
    }
}
