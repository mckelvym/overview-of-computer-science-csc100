import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class BorderLayoutApp extends JFrame{
	
	static BorderLayoutApp borderLayoutApp;
	static String title = "Java BorderLayout App";
	
	static int xpos, ypos, sizex = 550, sizey = 400;
	static Dimension screen;
	static Toolkit toolkit;
	
	public static void main(String[] args){
		borderLayoutApp = new BorderLayoutApp();
		borderLayoutApp.setVisible(true);		
	}	
	BorderLayoutApp(){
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
		
		this.getContentPane().setLayout(new BorderLayout());
		this.getContentPane().add("North", new JButton("North"));
		this.getContentPane().add("South", new JButton("South"));
		this.getContentPane().add("West", new JButton("West"));
		this.getContentPane().add("East", new JButton("East"));
		this.getContentPane().add("Center", new JButton("Center"));
		this.getContentPane().add("North", new JButton("North2"));
		this.getContentPane().add("North", new JButton("North3"));
				
	    //this.getContentPane().add(new JavaCalc());//(sizex, sizey));
	}
}