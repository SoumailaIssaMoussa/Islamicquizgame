package com.islamicquiz.controllers;

import com.islamicquiz.models.Question;
import com.islamicquiz.models.QuestionBank;
import utils.ScoreManager;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML; // rayan
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.io.IOException;
import java.util.List;

public class QuizController {

    @FXML private Label questionLabel;
    @FXML private Button opt1, opt2, opt3, opt4;
    @FXML private Label timerLabel;
    @FXML private ProgressBar timerBar;

    private List<Question> questions;
    private int current = 0;
    private int score = 0;
    private String category = "prophets";

    private Timeline timeline;
    private final int timePerQuestion = 15; // secondes
    private int timeLeft;

    public void setCategory(String category) {
        this.category = category;
    }

    @FXML
    public void initialize() {
        questions = QuestionBank.getQuestions(category);
        current = 0;
        score = 0;
        startQuestion();
    }

    private void startQuestion() {
        if (current >= questions.size()) {
            showResult();
            return;
        }

        Question q = questions.get(current);
        questionLabel.setText((current + 1) + ". " + q.getQuestionText());

        String[] opts = q.getOptions();
        opt1.setText(opts[0]);
        opt2.setText(opts[1]);
        opt3.setText(opts[2]);
        opt4.setText(opts[3]);

        resetTimer();
        startTimer();
    }

    private void resetTimer() {
        if (timeline != null) timeline.stop();
        timeLeft = timePerQuestion;
        timerLabel.setText(timeLeft + "s");
        timerBar.setProgress(1.0);
    }

    private void startTimer() {
        timeline = new Timeline(new KeyFrame(Duration.seconds(1), ev -> {
            timeLeft--;
            timerLabel.setText(timeLeft + "s");
            timerBar.setProgress(timeLeft / (double) timePerQuestion);
            if (timeLeft <= 0) {
                timeline.stop();
                checkAnswer(-1); // temps écoulé = pas de réponse
            }
        }));
        timeline.setCycleCount(timePerQuestion);
        timeline.play();
    }

    private void checkAnswer(int index) {
        if (timeline != null) timeline.stop();

        Question q = questions.get(current);
        boolean correct = (index == q.getCorrectAnswerIndex());

        if (correct) {
            score++;
            highlightButton(index, true);
        } else if (index != -1) {
            highlightButton(index, false);
            highlightButton(q.getCorrectAnswerIndex(), true);
        } else {
            highlightButton(q.getCorrectAnswerIndex(), true);
        }

        current++;

        // Attendre 1.5s puis passer à la question suivante
        Platform.runLater(() -> {
            new Thread(() -> {
                try { Thread.sleep(1500); } catch (InterruptedException ignored) {}
                Platform.runLater(this::startQuestion);
            }).start();
        });
    }

    private void highlightButton(int index, boolean correct) {
        Button btn = null;
        switch (index) {
            case 0: btn = opt1; break;
            case 1: btn = opt2; break;
            case 2: btn = opt3; break;
            case 3: btn = opt4; break;
        }
        if (btn != null) {
            String style = correct ? "-fx-background-color: #4CAF50; -fx-text-fill: white;" : "-fx-background-color: #F44336; -fx-text-fill: white;";
            btn.setStyle(style);
        }
    }

    private void resetButtons() {
        opt1.setStyle(null);
        opt2.setStyle(null);
        opt3.setStyle(null);
        opt4.setStyle(null);
    }

    @FXML
    public void onOpt1(ActionEvent e) {
        resetButtons();
        checkAnswer(0);
    }

    @FXML
    public void onOpt2(ActionEvent e) {
        resetButtons();
        checkAnswer(1);
    }

    @FXML
    public void onOpt3(ActionEvent e) {
        resetButtons();
        checkAnswer(2);
    }

    @FXML
    public void onOpt4(ActionEvent e) {
        resetButtons();
        checkAnswer(3);
    }

    private void showResult() {
        // Sauvegarder meilleur score
        ScoreManager.saveHighScore(category, score);

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/islamicquiz/fxml/result.fxml"));
            Stage stage = (Stage) questionLabel.getScene().getWindow();
            Scene scene = new Scene(loader.load());

            // Passer le score au controller résultat
            ResultController rc = loader.getController();
            rc.setResult(score, questions.size(), category);

            stage.setScene(scene);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
