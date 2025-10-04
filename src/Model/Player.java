package Model;

import java.util.ArrayList;

import View.Inventory;

public class Player extends GameObject implements Directable {
    private int energy = 100;
    private int direction = EAST;
    private int faim=100;
    private int vessie=100;
    private int hygyène=100;
    private double argent=100;
    private int color;
    private ArrayList<GameObject> items=new ArrayList<GameObject>();
    private transient Inventory i=new Inventory(this,items);

    public Player(int x, int y, int color) {
        super(x, y, color);
        this.color=color;
    }

    public void move(int X, int Y) {
        this.posX = this.posX + X;
        this.posY = this.posY + Y;
    }

    public void rotate(int x, int y) {
        if(x == 0 && y == -1)
            direction = NORTH;
        else if(x == 0 && y == 1)
            direction = SOUTH;
        else if(x == 1 && y == 0)
            direction = EAST;
        else if(x == -1 && y == 0)
            direction = WEST;
    }

   // //////////////////////////////////////////////////////////////////////////////////////


    @Override
    public boolean isObstacle() {
        return true;
    }

    @Override
    public int getDirection() {
    return direction;
    }

    public int getFrontX() {
        int delta = 0;
        if (direction % 2 == 0){
            delta += 1 - direction;
        }
        return this.posX + delta;
    }

    public int getFrontY() {
        int delta = 0;
        if (direction % 2 != 0){
            delta += direction - 2;
        }
        return this.posY + delta;
    }
    
    public double getEnergy() {
    	return energy/100.0;
    }
    
    public double getFaim() {
    	return faim/100.0;
    }
    
    public double getVessie() {
    	return vessie/100.0;
    }
    public double getHygiene() {
    	return hygyène/100.0;
    }
    
    public double getArgent() {
    	return argent;
    }
    
    public void setFaim(int i){
    	if (faim<=10 && faim>=0) {
    		System.out.println("un des joueurs meurt de faim");
    	    faim+=i;
    	}
    	else if (faim>0) {
    		faim+=i;
    	}
    }
    
    public void soins() {
    	vessie = 100;
    }
    
    public void setVessie() {
    	vessie=100;
    }
    
    public void pay(double i){
    	if (argent<=0) {
    		System.out.println("vous n'avez plus d'argent");
    	}
    	else {
    	argent-=i;
    	}
    }
    
    public void setArgent(double i){
    	argent+=i;
    }
    
    public void setToilette(int i) {
    	 if (vessie<=0) {
     		System.out.println("un des joueurs doit aller au toilette");
     	}
    	
        else if (vessie<=10) {
    		System.out.println("un des joueurs doit aller au toilette");
    	vessie-=i;
    	}
    	else if(vessie>0) {
    		vessie-=i;
    	}
    }
    
    public void sleep() {
    	energy = 100;
    }
    
    public void laver() {
    	hygyène = 100;
    	}
    
    public void setHygyène(int i) {
   	 if (vessie<=0) {
  		System.out.println("un des joueurs doit se laver");
  	}
   	 else{
    	hygyène -= i;
   	 }
    }
    
    public void setEnergy(int i) {
      	 if (vessie<=0) {
       		System.out.println("un des joueurs doit dormir");
       	}
      	 else {
    	energy -= i;
      	 }
    }
        
    public void take(GameObject object) {
    	i.add(object);
    }
    
    public void view() {
    	i.screen();
    }
    
    
    public void nourrir() {
    	faim = 100;
    	}
    
	public int getSlot() {
		   return items.size();
	   }

}
