import java.awt.*;
import javax.swing.*;
import javax.swing.text.html.*;

public class _JPanel extends JPanel implements Runnable{
	
	static FileOut fout = new FileOut();
	
	public static void main(String[] args) throws Exception{
		_JFrame jframe = new _JFrame(300,300,"",true,true);
		jframe.addJPanel(new _JPanel());
		jframe.setVisible(true);}
	
	_JPanel() throws Exception{
		fout.open("face.html");
		fout.write("<html><font color=\"blue\">li da di</html>");
		fout.close();
		
	}
	
	public void run(){}
}

