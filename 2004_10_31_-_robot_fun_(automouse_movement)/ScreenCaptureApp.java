import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

class ScreenCaptureApp extends JFrame implements Runnable{
	
	// used for image capturing
	static final Toolkit tk = Toolkit.getDefaultToolkit();
	static 		 Robot robot;
	static		 Thread thread;

	// this is used for the title, position (centering) of frame
	static String Title;
	static int xpos, ypos, sizex, sizey;
	static Dimension screen;
	static Toolkit toolkit;
	
	public static void main(String[] args){(new ScreenCaptureApp(220,150,"")).setVisible(true);}	
	
	ScreenCaptureApp(int X, int Y, final String title){
		// the title of this frame
		super("Java "+title+" App");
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
		Main();	
	}
	public void run(){
		try{Thread.sleep(200);}catch(Exception e){}}
	protected void Main(){
		
		final JButton jbCapture = new JButton("DoIt()");
		final JTextArea txt1 = new JTextArea("1");
		final JTextArea txt2 = new JTextArea("2");
		
		this.getContentPane().setLayout(new GridLayout(3,2,10,10));
		this.getContentPane().add(new JLabel("X -> "));
		this.getContentPane().add(txt1);
		this.getContentPane().add(new JLabel("Y -> "));
		this.getContentPane().add(txt2);
		this.getContentPane().add(new JLabel("Move -> "));
		this.getContentPane().add(jbCapture);
		
		try{robot = new Robot();}catch(AWTException e){e.printStackTrace();}
		jbCapture.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent e){
				if((e.getSource() == jbCapture) && (robot != null)){
					try{Point p = getLocationOnScreen();
						robot.mouseMove(p.x + 30, p.y + 5);
						robot.mousePress(InputEvent.BUTTON1_MASK);
						robot.mouseMove(Integer.parseInt(txt1.getText()), Integer.parseInt(txt2.getText()));
						robot.mouseRelease(InputEvent.BUTTON1_MASK);
					}
					catch(Exception me){}
					}}});
		this.addMouseMotionListener(new MouseMotionListener(){
			public void mouseDragged(MouseEvent me){}
			public void mouseMoved(MouseEvent me){
				System.out.println(Integer.toString(me.getX()) + " " + Integer.toString(me.getY()));}
		});
	}	
	// method for showing a message dialog
	protected void msg(String string){(new JOptionPane()).showMessageDialog(this, string);}	
}