package Controller;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

import Model.Game;

public class Keyboard implements KeyListener {
    private Game game;
    private int i;

    public Keyboard(Game game) {
        this.game = game;
        i=0;
        
    }

    @Override
    public void keyPressed(KeyEvent event) {
        int key = event.getKeyCode();

        switch (key) {
        case KeyEvent.VK_RIGHT:
            game.movePlayer(1, 0);
            break;
        case KeyEvent.VK_LEFT:
            game.movePlayer(-1, 0);
            break;
        case KeyEvent.VK_DOWN:
            game.movePlayer(0, 1);
            break;
        case KeyEvent.VK_UP:
            game.movePlayer(0, -1);
             break;
        case KeyEvent.VK_SPACE:
             game.action();
             break;
        case KeyEvent.VK_Q:
             game.stop();
             break;
        case KeyEvent.VK_P:
             game.playerPos();
        case KeyEvent.VK_E:
            game.eat();
            break;
        case KeyEvent.VK_F:
            game.food();
            break;
        case KeyEvent.VK_A:
            game.adoption();
            break;
        case KeyEvent.VK_T:
            game.take();
            break;
        case KeyEvent.VK_I:
            game.inventory();
            break;
        case KeyEvent.VK_S:
            game.save();
            break;
        case KeyEvent.VK_C:
            game.charger();
            break;
        case KeyEvent.VK_ENTER:
        	if (i!=2) {
        		i+=1;
        	    game.change(i);
        	}
        	else {
        		i=0;
        		game.change(i);
        	}
        	
        }
    }

    @Override
    public void keyTyped(KeyEvent e) {
    }

    @Override
    public void keyReleased(KeyEvent e) {
    }
}
