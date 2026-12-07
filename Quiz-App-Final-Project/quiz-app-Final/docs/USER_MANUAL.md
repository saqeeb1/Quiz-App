# User Manual

## Open the quiz

Use a computer with a graphical desktop, JDK 17 or 21, and Apache NetBeans with Maven support. Download or clone the repository. If you downloaded a ZIP, extract it first.

In NetBeans, choose **File → Open Project**. Select the folder that contains `pom.xml`, open **Quiz Crew**, then right-click it in the Projects panel and choose **Run**. The first run needs internet access so Maven can download JavaFX. If you use a terminal with Maven installed, run `mvn javafx:run` in that same folder.

## Take the quiz

1. Read the prompt and the question counter. The progress bar advances as you submit answers.
2. Click one of the four radio buttons. Use **Tab** to move focus and **Space** to select a focused answer if you prefer the keyboard.
3. Click **Submit Answer**. You can change your selection until you submit. Submit becomes available after you select a choice.
4. Repeat for all 10 questions. Each submission advances the quiz and clears the previous selection. Submitted answers are final for that attempt.
5. Read your score on the **Quiz complete** screen. For example, **7 / 10 correct** means seven answers were correct.
6. Click **Restart Quiz** to return to Question 1 with the score reset. Close the window to exit. Closing the app discards the current attempt.

## If the app does not start

| What you see | What to check |
| --- | --- |
| NetBeans does not recognize the project | Open the extracted folder that directly contains `pom.xml`. |
| Maven cannot resolve JavaFX | Check your internet connection and rerun the project. The first build needs access to Maven Central. |
| The terminal cannot find Maven or reports a Java version error | Use NetBeans' bundled Maven, or install Maven and check that `mvn -version` reports JDK 17 or 21. |
| Submit Answer is disabled | Select one of the four choices. |
