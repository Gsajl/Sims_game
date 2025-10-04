package View;
import Model.Animal;
import Model.Directable;
import Model.GameObject;
import Model.Player;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.util.ArrayList;
import javax.swing.JPanel;
import java.awt.Graphics;
import java.awt.Image;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;

public class Map extends JPanel {
	private static final long serialVersionUID = 1L;
	private ArrayList<GameObject> objects = null;
	private ArrayList<Player> players = null;
	private ArrayList<Animal> animals = null;
	public final int MAP_SIZE = 35;
	private int BLOC_SIZE = 20;
	private Player p;
	private final int FIELD_OF_VIEW_X = 31;
	private final int FIELD_OF_VIEW_Y = 21;

	public Map() {
		this.setFocusable(true);
		this.requestFocusInWindow();
		this.setPreferredSize(new Dimension(MAP_SIZE*BLOC_SIZE, MAP_SIZE*BLOC_SIZE));
	}
	
	public void setPlayer(Player p2) {
		this.p = p2; 
	}
	public void setPlayers(ArrayList<Player> p) {
		this.players = p; 
	}
	
	public void setAnimals(ArrayList<Animal> a) {
		this.animals = a; 
	}

	public void paint(Graphics g) {
		for (int i = 0; i < MAP_SIZE; i++) { 
			for (int j = 0; j < MAP_SIZE; j++) {
				int x = i;
				int y = j;
				g.setColor(Color.LIGHT_GRAY);
				g.fillRect(x * BLOC_SIZE, y * BLOC_SIZE, BLOC_SIZE - 2, BLOC_SIZE - 2);
				g.setColor(Color.BLACK);
				g.drawRect(x * BLOC_SIZE, y * BLOC_SIZE, BLOC_SIZE - 2, BLOC_SIZE - 2);
//				Image img;
//					img = setImagePath(new File("Images/BACKGROUND.png"));
//					g.drawImage( img, x * BLOC_SIZE, y * BLOC_SIZE, BLOC_SIZE, BLOC_SIZE, this);
		}
		}
		if(objects!=null) {
		for (GameObject object : this.objects) {
			int pX = p.getPosX();
			int pY = p.getPosY();
			int x = object.getPosX();
			int y = object.getPosY();
			int xrelative = x - pX;
			int yrelative = y - pY;
			int color = object.getColor();
			if(Math.abs(xrelative) <= FIELD_OF_VIEW_X / 4 && Math.abs(yrelative) <= FIELD_OF_VIEW_Y / 2) {
				x = xrelative + FIELD_OF_VIEW_X / 2;
				y = yrelative + FIELD_OF_VIEW_Y / 2;

			if (color == 0) {
				g.setColor(Color.DARK_GRAY);
			} else if (color == 1) {
				g.setColor(Color.GRAY);
			} else if (color == 2) {
				g.setColor(Color.BLUE);
			} else if (color == 3) {
				g.setColor(Color.GREEN);
			} else if (color == 4) {
				g.setColor(Color.RED);
			} else if (color == 5) {
				g.setColor(Color.ORANGE);
			}
			

			g.fillRect(x * BLOC_SIZE, y * BLOC_SIZE, BLOC_SIZE - 2, BLOC_SIZE - 2);
			g.setColor(Color.GRAY);
			g.drawRect(x * BLOC_SIZE, y * BLOC_SIZE, BLOC_SIZE - 2, BLOC_SIZE - 2);

			
			if (color == 6) {
				Image img;
				try {
					img = ImageIO.read(new File("Images/seau.jpg"));
					g.drawImage( img, x*BLOC_SIZE, y*BLOC_SIZE, BLOC_SIZE, BLOC_SIZE, this);
				} catch (IOException e) {
					e.printStackTrace();
				}
			}
			
			if (color == 7) {
				Image img;
				try {
					img = ImageIO.read(new File("Images/pommeclair.png"));
					g.drawImage( img, x*BLOC_SIZE, y*BLOC_SIZE, BLOC_SIZE, BLOC_SIZE, this);
				} catch (IOException e) {
					e.printStackTrace();
				}
			}
			if (color == 8) {
				Image img;
				try {
					img = ImageIO.read(new File("Images/viande.png"));
					g.drawImage( img, x*BLOC_SIZE, y*BLOC_SIZE, BLOC_SIZE, BLOC_SIZE, this);
				} catch (IOException e) {
					e.printStackTrace();
				}
			}
			if (color == 9) {
				Image img;
				try {
					img = ImageIO.read(new File("Images/ordi.png"));
					g.drawImage( img, x*BLOC_SIZE, y*BLOC_SIZE, BLOC_SIZE, BLOC_SIZE, this);
				} catch (IOException e) {
					e.printStackTrace();
				}
			}
			if (color == 11) {
				
				Image img;
				try {
					img = ImageIO.read(new File("Images/bain1.png"));
					g.drawImage( img, x * BLOC_SIZE, y * BLOC_SIZE, BLOC_SIZE, BLOC_SIZE, this);
				} catch (IOException e) {
					e.printStackTrace();
				}
			}
			
			if (color == 12) {
				
				Image img;
				try {
					img = ImageIO.read(new File("Images/bain2.png"));
					g.drawImage( img, x * BLOC_SIZE, y * BLOC_SIZE, BLOC_SIZE, BLOC_SIZE, this);
				} catch (IOException e) {
					e.printStackTrace();
				}
			}
			if (color == 13) {
				
				Image img;
				try {
					img = ImageIO.read(new File("Images/lith.png"));
					g.drawImage( img, x * BLOC_SIZE, y * BLOC_SIZE, BLOC_SIZE, BLOC_SIZE, this);
				} catch (IOException e) {
					e.printStackTrace();
				}
			}	
			
			if (color == 14) {
				
				Image img;
				try {
					img = ImageIO.read(new File("Images/litbg.png"));
					g.drawImage( img, x * BLOC_SIZE, y * BLOC_SIZE, BLOC_SIZE, BLOC_SIZE, this);
				} catch (IOException e) {
					e.printStackTrace();
				}
			}
			
			if (color == 16) {
				
				Image img;
				try {
					img = ImageIO.read(new File("Images/toilet.png"));
					g.drawImage( img, x * BLOC_SIZE, y * BLOC_SIZE, BLOC_SIZE, BLOC_SIZE, this);
				} catch (IOException e) {
					e.printStackTrace();
				}
			}
			
			if (color == 10) {
				
				Image img;
				if(object instanceof Directable) {
					int direction = ((Directable) object).getDirection(); 
					
					switch (direction) {
					case Directable.EAST:
						try {
							img = ImageIO.read(new File("Images/mario.jpg"));
							g.drawImage( img, x * BLOC_SIZE, y * BLOC_SIZE, BLOC_SIZE, BLOC_SIZE, this);
						} catch (IOException e) {
							e.printStackTrace();
						}
						break;
					
					case Directable.NORTH:
						try {
							img = ImageIO.read(new File("Images/mario.jpg"));
							g.drawImage( img, x * BLOC_SIZE, y * BLOC_SIZE, BLOC_SIZE, BLOC_SIZE, this);
						} catch (IOException e) {
							e.printStackTrace();
						}
						break;
		
					case Directable.WEST:
						try {
							img = ImageIO.read(new File("Images/mario2.png"));
							g.drawImage( img, x * BLOC_SIZE, y * BLOC_SIZE, BLOC_SIZE, BLOC_SIZE, this);
						} catch (IOException e) {
							e.printStackTrace();
						}
						break;
					case Directable.SOUTH:
						try {
							img = ImageIO.read(new File("Images/mario2.png"));
							g.drawImage( img, x * BLOC_SIZE, y * BLOC_SIZE, BLOC_SIZE, BLOC_SIZE, this);
						} catch (IOException e) {
							e.printStackTrace();
						}
						break;
						
					}
				}
			}
			
			
			// Decouper en fontions
			if(object instanceof Directable) {
				int direction = ((Directable) object).getDirection(); 
				int deltaX = 0;
				int deltaY = 0;

				switch (direction) {
				case Directable.EAST:
					deltaX = +(BLOC_SIZE-2)/2;
					break;
				case Directable.NORTH:
					deltaY = -(BLOC_SIZE-2)/2;
					break;
				case Directable.WEST:
					deltaX = -(BLOC_SIZE-2)/2;
					break;
				case Directable.SOUTH:
					deltaY = (BLOC_SIZE-2)/2;
					break;
				}

				int xCenter = x * BLOC_SIZE + (BLOC_SIZE-2)/2;
				int yCenter = y * BLOC_SIZE + (BLOC_SIZE-2)/2;
				g.drawLine(xCenter, yCenter, xCenter + deltaX, yCenter + deltaY);
			}
		}
		}
		}
	}

	public void setObjects(ArrayList<GameObject> objects) {
		this.objects = objects;
	}

	public void redraw() {
		this.repaint();
	}
}
