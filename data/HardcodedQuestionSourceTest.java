package data;

import java.util.List;

import org.junit.Test;
import static org.junit.Assert.*;

import model.Category;

public class HardcodedQuestionSourceTest {

	/**
	 * Tests that exactly five categories are loaded.
	 */
	@Test
	public void loadsFiveCategories() {
		QuestionSource source = new HardcodedQuestionSource();
		assertEquals(5, source.loadCategories().size());
	}

	@Test
	public void everyCategoryHasQuestions() {
		QuestionSource source = new HardcodedQuestionSource();
		for (Category c : source.loadCategories()) {
			assertFalse(c.getName() + " should not be empty", c.isEmpty());
		}
	}

	@Test
	public void everyCategoryOffersTheSameValues() {
		QuestionSource source = new HardcodedQuestionSource();
		for (Category c : source.loadCategories()) {
			assertEquals(java.util.Arrays.asList(100, 200, 300, 400, 500), c.getAvailableValues());
		}
	}

	@Test
	public void eachLoadReturnsFreshCategories() {
		QuestionSource source = new HardcodedQuestionSource();
		List<Category> first = source.loadCategories();
		first.get(0).takeQuestion(100);

		List<Category> second = source.loadCategories();
		assertTrue(second.get(0).hasValue(100));
	}
}
