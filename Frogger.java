/*
 * Created on Nov 6, 2004
 * for BLA Computer Programming, 2004-2005
 * (asteroids)
 */

import java.applet.Applet;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.util.Timer;
import java.util.TimerTask;

/*
 * Asteroids is a game in which you, in a spaceship moving back and forth at the
 * bottom of the screen, try to dodge the asteroids falling toward you from the
 * top of the screen.
 * 
 * This file is the main applet. It takes care of drawing and of receiving events.
 * Key events are forwarded to the GameObject class.
 */
public class Frogger extends Applet implements MouseListener {
    private Image buffer = null;
    private Timer timer = null;
    private static Frogger instance;
    
    public void init() {
        instance = this;
        addKeyListener(GameObject.getKeyInterpreter());
        addMouseListener(this);
        setSize((int)GameObject.screenWidth, (int)GameObject.screenHeight);
        buffer = createImage((int)GameObject.screenWidth, (int)GameObject.screenHeight);
    }
    
    public void stop() {
        if(timer != null) {
            timer.cancel();
        }
    }

    public void start() {
        if(timer != null) {
            timer.cancel();
        }
        timer = new Timer();
        
        timer.scheduleAtFixedRate(new TimerTask() {
            public void run() {
                GameObject.stepAll();
                repaint();
            }
        }, 1000, 50);
    }
    
    public void update(Graphics g) { // draw the game screen, and all the picture start
    	new GameObject(300,25,"word");
    	Color a = new Color(0,155,0);
    	Color b = new Color(128,128,128);
        Graphics bufgc = buffer.getGraphics();
        bufgc.setColor(Color.black);
        bufgc.fillRect(0, 0, getWidth(), getHeight());
        
        Graphics j = buffer.getGraphics();
        j.setColor(a);
        j.fillRect(0, 500, getWidth(), 50);
        
        Graphics e = buffer.getGraphics();
        e.setColor(a);
        e.fillRect(0, 250, getWidth(), 50);
        
        Graphics v = buffer.getGraphics();
        v.setColor(a);
        v.fillRect(0, 0, getWidth(), 50);
        
        Graphics t = buffer.getGraphics();
        t.setColor(b);
        t.fillRect(0, 449, getWidth(), 2);
        
        Graphics q = buffer.getGraphics();
        q.setColor(b);
        q.fillRect(0, 399, getWidth(), 2);
        
        Graphics w = buffer.getGraphics();
        w.setColor(b);
        w.fillRect(0, 349, getWidth(), 2);
        
        Graphics u = buffer.getGraphics();
        u.setColor(b);
        u.fillRect(0, 199, getWidth(), 2);
        
        Graphics p = buffer.getGraphics();
        p.setColor(b);
        p.fillRect(0, 149, getWidth(), 2);
        
        Graphics x = buffer.getGraphics();
        x.setColor(b);
        x.fillRect(0, 99, getWidth(), 2);
        
        GameObject.drawAll(bufgc);
        g.drawImage(buffer, 0, 0, this);
        if(GameObject.isGameOver()) {
            g.setColor(Color.WHITE);
            g.drawString("Click to begin.", getWidth() / 2 - 50, getHeight() / 2 - 60);
        }
        if(GameObject.isGamePass()) {
        	g.setColor(Color.WHITE);
            g.drawString("Congratulation! You have complete the game!", getWidth() / 2 - 140, getHeight() / 2 - 110);
        }
    }
    
    public static Frogger getInstance() {
        return instance;
    }
    
    /* * * Implementation of MouseListener * * */
    public void mouseClicked(MouseEvent event) {
    }

    public void mousePressed(MouseEvent event) {
        requestFocus();
        if(GameObject.isGameOver()) {
            GameObject.newGame();
        }
    }

    public void mouseReleased(MouseEvent event) {
    }

    public void mouseEntered(MouseEvent event) {
    }

    public void mouseExited(MouseEvent event) {
    }

}
