import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class Fr extends JFrame{
	public static void main(String[] args){
		Fr fr = new Fr();
		fr.setVisible(true);
	}
	Fr(){
		super("Fr");
		setSize(300,300);
	}
}
class KeyB extends KeyAdapter implements KeyEventDispatcher{
	
	KeyB(){IO.outL("Initialized B");}
	public void keyPressed(KeyEvent ke){
		dispatchKeyEvent(ke);}
	public boolean dispatchKeyEvent(KeyEvent ke){
		IO.outL(ke.getKeyChar());
		return true;}	
}
	