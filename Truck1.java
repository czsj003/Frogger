
public class Truck1 extends GameObject{
	
	public Truck1(GameObject source){
		super(source,"truck1");
    }
	
	public Truck1() {
		super(0,0,"truck1");
		setPosition(0,125);//set position at 0,125
		setVelocity(3,0);//set velocity 3 at first
		setTeam(2);
		setRadius(24);
	}
	
	public Truck1(double x, double y) {
		super(x,y,"truck1");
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
