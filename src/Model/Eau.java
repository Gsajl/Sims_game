package Model;


public class Eau extends Food {
	
	public Eau(int x,int y, int color) {
		super(x,y,color);
	    vessie=5;
     	faim=5;
     	argent=5;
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
