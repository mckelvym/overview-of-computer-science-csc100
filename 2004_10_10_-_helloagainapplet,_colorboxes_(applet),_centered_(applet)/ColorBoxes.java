import java.awt.*;
import java.applet.*;

public class ColorBoxes extends Applet{
	public void paint(Graphics g){
		int r,gg,b;
		for(int x = 30; x < (700 - 25); x += 30){
			for(int y = 5; y < (900 - 25); y += 30){
				r = (int)Math.floor(Math.random() * 256);
				gg = (int)Math.floor(Math.random() * 256);
				b = (int)Math.floor(Math.random() * 256);
				
				g.setColor(new Color(r,gg,b));
				g.fillRect(y,x,25,25);
				g.setColor(Color.black);
				g.drawRect(y-1,x-1,25,25);
			}
		}
	}
}