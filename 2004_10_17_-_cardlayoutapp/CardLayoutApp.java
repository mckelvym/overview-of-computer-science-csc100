import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class CardLayoutApp extends JFrame{
	
	static CardLayoutApp cardLayoutApp;
	static String title = "Java CardLayout App";
	
	static int xpos, ypos, sizex = 550, sizey = 400;
	static Dimension screen;
	static Toolkit toolkit;
	
	public static void main(String[] args){
		cardLayoutApp = new CardLayoutApp();
		cardLayoutApp.setVisible(true);		
	}	
	CardLayoutApp(){
		// the title of this frame
		super(title);
		this.setSize(sizex, sizey);
		// get the toolkit (used for screen size)
		toolkit = this.getToolkit();
		screen = toolkit.getScreenSize();
		// convert pixel width and height into an integer
		xpos = (int)(screen.getWidth());
		ypos = (int)(screen.getHeight());
		// centers this frame on the screen
		this.setLocation((xpos - sizex)/2, (ypos - sizey)/2);
		this.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        
		this.addWindowListener(new WindowAdapter(){
			public void windowClosing(WindowEvent we){
				System.out.println("\n - CardLayout App closing..");
			}
		});
		
		JButton button[] = new JButton[5];
		JPanel panel[] = new JPanel[5];
		this.getContentPane().setLayout(new CardLayout());
		
		for(int x = 0; x < 5; x++){
			button[x] = new JButton("Button " + Integer.toString(x));
			panel[x] = new JPanel();
			panel[x].add(button[x]);
			this.getContentPane().add("Panel" + Integer.toString(x), panel[x]);			
		}
		CardLayout cl = this.getLayout();//(CardLayout)(getLayout());
    	cl.next(this);			
		
		//cl.show(this, "Panel2");

		
		
	    //this.getContentPane().add(new JavaCalc());//(sizex, sizey));
	}
}