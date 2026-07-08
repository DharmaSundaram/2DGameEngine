package org.example.app.modules;

public class ScoreModule implements GameModule {
    @Override
    public void update(double deltaTime) {
        // Score tracking logic
    }

    @Override
    public String getName() {
        return "ScoreModule";
    }
}
