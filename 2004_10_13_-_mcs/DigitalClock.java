import java.awt.*;
import javax.swing.*;
import java.util.*;

public class DigitalClock extends JApplet implements Runnable{
	
	int width, height;
	Font font = new Font("Comic Sans MS", Font.BOLD, 24);
	Date date;
	Thread t;
	
	DigitalClock(int sizex, int sizey){
		width = sizex;
		height = sizey;
		if(t==null){
			t = new Thread(this);
			t.start();
		}
	}
	public void stop(){
		if(t!=null){
			t.interrupt();
			t=null;
		}
	}
	public void run(){
		while(true){
			date = new Date();
			repaint();
			try{Thread.sleep(1000);}catch(Exception e){System.out.println(" - An Exception has occurred.");}			
		}
	}
	/*public void update(Graphics g){
		g.clearRect(0,0,width,height);
	}*/
	public void paint(Graphics g){
		g.setFont(font);
		g.clearRect(0,0,width,height);
		if(date!=null)
			g.drawString(date.toString(),0,50);
	}
	/*
	 *default version of update
	 *public void update(Graphics g){
	 	g.setColor(getBackground());
	 	g.fillRect(0,0,width,height);
	 	g.setColor(getForeground());
	 	paint(g);
	 }
	 */
}