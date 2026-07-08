package org.example.app.engine;

import javafx.scene.canvas.GraphicsContext;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;

public class PowerUpManager {
    private List<PowerUp> powerUps = new ArrayList<>();
    private int frameCounter = 0;
    private int spawnFrequency = 300; // Spawn every 5 seconds at 60fps
    private double canvasWidth;
    private double canvasHeight;
    private Random random = new Random();

    public PowerUpManager(double width, double height) {
        this.canvasWidth = width;
        this.canvasHeight = height;
    }

    public void update(double obstacleSpeed) {
        frameCounter++;

        if (frameCounter >= spawnFrequency) {
            spawnPowerUp();
            frameCounter = 0;
        }

        Iterator<PowerUp> iterator = powerUps.iterator();
        while (iterator.hasNext()) {
            PowerUp powerUp = iterator.next();
            powerUp.move(obstacleSpeed);

            if (powerUp.isOffScreen(canvasHeight)) {
                iterator.remove();
            }
        }
    }

    private void spawnPowerUp() {
        double x = random.nextDouble() * (canvasWidth - 35);
        double y = -35;

        // Random power-up type
        PowerUp.PowerUpType[] types = PowerUp.PowerUpType.values();
        PowerUp.PowerUpType randomType = types[random.nextInt(types.length)];

        powerUps.add(new PowerUp(x, y, randomType));
    }

    public void draw(GraphicsContext gc) {
        for (PowerUp powerUp : powerUps) {
            powerUp.draw(gc);
        }
    }

    public PowerUp checkCollection(double playerX, double playerY,
                                   double playerWidth, double playerHeight) {
        Iterator<PowerUp> iterator = powerUps.iterator();
        while (iterator.hasNext()) {
            PowerUp powerUp = iterator.next();
            if (powerUp.intersects(playerX, playerY, playerWidth, playerHeight)) {
                iterator.remove();
                return powerUp;
            }
        }
        return null;
    }
}
