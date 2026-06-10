import java.util.Random;
import java.awt.Color;
import java.awt.Graphics;

public class Frog extends GameObject{

	public Frog(GameObject source){
		super(source,"frogger");
    }
	
	public Frog() {
		super(0,0,"frogger");
	}
	
	public Frog(double x, double y) {
		super(x,y,"frogger");
		setTeam(1);
		getKeyFocus();
	}
	
	public void keyUpPressed() {
		setPosition(getX(),getY()+50); //when key up is pressed, the y position goes up 50
	}
	
	public void keyUpReleased() {
		setPosition(getX(),getY());
	}
	
	public void keyDownPressed() {
		setPosition(getX(),getY()-50); //when key down is pressed, the y position goes down 50
	}
	
	public void keyDownReleased() {
		setPosition(getX(),getY());
	}
	
	public void keyLeftPressed() {
		setPosition(getX()-50,getY()); //when key left is pressed, the x position goes down 50
	}
	
	public void keyLeftReleased() {
		setPosition(getX(),getY());
	}
	
	public void keyRightPressed() { 
		setPosition(getX()+50,getY()); //when key right is pressed, the x position goes up 50
	}
	
	public void keyRightReleased() {
		setPosition(getX(),getY());
	}
	
	public void offLeft() {
        vanish(); //when the frog is out of border, it will die
        gameOver();
    }
	
	public void offRight() {
        vanish(); //when the frog is out of border, it will die
        gameOver();
    }
	
	public void offBottom() {
        vanish(); //when the frog is out of border, it will die
        gameOver();
    }
	
	public void die() {
        super.die();
        new Died(this); //When it die, play the die gif.
        gameOver();
    }
	
}
