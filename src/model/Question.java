package model;

/**
 * Base class for all trivia questions. Holds the shared data (text, answer,
 * point value) and leaves answer-checking to subclasses. Part of the model
 * layer: no printing or input here.
 */
public abstract class Question {

	/** The question shown to players. */
	private String text;

	/** The correct answer to the question. */
	private String answer;

	/** The number of points the question is worth. */
	private int pointValue;

	/**
	 * Constructs a question with the specified question text, correct answer, and
	 * point value.
	 * 
	 * @param text       the question shown to players
	 * @param answer     the correct answer
	 * @param pointValue points the question is worth (e.g. 100, 200, 300)
	 */
	public Question(String text, String answer, int pointValue) {
		this.text = text;
		this.answer = answer;
		this.pointValue = pointValue;
	}

	/**
	 * Returns the question text.
	 *
	 * @return the question text
	 */
	public String getText() {
		return text;
	}

	/**
	 * Returns the correct answer.
	 *
	 * @return the correct answer to the question
	 */
	public String getAnswer() {
		return answer;
	}

	/**
	 * Returns the number of points this question is worth.
	 * 
	 * @return the number of points this question is worth
	 */
	public int getPointValue() {
		return pointValue;
	}

	/**
	 * Checks whether the player's answer is correct.
	 *
	 * @param response the player's answer
	 * @return {@code true} if the response is correct, otherwise {@code false}
	 */
	public abstract boolean checkAnswer(String response);

}
