import java.awt.*;
import java.awt.event.*;
import java.awt.geom.*;
import javax.swing.*;

class Draw extends JPanel{
	private int X;
	private int Y;
	private int newX;
	private int newY;
	
	Draw(){// set background
		this.setBackground(Color.white);}
	public Draw getThis(){
		return this;}
	public void drawLine(int x0, int y0, int x, int y, Color c){
		Graphics G = this.getGraphics();
		Graphics2D g = (Graphics2D)G;
		g.setStroke(new BasicStroke(10, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND)); 
		g.setColor(c);
		g.drawLine(x0,y0,x,y);}
	public void setX(int z){this.X = z;}
	public void setY(int z){this.Y = z;}
	public void setNewX(int z){newX = z;}
	public void setNewY(int z){newY = z;}
	public int getX(){return X;}
	public int getY(){return Y;}
	public int getNewX(){return newX;}
	public int getNewY(){return newY;}	
}
	