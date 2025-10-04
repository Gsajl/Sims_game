package Model;

public class Bird extends Animal {
	
	public Bird(int x,int y,int color){
		super(x,y,color);
		faim=100;
		hygiene=100;
		attention=100;
	}
	
    public void setFaim(int i) {
    	if (i<0 && faim<=0) {
    		System.out.println("votre oiseau a faim");
    	}
    else {
    	faim+=i;
    }
    }
    
    public void setHygiene(int i) {
    	if (i<0 && hygiene<=0) {
    		System.out.println("votre oiseau doit prendre un bain");
    	}
    	else {
        hygiene+=i;
    	}
    }
    
    public void laver() {
        hygiene=100;
    }
    
    
    public void setAttention(int i) {
    	if (i<0 && attention<=0) {
    		System.out.println("votre oiseau veut jouer");
    	}
    	else{
    	attention+=i;
    	}
    }


}
