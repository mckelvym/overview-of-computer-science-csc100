import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.util.*;

public class _JFrame extends JFrame{
	
	static private boolean isAlwaysOnTop;
	static private boolean isResizable;
	static private String Title;
	static private int pixelWidth, pixelHeight, frameWidth, frameHeight;
	static private Dimension screenDimension;
	static private Toolkit toolkit;
	
	public static void main(String[] args){(new _JFrame(400,100,"",true,false)).setVisible(true);}	

	public _JFrame(int X, int Y, final String title, boolean is_Resizable, boolean is_AlwaysOnTop){
		// the title of this frame
		super("Java " + title + " Application");
		// set the local size variables based on the parameters passed
		frameWidth = X;
		frameHeight = Y;
		// set the title variable from the parameter passed
		Title = title;
		// set the variable for resizability
		isResizable = is_Resizable;
		// set the variable for always-on-top
		isAlwaysOnTop = is_AlwaysOnTop;
		// set the size of this frame
		this.setSize(frameWidth, frameHeight);
		// get the toolkit (used for screen size)
		toolkit = this.getToolkit();
		// gets the dimensions of the current screen
		screenDimension = toolkit.getScreenSize();
		// convert pixel width and height into a integers
		pixelWidth = (int)(screenDimension.getWidth());
		pixelHeight = (int)(screenDimension.getHeight());
		// centers this frame on the screen
		this.setLocation((int)((pixelWidth - frameWidth)/2), (int)((pixelHeight - frameHeight)/2.5));
		// set the frame to dispose when closed
		this.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
		// allow resize?
		this.setResizable(isResizable);
		// always on top?
		try{this.setAlwaysOnTop(isAlwaysOnTop);}catch(Exception e){}
        // do what when the window is closing?
		this.addWindowListener(new WindowAdapter(){
			public void windowClosing(WindowEvent we){
				System.out.println("\n - "+Title+" closing..");
				System.exit(0);}});	
		// do what when focus changes to/from the frame?
		this.addWindowFocusListener(new WindowFocusListener(){
			public void windowGainedFocus(WindowEvent we){}
			public void windowLostFocus(WindowEvent we){} });
		Main();	
	}
	private void Main(){
		UIManager lookAndFeel = new UIManager();
		try{lookAndFeel.setLookAndFeel("com.sun.java.swing.plaf.motif.MotifLookAndFeel");}
        catch(ClassNotFoundException e){IO.outL("ClassNotFoundException");}
        catch(UnsupportedLookAndFeelException e){IO.outL("UnsupportedLookAndFeelException");}
        catch(IllegalAccessException e){IO.outL("IllegalAccessException");}
        catch(InstantiationException e){IO.outL("InstallationException");}
        catch(Exception e){IO.outL("ClassNotFoundException");}
        
        IO.out("Resolution: ");IO.outL(toolkit.getScreenResolution());
        JButton jbutton = new JButton("Click Me");
        this.getContentPane().add(jbutton);
        jbutton.addActionListener(new ActionListener(){
        	public void actionPerformed(ActionEvent e){
        			IO.outL("Beep()");
        			toolkit.beep();
        			IO.outL("Create Image()");
        			Image image = toolkit.createImage("gkredneck.jpg");
        			printIt();
        	}
        });
	}
	private void printIt(){
//		PrintJob pj = (ToolKit).getPrintJob(Frame frame, String jobtitle, Properties props)
		PrintJob printjob = toolkit.getPrintJob(this,"Test Page..", null);
		if(printjob != null){
			Graphics g = printjob.getGraphics();
//		this.printAll(g);
			g.drawString("Printed Text",10,10);
			g.dispose();
			printjob.end();
		}
	}
	// if this is used in an Applet/Application, allows easy resizing of this frame
	public final void reSize(int X, int Y){
		frameWidth = X;
		frameHeight = Y;
		this.setSize(frameWidth, frameHeight);
		this.setLocation((int)((pixelWidth - frameWidth)/2), (int)((pixelHeight - frameHeight)/2));}
	// gets width of frame
	public final int getWidth(){return frameWidth;}
	// gets height of frame
	public final int getHeight(){return frameHeight;}
	// gets the screen dimensions
	public final Dimension getScreenSize(){return screenDimension;}
	// gets the title of this frame
	public final String getTitle(){return Title;}
	// is the frame resizable?
	public final boolean isResizable(){return isResizable;}
	// set if resizable or not
//	public final void setResizable(boolean x){this.setResizable(x);}
	// is the frame always-on-top?
	public final boolean isOnTop(){return isAlwaysOnTop;}
	// set if frame is always-on-top
	public final void setOnTop(boolean x){
		isAlwaysOnTop = x;
		try{this.setAlwaysOnTop(isAlwaysOnTop);}catch(Exception e){}}
	// if this is used in an Applet/Application, allows easy adding of JApplets
	public final void addJApplet(JApplet jApplet){
		this.getContentPane().add(jApplet, BorderLayout.CENTER);
		jApplet.init();
		jApplet.start();}		
}

/*
 *createCustomCursor(Image cursor,
                                 Point hotSpot,
                                 String name)
*/