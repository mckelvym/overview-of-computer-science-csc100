import java.awt.*;
import java.applet.*;

public class DblBuffrApplet extends Applet implements Runnable{
	
	int x = 0, y = 0;
	int width, height;
	int imgWidth, imgHeight;
	Image offScreenImage, image;
	Graphics offScreenGraphics;
	Thread thread;
	
	public void init(){
		// grabs the applet's width and height from the html file
		width = Integer.parseInt(this.getParameter("width"));
		height = Integer.parseInt(this.getParameter("height"));
		// creates a new "offscreen" drawing area
		offScreenImage = createImage(width, height);
		// creates a new drawing area using the offScreenImage
		offScreenGraphics = offScreenImage.getGraphics();
		// loads the image using information from the html file
		image = this.getImage(this.getDocumentBase(), this.getParameter("image"));
		// starts the animation thread
		if(thread == null){
			thread = new Thread(this);
			thread.start();
		}
	}
	
	public void run(){
		// checks to make sure the image is done loading, gets its width and height, then allows the image
		// to be drawn
		while(!prepareImage(image,this)){
			imgWidth = image.getWidth(this);
			imgHeight = image.getHeight(this);
		};
		while(true){
			// resets the x and y coordinates after every loop
			x=y=-1;
			// picks a random y coordinate within range
			while(y >= (height - imgHeight) || (y < 0)){
				y = ((int)(Math.random()*500));
			}		
			// picks a random x coordinate within range
			while(x >= (width - imgWidth) || (x < 0)){
				x = ((int)(Math.random()*500));
			}
			// redraws
			repaint();
			// pause before redrawing
			try{Thread.sleep(1000);}catch(Exception e){}
		}
	}
	
	// overrides update so that it does not clear the onscreen graphics
	public void update(Graphics g){
		this.paint(g);
	}
	
	// handles painting offscreen and onscreen
	public void paint(Graphics g){
		// clears the offscreen graphics every time
		offScreenGraphics.clearRect(0,0,width,height);
		offScreenGraphics.fillRect(0,0,width,height);
		// draws the image off screen
		offScreenGraphics.drawImage(image,x,y,this);
		// takes the offscreen image buffer and paints it on the screen
		g.drawImage(offScreenImage,0,0, this);
		// shows the image width and height
		g.drawString("Image Height: " + Integer.toString(imgHeight), 0,10);
		g.drawString("Image Width: " + Integer.toString(imgWidth), 0,30);
	}
}