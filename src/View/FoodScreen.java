package View;

import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import javax.swing.*;

import Model.FactoryA;
import Model.GameObject;
import Model.Player;

public class FoodScreen implements ActionListener{
	    private JFrame frame;
	    private JButton eau;
	    private JButton fruit;
	    private JButton viande;
	    private ArrayList<GameObject> objects;
	    private Player player;
	
	public FoodScreen(ArrayList<GameObject> o,Player p) {
		objects=o;
		player=p;
    	frame=new JFrame("Aliments");
		frame.setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
		frame.setSize(350, 350);
		GridLayout grid=new GridLayout(3,1);
		frame.setLayout(grid);
		eau=new JButton("Eau : 5€");
		fruit=new JButton("Fruit : 10€");
		viande=new JButton("Viande : 20€");
		eau.addActionListener(this);
		fruit.addActionListener(this);
		viande.addActionListener(this);
		frame.getContentPane().add(eau);
		frame.getContentPane().add(fruit);
		frame.getContentPane().add(viande);
		frame.setVisible(true);
		
	}

	@Override
	public void actionPerformed(ActionEvent e) {
    	JFrame frameToClose=frame;
		FactoryA Fa= new FactoryA(objects,player);
		Object source = e.getSource();
		if (source==eau && player.getArgent()>5) {
			Fa.getAliment("Eau");
		}
		else if (source==fruit && player.getArgent()>10) {
			Fa.getAliment("Fruit");
		}
		else if (source==viande && player.getArgent()>20) {
			Fa.getAliment("Viande");
		}
		frameToClose.dispose();
	}

}
