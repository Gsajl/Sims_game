package Model;

import java.util.ArrayList;
import java.util.Random;

import View.Window;

public class ThreadAnimal implements Runnable {
	private ArrayList<Animal> animals;
	private Window window;
	private int time=5000;
	private Animal active_animal=null;
	private ArrayList<GameObject> objects;


	public ThreadAnimal(ArrayList<Animal> a,Window w,ArrayList<GameObject> o) {
		animals=a;
		window=w;
		objects=o;
	}

	public void run(){
		while(true){
			try{ 
				for (Animal animal : animals) {
					active_animal=animal;
					active_animal.setFaim(-2);
					active_animal.setHygiene(-2);
					active_animal.setAttention(-2);
					if (!(animal instanceof Fish)) {
						Random rand = new Random();
						int x=rand.nextInt(3)-1;
						int y=rand.nextInt(3)-1;
						int nextX = active_animal.getPosX() + x;
						int nextY = active_animal.getPosY() + y;
						boolean obstacle = false;
						for (GameObject object : objects) {
							if (object.isAtPosition(nextX, nextY)) {
								obstacle = object.isObstacle();
							}
							if (obstacle == true) {
								break;
							}
						}
						active_animal.rotate(x, y);
						if (obstacle == false) {
							active_animal.move(x, y);
						}
						notifyView();					
						Thread.sleep(time);
					}

				}
			}catch(Exception e){};
		}

	}



	private void notifyView() {
		window.update();
	}

}
