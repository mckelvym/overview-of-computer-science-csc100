import java.awt.*;
import java.awt.FontMetrics;

public class Centered extends Applet{
	
	public void paint(Graphics g){
		Font f = new Font("Comic Sans MS", Font.BOLD, 45);
		FontMetrics fm = getFontMetrics(f);
		
		g.setFont(f);
		
		String str = "Lance is so gh3y";
		int xstart = (int)((size().width - fm.stringWidth(str)) / 2);
		int ystart = (int)((size().height + fm.getHeight()) / 2);
		
		g.drawString(str, xstart, ystart);
	}
}