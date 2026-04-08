import java.awt.Color;
import javax.swing.ImageIcon;
import javax.swing.JFrame;

public class Main {
	public static void main(String[] args) {
		
		JFrame frame = new JFrame(); //creates a frame
		frame.setTitle("This is the JFrame title"); //sets a title of frame
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); //exit out of application
		frame.setResizable(false); //prevent frame from being reset
		frame.setSize(420,420); //sets the x and y dimensions of the frame
		frame.setVisible(true); //make frame visible
		
		javax.swing.ImageIcon image;
		Object ImageIcon = image = new ImageIcon("img.jpg");
		frame.setIconImage(image.getImage());//change icon of frame
		frame.getContentPane().setBackground(new Color(123,60,167));//change color of bg

	}
}
