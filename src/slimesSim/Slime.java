package slimesSim;

import java.awt.*;
import java.util.*;

public class Slime {
	
	Random slimeMind = new Random(); 
	
	double posX = 250.0;
	double posY = 250.0;
	
	double movX = 0.0;
	double movY = 0.0;
	
	Vector2 velocity = Vector2.ZERO;
	
	Vector2 position = new Vector2(250.0, 250.0);
	
	Vector2 targetPosition = Vector2.ZERO;
	
	boolean tarPosAcquired = false;
	
	double angle = 0.0;
	
	boolean direction;
	
	double scale = 1.0;
	
	int timer = 5;
			
	double size = 35 * scale;
	
	double roamDiameter = 50 * scale;
	
	int speed = (int)(20 * scale);
	
	double counter = 0;
	
	int smellRadius = (int)(200 * scale);
	
	
	
	
	public Slime() {
				
	}
	
	
	public void update(double delta) {
		
		
		
		position.x += velocity.x * delta;
		position.y += velocity.y * delta;
		
//		velocity.x = speed;
//		velocity.y = speed;
//		
		search(delta);
//		angle += 0.5 * delta;
	


		

	}
	
	public void draw(Graphics2D g2) {
		
		g2.setColor(Color.pink);
		g2.fillOval(
				(int)(position.x - size/2), 
				(int)(position.y -size/2), 
				(int)size, 
				(int)size
				);
		

		g2.setColor(Color.white);
		g2.drawOval(
				(int)(position.x - roamDiameter/2), 
				(int)(position.y - roamDiameter/2), 
				(int)roamDiameter, 
				(int)roamDiameter
				);
		
		
		g2.setColor(Color.yellow);
		g2.drawOval(
				(int)(position.x - smellRadius/2), 
				(int)(position.y - smellRadius/2), 
				(int)smellRadius, 
				(int)smellRadius
				);
//		
//		g2.setColor(Color.red);
//		g2.drawLine((int)position.x, (int)position.y, (int)targetPosition.x, (int)targetPosition.y);
//		
//		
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
			
			velocity.x = speed * (slimeMind.nextBoolean() ? -1:1);
			velocity.y = 0;
			
		} else if (!direction && counter < 0) {
			
			counter = timer;
			
			velocity.y = speed * (slimeMind.nextBoolean() ? -1:1);
			velocity.x = 0;
			
		}
		
//		System.out.println(
//				"Counter: " + ((int)counter) + "\n" +
//				"X Coord: " + position.x + "\n" +
//				"Y Coord: " + position.y + "\n\n"
//				);
		
		
		
		counter -= 7 * delta;
		

		
	}
	
	void roam(double delta) {
			
//			System.out.println(
//					"====== Target Coords:" + "\n" +
//					"X: " + targetPosition.x + "\n" +
//					"Y: " + targetPosition.y + "\n\n" 
//					);
//			
//			System.out.println(
//					"====== Current Coords:" + "\n" +
//					"X: " + position.x + "\n" +
//					"Y: " + position.y + "\n\n" 
//					);
//		
//			int directions = 8;
//			
//			if (!tarPosAcquired) {
//				int i = slimeMind.nextInt(directions);
//				
//				double theta = 2 * Math.PI * (i + 1) / 8;
//			
//				targetPosition.x = (  (position.x) + (roamDiameter / 2) * Math.cos(theta)  );
//				targetPosition.y = (  (position.y) + (roamDiameter / 2) * Math.sin(theta)  ); 
//				
//				tarPosAcquired = true;
//				
//			} 
//			
//			
//			else {
//				
//				Vector2 steering = Vector2.ZERO;
//				
//				steering.x = targetPosition.x - position.x;
//				steering.y = targetPosition.y - position.y;
//				
//				position.y += (steering.y / 2) * delta;
//				position.x += (steering.x / 2) * delta;
//				
//			}
			 


		
		
		
	}
	
	

	
	

}
