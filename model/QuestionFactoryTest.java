package model;

import org.junit.Test;
import static org.junit.Assert.*;

public class QuestionFactoryTest {

	@Test
	public void tfCodeCreatesTrueFalseQuestion() {
		Question q = QuestionFactory.create("TF", "The sun is a star", "true", 100);
		assertTrue(q instanceof TrueFalseQuestion);
	}

	@Test
	public void saCodeCreatesShortAnswerQuestion() {
		Question q = QuestionFactory.create("SA", "Name our star", "the sun", 200);
		assertTrue(q instanceof ShortAnswerQuestion);
	}

	@Test
	public void typeCodeIgnoresCaseAndSpaces() {
		Question q = QuestionFactory.create("  tf ", "The sun is a star", "true", 100);
		assertTrue(q instanceof TrueFalseQuestion);
	}

	@Test
	public void createdQuestionKeepsItsData() {
		Question q = QuestionFactory.create("TF", "The sun is a star", "true", 300);
		assertEquals("The sun is a star", q.getText());
		assertEquals("true", q.getAnswer());
		assertEquals(300, q.getPointValue());
	}

	@Test
	public void createdTrueFalseQuestionChecksAnswers() {
		Question q = QuestionFactory.create("TF", "The sun is a star", "true", 100);
		assertTrue(q.checkAnswer("t"));
		assertFalse(q.checkAnswer("f"));
	}

	@Test(expected = IllegalArgumentException.class)
	public void unknownTypeThrows() {
		QuestionFactory.create("XYZ", "Anything", "anything", 100);
	}

	@Test(expected = IllegalArgumentException.class)
	public void nullTypeThrows() {
		QuestionFactory.create(null, "Anything", "anything", 100);
	}
}
