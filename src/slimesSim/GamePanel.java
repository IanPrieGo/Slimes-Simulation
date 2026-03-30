package slimesSim;

import java.awt.*;

import javax.swing.*;

public class GamePanel extends JPanel implements Runnable{

	private static final long serialVersionUID = 1L;
	
	public static final double OneNanoSecond = 1.0 /1000000000.0;
	
	Thread gameThread;
	
	InputHandler inpHan = new InputHandler();
	
	Slime pinkSlime = new Slime();
	
	
	int FPS = 24; //Frame rate al que se dibujara el juego en la pantalla
	
	public static int oneSecondInNano = 1000000000;
	
	public GamePanel() {
		
		this.setPreferredSize(new Dimension(500, 500));
		this.setBackground(Color.black);
//		this.setLocation(0, 0);
		
	}
	
	public void mainUpdate(double delta) {
		
		pinkSlime.update(delta);
		
	}
	
	public void paintComponent(Graphics g) {
		
		super.paintComponent(g);
		
		Graphics2D g2 = (Graphics2D)g;
		
		pinkSlime.draw(g2);
		
	}

	
	public void startThread() {
		gameThread = new Thread(this);
		gameThread.start();
	}
	
	
	@Override
	public void run() {
		
//		System.out.println("Game Loop Running");
//		
//		System.out.println(inpHan.W_keyPressed);
		
		double currentTime;
		double lastTime = System.nanoTime();
		double delta;
				
//		System.out.println(OneNanoSecond);
		
		while(true) {
			
//			System.out.println("======== Update: " + updateCounter);
//			
//			System.out.println("LastTime: " + String.valueOf(lastTime));
			
			currentTime = System.nanoTime();
			
//			System.out.println("CurrentTime: " + currentTime);
			
			delta = (currentTime - lastTime) / oneSecondInNano;
			
//			System.out.println("DeltaTime: " + delta);
//			System.out.println("\n");
			
			lastTime = currentTime;
			
			
			mainUpdate(delta);
			
			repaint();
			
//			updateCounter ++;
			
		}

		
	}
	


}


