import java.awt.*;
import java.awt.event.*;
import java.awt.datatransfer.*;
import javax.swing.*;
import javax.swing.event.*;

public class PasswordGen extends JFrame implements Runnable{
	
	JButton generate;
	JTextField jtfLength, jtfGen;
	JPanel top, bottom;
	Font font = new Font("Comic Sans MS", Font.PLAIN, 12);
	
	Thread thread;
	char[] generated;
	int length;
	
	// objects for copying and pasting
	static Clipboard clipboard;
    static SecurityManager securitymanager;
    static StringSelection stringselection;
    
    // objects that deal with size and position
	static int xpos, ypos, sizex = 200, sizey = 100;
	static Dimension screen;
	static Toolkit toolkit;
	static PasswordGen pg;
	
	public static void main(String[] args){
		pg = new PasswordGen();
		pg.setVisible(true);
	}
	
	// used for starting the animation thread since it can't be initialized in an inner class
	public void startIt(){
		// starts a new thread, even if one is already running
		if(thread==null){
			thread = new Thread(this);
			thread.start();
		}
		// points the thread object to a null thread while the previous one runs
		thread = null;
	}
	
	// handles the animation of the text
	public void run(){
		// keeps track of how many times to animate
		int counter = 0;
		
		while(counter <= 40){
			// while animating, the text is black
			jtfGen.setForeground(Color.black);
			// gets a full-length random word
			for(int x = 0; x < length; x++){
				generated[x] = MrGenerate.genAny();
			}
			// displays the word to the textfield
			jtfGen.setText(new String(generated));
			counter++;
			// if this is the last word, it is shown as red
			if(counter == 41)
				jtfGen.setForeground(Color.red);
			// short pause in the animation
			try{Thread.sleep(50);}catch(Exception e){}
		}
		SendToClipboard s2c = new SendToClipboard(new String(generated));
	}
	
	PasswordGen(){
		// title
		super("Password Generator");
		// dimensions of the frame
		this.setSize(sizex, sizey);
		// get the toolkit (used for screen size)
		toolkit = this.getToolkit();
		// a dimension object for the number of pixels on the screen
		screen = toolkit.getScreenSize();
		// convert pixel width and height into integers
		xpos = (int)(screen.getWidth());
		ypos = (int)(screen.getHeight());
		// centers this frame on the screen
		this.setLocation((xpos - sizex)/2, (ypos - sizey)/2);
		
		generate = new JButton("Generate");
		jtfLength = new JTextField(3);
		jtfGen = new JTextField();
		jtfGen.setFont(font);
		jtfGen.setHorizontalAlignment(JTextField.CENTER);
		jtfLength.setFont(font);
		jtfLength.setHorizontalAlignment(JTextField.RIGHT);
		
		top = new JPanel();
		bottom = new JPanel();
		
		this.getContentPane().setLayout(new GridLayout(2,1));
		this.getContentPane().add(top);
		this.getContentPane().add(bottom);
		top.setLayout(new GridLayout(1,2));
		top.add(generate);
		top.add(jtfLength);
		bottom.setLayout(new GridLayout(1,1));
		bottom.add(jtfGen);
		
		// when the generate button is pressed..
		generate.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent e){
				if(e.getSource() == generate){
					// grabs from the length textfield
					String temp = jtfLength.getText();
					// parses the number in the textfield
					length = Integer.parseInt(temp);
					// if there was no number, or it is less than 1, resize the length
					if(length <= 0){
						length = 1;
					}
					// set the char array's size
					generated = new char[length];
					// runs the animation thread
					startIt();
				}
			}
		});
		
		// stop the program if the frame is closed
		this.addWindowListener(new WindowAdapter(){
			public void windowClosing(WindowEvent we){
				System.exit(0);
			}
		});
	}
	// copies text to clipboard
    class SendToClipboard implements ClipboardOwner{

        boolean ok2proceed = true;
        SendToClipboard(String info){
            // used to check for clipboard access
            securitymanager = System.getSecurityManager();
            // throws SecurityException if access the system clipboard not allowed.
            if(securitymanager != null){
                try{
                	securitymanager.checkSystemClipboardAccess();
                }catch(SecurityException e){ok2proceed = false;}
            }
            if(ok2proceed){
                // a datatransfer type object must be used for setting objects on the system clipboard
                stringselection = new StringSelection(info);
                // "gets" the system clipboard
                clipboard = toolkit.getSystemClipboard();
                // sets the string on the clipboard, using the parameters of a datatransfer object
                // and a clipboard owner (this)
                clipboard.setContents(stringselection, this);
                System.out.println("Copy Successful! -> Password now on clipboard.");
            }
            else
            	System.out.println("Error -> text was not sent to clipboard.");
        }
        public void lostOwnership(Clipboard c, Transferable t){
        	System.out.println("Lost Ownership of System Clipboard");
        }
    }
}