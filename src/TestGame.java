import static org.junit.Assert.*;
import org.junit.Test;
import Model.Player;

public class Testplayer {

	@Test
	public void test() {
		Player p=new Player(5,7,11);
		assertEquals(5,p.getPosX());
		assertEquals(7,p.getPosY());
		assertEquals(11,p.getColor());
	}

}
