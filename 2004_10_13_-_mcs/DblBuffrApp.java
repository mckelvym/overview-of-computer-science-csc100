import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class DblBuffrApp extends JFrame{
	
	static DblBuffrApp dblBuffrApp;
	static String title = "ScreenSaver";
	
	static int xpos, ypos, sizex = 1000, sizey = 700;
	static Dimension screen;
	static Toolkit toolkit;
	
	public static void main(String[] args){
		dblBuffrApp = new DblBuffrApp();
		dblBuffrApp.setVisible(true);		
	}	
	DblBuffrApp(){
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
				System.out.println("\n - ScreenSaverApp closing..");
			}
		});
		//System.out.println(fileDialog.getFilenameFilter());
    	
	    //JFileChooser chooser = new JFileChooser();
	    // Note: source for ExampleFileFilter can be found in FileChooserDemo,
	    // under the demo/jfc directory in the JDK.
	    //ExampleFileFilter filter = new ExampleFileFilter();
	    //filter.addExtension("jpg");
	    //filter.addExtension("gif");
	    //filter.setDescription("JPG & GIF Images");
	    //chooser.setFileFilter(filter);
	    //int returnVal = chooser.showOpenDialog(parent);
	    //if(returnVal == JFileChooser.APPROVE_OPTION) {
	    //   System.out.println("You chose to open this file: " +
	    //        chooser.getSelectedFile().getName());

		(new JOptionPane()).showMessageDialog(this, "Pick a small image file (*.jpg).");
		FileDialog fileDialog = new FileDialog(this, "Open", FileDialog.LOAD);
    	fileDialog.show();		
    	this.getContentPane().add(new DblBuffrApplet(sizex, sizey, fileDialog.getDirectory()+fileDialog.getFile()));
	} 
}