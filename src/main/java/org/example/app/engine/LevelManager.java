package org.example.app.engine;

public class LevelManager {
    private int currentLevel = 1;
    private int obstacleCount;
    private double obstacleSpeed;
    private int spawnFrequency;

    public LevelManager() {
        initializeLevel(1);
    }

    public void initializeLevel(int level) {
        currentLevel = level;

        // Progressive difficulty - no level cap
        obstacleCount = 5 + (level - 1) * 3;
        obstacleSpeed = 3.0 + (level - 1) * 0.5;
        spawnFrequency = Math.max(30, 80 - (level - 1) * 5);
    }

    public void nextLevel() {
        currentLevel++;
        initializeLevel(currentLevel);
    }

    public int getCurrentLevel() {
        return currentLevel;
    }

    public double getObstacleSpeed() {
        return obstacleSpeed;
    }

    public int getObstacleCount() {
        return obstacleCount;
    }

    public int getSpawnFrequency() {
        return spawnFrequency;
    }
}
