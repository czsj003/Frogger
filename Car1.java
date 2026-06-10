
public class Car1 extends GameObject{
	
	public Car1(GameObject source){
		super(source,"car1");
    }
	
	public Car1() {
		super(0,0,"car1");
		setPosition(0,225);//set position at 0,255
		setVelocity(7.5,0);//set velocity 7.5 at first
		setTeam(2);
		setRadius(24);//set radius 24
	}
	
	public Car1(double x, double y) {
		super(x,y,"car1");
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