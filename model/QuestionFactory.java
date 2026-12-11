package model;

/**
 * Simple factory that builds the requested type of question. Centralizes the
 * creation of {@link TrueFalseQuestion} and {@link ShortAnswerQuestion} objects
 * so other classes don't need to instantiate specific question subclasses
 * directly.
 */
public class QuestionFactory {

	/**
	 * Prevents instantiation of the factory class.
	 */
	private QuestionFactory() {
	}

	/**
	 * Creates a question of the requested type.
	 * 
	 * @param type   the type code, {@code "TF"} or {@code "SA"} (any
	 *               capitalization)
	 * @param text   the question shown to players
	 * @param answer the correct answer
	 * @param value  the point value of the question
	 * @return a new {@link Question} of the matching subclass
	 * @throws IllegalArgumentException if {@code type} is {@code null} or is
	 *                                  neither {@code "TF"} nor {@code "SA"}
	 */
	public static Question create(String type, String text, String answer, int value) {
		if (type == null) {
			throw new IllegalArgumentException("Question type is missing");
		}
		String code = type.trim().toUpperCase();
		if (code.equals("TF")) {
			return new TrueFalseQuestion(text, answer, value);
		}
		if (code.equals("SA")) {
			return new ShortAnswerQuestion(text, answer, value);
		}
		throw new IllegalArgumentException("Unknown question type: " + type);
	}
}
