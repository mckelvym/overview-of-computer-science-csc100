import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Checkboxes extends JFrame{
	
	static Checkboxes checkboxes;
	static String title = "Java Checkboxes App";
	
	static int xpos, ypos, sizex = 550, sizey = 400;
	static Dimension screen;
	static Toolkit toolkit;
	
	public static void main(String[] args){
		checkboxes = new Checkboxes();
		checkboxes.setVisible(true);		
	}	
	Checkboxes(){
		// the title of this frame
		super(title);
		this.setSize(sizex, sizey);
		// get the toolkit (used for screen size)
		toolkit = this.getToolkit();
		screen = toolkit.getScreenSize();
		// convert pixel width and height into an integer
		xpos = (int)(screen.getWidth());
		ypos = (int)(screen.getHeight());
		// centers this frame on the screen
		this.setLocation((xpos - sizex)/2, (ypos - sizey)/2);
		this.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        
		this.addWindowListener(new WindowAdapter(){
			public void windowClosing(WindowEvent we){
				System.out.println("\n - Checkboxes App closing..");
			}
		});
		
		
		JPanel jp = new JPanel(new GridLayout(0,1));
		ButtonGroup bg = new ButtonGroup();
		JRadioButton one = new JRadioButton("1",true);
		JRadioButton two = new JRadioButton("2",false);
		JRadioButton three = new JRadioButton("3",false);
			
		bg.add(one);
		bg.add(two);
		bg.add(three);
		jp.add(one);
		jp.add(two);
		jp.add(three);
		
		this.getContentPane().setLayout(new GridLayout(2,1));
		this.getContentPane().add(new JCheckBox("Check me", false));
		this.getContentPane().add(jp);
				
	    //this.getContentPane().add(new JavaCalc());//(sizex, sizey));
	}
}