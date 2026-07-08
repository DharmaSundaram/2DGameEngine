package org.example.app.engine;

public class ActivePowerUp {
    private PowerUp.PowerUpType type;
    private long startTime;
    private long duration;

    public ActivePowerUp(PowerUp.PowerUpType type, long duration) {
        this.type = type;
        this.startTime = System.currentTimeMillis();
        this.duration = duration;
    }

    public boolean isExpired() {
        return System.currentTimeMillis() - startTime >= duration;
    }

    public long getRemainingTime() {
        long remaining = duration - (System.currentTimeMillis() - startTime);
        return Math.max(0, remaining);
    }

    public PowerUp.PowerUpType getType() {
        return type;
    }
}
