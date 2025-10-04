package View;

import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import javax.swing.JButton;
import javax.swing.JFrame;

import Model.Animal;
import Model.Factory;
import Model.GameObject;
import Model.Player;

public class Adoption implements ActionListener {
    private JFrame frame;
    private JButton dog;
    private JButton cat;
    private JButton fish;
    private JButton bird;
    private ArrayList<GameObject> objects;
    private Player player;
    private ArrayList<Animal> animals;
	
	public Adoption(ArrayList<GameObject> o,Player p,ArrayList<Animal> a) {
		objects=o;
		player=p;
		animals=a;
    	frame=new JFrame("adoption d'animaux");
		frame.setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
		frame.setSize(350, 350);
		GridLayout grid=new GridLayout(4,1);
		frame.setLayout(grid);
		cat=new JButton("Chat : 500€");
		dog=new JButton("Chien : 500€");
		fish=new JButton("Poisson rouge : 500€");
	    bird=new JButton("oiseau : 500€");
		cat.addActionListener(this);
		dog.addActionListener(this);
		fish.addActionListener(this);
		bird.addActionListener(this);
		frame.getContentPane().add(cat);
		frame.getContentPane().add(dog);
		frame.getContentPane().add(fish);
		frame.getContentPane().add(bird);
		frame.setVisible(true);
	}
	
	public void actionPerformed(ActionEvent e) {
    	JFrame frameToClose=frame;
		Factory F= new Factory(objects,player,animals);
		Object source = e.getSource();
		if (source==cat && player.getArgent()>500) {
			F.getAnimal("Cat");
		}
		else if (source==dog && player.getArgent()>500) {
			F.getAnimal("Dog");
		}
		else if (source==fish & player.getArgent()>500) {
			F.getAnimal("Fish");
		}
		else if (source==bird & player.getArgent()>500) {
			F.getAnimal("Bird");
		}
		frameToClose.dispose();
	}

}
