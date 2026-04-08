import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;

public class MyFrame extends JFrame implements ActionListener{
	
	JButton button;
	MyFrame(){
		
		ImageIcon icon1 = new ImageIcon("img.jpg");
		ImageIcon icon2 = new ImageIcon("img.jpg");
		
		
		button = new JButton();
		button.setBounds(200, 100, 100, 50);
		button.setText("im button");
		button.addActionListener(this);
		button.setFocusable(false);
		button.setIcon(icon1);
		
		
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setLayout(null);
		this.setSize(500,500);
		this.setVisible(true);
		this.add(button);
		this.add(label);
		
	}
	@Override
	public void actionPerformed(ActionEvent e) {
		if(e.getSource()==button) {
//			System.out.println("Damn");
			//button.setEnabled(false);
			label.setVisible(true);
			
		}
		
	}

}
