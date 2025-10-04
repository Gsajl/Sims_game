package Model;
import View.Adoption;
import View.AnimalScreen;
import View.FoodScreen;
import View.Inventory;
import View.PlayerScreen;
import View.Window;
import java.awt.event.WindowEvent;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Random;

public class Game implements DeletableObserver,Serializable {
    private ArrayList<GameObject> objects = new ArrayList<GameObject>();
    private ArrayList<Animal> animals = new ArrayList<Animal>();
    private ArrayList<Player> players = new ArrayList<Player>();
    private Player active_player = null;
    private Window window;
    private int size;
    private Memory m=new Memory(animals,players,active_player);
    private int i=0;
    private int j=0;

    public Game(Window window) {
        this.window = window;
        size = window.getMapSize();
        // Creating one Player at position (1,1)
        Player p = new Player(10, 10, 10);
        objects.add(p);
        players.add(p);
        Player enfant = new Player(8, 12, 3);
        players.add(enfant);
        objects.add(enfant);
        Player baby = new Player(6,12 , 4);
        players.add(baby);
        objects.add(baby);
        window.setPlayers(players);
        active_player = p;
        window.setPlayer(active_player);
        // Map building
        Ordi o= new Ordi(3,28);
        objects.add(o);
        Lit l = new Lit(2, 23, 13);
        objects.add(l);
        Lit l2 = new Lit(3, 23, 13);
        objects.add(l2);
        Lit l3 = new Lit(2, 24, 14);
        objects.add(l3);
        Lit l4 = new Lit(3, 24, 14);
        objects.add(l4);
        Bain pa = new Bain(7, 9, 12);
        objects.add(pa);
        Bain pb = new Bain(7, 8, 11);
        objects.add(pb);
        Toilet za = new Toilet(2, 2, 16);
        objects.add(za);
        for (int i = 0; i < size; i++) {
            objects.add(new BlockUnbreakable(i, 0));
            objects.add(new BlockUnbreakable(0, i));
            objects.add(new BlockUnbreakable(i, size - 1));
            objects.add(new BlockUnbreakable(size - 1, i));
        }
        for (int j = 0; j < 15; j++) {
            objects.add(new BlockUnbreakable(j, 11));
            objects.add(new BlockUnbreakable(j, 22));
        }
        
        for (int t = 0; t < 9; t++) {
            objects.add(new BlockUnbreakable(14 , t));
            objects.add(new BlockUnbreakable(14 , t + 25));
        }
        Random rand = new Random();
        int x = rand.nextInt(size-4) + 2;
        int y = rand.nextInt(size-4) + 2;
        Cat chat=new Cat(x,y,5);
        chat.attachDeletable(this);
        animals.add(chat);
        objects.add(chat);
        window.setAnimal(chat);
        window.setGameObjects(this.getGameObjects());
        notifyView();
        Thread t=new Thread(new Threadplayer(players));
        t.start();
        Thread tA=new Thread(new ThreadAnimal(animals,window,objects));
        tA.start();
    }


    public void movePlayer(int x, int y) {
        int nextX = active_player.getPosX() + x;
        int nextY = active_player.getPosY() + y;
        boolean obstacle = false;
        for (GameObject object : objects) {
            if (object.isAtPosition(nextX, nextY)) {
                obstacle = object.isObstacle();
            }
            if (obstacle == true) {
                break;
            }
        }
        active_player.rotate(x, y);
        if (obstacle == false) {
            active_player.move(x, y);
        }
        notifyView();
    }

    public void action() {
        Activable aimedObject = null;
		for(GameObject object : objects){
			if(object.isAtPosition(active_player.getFrontX(),active_player.getFrontY())){
			if (object instanceof Animal) {
				Animal animal=(Animal)  object;
				int j=animals.indexOf(animal);
				window.setAnimal(animal);
				AnimalScreen a=new AnimalScreen(animal);
				notifyView();
			}
			else if (object instanceof Player) {
				Player player=(Player)  object;
				PlayerScreen a = new PlayerScreen(player);
				notifyView();
			}
			else if(object instanceof PointStat) {
				((PointStat) object).up(active_player);
			}
			else if(object instanceof Activable){
			        aimedObject = (Activable) object;
			    }
			}
		}
		if(aimedObject != null){
		    aimedObject.activate();
                notifyView();
		    }
		}
        
    
    public void food() {
    	if (active_player.getColor()!=4) {
    	FoodScreen f=new FoodScreen(objects, active_player);
    	notifyView();
    	}
    }
    
    public void take() {
    	if (active_player.getColor() == 10) {
    		if (active_player.getSlot()!=7) {
    			Activable aimedObject = null;
    	    	for(GameObject object : objects){
    	    		if(object.isAtPosition(active_player.getFrontX(),active_player.getFrontY())){
    	    			active_player.take(object);
    	    		    if(object instanceof Activable){
    	    		    	aimedObject = (Activable) object;
    	    		    }
    	    		}
    	    	}
    		if(aimedObject != null){
    			 aimedObject.activate();
    	         notifyView();
    	    }
    		}
    	}
    }
    
    public void inventory() {
    	if (active_player.getColor() == 10) {
    		active_player.view();
    	}
    }
    
    public void adoption() {
    	if (active_player.getColor() == 10) {
    	Adoption a=new Adoption(objects, active_player,animals);
    	notifyView();
    	}
    }
    
    public void eat() {
    	Activable food = null;
    	for(GameObject object : objects){
    		if(object.isAtPosition(active_player.getFrontX(),active_player.getFrontY())){
    			if(object instanceof Food) {
    		    if(object instanceof Activable){
    		        food = (Activable) object;
    		    }
    			}
    		}
    	}
    	if(food != null){
    	    food.activate();
    	    Food f = (Food) food;
		    active_player.setFaim(f.getFaim());
		    active_player.setToilette(f.getVessie());
            notifyView();
    		}
    	}

    private void notifyView() {
        window.update();
    }

    public ArrayList<GameObject> getGameObjects() {
        return this.objects;
    }

    @Override
    synchronized public void delete(Deletable ps, ArrayList<GameObject> loot) {
        objects.remove(ps);
        if (loot != null) {
            objects.addAll(loot);
        }
        notifyView();
    }
    
    public void change(int i) {
    	Player p=players.get(i);
        active_player = p;
        window.setPlayer(p);
        this.i=i;
        notifyView();
    }
    
    public void save() {
    	m.saveA();
    	m.saveP();
    }
    
    public void charger() {
    	animals=m.chargerA();
    	players=m.chargerP();
        window.setPlayer(active_player);
        window.setPlayers(players);
        window.setAnimal(animals.get(j));
        Thread t=new Thread(new Threadplayer(players));
        t.start();
        Thread tA=new Thread(new ThreadAnimal(animals,window,objects));
        tA.start();
        notifyView();
    }


    public void playerPos() {
        System.out.println(active_player.getPosX() + ":" + active_player.getPosY());
        
    }
    

	public void stop() {
		window.dispatchEvent(new WindowEvent(window, WindowEvent.WINDOW_CLOSING));
	}
}