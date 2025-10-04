package Model;

import java.util.ArrayList;

public class Threadplayer implements Runnable {
	private ArrayList<Player> players;
	private int time=1000;
	
	public Threadplayer(ArrayList<Player> p) {
		players =p;
	}
	
	public void run(){
		try{ 
			while(true){ 
				for (Player player:players) {
				player.setFaim(-2);
				player.setEnergy(2);
				player.setHygyène(2);
				player.setToilette(2);
				Thread.sleep(time); 
				}
			}
		}catch(Exception e){};
		}
	}
