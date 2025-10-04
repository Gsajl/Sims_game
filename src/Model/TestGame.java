package Model;
import static org.junit.Assert.*;

import java.util.ArrayList;

import org.junit.Test;
import Model.Player;

public class TestGame {

	@Test
	public void test() {
		Player p=new Player(5,7,11);
		assertEquals(5,p.getPosX());
		assertEquals(7,p.getPosY());
		assertEquals(11,p.getColor());
		Cat a=new Cat(9,3,7);
		assertEquals(9,a.getPosX());
		assertEquals(3,a.getPosY());
		assertEquals(7,a.getColor());
		ArrayList<Player> players = new ArrayList<Player>();
        players.add(p);
        Player enfant = new Player(8, 12, 3);
        players.add(enfant);
        Player baby = new Player(6,12 , 4);
        players.add(baby);
        assertEquals(players.get(0),p);
        assertEquals(players.get(1),enfant);
        assertEquals(players.get(2),baby);
	}

}
