import java.applet.*;
import java.awt.Graphics;

public class HelloWorldApplet extends Applet{
	
	public void paint(Graphics g){
		g.drawString("Hello World", 5, 25);
		System.out.println("There are:");
		System.out.println("   Instance Variables");
		System.out.println("   Class Variables");
		System.out.println("   Local Variables");
	}
}