import java.awt.*;
import javax.swing.*;

public class _JPanel extends JPanel implements Runnable{
	
	public static void main(String[] args){
		_JFrame jframe = new _JFrame(300,300,"",true,true);
		jframe.addJPanel(new _JPanel());
		jframe.setVisible(true);}
	
	_JPanel(){
		String string = new String("Face");
		string = (new StringBuilder(string)).reverse().toString();
		IO.outL(string);}
	
	public void run(){}
}

