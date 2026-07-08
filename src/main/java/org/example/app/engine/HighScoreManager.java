package org.example.app.engine;

import java.io.*;

public class HighScoreManager {
    private static final String FILE_PATH = "highscore.dat";
    private int highScore = 0;

    public HighScoreManager() {
        loadHighScore();
    }

    public void loadHighScore() {
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_PATH))) {
            String line = reader.readLine();
            if (line != null) {
                highScore = Integer.parseInt(line);
            }
        } catch (IOException | NumberFormatException e) {
            highScore = 0;
        }
    }

    public void saveHighScore(int score) {
        if (score > highScore) {
            highScore = score;
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_PATH))) {
                writer.write(String.valueOf(highScore));
            } catch (IOException e) {
                System.err.println("Error saving high score: " + e.getMessage());
            }
        }
    }

    public int getHighScore() {
        return highScore;
    }

    public boolean isNewHighScore(int score) {
        return score > highScore;
    }
}
