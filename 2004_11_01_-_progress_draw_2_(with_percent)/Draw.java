import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

class Draw extends JApplet implements Runnable{
	
	int counter = 0;
	int frameWidth;
	int frameHeight;
	Thread thread;

	Draw(int x, int y){frameWidth = x;frameHeight = y;(new Thread(this)).start();}

	public void run(){
		while(true){
			repaint();
			counter++;
			if(counter == frameWidth){System.exit(0);}
			try{Thread.sleep(30);}catch(InterruptedException ie){ie.printStackTrace();}}}

	public void paint(Graphics g){
		g.setColor(new Color(0, 0, counter));
		for(int x = -1; x < (counter - 1); x++){
			g.drawLine(x, 0, x, (int)(frameHeight/1.5));}
		g.setColor(Color.white);
		for(int x = (counter - 1); x <= frameWidth; x++){
			g.drawLine(x, 0, x, (int)(frameHeight/1.5));}
		g.setColor(Color.black);
		g.drawString("Loading...", 0, (int)(frameHeight/2));
		g.drawString("Loading...", 1, (int)(frameHeight/2));
		g.drawString(Integer.toString((counter / 3) + 1) + "%", (int)(frameWidth*.86)+1, (int)(frameHeight/2));
		g.drawString(Integer.toString((counter / 3) + 1) + "%", (int)(frameWidth*.86), (int)(frameHeight/2));
	}
}