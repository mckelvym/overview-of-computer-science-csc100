import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class Loading2 extends JFrame{
	
	static int frameWidth = 510;
	static int frameHeight = 300;
	
	public static void main(String[] args){
		(new Loading2()).setVisible(true);}

	Loading2(){
		super("Fader");
		this.setSize(frameWidth,frameHeight);
		this.setLocation(400,350);	
		this.getContentPane().add(new Draw(frameWidth,frameHeight));
		this.addWindowListener(new WindowAdapter(){
			public void windowClosing(WindowEvent we){
				System.exit(0);}});
		this.addWindowStateListener(new WindowStateListener(){
			public void windowStateChanged(WindowEvent we){
				if(we.getNewState() == WindowEvent.WINDOW_STATE_CHANGED){
					System.out.println(we.toString());}}});
	}	
}

