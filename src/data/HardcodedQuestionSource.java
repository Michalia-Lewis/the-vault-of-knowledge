package data;

import java.util.ArrayList;
import java.util.List;

import model.Category;
import model.QuestionFactory;

/**
 * Supplies a fixed set of true/false and short-answer questions written
 * directly in code. Uses {@link QuestionFactory} to create each question.
 */
public class HardcodedQuestionSource implements QuestionSource {

	/**
	 * Creates a hardcoded question source.
	 */
	public HardcodedQuestionSource() {
	}

	/**
	 * Builds five categories with five questions each. Questions range from 100 to
	 * 500 points.
	 *
	 * @return a fresh list of categories
	 */
	@Override
	public List<Category> loadCategories() {

		Category science = new Category("Science");

		science.addQuestion(QuestionFactory.create("TF", "The Sun is a star.", "true", 100));

		science.addQuestion(QuestionFactory.create("TF", "Sound travels faster than light in air.", "false", 200));

		science.addQuestion(QuestionFactory.create("SA", "What is the chemical symbol for gold?", "Au", 300));

		science.addQuestion(QuestionFactory.create("SA",
				"What process allows plants to convert light energy into chemical energy?", "Photosynthesis", 400));

		science.addQuestion(QuestionFactory.create("SA", "What element has the atomic number 26?", "Iron", 500));

		Category history = new Category("History");

		history.addQuestion(QuestionFactory.create("TF", "World War II ended in 1945.", "true", 100));

		history.addQuestion(QuestionFactory.create("TF", "Abraham Lincoln was the first US president.", "false", 200));

		history.addQuestion(QuestionFactory.create("SA", "In what year did the Berlin Wall fall?", "1989", 300));

		history.addQuestion(QuestionFactory.create("SA",
				"Which country gifted the Statue of Liberty to the United States?", "France", 400));

		history.addQuestion(
				QuestionFactory.create("SA", "In what year was the Magna Carta first issued?", "1215", 500));

		Category geography = new Category("Geography");

		geography.addQuestion(QuestionFactory.create("TF", "Japan is an island nation.", "true", 100));

		geography
				.addQuestion(QuestionFactory.create("SA", "What is the largest ocean on Earth?", "Pacific Ocean", 200));

		geography.addQuestion(
				QuestionFactory.create("TF", "Africa is the largest continent by land area.", "false", 300));

		geography.addQuestion(QuestionFactory.create("SA", "What is the capital of Canada?", "Ottawa", 400));

		geography.addQuestion(QuestionFactory.create("SA", "What is the smallest country in the world by land area?",
				"Vatican City", 500));

		Category technology = new Category("Technology");

		technology.addQuestion(QuestionFactory.create("TF", "A keyboard is an input device.", "true", 100));

		technology.addQuestion(QuestionFactory.create("TF",
				"RAM permanently stores data after a computer is turned off.", "false", 200));

		technology
				.addQuestion(QuestionFactory.create("SA", "What does CPU stand for?", "Central Processing Unit", 300));

		technology.addQuestion(QuestionFactory.create("SA", "What does the S in HTTPS stand for?", "Secure", 400));

		technology.addQuestion(QuestionFactory.create("SA",
				"What number does the binary value 1010 represent in decimal?", "10", 500));

		Category entertainment = new Category("Entertainment");

		entertainment
				.addQuestion(QuestionFactory.create("TF", "Mario is a Nintendo video game character.", "true", 100));

		entertainment.addQuestion(
				QuestionFactory.create("SA", "What is the name of the cowboy toy in Toy Story?", "Woody", 200));

		entertainment.addQuestion(QuestionFactory.create("TF", "Spirited Away was produced by Pixar.", "false", 300));

		entertainment.addQuestion(QuestionFactory.create("SA",
				"What is the name of the fictional kingdom in Disney's Frozen?", "Arendelle", 400));

		entertainment.addQuestion(QuestionFactory.create("SA",
				"Which Japanese animation studio produced My Neighbor Totoro?", "Studio Ghibli", 500));

		List<Category> categories = new ArrayList<Category>();

		categories.add(science);
		categories.add(history);
		categories.add(geography);
		categories.add(technology);
		categories.add(entertainment);

		return categories;
	}
}
