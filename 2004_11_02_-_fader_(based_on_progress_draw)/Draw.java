import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

class Draw extends JApplet{// implements Runnable{
	
	int counter = 0;
	int frameWidth;
	int frameHeight;
	boolean done1 = true;
	//Thread thread;

	Draw(int x, int y){frameWidth = x;frameHeight = y;}//(new Thread(this)).start();}

	/*public void run(){
		while(true){
			repaint();
			counter++;
			if(counter == frameWidth){System.exit(0);}
			try{Thread.sleep(30);}catch(InterruptedException ie){ie.printStackTrace();}}}*/

	public void paint(Graphics g){
		if(done1){
			for(int x = 0; x < 256; x++){
				g.setColor(new Color(0, 0, counter));
				g.drawLine(x, 0, x, (int)(frameHeight/1.5));
				counter++;}
			counter = 0;				
			done1 = false;
		}
		if(!done1){
			for(int x = 256; x <= 510; x++){
				g.setColor(new Color(counter, counter, 255));
				g.drawLine(x, 0, x, (int)(frameHeight/1.5));				
				counter++;}
				counter = 0;
			done1 = true;
		}
		g.setColor(new Color(0,0,0));
		g.drawString("Face",(int)(frameWidth/2),(int)(frameHeight/2));
	}
}