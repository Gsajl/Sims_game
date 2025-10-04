package View;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.util.ArrayList;

import javax.swing.JPanel;

import Model.Animal;
import Model.Player;

public class Status extends JPanel {
	private ArrayList<Player> players=null;
	private Animal animal;
	protected int BAR_LENGTH = 60;
	protected int BAR_WIDTH = 10;
	protected int AVATAR_SIZE = 75;

    public Status() {
        this.setPreferredSize(new Dimension(400, 600));
        this.setBackground(Color.LIGHT_GRAY);
        this.setOpaque(true);
    }
    
	public void paint(Graphics g) {
		super.paintComponent(g);
		// draw avatar
		if (players!=null) {
		for (Player p:players) {
        if (p.getColor()==10) {
        g.setColor(Color.BLUE);
        g.fillRect(10, 25, AVATAR_SIZE, AVATAR_SIZE);
		// bars 
        // Energy 
        g.setColor(Color.BLACK);
        g.drawString("Energy", 0, 120);
        g.setColor(Color.RED);
        g.fillRect(0, 120, BAR_LENGTH, BAR_WIDTH);
        g.setColor(Color.GREEN);
        int length_ok = (int) Math.round(BAR_LENGTH*p.getEnergy());
        g.fillRect(0, 120, length_ok, BAR_WIDTH);
        g.setColor(Color.BLACK);
        g.drawString("Faim", 0, 140);
        g.setColor(Color.RED);
        g.fillRect(0, 140, BAR_LENGTH, BAR_WIDTH);
        g.setColor(Color.GREEN);
        int length_okF = (int) Math.round(BAR_LENGTH*p.getFaim());
        g.fillRect(0, 140, length_okF, BAR_WIDTH);
        g.setColor(Color.BLACK);
        g.drawString("Vessie", 0, 160);
        g.setColor(Color.RED);
        g.fillRect(0, 160, BAR_LENGTH, BAR_WIDTH);
        g.setColor(Color.GREEN);
        int length_okV = (int) Math.round(BAR_LENGTH*p.getVessie());
        g.fillRect(0, 160, length_okV, BAR_WIDTH);
        g.setColor(Color.BLACK);
        g.drawString("Hygiène", 0, 180);
        g.setColor(Color.RED);
        g.fillRect(0, 180, BAR_LENGTH, BAR_WIDTH);
        g.setColor(Color.GREEN);
        int length_okH = (int) Math.round(BAR_LENGTH*p.getHygiene());
        g.fillRect(0, 180, length_okH, BAR_WIDTH);
        g.setColor(Color.BLACK);
        g.drawString("Argent:"+ p.getArgent(), 0, 200);
        }
        else  if (p.getColor()==3) {
        	g.setColor(Color.GREEN);
            g.fillRect(150,25, AVATAR_SIZE, AVATAR_SIZE);
            g.setColor(Color.BLACK);
            g.drawString("Energy", 150, 120);
            g.setColor(Color.RED);
            g.fillRect(150, 120, BAR_LENGTH, BAR_WIDTH);
            g.setColor(Color.GREEN);
            int length_ok = (int) Math.round(BAR_LENGTH*p.getEnergy());
            g.fillRect(150, 120, length_ok, BAR_WIDTH);
            g.setColor(Color.BLACK);
            g.drawString("Faim", 150, 140);
            g.setColor(Color.RED);
            g.fillRect(150, 140, BAR_LENGTH, BAR_WIDTH);
            g.setColor(Color.GREEN);
            int length_okF = (int) Math.round(BAR_LENGTH*p.getFaim());
            g.fillRect(150, 140, length_okF, BAR_WIDTH);
            g.setColor(Color.BLACK);
            g.drawString("Vessie", 150, 160);
            g.setColor(Color.RED);
            g.fillRect(150, 160, BAR_LENGTH, BAR_WIDTH);
            g.setColor(Color.GREEN);
            int length_okV = (int) Math.round(BAR_LENGTH*p.getVessie());
            g.fillRect(150, 160, length_okV, BAR_WIDTH);
            g.setColor(Color.BLACK);
            g.drawString("Hygiène", 150, 180);
            g.setColor(Color.RED);
            g.fillRect(150, 180, BAR_LENGTH, BAR_WIDTH);
            g.setColor(Color.GREEN);
            int length_okH = (int) Math.round(BAR_LENGTH*p.getHygiene());
            g.fillRect(150, 180, length_okH, BAR_WIDTH);
            g.setColor(Color.BLACK);
            g.drawString("Argent:"+ p.getArgent(), 150, 200);

        	
        }
        else  if (p.getColor()==4) {
        	g.setColor(Color.RED);
            g.fillRect(10, 225, AVATAR_SIZE, AVATAR_SIZE);
    		// bars 
            // Energy 
            g.setColor(Color.BLACK);
            g.drawString("Energy", 0, 320);
            g.setColor(Color.RED);
            g.fillRect(0, 320, BAR_LENGTH, BAR_WIDTH);
            g.setColor(Color.GREEN);
            int length_ok = (int) Math.round(BAR_LENGTH*p.getEnergy());
            g.fillRect(0, 320, length_ok, BAR_WIDTH);
            g.setColor(Color.BLACK);
            g.drawString("Faim", 0, 340);
            g.setColor(Color.RED);
            g.fillRect(0, 340, BAR_LENGTH, BAR_WIDTH);
            g.setColor(Color.GREEN);
            int length_okF = (int) Math.round(BAR_LENGTH*p.getFaim());
            g.fillRect(0, 340, length_okF, BAR_WIDTH);
            g.setColor(Color.BLACK);
            g.drawString("Vessie", 0, 360);
            g.setColor(Color.RED);
            g.fillRect(0, 360, BAR_LENGTH, BAR_WIDTH);
            g.setColor(Color.GREEN);
            int length_okV = (int) Math.round(BAR_LENGTH*p.getVessie());
            g.fillRect(0, 360, length_okV, BAR_WIDTH);
            g.setColor(Color.BLACK);
            g.drawString("Hygiène", 0, 380);
            g.setColor(Color.RED);
            g.fillRect(0, 380, BAR_LENGTH, BAR_WIDTH);
            g.setColor(Color.GREEN);
            int length_okH = (int) Math.round(BAR_LENGTH*p.getHygiene());
            g.fillRect(0, 380, length_okH, BAR_WIDTH);
            g.setColor(Color.BLACK);
        }
		}
		}
		if(animal!=null) {
		if (animal.getColor()==5) {
        g.setColor(Color.ORANGE);
		}
		else if (animal.getColor()==3) {
	        g.setColor(Color.GREEN);
			}
		else if (animal.getColor()==2) {
	        g.setColor(Color.BLUE);
			}
		else if (animal.getColor()==4) {
	        g.setColor(Color.RED);
			}
        g.fillRect(150,225, AVATAR_SIZE, AVATAR_SIZE);
        g.setColor(Color.BLACK);
        g.drawString("Faim", 150, 320);
        g.setColor(Color.RED);
        g.fillRect(150, 320, BAR_LENGTH, BAR_WIDTH);
        g.setColor(Color.GREEN);
        int length_okAF = (int) Math.round(BAR_LENGTH*animal.getFaim());
        g.fillRect(150, 320, length_okAF, BAR_WIDTH);
        g.setColor(Color.BLACK);
        g.drawString("hygiene", 150, 340);
        g.setColor(Color.RED);
        g.fillRect(150, 340, BAR_LENGTH, BAR_WIDTH);
        g.setColor(Color.GREEN);
        int length_okAH = (int) Math.round(BAR_LENGTH*animal.getHygiene());
        g.fillRect(150, 340, length_okAH, BAR_WIDTH);
        g.setColor(Color.BLACK);
        g.drawString("attention", 150, 360);
        g.setColor(Color.RED);
        g.fillRect(150, 360, BAR_LENGTH, BAR_WIDTH);
        g.setColor(Color.GREEN);
        int length_okA = (int) Math.round(BAR_LENGTH*animal.getAttention());
        g.fillRect(150, 360, length_okA, BAR_WIDTH);
    }
	}

    public void redraw() {
        this.repaint();
    }

	public void setPlayer(ArrayList<Player> p2) {
		players = p2;
	}
	
	public void setAnimal(Animal a) {
		this.animal = a;
	}
}
