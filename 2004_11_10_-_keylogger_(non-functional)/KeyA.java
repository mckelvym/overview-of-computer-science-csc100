import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

class KeyA extends KeyAdapter implements KeyListener{
	public static void main(String[] args){
		new KeyA();
	}
	KeyA(){IO.outL("Initialized");}
	public void keyPressed(KeyEvent ke){
		IO.outL(ke.getKeyChar());}
	public void keyReleased(KeyEvent ke){}
	public void keyTyped(KeyEvent ke){}	
}	
	