package com.islamicquiz.controllers;

import utils.ScoreManager;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Stage;

import java.io.IOException;

public class ResultController {

    @FXML private Label resultLabel;
    @FXML private Label highScoreLabel;

    public void setResult(int score, int total, String category) {
        resultLabel.setText("You scored: " + score + " / " + total);
        int highScore = ScoreManager.getHighScore(category);
        highScoreLabel.setText("Best score (" + category + "): " + highScore);
    }

    @FXML
    public void onPlayAgain() throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/islamicquiz/fxml/main.fxml"));
        Stage stage = (Stage) resultLabel.getScene().getWindow();
        Scene scene = new Scene(loader.load());
        stage.setScene(scene);
    }
}
