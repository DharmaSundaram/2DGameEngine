package org.example.app.engine;

public interface GameModule {
    void onLoad();
    void onUnload();
    void onUpdate(double deltaTime);
}
