package edu.oakland.quizcrew;

import java.util.Arrays;

public final class Question {
    private final String text;
    private final String[] choices;
    private final String correctAnswer;

    public Question(String text, String[] choices, String correctAnswer) {
        if (text == null || text.isBlank() || choices == null || choices.length != 4
                || Arrays.stream(choices).anyMatch(choice -> choice == null || choice.isBlank())
                || Arrays.stream(choices).distinct().count() != choices.length
                || !Arrays.asList(choices).contains(correctAnswer)) {
            throw new IllegalArgumentException(
                    "Provide a question, four distinct choices, and a matching answer.");
        }

        this.text = text;
        this.choices = choices.clone();
        this.correctAnswer = correctAnswer;
    }

    public String getText() {
        return text;
    }

    public String[] getChoices() {
        return choices.clone();
    }

    public String getCorrectAnswer() {
        return correctAnswer;
    }

    public boolean isCorrect(String response) {
        return correctAnswer.equals(response);
    }
}