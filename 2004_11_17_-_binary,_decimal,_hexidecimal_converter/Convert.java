import java.awt.*;
import java.awt.event.*;
import java.awt.datatransfer.*;
import javax.swing.*;
import javax.swing.event.*;

public class Convert extends JFrame{
	
	static int focused = 0;
	static JButton clear, copy, paste, exit;
	static JLabel lblBase_2, lblBase_10, lblBase_16;
	static JTextField base_2, base_10, base_16;
	
	static JPanel top, bottom;
	
	// objects for copying and pasting
	static Clipboard clipboard;
    static SecurityManager securitymanager;
    static StringSelection stringselection;
    
	static int xpos, ypos, sizex = 400, sizey = 300;
	static Dimension screen;
	static Toolkit toolkit;
	
	public static void main(String[] args){(new Convert()).setVisible(true);}
	
	Convert(){
		// the title of this frame
		super("Convert Text");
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
		lblBase_2 = new JLabel("Base 2:");
		lblBase_10 = new JLabel("Base 10:");
		lblBase_16 = new JLabel("Base 16:");
		base_2 = new JTextField();
		base_10 = new JTextField();
		base_16 = new JTextField();
		clear = new JButton("Clear All");
		copy = new JButton("Copy");
		paste = new JButton("Paste");
		exit = new JButton("Exit");
		
		// adding of tool tip text
		/*copy.setToolTipText("Copies the second text box");
		paste.setToolTipText("Pastes to the first text box");
		reverse_text.setToolTipText("Reverses text1 and puts it in text2");
		clear.setToolTipText("Clears both text boxes");
		second.setToolTipText("Text is reversed here");
		first.setToolTipText("Type here..");*/
		
		// add all the components to the frame
		this.getContentPane().setLayout(new GridLayout(2,1));
		this.getContentPane().add(top);
		this.getContentPane().add(bottom);
		top.setLayout(new GridLayout(3,2));
		top.add(lblBase_10);
		top.add(base_10);
		top.add(lblBase_2);
		top.add(base_2);
		top.add(lblBase_16);
		top.add(base_16);
		bottom.setLayout(new GridLayout(2,2));
		bottom.add(clear);
		bottom.add(copy);
		bottom.add(paste);
		bottom.add(exit);
		
		exit.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent ae){
				if(ae.getSource() == exit){
					System.exit(0);}}});
		clear.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent ae){
				if(ae.getSource() == clear){
					base_2.setText("");
					base_10.setText("");
					base_16.setText("");}}});					
		copy.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent ae){
				if(ae.getSource() == copy){
					if(focused == 1){new SendToClipboard(base_10.getText());}
					else if(focused == 2){new SendToClipboard(base_2.getText());}
					else if(focused == 3){new SendToClipboard(base_16.getText());}
					else{(new JOptionPane()).showMessageDialog(new JFrame(), "No field had focus.");}}}});
		paste.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent ae){
				if(ae.getSource() == paste){
					if(focused == 1){base_10.setText(new GetClipboard().getData());}
					else if(focused == 2){base_2.setText(new GetClipboard().getData());}
					else if(focused == 3){base_16.setText(new GetClipboard().getData());}
					else{(new JOptionPane()).showMessageDialog(new JFrame(), "No field had focus.");}}}});
		
		base_10.addMouseListener(new MouseListener(){
			public void mouseEntered(MouseEvent me){}
			public void mouseExited(MouseEvent me){}
			public void mouseClicked(MouseEvent me){focused = 1;}
			public void mouseReleased(MouseEvent me){}
			public void mousePressed(MouseEvent me){}});
		base_2.addMouseListener(new MouseListener(){
			public void mouseEntered(MouseEvent me){}
			public void mouseExited(MouseEvent me){}
			public void mouseClicked(MouseEvent me){focused = 2;}
			public void mouseReleased(MouseEvent me){}
			public void mousePressed(MouseEvent me){}});
		base_16.addMouseListener(new MouseListener(){
			public void mouseEntered(MouseEvent me){}
			public void mouseExited(MouseEvent me){}
			public void mouseClicked(MouseEvent me){focused = 3;}
			public void mouseReleased(MouseEvent me){}
			public void mousePressed(MouseEvent me){}});
		
		base_16.addKeyListener(new KeyListener(){
			public void keyPressed(KeyEvent ke){}
			public void keyTyped(KeyEvent ke){}
			public void keyReleased(KeyEvent ke){
				if(!((ke.getKeyCode()==KeyEvent.VK_0) || 
				    (ke.getKeyCode()==KeyEvent.VK_1) || 
				    (ke.getKeyCode()==KeyEvent.VK_2) || 
				    (ke.getKeyCode()==KeyEvent.VK_3) || 
				    (ke.getKeyCode()==KeyEvent.VK_4) || 
				    (ke.getKeyCode()==KeyEvent.VK_5) || 
				    (ke.getKeyCode()==KeyEvent.VK_6) || 
				    (ke.getKeyCode()==KeyEvent.VK_7) || 
				    (ke.getKeyCode()==KeyEvent.VK_8) || 
				    (ke.getKeyCode()==KeyEvent.VK_9) ||
				    (ke.getKeyCode()==KeyEvent.VK_A) || 
				    (ke.getKeyCode()==KeyEvent.VK_B) || 
				    (ke.getKeyCode()==KeyEvent.VK_C) || 
				    (ke.getKeyCode()==KeyEvent.VK_D) || 
				    (ke.getKeyCode()==KeyEvent.VK_E) || 
				    (ke.getKeyCode()==KeyEvent.VK_F) ||
				    (ke.getKeyCode()==KeyEvent.VK_SHIFT) ||
				    (ke.getKeyCode()==KeyEvent.VK_DELETE) ||
				    (ke.getKeyCode()==KeyEvent.VK_BACK_SPACE))){
				    	base_16.setText(base_16.getText().substring(0, base_16.getText().length() - 1));}
				else if(base_16.isFocusOwner()){
					base_2.setText(BinDecHex.hexToBin(base_16.getText()));
					base_10.setText(BinDecHex.hexToDec(base_16.getText()));}
					//base_10.setText(base_16.getText());} 
		}});
		base_10.addKeyListener(new KeyListener(){
			public void keyPressed(KeyEvent ke){}
			public void keyTyped(KeyEvent ke){}
			public void keyReleased(KeyEvent ke){
				if(!((ke.getKeyCode()==KeyEvent.VK_0) || 
				    (ke.getKeyCode()==KeyEvent.VK_1) || 
				    (ke.getKeyCode()==KeyEvent.VK_2) || 
				    (ke.getKeyCode()==KeyEvent.VK_3) || 
				    (ke.getKeyCode()==KeyEvent.VK_4) || 
				    (ke.getKeyCode()==KeyEvent.VK_5) || 
				    (ke.getKeyCode()==KeyEvent.VK_6) || 
				    (ke.getKeyCode()==KeyEvent.VK_7) || 
				    (ke.getKeyCode()==KeyEvent.VK_8) || 
				    (ke.getKeyCode()==KeyEvent.VK_9) ||
				    (ke.getKeyCode()==KeyEvent.VK_SHIFT) ||
				    (ke.getKeyCode()==KeyEvent.VK_DELETE) ||
				    (ke.getKeyCode()==KeyEvent.VK_BACK_SPACE))){
				    	base_10.setText(base_10.getText().substring(0, base_10.getText().length() - 1));}
				else if(base_10.isFocusOwner()){
					base_2.setText(BinDecHex.decToBin(base_10.getText()));
					base_16.setText(BinDecHex.decToHex(base_10.getText()));} 
		}});
		base_2.addKeyListener(new KeyListener(){
			public void keyPressed(KeyEvent ke){}
			public void keyTyped(KeyEvent ke){}
			public void keyReleased(KeyEvent ke){
				if(!((ke.getKeyCode()==KeyEvent.VK_0) || 
				    (ke.getKeyCode()==KeyEvent.VK_1) ||
				    (ke.getKeyCode()==KeyEvent.VK_SHIFT) ||
				    (ke.getKeyCode()==KeyEvent.VK_DELETE) ||
				    (ke.getKeyCode()==KeyEvent.VK_BACK_SPACE))){
				    	base_2.setText(base_2.getText().substring(0, base_2.getText().length() - 1));}
				else if(base_2.isFocusOwner()){
					base_10.setText(BinDecHex.binToDec(base_2.getText()));
					base_16.setText(BinDecHex.binToHex(base_2.getText()));} 
		}});
		
		// stops the program if the window is closed
		this.addWindowListener(new WindowAdapter(){
			public void windowClosing(WindowEvent we){
				System.exit(0);}});		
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
                    System.out.println("String Copied from Clipboard");
                }
                else{
                    returntemp = false;
                    System.out.println("No String on Clipboard");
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
                System.out.println("Copy Successful");
            }
            else
            	System.out.println("Copy Error");
        }
        public void lostOwnership(Clipboard c, Transferable t){
        	System.out.println("Lost Ownership of System Clipboard");
        }
    }
}


