import java.awt.Color;
import java.awt.Font;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.border.Border;

public class Main {
	
	public static void main(String[] args) {
		
		
		ImageIcon image = new ImageIcon("img.jpg");
		
		Border border = BorderFactory.createLineBorder(Color.red);
		JLabel label = new JLabel();
		label.setText("Wassup bro");
		label.setIcon(image);
		label.setHorizontalTextPosition(JLabel.CENTER);
//		label.setVerticalTextPosition(JLabel.TOP);
		label.setForeground(new Color(0x123456));
		label.setFont(new Font("MV Boli",Font.PLAIN,50));
		label.setIconTextGap(-25);
		label.setBackground(Color.GREEN);
		label.setOpaque(true);
		label.setBorder(border);
		label.setVerticalAlignment(JLabel.CENTER);
		label.setHorizontalAlignment(JLabel.CENTER);
		//label.setBounds(100, 100, 250, 250);
		
		JFrame frame = new JFrame();
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setSize(500,500);
		//frame.setLayout(null);
		frame.setVisible(true);
		frame.add(label);
		frame.pack();
		
	}

}
