package Model;

public class Bain extends GameObject implements PointStat {

	
	public boolean isObstacle() {
		return true;
	}
	 
	public Bain(int X, int Y, int color) {
		super(X, Y, color);
        this.color=color;
	}
	
	public void up(Player player) {
		player.laver();
	}
}