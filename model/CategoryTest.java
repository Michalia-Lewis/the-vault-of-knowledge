package model;

import java.util.Arrays;

import org.junit.Test;
import static org.junit.Assert.*;

public class CategoryTest {

	@Test
	public void addedQuestionIsAvailable() {
		Category c = new Category("Science");
		c.addQuestion(new TrueFalseQuestion("The sun is a star", "true", 200));
		assertTrue(c.hasValue(200));
	}

	@Test
	public void availableValuesAreSorted() {
		Category c = new Category("Science");
		c.addQuestion(new TrueFalseQuestion("Q3", "true", 300));
		c.addQuestion(new TrueFalseQuestion("Q1", "true", 100));
		c.addQuestion(new TrueFalseQuestion("Q2", "true", 200));
		assertEquals(Arrays.asList(100, 200, 300), c.getAvailableValues());
	}

	@Test
	public void takeQuestionReturnsItAndRemovesIt() {
		Category c = new Category("Science");
		Question q = new TrueFalseQuestion("The sun is a star", "true", 200);
		c.addQuestion(q);
		assertSame(q, c.takeQuestion(200));
		assertFalse(c.hasValue(200));
		assertNull(c.takeQuestion(200));
	}

	@Test
	public void takeMissingQuestionReturnsNull() {
		Category c = new Category("Science");
		assertNull(c.takeQuestion(999));
	}

	@Test
	public void categoryIsEmptyAfterEverythingIsTaken() {
		Category c = new Category("Science");
		c.addQuestion(new TrueFalseQuestion("Q1", "true", 100));
		assertFalse(c.isEmpty());
		c.takeQuestion(100);
		assertTrue(c.isEmpty());
	}
}