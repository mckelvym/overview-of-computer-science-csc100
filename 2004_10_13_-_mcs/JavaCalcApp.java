import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class JavaCalcApp extends JFrame{
	
	static JavaCalcApp javaCalcApp;
	static String title = "Java Calculator App";
	
	static int xpos, ypos, sizex = 550, sizey = 400;
	static Dimension screen;
	static Toolkit toolkit;
	
	public static void main(String[] args){
		javaCalcApp = new JavaCalcApp();
		javaCalcApp.setVisible(true);		
	}	
	JavaCalcApp(){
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
				System.out.println("\n - JavaCalcApp closing..");
			}
		});
		
	    this.getContentPane().add(new JavaCalc());//(sizex, sizey));
	}
}