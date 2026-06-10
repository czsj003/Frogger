
public class Snowmobile extends GameObject{

	public Snowmobile(GameObject source){
		super(source,"snowmobile");
    }
	
	public Snowmobile() {
		super(0,0,"snowmobile");
		setPosition(600,275);//set position at 600,275
		setVelocity(-5,0);//set velocity -5 at first
		setTeam(2);
		setRadius(24);
	}
	
	public Snowmobile(double x, double y) {
		super(x,y,"snowmobile");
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