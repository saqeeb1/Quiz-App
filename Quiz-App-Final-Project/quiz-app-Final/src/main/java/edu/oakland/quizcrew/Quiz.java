package edu.oakland.quizcrew;

import java.util.Arrays;

public final class Quiz {
    private final Question[] questions;
    private final String[] missedAnswers;
    private int currentQuestion;
    private int score;

    public Quiz(Question[] questions) {
        if (questions == null || questions.length == 0
                || Arrays.stream(questions).anyMatch(question -> question == null)) {
            throw new IllegalArgumentException("Provide at least one valid question.");
        }

        this.questions = questions.clone();
        this.missedAnswers = new String[questions.length];
    }

    public static Quiz javaPracticeQuiz() {
        return new Quiz(new Question[] {
            new Question("Which data type stores whole numbers in Java?",
                new String[] {"String", "int", "boolean", "double"}, "int"),
            new Question("What is the result of 7 / 2 when both operands are int values?",
                new String[] {"3.5", "4", "2", "3"}, "3"),
            new Question("Which operator compares two int values for equality?",
                new String[] {"==", "=", "!=", ">="}, "=="),
            new Question("What does \"Java\".length() return?",
                new String[] {"3", "5", "4", "0"}, "4"),
            new Question("Which index accesses the first element in a Java array?",
                new String[] {"1", "0", "-1", "array.length"}, "0"),
            new Question("What is the value of x after these statements?\nint x = 4;\nx += 3;",
                new String[] {"7", "12", "4", "3"}, "7"),
            new Question("Which keyword creates a new object?",
                new String[] {"class", "static", "return", "new"}, "new"),
            new Question("Which expression compares the contents of String variables a and b?",
                new String[] {"a == b", "a = b", "a.equals(b)", "a + b"}, "a.equals(b)"),
            new Question("Which access modifier restricts a field to its own class?",
                new String[] {"public", "private", "protected", "static"}, "private"),
            new Question("Which keyword lets a class inherit from another class?",
                new String[] {"extends", "implements", "super", "import"}, "extends")
        });
    }

    public Question getCurrentQuestion() {
        if (isFinished()) {
            throw new IllegalStateException("The quiz is complete.");
        }
        return questions[currentQuestion];
    }

    public int getQuestionNumber() {
        return currentQuestion + 1;
    }

    public int getQuestionCount() {
        return questions.length;
    }

    public int getScore() {
        return score;
    }

    Question getQuestion(int index) {
        return questions[index];
    }

    String getMissedAnswer(int index) {
        return missedAnswers[index];
    }

    public boolean isFinished() {
        return currentQuestion == questions.length;
    }

    public void checkAnswer(String response) {
        Question question = getCurrentQuestion();

        if (!Arrays.asList(question.getChoices()).contains(response)) {
            throw new IllegalArgumentException("Select one of the current question's choices.");
        }

        if (question.isCorrect(response)) {
            score++;
        } else {
            // Store the wrong answer at the same index as its question.
            missedAnswers[currentQuestion] = response;
        }

        currentQuestion++;
    }

    public void restart() {
        currentQuestion = 0;
        score = 0;
        Arrays.fill(missedAnswers, null);
    }
}