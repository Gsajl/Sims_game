package Model;

import Model.Cat;
import Model.Dog;

import java.util.ArrayList;
import java.util.Random;

import Model.Bird;
import Model.Fish;

public class Factory implements DeletableObserver {
	private ArrayList<DeletableObserver> observers = new ArrayList<DeletableObserver>();
	private Random rand = new Random();
    private ArrayList<GameObject> objects;
    private Player player;
    private ArrayList<Animal> animals;
    
    public Factory(ArrayList<GameObject> objects,Player player,ArrayList<Animal> animals) {
    	this.objects=objects;
    	this.player=player;
    	this.animals=animals;
    }

	public void getAnimal(String i) {
		Animal res=null;
		int x= rand.nextInt(25);
		int y= rand.nextInt(25);
		switch(i) {
		case "Cat":
			res=new Cat(x,y,5);
			break;
		case "Dog":
			res=new Dog(x,y,3);
			break;
		case "Bird":
			res=new Bird(x,y,2);
			break;
		case "Fish":
			res=new Fish(x,y,4);
			break;
		}
		res.attachDeletable(this);
        objects.add(res);
        animals.add(res);
        player.pay(500);
	}
	
    synchronized public void delete(Deletable ps, ArrayList<GameObject> loot) {
        objects.remove(ps);
        if (loot != null) {
            objects.addAll(loot);
        }
    }

}
