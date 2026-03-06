	/**
	 * Matthew Schrum
	 * 11/14/2010
	 */

import java.awt.GridLayout;
import javax.swing.JFrame;
import javax.swing.JOptionPane;

public class Sim {

	public static void main(String[] args) {
		
		JOptionPane.showMessageDialog(null,"Biz Sim\n" +
											"Created by Matt Schrum\n\n" +
											"Directions:\n" +
											"-Hire an employee to help customers\n" +
											"-Buy inventory to sell to customers\n"+
											"-Don't run out of money!");
		//variables
		Main mainPanel = new Main();
		
		//GUI
		JFrame frame = new JFrame("Biz Sim");
		frame.setLayout(new GridLayout(1,0));
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setLocation(400, 200);
		frame.setSize(600, 500);
		frame.setResizable(false);
		frame.setVisible(true);
		
		frame.getContentPane().add(mainPanel.getPanel());

	}//end main
}//end class
