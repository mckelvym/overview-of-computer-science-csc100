import java.awt.*;
import java.awt.event.*;

public class Mou implements MouseInputListener{
	public static void main(String[] args){new Mou();}
	Mou(){Frame frame = new Frame();
		  frame.setVisible(true);
		  //frame.addMouseInputListener(this);}
	public void mouseDragged(MouseEvent me){IO.outL("Dragged");}
	public void mouseMoved(MouseEvent me){IO.outL("Moved");}
	public void mouseClicked(MouseEvent me){IO.outL("Clicked");}
	public void mousePressed(MouseEvent me){IO.outL("Pressed");}
	public void mouseReleased(MouseEvent me){IO.outL("Released");}
	public void mouseEntered(MouseEvent me){IO.outL("Entered");}
	public void mouseExited(MouseEvent me){IO.outL("Exited");}
}