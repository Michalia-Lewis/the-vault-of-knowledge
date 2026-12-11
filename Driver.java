package app;

import controller.GameController;
import data.HardcodedQuestionSource;
import data.QuestionSource;
import view.ConsoleView;

/**
 * Entry point for The Vault of Knowledge. Initializes the
 * {@link QuestionSource}, {@link ConsoleView}, and {@link GameController}
 * before starting the game.
 */
public class Driver {

	/**
	 * Prevents instantiation of the driver class.
	 */
	private Driver() {
	}

	/**
	 * Creates the objects needed to run the game and starts the game through the
	 * controller.
	 *
	 * @param args command-line arguments (not used)
	 */
	public static void main(String[] args) {
		QuestionSource source = new HardcodedQuestionSource();
		ConsoleView view = new ConsoleView();
		GameController controller = new GameController(view, source);

		controller.startGame();
	}
}
