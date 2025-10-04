package Model;

public class Fish extends Animal {
	
	public Fish(int x,int y,int color){
		super(x,y,color);
		faim=100;
		hygiene=100;
		attention=100;
	}
	
    public void setFaim(int i) {
    	if (i<0 && faim<=0) {
    		System.out.println("votre poisson a faim");
    	}
    	else {
    	faim+=i;
    	}
    }
    
    public void setHygiene(int i) {
    	if (i<0 && faim<=0) {
    		System.out.println("l'aquarium doit être laver");
    	}
    	else{
        hygiene+=i;
    	}
    }
    
    public void laver() {
        hygiene=100;
    }
    
    public void setAttention(int i) {
    	if (i<0 && faim<=0) {
    		System.out.println("votre poisson a besoin d'attention");
    	}
    	else {
    	attention+=i;
    	}
    }

}
