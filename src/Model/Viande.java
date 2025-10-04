package Model;

public class Viande extends Food {
	
	public Viande(int x,int y, int color) {
		super(x,y,color);
	    vessie=10;
     	faim=50;
     	argent=20;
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
