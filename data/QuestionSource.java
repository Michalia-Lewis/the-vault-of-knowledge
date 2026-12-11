package data;

import java.util.List;

import model.Category;

/**
 * Anything that can supply the game's categories and questions.
 */
public interface QuestionSource {

	/**
	 * Builds the categories for a new game. Each call returns fresh categories,
	 * because playing the game removes questions from them.
	 * 
	 * @return the list of categories, each filled with questions
	 */
	List<Category> loadCategories();
}
