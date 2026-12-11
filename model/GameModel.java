package model;

import java.util.ArrayList;
import java.util.List;

/**
 * The rules for the trivia game: tracks the players, the categories, whose turn
 * it is, and the score.
 * 
 * <p>
 * Scoring: a correct answer earns the question's points, a wrong answer loses
 * them. After a wrong answer, the next player may try to steal: a correct steal
 * earns the points, a wrong answer during a steal costs nothing.
 */
public class GameModel {

	/** The players participating in the game, in turn order. */
	private List<Player> players;

	/** The categories available during the game. */
	private List<Category> categories;

	/** The index of the player whose turn it is. */
	private int currentIndex;

	/**
	 * Constructs a game with the specified players and categories. Players take
	 * turns in the order in which their names are provided.
	 * 
	 * @param players    the 1-4 players, in turn order
	 * @param categories the categories to play through
	 * @throws IllegalArgumentException if {@code players} is null or does not
	 *                                  contain 1 to 4 players
	 */
	public GameModel(List<Player> players, List<Category> categories) {
		if (players == null || players.size() < 1 || players.size() > 4) {
			throw new IllegalArgumentException("A game needs 1 to 4 players");
		}
		this.players = players;
		this.categories = categories;
		this.currentIndex = 0;
	}

	/**
	 * Returns the current player who is selecting a category and point value.
	 * 
	 * @return the player whose turn it is
	 */
	public Player getCurrentPlayer() {
		return players.get(currentIndex);
	}

	/**
	 * Returns the next player in the rotation. In multiplayer mode (2 to 4
	 * players), the rotation is determined by the order in which the players' names
	 * were entered
	 * 
	 * @return the player after the current one (the same player if there is only
	 *         one)
	 */
	public Player getNextPlayer() {
		return players.get((currentIndex + 1) % players.size());
	}

	/**
	 * Returns all players playing the game.
	 * 
	 * @return all players
	 */
	public List<Player> getPlayers() {
		return players;
	}

	/**
	 * Returns all available categories in the question bank.
	 * 
	 * @return all categories (categories are numbered from 0)
	 */
	public List<Category> getCategories() {
		return categories;
	}

	/**
	 * Returns true if there is another play who could steal the question missed by
	 * the previous player.
	 * 
	 * @return {@code true} if there is another player who could steal
	 */
	public boolean canSteal() {
		return players.size() > 1;
	}

	/**
	 * Checks whether a category number and point value can be picked.
	 * 
	 * @param categoryIndex the category number (0 is the first)
	 * @param value         the point value
	 * @return {@code true} if that category exists and still has that question
	 */
	public boolean isValidPick(int categoryIndex, int value) {
		if (categoryIndex < 0 || categoryIndex >= categories.size()) {
			return false;
		}
		return categories.get(categoryIndex).hasValue(value);
	}

	/**
	 * Removes and returns the chosen question so it can't be asked again.
	 * 
	 * @param categoryIndex the category number (0 is the first)
	 * @param value         the point value
	 * @return the question, or {@code null} if the pick is not valid
	 */
	public Question pickQuestion(int categoryIndex, int value) {
		if (!isValidPick(categoryIndex, value)) {
			return null;
		}
		return categories.get(categoryIndex).takeQuestion(value);
	}

	/**
	 * Scores the current player's answer: points added if correct, subtracted if
	 * wrong.
	 * 
	 * @param q        the question that was asked
	 * @param response what the player typed
	 * @return {@code true} if the answer was correct
	 */
	public boolean submitAnswer(Question q, String response) {
		boolean correct = q.checkAnswer(response);
		if (correct) {
			getCurrentPlayer().adjustScore(q.getPointValue());
		} else {
			getCurrentPlayer().adjustScore(-q.getPointValue());
		}
		return correct;
	}

	/**
	 * Scores a steal attempt by the next player: points added if correct, nothing
	 * happens if wrong.
	 * 
	 * @param q        the question that was asked
	 * @param response what the stealing player typed
	 * @return {@code true} if the steal was correct
	 */
	public boolean submitSteal(Question q, String response) {
		boolean correct = q.checkAnswer(response);
		if (correct) {
			getNextPlayer().adjustScore(q.getPointValue());
		}
		return correct;
	}

	/** Moves the turn to the next player, wrapping back to the first. */
	public void advanceTurn() {
		currentIndex = (currentIndex + 1) % players.size();
	}

	/**
	 * Returns true when every question in all categories have been answered.
	 * 
	 * @return {@code true} when every category has no questions left
	 */
	public boolean isGameOver() {
		for (Category c : categories) {
			if (!c.isEmpty()) {
				return false;
			}
		}
		return true;
	}

	/**
	 * Finds the highest score and returns everyone who has it.
	 * 
	 * @return the winner, or several players if they tie
	 */
	public List<Player> getWinners() {
		int best = players.get(0).getScore();
		for (Player p : players) {
			if (p.getScore() > best) {
				best = p.getScore();
			}
		}
		List<Player> winners = new ArrayList<Player>();
		for (Player p : players) {
			if (p.getScore() == best) {
				winners.add(p);
			}
		}
		return winners;
	}
}
