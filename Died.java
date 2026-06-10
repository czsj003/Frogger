import java.util.Random;

public class Died extends GameObject {
	   public Died(GameObject source) {
	      super(source, "death");
	      setTeam(0);
	   }
	   
	   public Died() {
	      super(0, 0, "death");
	      Random random = new Random();
	      setPosition(random.nextDouble() * screenWidth, random.nextDouble() * screenHeight);
	      setVelocity(random.nextDouble() * 10 - 5, random.nextDouble() * 10 - 5);
	   }
	   
	   public Died(double x, double y) {
	      super(x, y, "death");
	   }
	}
