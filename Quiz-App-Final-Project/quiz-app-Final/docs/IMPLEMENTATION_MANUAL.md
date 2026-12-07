# Implementation Manual

## Architecture

The final implementation keeps the three classes from the proposal. `QuizApp` extends JavaFX `Application`, owns one `Quiz` per running app, and builds the question and result views. `Quiz` stores `Question` objects in an array. `Question` stores a prompt, four options, and the correct option.

```mermaid
classDiagram
    direction TB
    Application <|-- QuizApp
    QuizApp --> "1" Quiz : uses
    Quiz "1" --> "1..*" Question : stores
    class QuizApp {
        -Quiz quiz
        -VBox content
        +start(Stage stage) void
        -showQuestion() void
        -showScore() void
        +main(String[] args)$ void
    }
    class Quiz {
        -Question[] questions
        -int currentQuestion
        -int score
        +Quiz(Question[] questions)
        +javaPracticeQuiz()$ Quiz
        +getCurrentQuestion() Question
        +getQuestionNumber() int
        +getQuestionCount() int
        +getScore() int
        +isFinished() boolean
        +checkAnswer(String response) void
        +restart() void
    }
    class Question {
        -String text
        -String[] choices
        -String correctAnswer
        +Question(String text, String[] choices, String correctAnswer)
        +getText() String
        +getChoices() String[]
        +isCorrect(String response) boolean
    }
```

The proposal listed the display methods as public. They are private in the final version because the JavaFX class calls them internally. The final quiz adds a constructor, a factory for the Java question bank, and query methods for progress and completion. The displayed question number is one-based, while the index in the question array is zero-based.

## Submission and scoring

- `QuizApp.start()` creates the stage and scene, loads the stylesheet, and calls `showQuestion()`.
- `showQuestion()` creates a fresh `ToggleGroup` so the user can select exactly one answer. Each button stores its answer text as user data. The displayed A–D prefixes stay in the labels.
- Selecting a choice enables Submit Answer. Its handler passes the selected text to `Quiz.checkAnswer()`. That method verifies the choice belongs to the current question, increments the score for a correct answer, then advances the index once.
- When the index reaches the array length, `isFinished()` becomes true. The UI calls `showScore()` and displays the score out of the question count.
- Restart calls `Quiz.restart()`, which resets the index and score to zero. The UI rebuilds the first question with an empty selection.

The constructors validate the question bank and the choice arrays. The array inputs are copied to protect internal state, and `getChoices()` returns a copy. Attempt state is held in memory.

## Source and build files

| File | Responsibility |
| --- | --- |
| [Question.java](../src/main/java/edu/oakland/quizcrew/Question.java) | Stores and validates a question and compares selected text to the correct answer. |
| [Quiz.java](../src/main/java/edu/oakland/quizcrew/Quiz.java) | Defines the ten questions and controls attempt state. |
| [QuizApp.java](../src/main/java/edu/oakland/quizcrew/QuizApp.java) | Renders progress, choices, submission, results, and restart. |
| [quiz.css](../src/main/resources/edu/oakland/quizcrew/quiz.css) | Styles the JavaFX controls. |
| [pom.xml](../pom.xml) | Compiles for Java 17 and supplies JavaFX Controls 21.0.6 and the JavaFX Maven plugin. |
| [nbactions.xml](../nbactions.xml) | Maps NetBeans Run Project to the Maven `javafx:run` goal. |

To edit the question bank, change the `Question` entries in `Quiz.java`. Each entry needs four distinct choices and exactly one correct choice matching the supplied answer text. The progress and score displays get the total from the array length.

## Verification

Run `mvn clean verify` for a build check and `mvn javafx:run` to try the following through the GUI.

| Test | Expected result |
| --- | --- |
| Start and try to submit before selecting a choice | The app shows Question 1 of 10 with four choices and Submit Answer disabled. |
| Select a choice, switch to another, then submit | Only the last selected choice counts. The next question has no selection. |
| Submit B, D, A, C, B, A, D, C, B, A | The results screen shows 10 / 10 correct. |
| Restart and submit A for Questions 1–2, B for Question 3, A for Questions 4–5, B for Question 6, A for Questions 7–9, and B for Question 10 | The results screen shows 0 / 10 correct. |
| Restart after the results screen | Question 1 returns, progress is reset, and Submit Answer is disabled. |
