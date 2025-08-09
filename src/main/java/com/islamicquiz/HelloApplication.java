package com.islamicquiz;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/islamicquiz/fxml/main.fxml"));
        Scene scene = new Scene(loader.load());
        scene.getStylesheets().add(getClass().getResource("/com/islamicquiz/styles/style.css").toExternalForm());
        stage.setTitle("Islamic Quiz Game");
        stage.setWidth(800);          // Largeur initiale
        stage.setHeight(600);         // Hauteur initiale
        stage.setResizable(true);     // Permet la redimension
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
