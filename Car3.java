
public class Car3 extends GameObject{
	
	public Car3(GameObject source){
		super(source,"car3");
    }
	
	public Car3() {
		super(0,0,"car3");
		setPosition(600,425);//set position at 600,425
		setVelocity(-9.5,0);//set velocity -9.5 at first
		setTeam(2);
		setRadius(24);
	}
	
	public Car3(double x, double y) {
		super(x,y,"car3");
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