package Model;

import java.util.ArrayList;

public abstract class Animal extends Object implements Directable {
    private ArrayList<DeletableObserver> observers = new ArrayList<DeletableObserver>();
    protected int lifepoints;
	protected int faim;
	protected int hygiene;
	protected int attention;
	private int direction = EAST;
    
    public Animal(int X,int Y,int color) {
    	super(X, Y, color);
    }
    
    public abstract void setFaim(int i);
    
    public abstract void setHygiene(int i);
    
    public abstract void setAttention(int i);
    
    public abstract void laver();
    
    public double getFaim() {
    	return faim/100.0;
    }
    
    public double getHygiene() {
    	return hygiene/100.0;
    }
    
    public double getAttention() {
    	return attention/100.0;
    }
    
    public void activate(){
        crush();
    }
    
    public void crush(){
        notifyDeletableObserver();
    }
    
    public void notifyDeletableObserver() {
        int i = 0;
        for (DeletableObserver o : observers) {
            i++;
            o.delete(this, null);
        }
    }
    
    public void attachDeletable(DeletableObserver po) {
        observers.add(po);
    }
    
    public boolean isObstacle() {
        return true;
    }
    
    public int getDirection() {
    return direction;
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
    
    public void move(int X, int Y) {
        this.posX = this.posX + X;
        this.posY = this.posY + Y;
    }

}
