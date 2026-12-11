# The Vault of Knowledge 🔐🧠

![Java](https://img.shields.io/badge/Java-21-orange)
![License](https://img.shields.io/badge/license-MIT-green)
![Tests](https://img.shields.io/badge/tests-45%20passed-brightgreen)
![JUnit](https://img.shields.io/badge/JUnit-4-blue)
![Architecture](https://img.shields.io/badge/architecture-MVC-purple)
![Design Principles](https://img.shields.io/badge/design-SOLID-blue)
![Design Pattern](https://img.shields.io/badge/pattern-Simple%20Factory-orange)

A Jeopardy-inspired, console-based trivia game built in Java for my CS5004 Object-Oriented Design final project. Play solo or grab up to three friends, pick a category, and see who knows the most random stuff.

The goal was to build a fully playable game while putting object-oriented design principles into practice — without making things more complicated than they need to be.

## Features

- 👥 Single-player and local multiplayer (1–4 players)
- 🧠 Five categories with 25 trivia questions
- 💰 Questions worth 100–500 points
- ❓ True/false and short-answer questions
- 🔄 Turn rotation and opportunities to steal points
- 📊 Live scoreboard and support for tied winners
- 🛡️ Input validation for invalid numbers and unavailable questions
- 🚪 Enter `Q` during question selection to quit early

## Getting Started

### Requirements

- Java Development Kit (JDK 21 recommended)
- Eclipse IDE or another Java-compatible IDE
- JUnit 4 (for running the unit tests)

### Running the Game

1. Download or clone the repository.
2. Open the project in Eclipse. If importing the source-only ZIP, create a Java project and copy the contents of `src/` into its source folder, keeping the package structure intact.
3. Add JUnit 4 to the project's build path if it is not already available.
4. Open `src/app/Driver.java`.
5. Select **Run As → Java Application**.

No external dependencies are required to play the game. JUnit is only needed for testing.

## How to Play

1. Choose the number of players (1–4) and enter their names.
2. Select a category number and an available point value.
3. Answer the question correctly to earn points. Incorrect answers deduct the question's point value, so yes, negative scores are possible!
4. In multiplayer mode, the next player can attempt to steal after an incorrect answer. A successful steal awards points; an unsuccessful steal costs nothing.
5. Continue until all questions have been used. The player with the highest score wins, and ties are supported.

Questions are removed from the board when selected, so no repeats. Enter `Q` or `q` at the category or point value prompt to end the game early and display the current scores.

### Categories

| Category | Available Point Values |
| --- | --- |
| Science | 100, 200, 300, 400, 500 |
| History | 100, 200, 300, 400, 500 |
| Geography | 100, 200, 300, 400, 500 |
| Technology | 100, 200, 300, 400, 500 |
| Entertainment | 100, 200, 300, 400, 500 |

<!-- Add a gameplay screenshot here once it is in the repository:
![Game Board](screenshots/game_board.png)
-->

## Project Structure

```text
src/
├── app/          # Application entry point (Driver)
├── controller/   # Game flow and coordination
├── data/         # Question source and hardcoded question bank
├── model/        # Players, categories, questions, scoring, and game rules
└── view/         # Console input and output
```

JUnit tests are located in the `model` and `data` packages. Each package also includes a `package-info.java` file describing its purpose.

## Under the Hood

### Model-View-Controller (MVC)

I used MVC to separate the game rules, the console interface, and the flow of gameplay. `GameModel` handles game state and scoring, `ConsoleView` handles what the players see and enter, and `GameController` connects the two.

This keeps the driver nice and simple:

```java
QuestionSource source = new HardcodedQuestionSource();
ConsoleView view = new ConsoleView();
GameController controller = new GameController(view, source);

controller.startGame();
```

### Simple Factory Pattern

Rather than creating each question type directly throughout the question bank, I used `QuestionFactory` to handle question creation. `TF` creates a true/false question and `SA` creates a short-answer question.

```java
science.addQuestion(QuestionFactory.create("TF", "The Sun is a star.", "true", 100));
science.addQuestion(QuestionFactory.create("SA", "What is the chemical symbol for gold?", "Au", 300));
```

Both question types extend the abstract `Question` class and implement their own version of `checkAnswer()`. The model can check either type of question without needing to know which subclass it is working with.

### Question Storage

A `TreeMap<Integer, Question>` stores questions by their point values and keeps those values sorted. When a player selects a question, it is removed from the category.

```java
public Question takeQuestion(int value) {
    return questions.remove(value);
}
```

### Answer Checking and Input Validation

True/false questions accept `true`, `false`, `t`, or `f`, regardless of capitalization. Short answers ignore capitalization and leading or trailing spaces, but spelling still matters.

```java
@Override
public boolean checkAnswer(String response) {
    if (response == null) {
        return false;
    }

    return response.trim().equalsIgnoreCase(getAnswer().trim());
}
```

The console also uses `try/catch` to handle invalid numeric input without crashing the game.

## SOLID Design Principles

| Principle | How It Is Used |
| --- | --- |
| Single Responsibility | `Player` manages player information and scores rather than game flow or user input. |
| Open/Closed | New question subclasses can define their own answer-checking behavior without changing the model's scoring methods. |
| Liskov Substitution | `TrueFalseQuestion` and `ShortAnswerQuestion` can both be used wherever the model expects a `Question`. |
| Interface Segregation | `QuestionSource` provides one focused method for loading categories. |
| Dependency Inversion | `GameController` depends on the `QuestionSource` interface, not a specific question bank implementation. |

The project also includes separate SOLID concept map and UML class diagram deliverables for the course.

## Testing

45 JUnit 4 tests across seven test classes covering player scoring, question creation, answer checking, category management, question loading, turn rotation, stealing, and winner determination.

To run the tests in Eclipse, right-click the project and select **Run As → JUnit Test**.

Console gameplay was also manually tested for single-player and multiplayer functionality, invalid selections, and early quitting.

<!-- Add a screenshot of your final JUnit results once it is in the repository:
![Unit Test Results](screenshots/unit_test_results.png)
-->

## What's Next

- [ ] Expand the question bank with more categories and questions
- [ ] Let players choose which five categories they want to play
- [ ] Randomize questions for better replayability
- [ ] Support alternate spellings and equivalent short answers
- [ ] Load questions from an external file instead of hardcoding them
- [ ] Develop a more visual, Jeopardy-style game board with a GUI

## References

The project's separate references document lists the Java documentation and other resources consulted during development.

