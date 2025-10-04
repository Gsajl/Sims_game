package View;

import java.awt.GridLayout;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import Model.Food;
import Model.GameObject;
import Model.Player;

public class Inventory implements ActionListener {
	private ArrayList<GameObject> items;
    private JFrame frame;
    private Player player;
    private JButton button1;
    private JButton button2;
    private JButton button3;
    private JButton button4;
    private JButton button5;
    private JButton button6;
    private JButton button7;
	
	public Inventory(Player p, ArrayList<GameObject> i) {
		player=p;
		items=i;
    	frame=new JFrame("inventaire");
    	frame.setSize(400, 200);
		frame.setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
		GridLayout grid=new GridLayout(1,7);
		frame.setLayout(grid);
		button1=new JButton();
		button1.setIcon(new ImageIcon(empty()));
		button1.addActionListener(this);
		frame.getContentPane().add(button1);
		button2=new JButton();
		button2.setIcon(new ImageIcon(empty()));
		button2.addActionListener(this);
		frame.getContentPane().add(button2);
		button3=new JButton();
		button3.setIcon(new ImageIcon(empty()));
		button3.addActionListener(this);
		frame.getContentPane().add(button3);
		button4=new JButton();
		button4.setIcon(new ImageIcon(empty()));
		button4.addActionListener(this);
		frame.getContentPane().add(button4);
		button5=new JButton();
		button5.setIcon(new ImageIcon(empty()));
		button5.addActionListener(this);
		frame.getContentPane().add(button5);
		button6=new JButton();
		button6.setIcon(new ImageIcon(empty()));
		button6.addActionListener(this);
		frame.getContentPane().add(button6);
		button7=new JButton();
		button7.setIcon(new ImageIcon(empty()));
		button7.addActionListener(this);
		frame.getContentPane().add(button7);
	}
	
	public void actionPerformed(ActionEvent e) {
		Object source = e.getSource();
		if (source==button1) {
			if (items!=null) {
			GameObject item=items.get(0);
			if (item instanceof Food) {
				player.setFaim(((Food) item).getFaim());
				player.setToilette(((Food) item).getVessie());
				items.remove(0);
			}		
		}
			else {
				System.out.println("cette espace est vide");
			}
		}
		else if (source==button2) {
			if (items.size()>=2) {
			GameObject item=items.get(1);
			if (item instanceof Food) {
				player.setFaim(((Food) item).getFaim());
				player.setToilette(((Food) item).getVessie());
				items.remove(1);
			}
			}
			else {
				System.out.println("cette espace est vide");
			}
			
		}
		else if (source==button3) {
			if (items.size()>=3) {
			GameObject item=items.get(2);
			if (item instanceof Food) {
				player.setFaim(((Food) item).getFaim());
				player.setToilette(((Food) item).getVessie());
				items.remove(2);
			}
		}
		else {
			System.out.println("cette espace est vide");
		}
	}
			
		else if (source==button4) {
			if (items.size()>=4) {
			GameObject item=items.get(3);
			if (item instanceof Food) {
				player.setFaim(((Food) item).getFaim());
				player.setToilette(((Food) item).getVessie());
				items.remove(3);
			}
		}
			else {
				System.out.println("cette espace est vide");
			}
			
		}
		else if (source==button5) {
			if(items.size()>=5) {
			GameObject item=items.get(4);
			if (item instanceof Food) {
				player.setFaim(((Food) item).getFaim());
				player.setToilette(((Food) item).getVessie());
				items.remove(4);
			}
		}
			else {
				System.out.println("cette espace est vide");
			}
			
		}
		else if (source==button6) {
			if(items.size()>=6) {
			GameObject item=items.get(5);
			if (item instanceof Food) {
				player.setFaim(((Food) item).getFaim());
				player.setToilette(((Food) item).getVessie());
				items.remove(5);
			}
			}
			else {
				System.out.println("cette espace est vide");
			}
		}
		else if (source==button7) {
			if(items.size()>=7) {
			GameObject item=items.get(6);
			if (item instanceof Food) {
				player.setFaim(((Food) item).getFaim());
				player.setToilette(((Food) item).getVessie());
				items.remove(6);
			}
			}
			else {
				System.out.println("cette espace est vide");
			}
		}
		update();
	}
	
	   public void add(GameObject it) {
		   int i=0;
		   items.add(it);
		   if (items!=null) {
	        for (GameObject item : items) {	
				if(i==0) {
					button1.setIcon(new ImageIcon(icon(item)));
				}
				else if(i==1) {
					button2.setIcon(new ImageIcon(icon(item)));
				}
				else if(i==2) {
					button3.setIcon(new ImageIcon(icon(item)));
				}
				else if(i==3) {
					button4.setIcon(new ImageIcon(icon(item)));
				}
				else if(i==4) {
					button5.setIcon(new ImageIcon(icon(item)));
				}
				else if(i==5) {
					button6.setIcon(new ImageIcon(icon(item)));
				}
				else if(i==6) {
					button7.setIcon(new ImageIcon(icon(item)));
				}
				i++;
	        }
		   }
	        }
	   
	   public void update() {
		   button1.setIcon(new ImageIcon(empty()));
		   button2.setIcon(new ImageIcon(empty()));
		   button3.setIcon(new ImageIcon(empty()));
		   button4.setIcon(new ImageIcon(empty()));
		   button5.setIcon(new ImageIcon(empty()));
		   button6.setIcon(new ImageIcon(empty()));
		   button7.setIcon(new ImageIcon(empty()));
		    int i=0;
			   if (items!=null) {
	        for (GameObject item : items) {
				if(i==0) {
					button1.setIcon(new ImageIcon(icon(item)));
				}
				else if(i==1) {
					button2.setIcon(new ImageIcon(icon(item)));
				}
				else if(i==2) {
					button3.setIcon(new ImageIcon(icon(item)));
				}
				else if(i==3) {
					button4.setIcon(new ImageIcon(icon(item)));
				}
				else if(i==4) {
					button5.setIcon(new ImageIcon(icon(item)));
				}
				else if(i==5) {
					button6.setIcon(new ImageIcon(icon(item)));
				}
				else if(i==6) {
					button7.setIcon(new ImageIcon(icon(item)));
				}
				i++;
	        }
		}
	   }
	   
	   public void screen() {
		   frame.setVisible(true);
	   }
	   
	   public Image empty() {
		   Image photo=new ImageIcon(this.getClass().getResource("/blanc.jpg")).getImage();
		   return photo;
	   }
	   
	   public Image icon(GameObject item) {
			   int color=item.getColor();
			   Image photo = null;
				if (color == 6) {
					 photo= new ImageIcon(this.getClass().getResource("/bouteille.png")).getImage();
				}
				
				else if (color == 7) {
					 photo = new ImageIcon(this.getClass().getResource("/pommeclair.png")).getImage();

				}
				else if (color == 8) {
				     photo = new ImageIcon(this.getClass().getResource("/viande.png")).getImage();		
				}
			return photo;
	   }
	   
	   public int getSlot() {
		   return items.size();
	   }
}