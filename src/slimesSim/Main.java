package slimesSim;

import java.awt.*;
import javax.swing.*;

public class Main {
	
	public static void main(String [] args) {
		
		JFrame window = new JFrame();
		window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		window.setSize(new Dimension(500, 500));
		window.setResizable(true);
		window.setVisible(true);
		window.setLocationRelativeTo(null);
//		window.setLayout(null);
		window.setTitle("Slime Sim");
		
		GamePanel game = new GamePanel();
		
		window.add(game);
		window.pack();
		
		game.startThread();
//		game.startGameThread();
		
	}

}
