import java.awt.*;

public class PInfo implements Runnable{
	
	static Point point;
	static PointerInfo pointerInfo;
	
	public static void main(String[] args){
		new PInfo();}
		
	PInfo(){
		// initializes a default point to be used for the mouse position
		point=new Point();
		// initialize a default pointerinfo object about the current pointer
		pointerInfo = MouseInfo.getPointerInfo();
		graphicsInfo();
		// start a new thread
		(new Thread(this)).start();}
	
	public void graphicsInfo(){
		DisplayMode displayMode;
		GraphicsDevice gd;
		
		gd = pointerInfo.getDevice();
		displayMode = gd.getDisplayMode();
		
		IO.outL("Available Accelerated Memory: " + 
			Integer.toString(gd.getAvailableAcceleratedMemory()) + " KB");
		IO.outL("Current Display Mode:");
		IO.outL("    Width:  " + Integer.toString(displayMode.getWidth()) + " pixels");
		IO.outL("    Height: " + Integer.toString(displayMode.getHeight()) + " pixels");
		IO.outL("    Bit Depth: " + Integer.toString(displayMode.getBitDepth()) + "-Bit");
		IO.outL("    Refresh Rate: " + Integer.toString(displayMode.getRefreshRate()) + "Hz");
		IO.outL("\nPress Enter...");
		IO.getEnter();
		
		showDisplayModes(gd.getDisplayModes());
		
		IO.outL("ID String: " + gd.getIDstring());
		IO.outL("Display Change Supported: " + Boolean.toString(gd.isDisplayChangeSupported()));
		IO.outL("Full Screen Supported: " + Boolean.toString(gd.isFullScreenSupported()));
		//gd.setDisplayMode((gd.getDisplayModes())[4]);
	}
	
	public void showDisplayModes(DisplayMode[] displayModes){
		for(int x = 0; x < displayModes.length; x++){
			IO.outL("Display Mode " + Integer.toString(x+1) + ":");
			IO.outL("    Width:  " + Integer.toString(displayModes[x].getWidth()) + " pixels");
			IO.outL("    Height: " + Integer.toString(displayModes[x].getHeight()) + " pixels");
			IO.outL("    Bit Depth: " + Integer.toString(displayModes[x].getBitDepth()) + "-Bit");
			IO.outL("    Refresh Rate: " + Integer.toString(displayModes[x].getRefreshRate()) + "Hz");
			IO.outL("\nPress Enter...");
			IO.getEnter();}}
	
	public void run(){
		while(true){try{
			// get information about where the pointer is currently at
			pointerInfo=MouseInfo.getPointerInfo();
			// compares if the position has changed or not
			if(!point.equals(pointerInfo.getLocation())){
				// if the position has changed, update it in this point variable
				point=pointerInfo.getLocation();
				// output the new position to the default system out
				IO.outL("Mouse Position = (" +
					Integer.toString(point.x) + "," + 
					Integer.toString(point.y) + ")");}
			// sleep for another 5 milliseconds
			Thread.sleep(5);}catch(Exception e){}}}
}