import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

class _JFrame extends JFrame{
	
	static String Title;
	static int xpos, ypos, sizex, sizey;
	static Dimension screen;
	static Toolkit toolkit;
	
	//public static void main(String[] args){(new _JFrame(400,100,"")).setVisible(true);}	
	_JFrame(int X, int Y, final String title){
		// the title of this frame
		super("Java "+title+" Application");
		sizex = X;sizey = Y;
		this.setSize(sizex, sizey);
		// get the toolkit (used for screen size)
		toolkit = this.getToolkit();
		screen = toolkit.getScreenSize();
		// convert pixel width and height into an integer
		xpos = (int)(screen.getWidth());
		ypos = (int)(screen.getHeight());
		// centers this frame on the screen
		this.setLocation((int)((xpos - sizex)/2), (int)((ypos - sizey)/2.5));
		this.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
		
		this.setResizable(false);
		try{this.setAlwaysOnTop(true);}catch(Exception e){}
        
		this.addWindowListener(new WindowAdapter(){
			public void windowClosing(WindowEvent we){
				System.out.println("\n - "+title+" closing..");
				System.exit(0);}});		
	}
	public void reSize(int x, int y){
		sizex = x;
		sizey = y;
		this.setSize(sizex, sizey);
		this.setLocation((int)((xpos - sizex)/2), (int)((ypos - sizey)/2.5));}
	public void addJApplet(JApplet jApplet){
		this.getContentPane().add(jApplet, BorderLayout.CENTER);
		jApplet.init();}		
}