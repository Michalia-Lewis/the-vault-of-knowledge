package model;

/**
 * Represents one player in the trivia game and tracks their score. Part of the
 * model layer: it holds data only and does no printing or input.
 */
public class Player {

	/** The player's display name. */
	private String name;

	/** The player's current score. */
	private int score;

	/**
	 * Creates a player with a starting score of 0.
	 * 
	 * @param name the player's display name
	 */
	public Player(String name) {
		this.name = name;
		this.score = 0;
	}

	/**
	 * Returns the name the player(s) entered at the start of the game.
	 * 
	 * @return the player's name
	 */
	public String getName() {
		return name;
	}

	/**
	 * Returns the player's current score.
	 * 
	 * @return the player's current score
	 */
	public int getScore() {
		return score;
	}

	/**
	 * Adds points to the score. Pass a negative number to subtract.
	 * 
	 * @param points the amount to add (or subtract)
	 */
	public void adjustScore(int points) {
		score += points;
	}

	/**
	 * Returns the player's name and score.
	 *
	 * @return the player's information formatted as {@code name: score points}
	 */
	@Override
	public String toString() {
		return name + ": " + score + " points";
	}

}
