package View;

import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;

import Model.Player;

public class PlayerScreen implements ActionListener {
    private JFrame frame;
    private JButton faim;
    private JButton hygiene;
    private JButton vessie;
    private JButton energy;
    private Player player;
	
	public PlayerScreen(Player a){
		player = a;
    	frame = new JFrame("Personnage");
		frame.setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
		frame.setSize(350, 350);
		GridLayout grid=new GridLayout(4,1);
		frame.setLayout(grid);
		faim = new JButton("Nourrir");
		hygiene = new JButton("Laver");
		vessie = new JButton("changer sa couche");
		energy = new JButton("faire sa sieste");
		
		frame.getContentPane().add(faim);
		frame.getContentPane().add(hygiene);
		frame.getContentPane().add(vessie);
		frame.getContentPane().add(energy);
		
		faim.addActionListener(this);
		hygiene.addActionListener(this);
		vessie.addActionListener(this);
		energy.addActionListener(this);
		
		
		frame.setVisible(true);
	}
	
	public void actionPerformed(ActionEvent e) {
		Object source = e.getSource();
		if (source==hygiene) {
			player.laver();
		}
		else if (source==faim) {
			player.nourrir();
		}
		else if (source==vessie) {
			player.setVessie();
		}
		else if (source==energy) {
			player.sleep();
		}
	}

}