package org.example.app.engine;

import javafx.animation.AnimationTimer;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.KeyCode;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class GameLoop extends AnimationTimer {
    private GraphicsContext gc;
    private EngineKernel engine;
    private ScrollingBackground background;
    private LevelManager levelManager;
    private ObstacleManager obstacleManager;
    private PowerUpManager powerUpManager;
    private Player player;
    private HighScoreManager highScoreManager;

    private int score = 0;
    private int levelGoal = 50;
    private boolean isPaused = false;
    private boolean isGameOver = false;
    private double canvasWidth;
    private double canvasHeight;

    // Power-up effects
    private List<ActivePowerUp> activePowerUps = new ArrayList<>();
    private boolean hasShield = false;
    private boolean hasSlowTime = false;
    private boolean hasScoreBoost = false;
    private boolean hasSpeedBoost = false;

    public GameLoop(Canvas canvas, EngineKernel engine) {
        this.gc = canvas.getGraphicsContext2D();
        this.engine = engine;
        this.canvasWidth = canvas.getWidth();
        this.canvasHeight = canvas.getHeight();

        // Initialize game systems
        background = new ScrollingBackground(canvasWidth, canvasHeight);
        levelManager = new LevelManager();
        obstacleManager = new ObstacleManager(levelManager, canvasWidth, canvasHeight);
        powerUpManager = new PowerUpManager(canvasWidth, canvasHeight);
        player = new Player(canvasWidth / 2 - 25, canvasHeight - 100, 50, 50);
        highScoreManager = new HighScoreManager();
    }

    @Override
    public void handle(long now) {
        if (isPaused || isGameOver) {
            drawPauseScreen();
            return;
        }

        // Update power-ups
        updateActivePowerUps();

        // Update game objects
        background.update();

        double effectiveSpeed = hasSlowTime ?
                levelManager.getObstacleSpeed() * 0.5 :
                levelManager.getObstacleSpeed();

        obstacleManager.update();
        powerUpManager.update(effectiveSpeed);
        player.update(canvasWidth, hasSpeedBoost);

        // Increment score
        int scoreIncrement = hasScoreBoost ? 2 : 1;
        score += scoreIncrement;

        // Check power-up collection
        PowerUp collectedPowerUp = powerUpManager.checkCollection(
                player.getX(), player.getY(),
                player.getWidth(), player.getHeight()
        );

        if (collectedPowerUp != null) {
            activatePowerUp(collectedPowerUp.getType());
        }

        // Check collisions (only if no shield)
        if (!hasShield && obstacleManager.checkCollision(
                player.getX(), player.getY(),
                player.getWidth(), player.getHeight())) {
            isGameOver = true;
            highScoreManager.saveHighScore(score);
        }

        // Check level completion
        if (score >= levelGoal) {
            levelManager.nextLevel();
            levelGoal += 50;
        }

        // Render
        background.draw(gc);
        obstacleManager.draw(gc);
        powerUpManager.draw(gc);
        player.draw(gc, hasShield);
        drawUI();
        drawActivePowerUps();
    }

    private void activatePowerUp(PowerUp.PowerUpType type) {
        long duration = 5000; // 5 seconds

        activePowerUps.add(new ActivePowerUp(type, duration));

        switch(type) {
            case SHIELD:
                hasShield = true;
                break;
            case SLOW_TIME:
                hasSlowTime = true;
                break;
            case SCORE_BOOST:
                hasScoreBoost = true;
                break;
            case SPEED_BOOST:
                hasSpeedBoost = true;
                break;
        }
    }

    private void updateActivePowerUps() {
        Iterator<ActivePowerUp> iterator = activePowerUps.iterator();
        while (iterator.hasNext()) {
            ActivePowerUp powerUp = iterator.next();
            if (powerUp.isExpired()) {
                deactivatePowerUp(powerUp.getType());
                iterator.remove();
            }
        }
    }

    private void deactivatePowerUp(PowerUp.PowerUpType type) {
        switch(type) {
            case SHIELD:
                hasShield = false;
                break;
            case SLOW_TIME:
                hasSlowTime = false;
                break;
            case SCORE_BOOST:
                hasScoreBoost = false;
                break;
            case SPEED_BOOST:
                hasSpeedBoost = false;
                break;
        }
    }

    private void drawUI() {
        gc.setFill(Color.WHITE);
        gc.setFont(Font.font("Arial", FontWeight.BOLD, 24));
        gc.fillText("Level: " + levelManager.getCurrentLevel(), 10, 30);
        gc.fillText("Score: " + score, 10, 60);

        // Display high score
        gc.setFont(Font.font("Arial", FontWeight.BOLD, 20));
        if (score > highScoreManager.getHighScore()) {
            gc.setFill(Color.GOLD);
            gc.fillText("NEW HIGH SCORE!", 10, 90);
        } else {
            gc.setFill(Color.LIGHTGRAY);
            gc.fillText("High Score: " + highScoreManager.getHighScore(), 10, 90);
        }

        gc.setFill(Color.WHITE);
        gc.setFont(Font.font("Arial", 14));
        gc.fillText("Arrow Keys: Move | P: Pause", 10, canvasHeight - 10);
    }

    private void drawActivePowerUps() {
        int yOffset = 120;
        gc.setFont(Font.font("Arial", FontWeight.BOLD, 16));

        for (ActivePowerUp powerUp : activePowerUps) {
            String text = getPowerUpName(powerUp.getType()) + ": " +
                    (powerUp.getRemainingTime() / 1000) + "s";
            Color color = getPowerUpColor(powerUp.getType());

            gc.setFill(color);
            gc.fillText(text, 10, yOffset);
            yOffset += 25;
        }
    }

    private String getPowerUpName(PowerUp.PowerUpType type) {
        switch(type) {
            case SHIELD: return "Shield";
            case SLOW_TIME: return "Slow Time";
            case SCORE_BOOST: return "2X Score";
            case SPEED_BOOST: return "Speed";
            default: return "Unknown";
        }
    }

    private Color getPowerUpColor(PowerUp.PowerUpType type) {
        switch(type) {
            case SHIELD: return Color.LIGHTBLUE;
            case SLOW_TIME: return Color.LIGHTGREEN;
            case SCORE_BOOST: return Color.GOLD;
            case SPEED_BOOST: return Color.ORANGE;
            default: return Color.WHITE;
        }
    }

    private void drawPauseScreen() {
        gc.setFill(Color.rgb(0, 0, 0, 0.7));
        gc.fillRect(0, 0, canvasWidth, canvasHeight);

        gc.setFill(Color.WHITE);
        gc.setFont(Font.font("Arial", FontWeight.BOLD, 48));

        if (isGameOver) {
            gc.fillText("GAME OVER", canvasWidth / 2 - 140, canvasHeight / 2 - 50);

            gc.setFont(Font.font("Arial", FontWeight.BOLD, 32));
            gc.fillText("Final Score: " + score, canvasWidth / 2 - 120, canvasHeight / 2 + 10);

            if (highScoreManager.isNewHighScore(score)) {
                gc.setFill(Color.GOLD);
                gc.fillText("NEW HIGH SCORE!", canvasWidth / 2 - 150, canvasHeight / 2 + 60);
            } else {
                gc.setFill(Color.LIGHTGRAY);
                gc.fillText("High Score: " + highScoreManager.getHighScore(),
                        canvasWidth / 2 - 130, canvasHeight / 2 + 60);
            }

            gc.setFill(Color.WHITE);
            gc.setFont(Font.font("Arial", 24));
            gc.fillText("Press R to Restart", canvasWidth / 2 - 100, canvasHeight / 2 + 110);
        } else {
            gc.fillText("PAUSED", canvasWidth / 2 - 100, canvasHeight / 2);
            gc.setFont(Font.font("Arial", 24));
            gc.fillText("Press P to Resume", canvasWidth / 2 - 100, canvasHeight / 2 + 50);
        }
    }

    public void handleKeyPress(KeyCode code) {
        if (code == KeyCode.P && !isGameOver) {
            isPaused = !isPaused;
        } else if (code == KeyCode.R && isGameOver) {
            restart();
        } else {
            player.handleKeyPress(code);
        }
    }

    public void handleKeyRelease(KeyCode code) {
        player.handleKeyRelease(code);
    }

    private void restart() {
        score = 0;
        levelGoal = 50;
        isGameOver = false;
        isPaused = false;
        levelManager = new LevelManager();
        obstacleManager = new ObstacleManager(levelManager, canvasWidth, canvasHeight);
        powerUpManager = new PowerUpManager(canvasWidth, canvasHeight);
        player = new Player(canvasWidth / 2 - 25, canvasHeight - 100, 50, 50);
        activePowerUps.clear();
        hasShield = false;
        hasSlowTime = false;
        hasScoreBoost = false;
        hasSpeedBoost = false;
    }
}
