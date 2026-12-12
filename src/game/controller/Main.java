package game.controller;

import game.view.StartScreenView;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        StartScreenView start = new StartScreenView(stage);
        Scene scene = new Scene(start.getRoot(), 1280, 800);
        scene.getStylesheets().add(
            getClass().getResource("/styles/main.css").toExternalForm());
        stage.setScene(scene);
        stage.setTitle("DooR DasH: Scare vs Laugh Touchdown");
        stage.setResizable(false);
        stage.show();
    }

    public static void main(String[] args) { launch(args); }
}