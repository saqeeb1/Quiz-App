# Quiz Crew | Java Practice Quiz

CSI 2300 final project by Quiz Crew (Leo Paulus, Chris Dickow, Ahmed Saqeeb, and Mohammad Shahid).

A desktop JavaFX app for practicing Java fundamentals. The quiz presents 10 multiple-choice questions about data types, operators, strings, arrays, and classes. Choose one answer per question, submit it, and view your total at the end. Select **Restart Quiz** to try again.

## Run in Apache NetBeans

1. Install JDK 17 or 21 and Apache NetBeans with Maven support.
2. Clone or download and extract this repository.
3. In NetBeans, select **File → Open Project** and choose the folder containing `pom.xml`.
4. Right-click **Quiz Crew** and select **Run**. If it is your main project, you can also press **F6**. Maven downloads JavaFX on the first run.

## Run from a terminal

With JDK 17 or 21 and Maven installed, open a terminal in the project root and run:

```sh
mvn javafx:run
```

To compile and package the project, run `mvn clean verify`.

## Project manuals

- [User Manual](docs/USER_MANUAL.md) covers setup, quiz controls, scores, and restarting.
- [Implementation Manual](docs/IMPLEMENTATION_MANUAL.md) documents the final UML, class behavior, and verification steps.
