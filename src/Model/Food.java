package Model;

import java.util.ArrayList;


public abstract class Food extends Object {
    private ArrayList<DeletableObserver> observers = new ArrayList<DeletableObserver>();
    protected int lifepoints;
    protected int vessie;
    protected int faim;
    protected double argent;
    
    public Food(int X, int Y, int color) {
        super(X, Y, color);
        
    }
    
    public void activate(){
            crush();
    }
    
    public abstract int getFaim();
    
    public abstract int getVessie();
    
    public abstract double getArgent();
    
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
    



}
