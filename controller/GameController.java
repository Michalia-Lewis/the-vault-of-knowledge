
package controller;

import java.util.ArrayList;
import java.util.List;

import data.QuestionSource;
import model.GameModel;
import model.Player;
import model.Question;
import view.ConsoleView;

/**
 * Controls the flow of The Vault of Knowledge. Coordinates communication
 * between the {@link GameModel}, {@link QuestionSource}, and
 * {@link ConsoleView}.
 */
public class GameController {

	/** The model responsible for game rules and state. */
	private GameModel model;

	/** The view responsible for player input and output. */
	private ConsoleView view;

	/** The source of trivia categories and questions. */
	private QuestionSource source;

	/** Indicates whether a player has requested to quit. */
	private boolean quitRequested = false;

	/**
	 * Creates a controller with a view and question source.
	 *
	 * @param view   the console view used for input and output
	 * @param source the source of categories and questions
	 */
	public GameController(ConsoleView view, QuestionSource source) {
		this.view = view;
		this.source = source;
	}

	/**
	 * Initializes the game, runs each turn until all questions have been answered
	 * or the player quits, and displays the results.
	 */
	public void startGame() {
		view.displayWelcome();

		List<Player> players = createPlayers();

		model = new GameModel(players, source.loadCategories());

		while (!model.isGameOver() && !quitRequested) {
			playTurn();
		}

		view.displayScores(model.getPlayers());

		if (quitRequested) {
			view.displayMessage("Game ended early. Thank you for playing!");
		} else {
			view.displayWinners(model.getWinners());
		}

		view.close();
	}

	/**
	 * Collects the number of players and their names. A game must contain between
	 * one and four players.
	 *
	 * @return the list of players participating in the game
	 */
	private List<Player> createPlayers() {
		List<Player> players = new ArrayList<Player>();

		int count = view.readInt("How many players (1-4)? ");

		while (count < 1 || count > 4) {
			view.displayMessage("Please choose between 1 and 4 players.");
			count = view.readInt("How many players (1-4)? ");
		}

		for (int i = 0; i < count; i++) {
			String name = view.readText("Enter player " + (i + 1) + "'s name: ");

			while (name.isEmpty()) {
				view.displayMessage("Player names cannot be empty.");
				name = view.readText("Enter a name: ");
			}

			players.add(new Player(name));
		}

		return players;
	}

	/**
	 * Plays one turn for the current player: question selection, answering,
	 * scoring, an optional steal, and advancing to the next player.
	 */
	private void playTurn() {
		Player currentPlayer = model.getCurrentPlayer();

		view.displayScores(model.getPlayers());
		view.displayBoard(model.getCategories());

		view.displayMessage(currentPlayer.getName() + "'s turn!");

		Question question = selectQuestion();

		if (quitRequested) {
			return;
		}

		view.displayQuestion(question);

		String response = readAnswer(currentPlayer);

		boolean correct = model.submitAnswer(question, response);

		if (correct) {
			view.displayMessage("Correct! You earned " + question.getPointValue() + " points.");
		} else {
			view.displayMessage("Incorrect! You lost " + question.getPointValue() + " points.");

			if (model.canSteal()) {
				offerSteal(question);
			}

			view.displayMessage("The correct answer was: " + question.getAnswer());
		}

		model.advanceTurn();
	}

	/**
	 * Prompts the player to select an available question. Repeats the prompts until
	 * a valid selection is made or the player chooses to quit.
	 *
	 * @return the selected question, or {@code null} if the player quits
	 */
	private Question selectQuestion() {
		while (true) {
			int category = view.readInt("Select a category number (or Q to quit): ");

			if (category == -1) {
				quitRequested = true;
				return null;
			}

			int value = view.readInt("Select a point value (or Q to quit): ");

			if (value == -1) {
				quitRequested = true;
				return null;
			}

			if (model.isValidPick(category - 1, value)) {
				return model.pickQuestion(category - 1, value);
			}

			view.displayMessage("That question is not available. Try again.");
		}
	}

	/**
	 * Offers the next player an opportunity to steal a question. A correct steal
	 * earns points, while an incorrect steal does not deduct points.
	 *
	 * @param question the question available to steal
	 */
	private void offerSteal(Question question) {
		Player nextPlayer = model.getNextPlayer();

		String choice = view.readText(nextPlayer.getName() + ", would you like to steal? (y/n): ");

		while (!choice.equalsIgnoreCase("y") && !choice.equalsIgnoreCase("n")) {

			view.displayMessage("Please enter y or n.");
			choice = view.readText("Would you like to steal? (y/n): ");
		}

		if (choice.equalsIgnoreCase("y")) {
			view.displayQuestion(question);

			String response = readAnswer(nextPlayer);

			if (model.submitSteal(question, response)) {
				view.displayMessage("Successful steal! You earned " + question.getPointValue() + " points.");
			} else {
				view.displayMessage("Unsuccessful steal. No points lost.");
			}
		} else {
			view.displayMessage("Steal declined.");
		}
	}

	/**
	 * Collects a non-empty answer from a player.
	 *
	 * @param player the player answering the question
	 * @return the player's response
	 */
	private String readAnswer(Player player) {
		String response = view.readText(player.getName() + ", your answer: ");

		while (response.isEmpty()) {
			view.displayMessage("Please enter an answer.");
			response = view.readText("Your answer: ");
		}

		return response;
	}

}
