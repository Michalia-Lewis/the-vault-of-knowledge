package model;

/**
 * Represents a {@link Question} where the player types an answer. Answers are
 * checked without considering capitalization or leading and trailing
 * whitespace. Misspelled answers will be counted as incorrect.
 */
public class ShortAnswerQuestion extends Question {

	/**
	 * Constructs a short-answer question.
	 *
	 * @param text       the question shown to players
	 * @param answer     the correct answer
	 * @param pointValue points the question is worth
	 */
	public ShortAnswerQuestion(String text, String answer, int pointValue) {
		super(text, answer, pointValue);
	}

	/**
	 * Checks whether the player's response matches the correct answer, ignoring
	 * capitalization and leading and trailing whitespace.
	 *
	 * @param response the answer entered by the player
	 * @return {@code true} if the response is correct, otherwise {@code false}
	 */
	@Override
	public boolean checkAnswer(String response) {
		if (response == null) {
			return false;
		}

		return response.trim().equalsIgnoreCase(getAnswer().trim());
	}
}
