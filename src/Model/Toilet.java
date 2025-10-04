package Model;

public class Toilet extends GameObject implements PointStat {
	
	public boolean isObstacle() {
		return true;
	}
	 
	public Toilet(int X, int Y, int color) {
		super(X, Y, color);
        this.color = color;
	}
	
	public void up(Player player) {
		player.setVessie();
	}	
}