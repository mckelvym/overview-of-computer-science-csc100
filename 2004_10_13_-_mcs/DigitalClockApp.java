import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class DigitalClockApp extends JFrame{
	
	static DigitalClockApp digitalClockApp;
	static String title = "Digital Clock";
	
	static int xpos, ypos, sizex = 400, sizey = 100;
	static Dimension screen;
	static Toolkit toolkit;
	
	public static void main(String[] args){
		digitalClockApp = new DigitalClockApp();
		digitalClockApp.setVisible(true);		
	}	
	DigitalClockApp(){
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
		
		this.addWindowListener(new WindowAdapter(){
			public void windowClosing(WindowEvent we){
				System.out.println("\n - Digital Clock closing..");
			}
		});
		
	    this.getContentPane().add(new DigitalClock(sizex, sizey));
	}
}