import java.awt.*;
import java.awt.event.*;
import java.awt.geom.*;
import javax.swing.*;

public class DrawApp extends JFrame{
	private Draw draw;
	private Draw temp;
	
	public static void main(String[] args){
		(new DrawApp()).setVisible(true);}
	
	DrawApp(){
		super("");
		this.setSize(500,500);
		draw = new Draw();
		this.getContentPane().add(draw);		
		
		draw.addMouseListener(new MouseListener(){
			public void mouseClicked(MouseEvent e){}
			public void mouseEntered(MouseEvent e){}
			public void mouseExited(MouseEvent e){}
			public void mousePressed(MouseEvent e){
				draw.drawLine(e.getX(),e.getY(),e.getX(),e.getY(),Color.black);
				/*draw.setX(e.getX());
				draw.setY(e.getY());
				draw.setNewX(e.getX());
				draw.setNewY(e.getY());*/}
			public void mouseReleased(MouseEvent e){
	    		draw.drawLine(e.getX(),e.getY(),e.getX(),e.getY(),Color.black);
				//draw.drawLine(draw.getX(),draw.getY(),e.getX(),e.getY(), Color.black);
	    	}    	
		});
		draw.addMouseMotionListener(new MouseMotionListener(){
			public void mouseMoved(MouseEvent e){}
			public void mouseDragged(MouseEvent e){
				//draw.drawLine(draw.getX(),draw.getY(),draw.getNewX(),draw.getNewY(),Color.white);
				//draw.setNewX(e.getX());
				//draw.setNewY(e.getY());
				//draw.drawLine(draw.getX(),draw.getY(),draw.getNewX(),draw.getNewY(),Color.black);
				//temp = draw;
				draw.drawLine(e.getX(),e.getY(),e.getX(),e.getY(),Color.black);}
		});
		this.addWindowListener(new WindowAdapter(){
			public void windowClosing(WindowEvent we){
				System.exit(0);}});
	}
}

