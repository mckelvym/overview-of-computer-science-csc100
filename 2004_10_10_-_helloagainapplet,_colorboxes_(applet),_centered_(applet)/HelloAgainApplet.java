import java.awt.*;
import java.applet.*;

public class HelloAgainApplet extends Applet{
	Font font = new Font("Comic Sans MS", Font.BOLD, 36);
	//String temp = "Hello Fellow";
	
	int[] x;
	int[] y;
	int total = 400;
	
	public void paint(Graphics g){
		//temp = this.getParameter("one");
		g.setFont(font);
		g.setColor(Color.black);
		/*g.drawString(temp, 5, 50);
		for(int x = 0; x < 15; x++){
			g.drawLine(0,x + 0,350, x + 350);			
		}*/
		x = new int[total];
		y = new int[total];
		for(int counter = 0; counter < total; counter++){
			x[counter] = counter;
			y[counter] = (int)(5*Math.sin(counter) + 100);
		}		
		g.drawPolyline(x, y, total);
		int[] ex = {0,10,20,30,40,50,60};
		int[] wy = {0,10,0,100,300,0,50};
		g.drawPolyline(ex, wy, 7);	
		
		// copyArea takes six arguements (1,2,3,4,5,6)
		/*
		 * 1 - top x
		 * 2 - top y
		 * 3 - width
		 * 4 - height
		 * 5 - distance x to move
		 * 6 - distance y to move
		 */
		g.copyArea(0,0,400,105,0,300);
		/* clearRect takes four arguements (1,2,3,4)
		 * 1 - begin x
		 * 2 - begin y
		 * 3 - width
		 * 4 - height
		 */
		g.clearRect(0,0,400,105);
		
		Font f = new Font("Comic Sans MS", Font.BOLD, 34);
		FontMetrics fm = this.getFontMetrics(f);
		g.setFont(f);
		System.out.println(fm.stringWidth("Face"));
		// get Ascent (base to top)/ getDescent
		// getLeading()
		// getHeight() total height of font
	}
}