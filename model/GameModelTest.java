package model;

import java.util.ArrayList;
import java.util.List;

import org.junit.Test;
import static org.junit.Assert.*;

public class GameModelTest {

	private GameModel makeModel(int playerCount) {
		List<Player> players = new ArrayList<Player>();
		for (int i = 1; i <= playerCount; i++) {
			players.add(new Player("P" + i));
		}
		Category science = new Category("Science");
		science.addQuestion(new TrueFalseQuestion("The sun is a star", "true", 100));
		science.addQuestion(new TrueFalseQuestion("Sound is faster than light", "false", 200));
		List<Category> categories = new ArrayList<Category>();
		categories.add(science);
		return new GameModel(players, categories);
	}

	@Test
	public void firstPlayerGoesFirst() {
		assertEquals("P1", makeModel(3).getCurrentPlayer().getName());
	}

	@Test
	public void advanceTurnMovesToNextPlayer() {
		GameModel m = makeModel(3);
		m.advanceTurn();
		assertEquals("P2", m.getCurrentPlayer().getName());
	}

	@Test
	public void advanceTurnWrapsAround() {
		GameModel m = makeModel(2);
		m.advanceTurn();
		m.advanceTurn();
		assertEquals("P1", m.getCurrentPlayer().getName());
	}

	@Test
	public void correctAnswerAddsPoints() {
		GameModel m = makeModel(2);
		Question q = m.pickQuestion(0, 100);
		assertTrue(m.submitAnswer(q, "true"));
		assertEquals(100, m.getCurrentPlayer().getScore());
	}

	@Test
	public void wrongAnswerSubtractsPoints() {
		GameModel m = makeModel(2);
		Question q = m.pickQuestion(0, 100);
		assertFalse(m.submitAnswer(q, "false"));
		assertEquals(-100, m.getCurrentPlayer().getScore());
	}

	@Test
	public void correctStealAddsPointsToNextPlayer() {
		GameModel m = makeModel(2);
		Question q = m.pickQuestion(0, 100);
		assertTrue(m.submitSteal(q, "true"));
		assertEquals(100, m.getNextPlayer().getScore());
		assertEquals(0, m.getCurrentPlayer().getScore());
	}

	@Test
	public void wrongStealCostsNothing() {
		GameModel m = makeModel(2);
		Question q = m.pickQuestion(0, 100);
		assertFalse(m.submitSteal(q, "false"));
		assertEquals(0, m.getNextPlayer().getScore());
	}

	@Test
	public void onePlayerCannotSteal() {
		assertFalse(makeModel(1).canSteal());
		assertTrue(makeModel(2).canSteal());
	}

	@Test
	public void pickedQuestionCannotBePickedAgain() {
		GameModel m = makeModel(2);
		assertNotNull(m.pickQuestion(0, 100));
		assertNull(m.pickQuestion(0, 100));
	}

	@Test
	public void invalidPickReturnsNull() {
		GameModel m = makeModel(2);
		assertNull(m.pickQuestion(5, 100));
		assertNull(m.pickQuestion(0, 999));
	}

	@Test
	public void gameIsOverWhenEveryQuestionIsTaken() {
		GameModel m = makeModel(2);
		assertFalse(m.isGameOver());
		m.pickQuestion(0, 100);
		m.pickQuestion(0, 200);
		assertTrue(m.isGameOver());
	}

	@Test
	public void tiedPlayersAreAllWinners() {
		GameModel m = makeModel(2);
		assertEquals(2, m.getWinners().size());
	}

	@Test
	public void highestScoreWins() {
		GameModel m = makeModel(2);
		m.getCurrentPlayer().adjustScore(300);
		List<Player> winners = m.getWinners();
		assertEquals(1, winners.size());
		assertEquals("P1", winners.get(0).getName());
	}

	@Test(expected = IllegalArgumentException.class)
	public void fivePlayersIsRejected() {
		makeModel(5);
	}

	@Test(expected = IllegalArgumentException.class)
	public void zeroPlayersIsRejected() {
		makeModel(0);
	}
}