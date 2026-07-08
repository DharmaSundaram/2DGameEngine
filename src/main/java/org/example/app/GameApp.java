package org.example.app;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import org.example.app.engine.EngineKernel;
import org.example.app.engine.GameLoop;
import org.example.app.modules.*;

public class GameApp extends Application {

    private static final int WINDOW_WIDTH = 800;
    private static final int WINDOW_HEIGHT = 600;

    @Override
    public void start(Stage primaryStage) {
        Canvas canvas = new Canvas(WINDOW_WIDTH, WINDOW_HEIGHT);
        StackPane root = new StackPane(canvas);

        // Initialize microkernel engine
        EngineKernel engine = new EngineKernel();

        // Register modules
        engine.registerModule(new InputModule());
        engine.registerModule(new PhysicsModule());
        engine.registerModule(new RenderModule());
        engine.registerModule(new ScoreModule());
        engine.registerModule(new SoundModule());
        engine.registerModule(new UIModule());

        // Initialize game loop
        GameLoop gameLoop = new GameLoop(canvas, engine);

        Scene scene = new Scene(root);
        scene.setOnKeyPressed(e -> gameLoop.handleKeyPress(e.getCode()));
        scene.setOnKeyReleased(e -> gameLoop.handleKeyRelease(e.getCode()));

        primaryStage.setTitle("Microkernel 2D Game - Advanced Version");
        primaryStage.setScene(scene);
        primaryStage.setResizable(false);
        primaryStage.show();

        gameLoop.start();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
