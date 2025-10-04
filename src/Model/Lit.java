package Model;

public class Lit extends GameObject implements PointStat  {

	
	public boolean isObstacle() {
		return true;
	}
	 
	public Lit(int X, int Y, int color) {
		super(X, Y, color);
        this.color=color;
	}
	
	public void up(Player player) {
		player.sleep();
	}	
}