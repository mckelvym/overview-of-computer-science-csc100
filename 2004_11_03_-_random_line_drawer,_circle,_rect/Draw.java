import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

class Draw extends JApplet implements Runnable{
	int type;
	int temp;
	boolean reverse = false;	
	Draw(int x){
		type = x;
		if(type == 2){temp = 1221;}
		if(type == 3){temp = 1000;}
		(new Thread(this)).start();
	}
	
	public void run(){while(true){
		repaint();
		/*}}*/try{Thread.sleep(0);}catch(InterruptedException ie){ie.printStackTrace();}}}
	
	public void paint(Graphics g){
			if(type == 1){
				g.setColor(new Color(rand(255), rand(255), rand(255)));
				for(int x = 0; x < 1200; x += 50){
					g.drawLine(x+rand(50), rand(700), x+rand(50), rand(700));}
				for(int y = 0; y < 700; y += 50){
					g.drawLine(rand(1200), y+rand(50), rand(1200), y+rand(50));}
				g.drawLine(rand(1200), rand(700), rand(1200), rand(700));}
			else if(type == 2){
				if(!reverse){
					temp--;
					g.setColor(new Color(rand(255), rand(255), rand(255)));
					//g.setColor(Color.black);
					if(temp == -1){temp++;reverse = !reverse;}
					for(int x = temp; x <= (temp+4); x++)
						g.drawOval((int)(500 - .5*temp), (int)(350 - .5*temp), x, x);}
				else{
					temp++;
					g.setColor(Color.white);
					if(temp == 1222){temp--;reverse = !reverse;}
					for(int x = temp; x >= (temp-4); x--)
						g.drawOval((int)(500 - .5*temp), (int)(350 - .5*temp), x, x);}
			}
			else if(type == 3){
				if(!reverse){
					temp--;
					//g.setColor(new Color(rand(255), rand(255), rand(255)));
					g.setColor(Color.black);
					if(temp == -1){temp++;reverse = !reverse;}
					for(int x = temp; x <= (temp+4); x++)
						g.drawRect((int)(500 - .5*temp), (int)(350 - .35*temp), x, (int)(.7*x));}
				else{
					temp++;
					g.setColor(Color.white);
					if(temp == 1000){temp--;reverse = !reverse;}
					for(int x = temp; x >= (temp-4); x--)
						g.drawRect((int)(500 - .5*temp), (int)(350 - .35*temp), x, (int)(.7*x));}
			}
			else{}
	}
			
	private synchronized int rand(int mult){return ((int)(Math.random() * mult));}
}
	