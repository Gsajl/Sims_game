package Model;

public class Fruit extends Food {
	
	public Fruit(int x,int y, int color) {
		super(x,y,color);
	    vessie=10;
     	faim=10;
     	argent=10;
	}
	
	public int getFaim() {
		return faim;
	}
	
	public int getVessie() {
		return vessie;
	}
	
	public double getArgent() {
		return argent;
	}

}
