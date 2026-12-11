package model;

import org.junit.Test;
import static org.junit.Assert.*;

public class TrueFalseQuestionTest {

	@Test
	public void acceptsTrueAndShortT() {
		Question q = new TrueFalseQuestion("The sun is a star", "true", 100);
		assertTrue(q.checkAnswer("true"));
		assertTrue(q.checkAnswer("T"));
	}

	@Test
	public void rejectsWrongAnswer() {
		Question q = new TrueFalseQuestion("The sun is a star", "true", 100);
		assertFalse(q.checkAnswer("false"));
		assertFalse(q.checkAnswer("F"));
	}

	@Test
	public void ignoresCaseAndExtraSpaces() {
		Question q = new TrueFalseQuestion("The sun is a star", "true", 100);
		assertTrue(q.checkAnswer("  TRUE  "));
	}

	@Test
	public void garbageInputIsWrong() {
		Question q = new TrueFalseQuestion("The sun is a star", "true", 100);
		assertFalse(q.checkAnswer("banana"));
		assertFalse(q.checkAnswer(""));
		assertFalse(q.checkAnswer(null));
	}

	@Test
	public void worksWhenAnswerIsFalse() {
		Question q = new TrueFalseQuestion("Sound is faster than light", "false", 200);
		assertTrue(q.checkAnswer("f"));
		assertFalse(q.checkAnswer("t"));
	}

	@Test
	public void getPointValueReturnsValue() {
		Question q = new TrueFalseQuestion("The sun is a star", "true", 100);
		assertEquals(100, q.getPointValue());
	}
}
