package slimesSim;

import java.awt.*;
import java.util.*;

public class Slime {
	
	Random slimeMind = new Random(); 
	
	double posX = 250.0;
	double posY = 250.0;
	
	double movX = 0.0;
	double movY = 0.0;
	
	boolean direction;
	
	double scale = 1.0;
	
	int timer = 5;
			
	double size = 35 * scale;
	
	int speed = (int)(20 * scale);
	
	double counter = 0;
	
	int smellRadius = (int)(50 * scale);
	
	
	public Slime() {
				
	}
	
	
	public void update(double delta) {
		
		search(delta);
		

	}
	
	public void draw(Graphics2D g2) {
		
		g2.setColor(Color.pink);
		g2.fillOval(
				(int)(posX - size/2), 
				(int)(posY -size/2), 
				(int)size, 
				(int)size
				);
		
//		System.out.println(
//				(int)(posX - size/2) + "PosX\n" +
//				(int)(posY -size/2) + "PosY\n" +
//				(int)size + "Size\n" +
//				"==============\n"
//				);
//		
		
		
	}
	
	void search(double delta) {
		 direction = slimeMind.nextBoolean();
			
		if (direction && counter < 0) {
			
			counter = timer;
			
			movX = speed * (slimeMind.nextBoolean() ? -1:1);
			movY = 0;
			
		} else if (!direction && counter < 0) {
			
			counter = timer;
			
			movY = speed * (slimeMind.nextBoolean() ? -1:1);
			movX = 0;
			
		}
		
		System.out.println(
				"Counter: " + ((int)counter) + "\n" +
				"X Coord: " + posX + "\n" +
				"Y Coord: " + posY + "\n\n"
				);
		
		
		counter -= 1 * delta;
		
		
		posY += movY * delta;
		posX += movX * delta;
		
		
	}
	
	

}
