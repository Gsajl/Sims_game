package View;

import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import Model.Animal;
import Model.FactoryA;

public class AnimalScreen implements ActionListener {
    private JFrame frame;
    private JButton faim;
    private JButton hygiene;
    private Animal animal;
    private JButton attention;
	
	public AnimalScreen(Animal a){
		animal=a;
    	frame=new JFrame("Animal");
		frame.setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
		frame.setSize(350, 350);
		GridLayout grid=new GridLayout(3,1);
		frame.setLayout(grid);
		faim=new JButton("Nourrir");
		hygiene=new JButton("Laver");
		attention=new JButton("jouer");
		faim.addActionListener(this);
		hygiene.addActionListener(this);
		attention.addActionListener(this);
		frame.getContentPane().add(faim);
		frame.getContentPane().add(hygiene);
		frame.getContentPane().add(attention);
		frame.setVisible(true);
	}
	
	public void actionPerformed(ActionEvent e) {
		Object source = e.getSource();
		if (source==attention) {
			animal.setAttention(50);
		}
		else if (source==hygiene) {
			animal.laver();
		}
		else if (source==faim) {
			animal.setFaim(50);
		}
	}

}
