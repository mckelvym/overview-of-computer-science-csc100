import java.awt.*;
import java.awt.event.*;
import java.awt.datatransfer.*;
import javax.swing.*;
import javax.imageio.*;
import java.io.*;
import java.awt.image.*;

class ScreenCaptureApp extends JFrame implements Transferable, Runnable{
	
	// used for image capturing
	static final Toolkit tk = Toolkit.getDefaultToolkit();
	static final Clipboard clipboard = tk.getSystemClipboard();
	static 		 BufferedImage bufferedImage = null;
	static 		 Image image = null;
	static 		 Rectangle rectangle;
	static 		 Robot robot;
	static		 Thread thread;

	// this is used for the title, position (centering) of frame
	static String Title;
	static int xpos, ypos, sizex, sizey;
	static Dimension screen;
	static Toolkit toolkit;
	
	public static void main(String[] args){(new ScreenCaptureApp(220,100,"ScrCap")).setVisible(true);}	
	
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
		try{Thread.sleep(200);}catch(Exception e){}
		captureImage();}
	protected void Main(){
		
		final JButton jbCapture = new JButton("* Screen Capture *");
		final JButton jbSave = new JButton("  Save Capture  ");
		
		this.getContentPane().setLayout(new GridLayout(2,1,10,10));
		this.getContentPane().add(jbCapture);
		this.getContentPane().add(jbSave);
		
		try{robot = new Robot();}catch(AWTException e){e.printStackTrace();}
		rectangle = new Rectangle(screen);
		
		jbCapture.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent e){
				if((e.getSource() == jbCapture) && (robot != null)){
					initializeCapture();}}});
		jbSave.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent e){
				if(e.getSource() == jbSave){
					if(bufferedImage != null){promptSave();}
					else{msg("No image to save.");}}}});		
	}
	// method for showing a message dialog
	protected void msg(String string){(new JOptionPane()).showMessageDialog(this, string);}
	// prompts the user to save the captured image file
	protected void promptSave(){
		boolean saved = true;
    	FileDialog fd = new FileDialog(this, "Save Image", FileDialog.SAVE);
    	fd.show();
    	File FileName_Out = new File(fd.getDirectory() + fd.getFile());
    	String str = fd.getFile().toLowerCase();
    	if(str.endsWith(".jpg") || str.endsWith(".bmp") || str.endsWith(".png")){
    		str = (str.substring(str.length() - 3, str.length()));
    		try{ImageIO.write(bufferedImage, str, FileName_Out);}
    		catch(IOException e){saved = false;}
    		if(saved){msg("Image Saved.");}
    		else{msg("Image save FAILED.");}}
    	else{msg("Unsupported file type.\n(*.jpg, *.bmp, *.png)");}}
    protected void initializeCapture(){
    	setVisible(false);
		(new Thread(this)).start();}
    // uses a Robot to capture a screenshot
	protected void captureImage(){try{
		bufferedImage = robot.createScreenCapture(rectangle);
		clipboard.setContents(this, null);}catch(Throwable t){}
		setVisible(true);
		msg("Image on clipboard.");}
	// abstract method of Transferable, must override
	public DataFlavor[] getTransferDataFlavors(){
		return new DataFlavor[] {DataFlavor.imageFlavor };}
	// abstract method of Transferable, must override
	public boolean isDataFlavorSupported(DataFlavor flavor){
		return DataFlavor.imageFlavor.equals(flavor);}
	// abstract method of Transferable, must override
	public Object getTransferData(DataFlavor flavor) throws UnsupportedFlavorException{
		if(!isDataFlavorSupported(flavor)){
			throw new UnsupportedFlavorException(flavor);}		
		return image;}
		
	// if this is part of a hybrid app/applet, this method resizes this JFrame
	public void reSize(int x, int y){
		sizex = x;
		sizey = y;
		this.setSize(sizex, sizey);
		this.setLocation((int)((xpos - sizex)/2), (int)((ypos - sizey)/2.5));}
	// if this is part of a hybrid app/applet, this method adds a JApplet and runs init()
	public void addJApplet(JApplet jApplet){
		this.getContentPane().add(jApplet, BorderLayout.CENTER);
		jApplet.init();}		
}

//File file = new File("image.bmp");
//file.createNewFile();
//FileImageOutputStream imagefile = new FileImageOutputStream(file);
//imagefile.close();
// used to create a new image, given a file name
// image = toolkit.createImage(imageName);
// this is for pasting images
// final Transferable transferable = clipboard.getContents(null);
// if(transferable.isDataFlavorSupported(DataFlavor.imageFlavor)){
// final Image img = (Image)transferable.getTransferData(DataFlavor.imageFlavor);}
// pastePanel.add(new JLabel(new ImageIcon(img)));}