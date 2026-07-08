package org.example.app.engine;

import javafx.scene.canvas.GraphicsContext;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ObstacleManager {
    private List<Obstacle> obstacles = new ArrayList<>();
    private LevelManager levelManager;
    private int frameCounter = 0;
    private double canvasWidth;
    private double canvasHeight;

    public ObstacleManager(LevelManager levelManager, double width, double height) {
        this.levelManager = levelManager;
        this.canvasWidth = width;
        this.canvasHeight = height;
    }

    public void update() {
        frameCounter++;

        if (frameCounter >= levelManager.getSpawnFrequency()) {
            spawnObstacle();
            frameCounter = 0;
        }

        Iterator<Obstacle> iterator = obstacles.iterator();
        while (iterator.hasNext()) {
            Obstacle obs = iterator.next();
            obs.move(levelManager.getObstacleSpeed());

            if (obs.isOffScreen(canvasHeight)) {
                iterator.remove();
            }
        }
    }

    private void spawnObstacle() {
        double size = 30 + Math.random() * 30;
        double x = Math.random() * (canvasWidth - size);
        double y = -size;

        obstacles.add(new Obstacle(x, y, size, size));
    }

    public void draw(GraphicsContext gc) {
        for (Obstacle obs : obstacles) {
            obs.draw(gc);
        }
    }

    public boolean checkCollision(double playerX, double playerY,
                                  double playerWidth, double playerHeight) {
        for (Obstacle obs : obstacles) {
            if (obs.intersects(playerX, playerY, playerWidth, playerHeight)) {
                return true;
            }
        }
        return false;
    }
}
