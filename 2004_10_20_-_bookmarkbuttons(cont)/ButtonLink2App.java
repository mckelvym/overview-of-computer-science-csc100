import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ButtonLink2App extends JFrame{
	
	static ButtonLink2App buttonLink2App;
	static String title = "Java ButtonLink2App App";
	
	static int xpos, ypos, sizex = 550, sizey = 400;
	static Dimension screen;
	static Toolkit toolkit;
	
	public static void main(String[] args){
		buttonLink2App = new ButtonLink2App();
		buttonLink2App.setVisible(true);		
	}	
	ButtonLink2App(){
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
				System.out.println("\n - ButtonLink2App closing..");
			}
		});
		
		ButtonLink2 bl2 = new ButtonLink2();
		bl2.init();
		this.getContentPane().add(bl2);
		
	}	
}