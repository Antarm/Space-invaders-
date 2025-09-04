import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class SpaceInvaders extends JFrame{
	SpaceInvadersPanel game= new SpaceInvadersPanel();
		//Frame
    public SpaceInvaders() {
		super("Space Invaders");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		add(game);
		pack();  // set the size of my Frame exactly big enough to hold the contents
		setVisible(true);
    }
    
    public static void main(String[] arguments) {
		SpaceInvaders frame = new SpaceInvaders();		
    }
}