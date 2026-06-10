
public class Traincar1 extends GameObject{

	public Traincar1(GameObject source){
		super(source,"traincar1");
    }
	
	public Traincar1() {
		super(0,0,"traincar1");
		setPosition(600,525);//set position at 600,525
		setVelocity(-10,0);//set velocity -10 at first
		setTeam(2);
		setRadius(24);
	}
	
	public Traincar1(double x, double y) {
		super(x,y,"traincar1");
	}
	
	public void offLeft() {
        vanish();
    }
	
	public void offRight() {
        vanish();
    }
	
	public void collision(GameObject other) {
		if(other instanceof Frog) {//when collide with frog, do nothing
	
		}
	}
	
}