package Model;

import java.util.ArrayList;
import java.util.Random;


public class FactoryA implements DeletableObserver{
	private ArrayList<DeletableObserver> observers = new ArrayList<DeletableObserver>();
	private Random rand = new Random();
    private ArrayList<GameObject> objects;
    private Player player;
    
    public FactoryA(ArrayList<GameObject> objects,Player player) {
    	this.objects=objects;
    	this.player=player;
    }
	
	public void getAliment(String i) {
		Food res=null;
		int x= rand.nextInt(4)+4;
		int y= rand.nextInt(4)+16;
		switch(i) {
		case "Eau":
			res=new Eau(x,y,6);
			break;
		case "Fruit":
			res=new Fruit(x,y,7);
			break;
		case "Viande":
			res=new Viande(x,y,8);
			break;
		}
		res.attachDeletable(this);
        objects.add(res);
        player.pay(res.getArgent());

	}
	
    synchronized public void delete(Deletable ps, ArrayList<GameObject> loot) {
        objects.remove(ps);
        if (loot != null) {
            objects.addAll(loot);
        }
    }

}
