package Model;

public class Ordi extends GameObject implements PointStat {
	private int argent;
	
	public Ordi(int x,int y) {
		super(x,y,9);
		argent=10;
	}
	
	public void up(Player p) {
		p.setArgent(argent);
	}
	
    public boolean isObstacle() {
        return true;
    }

}
