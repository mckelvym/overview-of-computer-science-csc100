import java.awt.*;
import java.awt.event.*;
import java.awt.datatransfer.*;
import javax.swing.*;
import javax.swing.event.*;

public class Reverse extends JFrame{
	
	static JButton clear, copy, paste, reverse_text;
	static JTextField first, second;
	static int position;
	
	static JPanel top, bottom;
	
	// objects for copying and pasting
	static Clipboard clipboard;
    static SecurityManager securitymanager;
    static StringSelection stringselection;
    
	static int xpos, ypos, sizex = 400, sizey = 300;
	static Dimension screen;
	static Toolkit toolkit;
	static Reverse reverse;
	
	public static void main(String[] args){
		reverse = new Reverse();
		reverse.setVisible(true);
	}
	
	Reverse(){
		// the title of this frame
		super("Reverse Text");
		this.setSize(sizex, sizey);
		// get the toolkit (used for screen size)
		toolkit = this.getToolkit();
		screen = toolkit.getScreenSize();
		// convert pixel width and height into an integer
		xpos = (int)(screen.getWidth());
		ypos = (int)(screen.getHeight());
		// centers this frame on the screen
		this.setLocation((xpos - sizex)/2, (ypos - sizey)/2);
		
		// instanciate objects
		top = new JPanel();
		bottom = new JPanel();
		copy = new JButton("Copy All");
		paste = new JButton("Paste");
		reverse_text = new JButton("Reverse Text");
		first = new JTextField();
		second = new JTextField();
		clear = new JButton("Clear");
		position = -1;
		
		// adding of tool tip text
		copy.setToolTipText("Copies the second text box");
		paste.setToolTipText("Pastes to the first text box");
		reverse_text.setToolTipText("Reverses text1 and puts it in text2");
		clear.setToolTipText("Clears both text boxes");
		second.setToolTipText("Text is reversed here");
		first.setToolTipText("Type here..");
		
		// add all the components to the frame
		this.getContentPane().setLayout(new GridLayout(2,1));
		this.getContentPane().add(top);
		this.getContentPane().add(bottom);
		top.setLayout(new GridLayout(2,1));
		top.add(first);
		top.add(second);
		bottom.setLayout(new GridLayout(1,4));
		bottom.add(reverse_text);
		bottom.add(clear);
		bottom.add(copy);
		bottom.add(paste);
		
		// pastes text into the first text box
		paste.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent e){
				if(e.getSource() == paste){
					GetClipboard gc = new GetClipboard();
                    first.setText(gc.getData());
                    second.setText("");                    
				}
			}
		});
		
		// copies text from the second text box
		copy.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent e){
				if(e.getSource() == copy){
					SendToClipboard s2c = new SendToClipboard(second.getText());
				}
			}
		});
		
		// clears the information in both text boxes
		clear.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent e){
				if(e.getSource() == clear){
					first.setText("");
					second.setText("");
					position = 0;
				}
			}
		});
		
		// reverses the text that is in the first text box and puts it in the second box
		reverse_text.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent e){
				if(e.getSource() == reverse_text){
					String temp1 = first.getText();
					int length = temp1.length();
					char temp2[] = new char[length];
					for(int x = (length - 1); x >= 0; x--){
						temp2[(length - 1) - x] = temp1.charAt(x);						
					}
					second.setText(new String(temp2));
					//System.out.println("length -> " + length);
					//System.out.println("CharAt(" + length + "): " + temp1.charAt(length - 1));
					//System.out.println("length - 1) - x : " + Integer.toString(length - 1 - length));
				}
			}
		});
		
		// listens on the first text box and mirrors the text
		// in the second box as a queue
		first.addCaretListener(new CaretListener(){
			public void caretUpdate(CaretEvent e){
				// if the cursor has progessed, the second box is updated
				// with the extra character
				if(e.getDot() > position){
					position++;
					String temp1 = first.getText();
					String temp2 = second.getText();
					int length = temp1.length();
					second.setText(temp1.substring(length - 1, length) + temp2);					
				}
				// if the cursor moves back one, the second box is updated
				// with one character less
				if(e.getDot() == (position)){
					position--;
					String temp1 = second.getText();
					int length = temp1.length();
					try{second.setText(temp1.substring(1, length));}catch(Exception ie){
						System.out.println(" - An Error has occured.");
					}				
				}
			}
		});	
		
		this.addWindowListener(new WindowAdapter(){
			public void windowClosing(WindowEvent we){
				System.out.println(" - Reverse closing..");
			/* stops the program if the window is closed
			 *	System.exit(0);
			 */
			}
		});	
	}
	
	// gets text from clipboard
    class GetClipboard{

        boolean returntemp = true;
        String temp;
		Transferable transferable;

        public String getData(){
        	// obtain access to the clipboard
            clipboard = toolkit.getSystemClipboard();
            // requests the contents of the clipboard passing an owner (null)
            transferable = clipboard.getContents(null);
            try{
            	// if the contents are of datatype String
                if(transferable.isDataFlavorSupported(DataFlavor.stringFlavor)){
                    temp = (String)transferable.getTransferData(DataFlavor.stringFlavor);
                    returntemp = true;
                    System.out.println(" - String Copied from Clipboard");
                }
                else{
                    returntemp = false;
                    System.out.println(" - No String on Clipboard");
                }
            }catch(Exception e){e.printStackTrace();}
            // contents copied into temp variable
            if(returntemp)
                return temp;
            // contents not copied into temp variable
            else
                return "";
        }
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
                System.out.println(" - Copy Successful");
            }
            else
            	System.out.println(" - Copy Error");
        }
        public void lostOwnership(Clipboard c, Transferable t){
        }
    }
}