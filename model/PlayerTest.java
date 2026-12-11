package model;

import org.junit.Test;
import static org.junit.Assert.*;

public class PlayerTest {

	@Test
	public void newPlayerStartsWithZeroScore() {
		Player p = new Player("Alex");
		assertEquals(0, p.getScore());
	}

	@Test
	public void getNameReturnsName() {
		Player p = new Player("Alex");
		assertEquals("Alex", p.getName());
	}

	@Test
	public void adjustScoreAddsPoints() {
		Player p = new Player("Alex");
		p.adjustScore(100);
		assertEquals(100, p.getScore());
	}

	@Test
	public void adjustScoreCanSubtractPoints() {
		Player p = new Player("Alex");
		p.adjustScore(200);
		p.adjustScore(-50);
		assertEquals(150, p.getScore());
	}
}