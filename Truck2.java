
public class Truck2 extends GameObject{
	
	public Truck2(GameObject source){
		super(source,"truck2");
    }
	
	public Truck2() {
		super(0,0,"truck2");
		setPosition(0,375);//set position at 0,375
		setVelocity(3,0);//set velocity 3 at first
		setTeam(2);
		setRadius(24);
	}
	
	public Truck2(double x, double y) {
		super(x,y,"truck2");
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