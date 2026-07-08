package org.example.app.engine;

import org.example.app.modules.GameModule;
import java.util.ArrayList;
import java.util.List;

public class EngineKernel {
    private List<GameModule> modules;

    public EngineKernel() {
        this.modules = new ArrayList<>();
    }

    public void registerModule(GameModule module) {
        modules.add(module);
        System.out.println("Registered module: " + module.getName());
    }

    public void unregisterModule(GameModule module) {
        modules.remove(module);
    }

    public List<GameModule> getModules() {
        return modules;
    }

    public void updateAllModules(double deltaTime) {
        for (GameModule module : modules) {
            module.update(deltaTime);
        }
    }
}
