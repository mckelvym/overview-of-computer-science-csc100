import java.awt.*;
import javax.swing.*;
import java.io.*;


public class DblBuffrApplet extends JApplet implements Runnable{
	
	int x = 0, y = 0;
	int width, height;
	int imgWidth, imgHeight;
	Image offScreenImage, image;
	Graphics offScreenGraphics;
	String path;
	Thread thread;
	
	DblBuffrApplet(int one, int two, String file){
		width = one;
		height = two;
		/* 	grabs the applet's width and height from the html file
			width = Integer.parseInt(this.getParameter("width"));
			height = Integer.parseInt(this.getParameter("height"));
		*/
		image = this.getToolkit().getImage(file);
		// image = this.getImage((new JApplet()).getCodeBase(), "XboxUniverse.JPG");
		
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
			try{Thread.sleep(750);}catch(Exception e){}
		}
	}
	
	// overrides update so that it does not clear the onscreen graphics
	public void update(Graphics g){
		this.paint(g);
	}
	
	// handles painting offscreen and onscreen
	public void paint(Graphics g){
		g.fillRect(0,0,width,height);
		
		// draws the image off screen
		g.drawImage(image,x,y,this);		
	}
}