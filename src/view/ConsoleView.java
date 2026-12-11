
package view;

import java.util.Scanner;
import java.util.List;

import model.Category;
import model.Player;
import model.Question;
import model.TrueFalseQuestion;

/**
 * Handles console input and output for The Vault of Knowledge. Displays the
 * game board, questions, scores, and results. Collects player input without
 * controlling game rules or scoring.
 */
public class ConsoleView {

	/** The scanner used to collect player input. */
	private Scanner scanner;

	/**
	 * Creates a console view with a {@link Scanner} for user input.
	 */
	public ConsoleView() {
		scanner = new Scanner(System.in);
	}

	/**
	 * Displays the game's welcome message and rules.
	 */
	public void displayWelcome() {
		System.out.println("==============================");
		System.out.println("    THE VAULT OF KNOWLEDGE");
		System.out.println("==============================");
		System.out.println("Welcome to the game!");
		System.out.println();
		System.out.println("Rules:");
		System.out.println("1. Select a category and point value.");
		System.out.println("2. Correct answers earn points.");
		System.out.println("3. Incorrect answers lose points.");
		System.out.println("4. The next player may steal after a wrong answer.");
		System.out.println("5. The highest score wins!");
		System.out.println("6. Enter Q during question selection to quit.");
		System.out.println();
	}

	/**
	 * Displays a message to the players.
	 *
	 * @param message the message to display
	 */
	public void displayMessage(String message) {
		System.out.println(message);
	}

	/**
	 * Reads an integer entered by the user. Repeats the prompt if the input is not
	 * a valid integer.
	 *
	 * @param prompt the message requesting input
	 * @return the integer entered by the user, or {@code -1} to quit
	 */
	public int readInt(String prompt) {
		while (true) {
			System.out.print(prompt);

			String input = scanner.nextLine();

			if (input.trim().equalsIgnoreCase("q")) {
				return -1;
			}

			try {
				return Integer.parseInt(input.trim());
			} catch (NumberFormatException e) {
				System.out.println("Please enter a valid number.");
			}
		}
	}

	/**
	 * Reads a line of text entered by the user.
	 *
	 * @param prompt the message requesting input
	 * @return the text entered by the user
	 */
	public String readText(String prompt) {
		System.out.print(prompt);
		return scanner.nextLine().trim();
	}

	/**
	 * Displays each category and its remaining point values.
	 *
	 * @param categories the categories in the game
	 */
	public void displayBoard(List<Category> categories) {
		System.out.println();
		System.out.println("========== GAME BOARD ==========");

		for (int i = 0; i < categories.size(); i++) {
			Category category = categories.get(i);

			System.out.print((i + 1) + ". " + category.getName() + ": ");

			if (category.isEmpty()) {
				System.out.println("Completed");
			} else {
				System.out.println(category.getAvailableValues());
			}
		}

		System.out.println("================================");
	}

	/**
	 * Displays the selected question and its point value.
	 *
	 * @param question the question selected by the player
	 */
	public void displayQuestion(Question question) {
		System.out.println();
		System.out.println("For " + question.getPointValue() + " points:");

		if (question instanceof TrueFalseQuestion) {
			System.out.println("True or False?");
		} else {
			System.out.println("Short Answer:");
		}

		System.out.println(question.getText());
	}

	/**
	 * Displays the current score of every player.
	 *
	 * @param players the players participating in the game
	 */
	public void displayScores(List<Player> players) {
		System.out.println();
		System.out.println("========== SCOREBOARD ==========");

		for (Player player : players) {
			System.out.println(player);
		}

		System.out.println("================================");
	}

	/**
	 * Displays the winner or multiple winners if there is a tie.
	 *
	 * @param winners the players with the highest score
	 */
	public void displayWinners(List<Player> winners) {
		System.out.println();
		System.out.println("========== GAME OVER ==========");

		if (winners.size() == 1) {
			System.out.println("Congratulations to the winner!");
		} else {
			System.out.println("It's a tie!");
		}

		for (Player player : winners) {
			System.out.println(player);
		}

		System.out.println("Thank you for playing!");
	}

	/**
	 * Closes the {@link Scanner} when the game is finished.
	 */
	public void close() {
		scanner.close();
	}
}
