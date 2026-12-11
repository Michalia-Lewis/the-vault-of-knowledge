
package model;

import org.junit.Test;
import static org.junit.Assert.*;

public class ShortAnswerQuestionTest {

	@Test
	public void acceptsCorrectAnswer() {
		Question q = new ShortAnswerQuestion("What is the capital of Japan?", "Tokyo", 100);
		assertTrue(q.checkAnswer("Tokyo"));
	}

	@Test
	public void rejectsWrongAnswer() {
		Question q = new ShortAnswerQuestion("What is the capital of Japan?", "Tokyo", 100);
		assertFalse(q.checkAnswer("Kyoto"));
	}

	@Test
	public void ignoresCaseAndExtraSpaces() {
		Question q = new ShortAnswerQuestion("What is the capital of Japan?", "Tokyo", 100);
		assertTrue(q.checkAnswer("  TOKYO  "));
	}

	@Test
	public void rejectsEmptyAndNullAnswers() {
		Question q = new ShortAnswerQuestion("What is the capital of Japan?", "Tokyo", 100);
		assertFalse(q.checkAnswer(""));
		assertFalse(q.checkAnswer(null));
	}
}
