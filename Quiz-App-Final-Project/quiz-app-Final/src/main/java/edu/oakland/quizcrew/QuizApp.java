package edu.oakland.quizcrew;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.control.RadioButton;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.Separator;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public final class QuizApp extends Application {
    private final Quiz quiz = Quiz.javaPracticeQuiz();
    private final VBox content = new VBox(14);

    @Override
    public void start(Stage stage) {
        Label title = new Label("Quiz Crew | Java Practice Quiz");
        title.getStyleClass().add("title");

        VBox root = new VBox(16, title, new Separator(), content);
        root.setPadding(new Insets(26));
        VBox.setVgrow(content, Priority.ALWAYS);

        Scene scene = new Scene(root, 640, 480);
        scene.getStylesheets().add(
                QuizApp.class.getResource("quiz.css").toExternalForm());

        stage.setTitle("Quiz Crew");
        stage.setMinWidth(520);
        stage.setMinHeight(480);
        stage.setScene(scene);
        showQuestion();
        stage.show();
    }

    private void showQuestion() {
        int number = quiz.getQuestionNumber();
        int total = quiz.getQuestionCount();

        Label counter = new Label("Question " + number + " of " + total);
        ProgressBar progress = new ProgressBar((number - 1) / (double) total);
        progress.setMaxWidth(Double.MAX_VALUE);
        progress.setAccessibleText((number - 1) + " of " + total + " answered");

        Question question = quiz.getCurrentQuestion();
        Label prompt = new Label(question.getText());
        prompt.setWrapText(true);
        prompt.getStyleClass().add("prompt");

        ToggleGroup selection = new ToggleGroup();
        VBox answerList = new VBox(7);
        String[] choices = question.getChoices();

        for (int i = 0; i < choices.length; i++) {
            RadioButton answer = new RadioButton("ABCD".charAt(i) + ". " + choices[i]);
            answer.setUserData(choices[i]);
            answer.setToggleGroup(selection);
            answer.setWrapText(true);
            answerList.getChildren().add(answer);
        }

        Button submit = new Button("Submit Answer");
        submit.disableProperty().bind(selection.selectedToggleProperty().isNull());
        submit.setDefaultButton(true);
        submit.setOnAction(event -> {
            quiz.checkAnswer((String) selection.getSelectedToggle().getUserData());

            if (quiz.isFinished()) {
                showScore();
            } else {
                showQuestion();
            }
        });

        content.getChildren().setAll(counter, progress, prompt, answerList, submit);
        answerList.getChildren().get(0).requestFocus();
    }

    private void showScore() {
        Label completed = new Label("Quiz complete");
        completed.getStyleClass().add("prompt");

        int total = quiz.getQuestionCount();
        Label score = new Label(quiz.getScore() + " / " + total + " correct");
        score.getStyleClass().add("score");

        Button restart = new Button("Restart Quiz");
        restart.setDefaultButton(true);
        restart.setOnAction(event -> {
            quiz.restart();
            showQuestion();
        });

        content.getChildren().setAll(completed, score);

        if (quiz.getScore() == total) {
            content.getChildren().add(new Label("You got every question right!"));
        } else {
            Label heading = new Label("Missed Questions");
            heading.getStyleClass().add("prompt");
            content.getChildren().addAll(heading, createMissedQuestionReview());
        }

        content.getChildren().add(restart);
        restart.requestFocus();
    }

    private ScrollPane createMissedQuestionReview() {
        VBox missedQuestions = new VBox(12);
        missedQuestions.setPadding(new Insets(10));

        for (int i = 0; i < quiz.getQuestionCount(); i++) {
            String response = quiz.getMissedAnswer(i);
            if (response == null) {
                continue;
            }

            Question question = quiz.getQuestion(i);
            Label item = new Label("Question " + (i + 1) + ": " + question.getText()
                    + "\nYour answer: " + response
                    + "\nCorrect answer: " + question.getCorrectAnswer());
            item.setWrapText(true);
            missedQuestions.getChildren().add(item);
        }

        ScrollPane review = new ScrollPane(missedQuestions);
        review.setFitToWidth(true);
        review.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        review.setMinHeight(0);
        VBox.setVgrow(review, Priority.ALWAYS);
        return review;
    }

    public static void main(String[] args) {
        launch(args);
    }
}