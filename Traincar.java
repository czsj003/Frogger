
public class Traincar extends GameObject{

	public Traincar(GameObject source){
		super(source,"traincar");
    }
	
	public Traincar() {
		super(0,0,"traincar");
		setPosition(600,175);//set position at 600,175
		setVelocity(-10,0);//set velocity -10 at first
		setTeam(2);
		setRadius(24);
	}
	
	public Traincar(double x, double y) {
		super(x,y,"traincar");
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
