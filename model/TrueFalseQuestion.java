package model;

/**
 * Represents a {@link Question} whose answer is either {@code true} or
 * {@code false}.
 */
public class TrueFalseQuestion extends Question {

	/**
	 * Constructs a true or false question with the specified statement, correct
	 * answer, and point value.
	 * 
	 * @param text       the question to judge
	 * @param answer     {@code "true"} or {@code "false"}
	 * @param pointValue points the question is worth
	 */
	public TrueFalseQuestion(String text, String answer, int pointValue) {
		super(text, answer, pointValue);
	}

	/**
	 * Accepts {@code "t"}/{@code "true"} and {@code "f"}/{@code "false"} in any
	 * case, ignoring extra spaces. Anything else counts as wrong.
	 */
	@Override
	public boolean checkAnswer(String response) {
		if (response == null) {
			return false;
		}
		String r = response.trim().toLowerCase();
		if (r.equals("t")) {
			r = "true";
		} else if (r.equals("f")) {
			r = "false";
		}
		return r.equals(getAnswer().trim().toLowerCase());
	}
}