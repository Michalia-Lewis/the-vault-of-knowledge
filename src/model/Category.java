package model;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/**
 * Represents a category containing a collection of trivia questions. Each
 * question is stored by its point value (100, 200, 300, 400, or 500). Questions
 * are removed from the category after they have been asked to prevent players
 * from selecting the same question more than once.
 */
public class Category {

	/** The name of the category. */
	private String name;

	/** The available questions mapped to their point values. */
	private Map<Integer, Question> questions;

	/**
	 * Creates an empty category.
	 * 
	 * @param name the category title, e.g. "Science"
	 */
	public Category(String name) {
		this.name = name;
		this.questions = new TreeMap<Integer, Question>();
	}

	/**
	 * Returns the category's name.
	 * 
	 * @return the category's name
	 */
	public String getName() {
		return name;
	}

	/**
	 * Adds a question, filed under its point value. If a question with the same
	 * value is already here, it is replaced.
	 * 
	 * @param q the question to add
	 */
	public void addQuestion(Question q) {
		questions.put(q.getPointValue(), q);
	}

	/**
	 * Returns the available point values in ascending order.
	 *
	 * @return a list of point values that are still available
	 */
	public List<Integer> getAvailableValues() {
		return new ArrayList<Integer>(questions.keySet());
	}

	/**
	 * Checks whether a question is still available at a point value.
	 *
	 * @param value the point value to look for
	 * @return {@code true} if the question is available, otherwise {@code false}
	 */
	public boolean hasValue(int value) {
		return questions.containsKey(value);
	}

	/**
	 * Removes and returns the question at a point value, so it can't be asked
	 * twice.
	 *
	 * @param value the point value the player chose
	 * @return the question, or {@code null} if there isn't one at that value
	 */
	public Question takeQuestion(int value) {
		return questions.remove(value);
	}

	/**
	 * Checks whether all questions in the category have been taken.
	 *
	 * @return {@code true} if the category is empty, otherwise {@code false}
	 */
	public boolean isEmpty() {
		return questions.isEmpty();
	}
}