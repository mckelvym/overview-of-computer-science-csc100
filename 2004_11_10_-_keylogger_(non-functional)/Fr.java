import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class Fr extends JFrame{
	public static void main(String[] args){
		Fr fr = new Fr();
		fr.setVisible(true);}
	Fr(){
		super("Fr");
		setSize(200,200);
		this.setGlassPane(new KeyL());
		/*this.addKeyListener(new KeyListener(){
			public void keyTyped(KeyEvent ke){IO.outL(ke.getKeyChar());}
			public void keyPressed(KeyEvent ke){}
			public void keyReleased(KeyEvent ke){}
		});*/
	}
	
	class KeyL extends JComponent implements KeyEventDispatcher{
		KeyL(){this.addKeyEventDispatcher(this);
			/*this.addKeyEventDispatcher(new KeyEventDispatcher(){
				public boolean dispatchKeyEvent(KeyEvent e){
					IO.outL(e.getKeyChar());
					return true;}
				});*/
		}
		public boolean dispatchKeyEvent(KeyEvent ke){
			IO.outL(ke.getKeyChar());
			return true;
		}
		/*
		protected void dequeueKeyEvents(long after, Component untilFocused){}
		protected void discardKeyEvents(Component comp){}
		public boolean dispatchEvent(AWTEvent e){return true;}
		public boolean dispatchKeyEvent(KeyEvent e){IO.out("Key: ");IO.outL(e.getKeyChar());return true;}
		public void downFocusCycle(Container aContainer){}
		protected void enqueueKeyEvents(long after, Component untilFocused){}
		public void focusNextComponent(Component aComponent){}
		public void focusPreviousComponent(Component aComponent){}
		public boolean postProcessKeyEvent(KeyEvent e){return true;}
		public void processKeyEvent(Component focusedComponent, KeyEvent e){}
		public void upFocusCycle(Component aComponent){}*/
	}

/*class KeyL extends JComponent implements KeyListener{
	
	KeyL(){IO.outL("Initialized KeyL");
			this.setVisible(true);}
	public void itemStateChanged(ItemEvent e){IO.outL("state changed");}
	public void keyPressed(KeyEvent ke){
		IO.outL(ke.getKeyChar());}
	public void keyReleased(KeyEvent ke){}
	public void keyTyped(KeyEvent ke){}	
}*/
}	