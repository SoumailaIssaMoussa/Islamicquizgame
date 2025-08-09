package com.islamicquiz.controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Stage;

import java.io.IOException;

public class MainController {

    @FXML
    private Button btnProphets, btnPillars, btnQuran;

    public void onCategorySelected(ActionEvent event) throws IOException {
        Button clicked = (Button) event.getSource();
        String category = "";

        switch (clicked.getId()) {
            case "btnProphets": category = "prophets"; break;
            case "btnPillars": category = "pillars"; break;
            case "btnQuran": category = "quran"; break;
        }

        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/islamicquiz/fxml/quiz.fxml"));
        Stage stage = (Stage) btnProphets.getScene().getWindow();
        Scene scene = new Scene(loader.load());

        // Passer la catégorie au contrôleur QuizController
        QuizController controller = loader.getController();
        controller.setCategory(category);

        stage.setScene(scene);
    }
}
