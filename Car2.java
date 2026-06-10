
public class Car2 extends GameObject{
	
	public Car2(GameObject source){
		super(source,"car2");
    }
	
	public Car2() {
		super(0,0,"car2");
		setPosition(0,475);//set position at 0,475
		setVelocity(8.5,0);//set velocity 8.5 at first
		setTeam(2);
		setRadius(24);
	}
	
	public Car2(double x, double y) {
		super(x,y,"car2");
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