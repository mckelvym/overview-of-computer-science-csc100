import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class Loading2 extends JFrame{
	
	static int frameWidth = 255;
	static int frameHeight = 80;
	
	public static void main(String[] args){
		(new Loading2()).setVisible(true);}

	Loading2(){
		super("Loading");
		this.setSize(frameWidth,frameHeight);
		this.setLocation(450,350);	
		this.getContentPane().add(new Draw(frameWidth,frameHeight));
		this.addWindowListener(new WindowAdapter(){
			public void windowClosing(WindowEvent we){
				System.exit(0);}});
	}	
}

