import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class RandomLines extends JFrame{
	
	static Draw draw;
	
	public static void main(String[] args){
		new RandomLines().setVisible(true);}
	
	RandomLines(){
		super("Loading");
		this.setSize(1000,700);
		
		draw = new Draw(Integer.parseInt((new JOptionPane()).showInputDialog(this, "1 or 2 or 3")));
		draw.setBackground(Color.white);
		this.getContentPane().add(draw);		
				
		this.addWindowListener(new WindowAdapter(){
			public void windowClosing(WindowEvent we){
				System.exit(0);}});
		
		draw.addMouseListener(new MouseListener(){
			public void mouseClicked(MouseEvent me){
				draw.setBackground(Color.black);
				draw.setBackground(Color.white);}
			public void mousePressed(MouseEvent me){}
			public void mouseReleased(MouseEvent me){}
			public void mouseEntered(MouseEvent me){}
			public void mouseExited(MouseEvent me){}
		});
	}	
}

