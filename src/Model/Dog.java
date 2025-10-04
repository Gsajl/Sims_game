package Model;

public class Dog extends Animal {
	
	public Dog(int x,int y,int color){
		super(x,y,color);
		faim=100;
		hygiene=100;
		attention=100;
	}
	
    public void setFaim(int i) {
    	if (i<0 && faim<=0) {
    		System.out.println("votre chien a faim");
    	}
    	else {
    	faim+=i;
    	}
    }
    
    public void setHygiene(int i) {
    	if (i<0 && faim<=0) {
    		System.out.println("votre chien doit être laver");
    	}
    	else {
        hygiene+=i;
    	}
    }
    
    public void laver() {
        hygiene=100;
    }
    
    
    public void setAttention(int i) {
    	if (i<0 && faim<=0) {
    		System.out.println("votre chien veut jouer");
    	}
    	else {
    	attention+=i;
    	}
    }

}
