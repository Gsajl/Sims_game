package Model;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;

public class Memory implements Serializable{
    private static ArrayList<Animal> animals;
    private static ArrayList<Player> players;
    private static Player player;
	
	public Memory(ArrayList<Animal> a,ArrayList<Player> p,Player pl) {
		animals=a;
		players=p;
		player=pl;
	}
	
	
	public void saveA() {
		 try {
	         ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("animal.serial"));
	         out.writeObject(animals);
	         out.flush();
	         out.close();
	      } catch (IOException i) {
	         i.printStackTrace();
	      }

	}
	
	public void saveP() {
		 try {
	         ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("player.serial"));
	         out.writeObject(players);
	         out.flush();
	         out.close();
	      } catch (IOException i) {
	         i.printStackTrace();
	      }

	}
	
	
	public ArrayList<Animal> chargerA() {
		ArrayList<Animal> a=null;
		try {
	         ObjectInputStream in= new ObjectInputStream(new FileInputStream("animal.serial"));
	         a=(ArrayList<Animal>) in.readObject();
	         in.close();
	      } catch (IOException i) {
	         i.printStackTrace();
	      } catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return a;
	}
	

	public ArrayList<Player> chargerP() {
		ArrayList<Player> p=null;
		try {
	         ObjectInputStream in= new ObjectInputStream(new FileInputStream("player.serial"));
	         p=(ArrayList<Player>) in.readObject();
	         in.close();
	      } catch (IOException i) {
	         i.printStackTrace();
	      } catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return p;
	}

}
