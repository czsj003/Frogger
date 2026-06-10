/*
 * Created on Nov 10, 2004
 * for BLA Computer Programming, 2004-2005
 * (asteroids)
 */

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Image;
import java.util.Random;

/**
 * The Game class contains the static methods restart() and step(), which describe
 * what needs to happen when a new game starts, and during each frame of a game.
 * You can use the step() method to program in things like the appearance of asteroids
 * that need to happen with certain timing. A new game is always begun by the creation
 * of a new Game object, so that that Game's step() is called first out of all objects.
 */
public class Game extends GameObject {
    /*
     * A game is constructed once, at the very start of each game.
     * Instance variable are created, so the speed of car will change based on the level
     */
	private int counter = 0;
	private int level = 1; //Start with level 1.
	private Frog j;
	private Truck1 t;
	private Truck2 i;
	private Car1 c;
	private Snowmobile s;
	private Traincar tc;
	private Traincar1 bc;
	private Car2 b;
	private Car3 a;
	private int time = 6; //The time for first level is 6 seconds.
	
    public Game() {
    	super();
    	j = new Frog(312.5,75);
    }
    
    public void draw(Graphics g) {
    	/*
    	 * Timer print out how much time left
    	 */
    	String number = Integer.toString(time);
    	setPosition(500,25);
    	drawString(g,"Timeleft: " + number,Color.white);
    	
    	/*
    	 * Print out the number of level on the left down corner
    	 */
    	String l = Integer.toString(level);
    	setPosition(30,25);
    	drawString(g,"Level " + l,Color.white);
    	super.draw(g);
    }
    
    
    public void step() {
    	if(j.getY()>575) { //when frog is overTop, set back to where is start and reset time and level + 1
    		level = level + 1;
    		j.setPosition(312.5,75);
    		if(level==1) {
        		time=6;
        	}
    		if(level==2) {
        		time=7;
        	}
    		if(level==3) {
        		time=8;
        	}
    		if(level==4) {
        		time=8;
        	}
    		if(level==5) {
        		time=9;
        	}
    		if(level==6) {
        		time=9;
        	}
    		if(level==7) {
        		time=10;
        	}
    		if(level==8) {
        		time=12;
        	}
    		if(level==8) {
        		time=15;
        	}
    	}
    	if(level==1) {
    		if(counter%70==0) { //every 3.5 seconds, a traincar create
        		tc = new Traincar();
        		bc = new Traincar1();
        	}
        	if(counter%70==0) { //every 3.5 seconds, a snow mobile create
        		s = new Snowmobile();
        	}
        	if(counter%65==0) { //every 3.25 seconds, a small truck create
        		t = new Truck1();
        	}
        	if(counter%85==0) { //every 4.25 seconds, a big truck create
        		i = new Truck2();
        	}
        	if(counter%75==0) { //every 3.75 seconds, a car create
        		c = new Car1();
        		b = new Car2();
        		a = new Car3();
        	}
        	counter++;
    	}
    	if(level==2) {
    		if(counter%55==0) { //every 2.75 seconds, a traincar create
        		tc = new Traincar();
        		bc = new Traincar1();
        		tc.setVelocity(-15, 0); //setVelocity to -15
        		bc.setVelocity(-15, 0);
        	}
        	if(counter%55==0) { //every 2.75 seconds, a snow mobile create
        		s = new Snowmobile();
        		s.setVelocity(-9,0); //set velocity to -9
        	}
        	if(counter%50==0) { //every 2.5 seconds, a small truck create
        		t = new Truck1();
        		t.setVelocity(5,0); //set velocity to 5
        	}
        	if(counter%70==0) { //every 3.5 seconds, a big truck create
        		i = new Truck2();
        		i.setVelocity(5,0); //set velocity to 5
        	}
        	if(counter%60==0) { //every 3 seconds, a car create
        		c = new Car1();
        		c.setVelocity(10,0); //set velocity to 10,11,-12
        		b = new Car2();
        		b.setVelocity(11,0);
        		a = new Car3();
        		a.setVelocity(-12,0);
        	}
        	counter++;
    	}
    	if(level==3) {
    		
    		if(counter%45==0) { //every 2.25 seconds, a traincar create
        		tc = new Traincar();
        		bc = new Traincar1();
        		tc.setVelocity(-18, 0); //setVelocity to -18
        		bc.setVelocity(-18, 0);
        	}
        	if(counter%45==0) { //every 2.25 seconds, a snow mobile create
        		s = new Snowmobile();
        		s.setVelocity(-12,0); //setVelocity to -12
        	}
        	if(counter%40==0) { //every 2 seconds, a snow mobile create
        		t = new Truck1();
        		t.setVelocity(7,0); //setVelocity to 7
        	}
        	if(counter%60==0) { //every 3 seconds, a snow mobile create
        		i = new Truck2();
        		i.setVelocity(7,0); //setVelocity to 7
        	}
        	if(counter%50==0) { //every 2.5 seconds, a snow mobile create
        		c = new Car1();
        		c.setVelocity(12,0); //setVelocity to 12,13,-14
        		b = new Car2();
        		b.setVelocity(13,0);
        		a = new Car3();
        		a.setVelocity(-14,0);
        	}
        	counter++;
    	}
    	if(level==4) {
    		
    		if(counter%35==0) { //every 1.75 seconds, a snow mobile create
        		tc = new Traincar();
        		bc = new Traincar1();
        		tc.setVelocity(-20, 0); //setVelocity to -20
        		bc.setVelocity(-20, 0);
        	}
        	if(counter%35==0) { //every 1.75 seconds, a snow mobile create
        		s = new Snowmobile();
        		s.setVelocity(-15,0); //setVelocity to -15
        	}
        	if(counter%40==0) { //every 2 seconds, a snow mobile create
        		t = new Truck1();
        		t.setVelocity(5,0); //setVelocity to 5
        	}
        	if(counter%50==0) { //every 2.5 seconds, a snow mobile create
        		i = new Truck2();
        		i.setVelocity(5,0); //setVelocity to 5
        	}
        	if(counter%40==0) { //every 2 seconds, a snow mobile create
        		c = new Car1();
        		c.setVelocity(14,0); //setVelocity to 14,15,-16
        		b = new Car2();
        		b.setVelocity(15,0);
        		a = new Car3();
        		a.setVelocity(-16,0);
        	}
        	counter++;
    	}
    	if(level==5) {
    		
    		if(counter%30==0) { //every 1.5 seconds, a snow mobile create
    			
        		tc = new Traincar();
        		bc = new Traincar1();
        		tc.setVelocity(-23, 0); //setVelocity to -23
        		bc.setVelocity(-23, 0);
        	}
        	if(counter%30==0) { //every 1.5 seconds, a snow mobile create
        		
        		s = new Snowmobile();
        		s.setVelocity(-18,0); //setVelocity to -18
        	}
        	if(counter%35==0) { //every 1.75 seconds, a snow mobile create
        		
        		t = new Truck1();
        		t.setVelocity(5,0); //setVelocity to 5
        	}
        	if(counter%45==0) { //every 2.25 seconds, a snow mobile create
        		i = new Truck2();
        		i.setVelocity(5,0); //setVelocity to 5
        	}
        	if(counter%30==0) { //every 1.5 seconds, a snow mobile create
        		c = new Car1();
        		c.setVelocity(14,0); //setVelocity to 14,15,-16
        		b = new Car2();
        		b.setVelocity(15,0);
        		a = new Car3();
        		a.setVelocity(-16,0);
        	}
        	counter++;
    	}
    	if(level==6) {
    		
    		if(counter%20==0) { //every 1 seconds, a snow mobile create
        		tc = new Traincar();
        		bc = new Traincar1();
        		tc.setVelocity(-25, 0); //setVelocity to -25
        		bc.setVelocity(-25, 0);
        	}
        	if(counter%20==0) { //every 1 seconds, a snow mobile create
        		s = new Snowmobile();
        		s.setVelocity(-20,0); //setVelocity to -20
        	}
        	if(counter%35==0) { //every 1.75 seconds, a snow mobile create
        		t = new Truck1();
        		t.setVelocity(6,0); //setVelocity to 6
        	}
        	if(counter%40==0) { //every 2 seconds, a snow mobile create
        		i = new Truck2();
        		i.setVelocity(6,0); //setVelocity to 6
        	}
        	if(counter%20==0) { //every 1 seconds, a snow mobile create
        		c = new Car1();
        		c.setVelocity(16,0); //setVelocity to 16,17,-18
        		b = new Car2();
        		b.setVelocity(17,0);
        		a = new Car3();
        		a.setVelocity(-18,0);
        	}
        	counter++;
    	}
    	if(level==7) {
    		
    		if(counter%15==0) { //every 0.75 seconds, a snow mobile create
        		tc = new Traincar();
        		bc = new Traincar1();
        		tc.setVelocity(-25, 0); //setVelocity to -25
        		bc.setVelocity(-25, 0);
        	}
        	if(counter%15==0) { //every 0.75 seconds, a snow mobile create
        		
        		s = new Snowmobile();
        		s.setVelocity(-20,0); //setVelocity to -20
        	}
        	if(counter%30==0) { //every 1.5 seconds, a snow mobile create
        		
        		t = new Truck1();
        		t.setVelocity(7,0); //setVelocity to 7
        	}
        	if(counter%35==0) { //every 1.75 seconds, a snow mobile create
        		
        		i = new Truck2();
        		i.setVelocity(7,0); //setVelocity to 7
        	}
        	if(counter%20==0) { //every 1 seconds, a snow mobile create
        		
        		c = new Car1();
        		c.setVelocity(18,0); //setVelocity to 18,19,-20
        		b = new Car2();
        		b.setVelocity(19,0);
        		a = new Car3();
        		a.setVelocity(-20,0);
        	}
        	counter++;
    	}
    	if(level==8) {
    		if(counter%10==0) { //every 0.5 seconds, a snow mobile create
        		tc = new Traincar();
        		bc = new Traincar1();
        		tc.setVelocity(-30, 0); //setVelocity to -30
        		bc.setVelocity(-30, 0);
        	}
        	if(counter%10==0) { //every 0.5 seconds, a snow mobile create
        		s = new Snowmobile();
        		s.setVelocity(-25,0); //setVelocity to -25
        	}
        	if(counter%25==0) { //every 1.25 seconds, a snow mobile create
        		t = new Truck1();
        		t.setVelocity(9,0); //setVelocity to 9
        	}
        	if(counter%30==0) { //every 1.5 seconds, a snow mobile create
        		i = new Truck2();
        		i.setVelocity(9,0); //setVelocity to 9
        	}
        	if(counter%15==0) { //every 0.75 seconds, a snow mobile create
        		c = new Car1();
        		c.setVelocity(20,0); //setVelocity to 20,21,-22
        		b = new Car2();
        		b.setVelocity(21,0);
        		a = new Car3();
        		a.setVelocity(-22,0);
        	}
        	counter++;
    	}
    	if(level==9) {
    		if(counter%10==0) { //every 0.5 seconds, a snow mobile create
        		tc = new Traincar();
        		bc = new Traincar1();
        		tc.setVelocity(-35, 0); //setVelocity to -35
        		bc.setVelocity(-35, 0);
        	}
        	if(counter%10==0) { //every 0.5 seconds, a snow mobile create
        		s = new Snowmobile();
        		s.setVelocity(-30,0); //setVelocity to -30
        	}
        	if(counter%20==0) { //every 1 seconds, a snow mobile create
        		t = new Truck1();
        		t.setVelocity(11,0); //setVelocity to 11
        	}
        	if(counter%25==0) { //every 1.25 seconds, a snow mobile create
        		i = new Truck2();
        		i.setVelocity(11,0); //setVelocity to 11
        	}
        	if(counter%10==0) { //every 0.5 seconds, a snow mobile create
        		c = new Car1();
        		c.setVelocity(20,0); //setVelocity to 20,21,-22
        		b = new Car2();
        		b.setVelocity(21,0);
        		a = new Car3();
        		a.setVelocity(-22,0);
        	}
        	counter++;
    	}
    	if(level>=10) { //The game is passed when the level 10 is complete
    		gamePass();
    	}
    	if(counter%20==0) { //set the timer counter%20 equals 1 seconds
    		if(time>0) {
    			time--;
    		}
    	}
    	if(time==0) { //When the time is up, the frog will die, game is end
    		j.die();
    	}
    	super.step();
	}
    

}
    
