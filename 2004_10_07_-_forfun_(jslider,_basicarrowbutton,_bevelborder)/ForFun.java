import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.event.*;
// for copying and pasting data
import java.awt.datatransfer.*;
// for arrow buttons
import javax.swing.plaf.basic.*;
// for bevelborder
import javax.swing.border.*;

public class ForFun extends JFrame{
	
	JButton btnSlider;
	JButton btnArrow;
	JButton btnBevelBorder;
	
	JPanel leftPane, rightPane, holder;
	//static JButton copy, paste;
	
	// objects for copying and pasting
	static Clipboard clipboard;
    static SecurityManager securitymanager;
    static StringSelection stringselection;
    
    // core vars for size/position, etc..
	static int xpos, ypos, sizex = 500, sizey = 300;
	static Dimension screen;
	static Toolkit toolkit;
	static ForFun forfun;
	
	public static void main(String[] args){
		forfun = new ForFun();
		forfun.setVisible(true);
	}
	
	ForFun(){
		// the title of this frame
		super("For Fun");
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
		leftPane = new JPanel();
		rightPane = new JPanel();
		holder = new JPanel();
		
		btnSlider = new JButton("JSlider");
		btnArrow = new JButton("BasicArrowButton");
		btnBevelBorder = new JButton("BevelBorder");
		
		// add all the components to the frame
		this.getContentPane().setLayout(new GridLayout(1,2));
		this.getContentPane().add(leftPane);
		this.getContentPane().add(rightPane);
		leftPane.setLayout(new GridLayout(3,1));
		leftPane.add(btnSlider);
		leftPane.add(btnArrow);
		leftPane.add(btnBevelBorder);
		rightPane.setLayout(new GridLayout(1,1));
		
		btnBevelBorder.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent e){
				if(e.getSource() == btnBevelBorder){
					if(holder != null){
						rightPane.remove(holder);
						holder = new _BevelBorder();
						rightPane.add(holder);
						rightPane.updateUI();
					}
				}
			}
		});
		
		// button that shows a panel with different arrow buttons
		btnArrow.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent e){
				if(e.getSource() == btnArrow){
					if(holder != null){
						rightPane.remove(holder);
						holder = new _BasicArrowButton();
						rightPane.add(holder);
						rightPane.updateUI();
					}
				}
			}
		});
		
		//button that shows a panel to play around with a jslider
		btnSlider.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent e){
				if(e.getSource() == btnSlider){
					if(holder != null){
						rightPane.remove(holder);
						holder = new _JSlider();
						rightPane.add(holder);
						rightPane.updateUI();
					}			
				}
			}
		});
		
		/* pastes text into the first text box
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
		*/
		
		// stops the program if the window is closed
		this.addWindowListener(new WindowAdapter(){
			public void windowClosing(WindowEvent we){
				System.exit(0);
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
    
    class _BevelBorder extends JPanel{
    	
    	BevelBorder bevelBorder1, bevelBorder2;
    	JLabel one1, two2;
    	JPanel one, two;
    	
       	_BevelBorder(){
    		this.setLayout(new GridLayout(2,1));
    		one = new JPanel();
    		two = new JPanel();
    		this.add(one);
    		this.add(two);
    		
    		bevelBorder1 = new BevelBorder(BevelBorder.LOWERED);
    		bevelBorder2 = new BevelBorder(BevelBorder.RAISED);
    		one.setBorder(bevelBorder1);
    		two.setBorder(bevelBorder2);
    		
    		one1 = new JLabel("Lowered");
    		two2 = new JLabel("Raised");
    		one1.setForeground(Color.black);
    		two2.setForeground(Color.black);
    		one1.setVerticalAlignment(Label.CENTER);
    		two2.setVerticalAlignment(Label.CENTER);
    		one.add(one1);
    		two.add(two2);    		
    	}
    }
    
    // class that shows various arrow buttons
    class _BasicArrowButton extends JPanel{
    	
    	BasicArrowButton btn1, btn2, btn3, btn4;
    	
    	_BasicArrowButton(){
    		this.setLayout(new GridLayout(4,1));
    		// direction; background; bottom, right shadow; arrow color; top, left shadow; 
    		btn1 = new BasicArrowButton(SwingConstants.WEST, Color.lightGray, Color.black, Color.yellow, Color.white);
    		btn2 = new BasicArrowButton(SwingConstants.NORTH, Color.lightGray, Color.black, Color.blue, Color.white);
    		btn3 = new BasicArrowButton(SwingConstants.EAST, Color.lightGray, Color.black, Color.red, Color.white);
    		btn4 = new BasicArrowButton(SwingConstants.SOUTH, Color.lightGray, Color.black, Color.green, Color.white);
    		this.add(btn1);
    		this.add(btn2);
    		this.add(btn3);
    		this.add(btn4);
    		
    		btn1.addActionListener(new ActionListener(){
    			public void actionPerformed(ActionEvent e){
    				if(e.getSource() == btn1){
    					System.out.println("Arrow -> West");
    				}
    			}
    		});
    		btn2.addActionListener(new ActionListener(){
    			public void actionPerformed(ActionEvent e){
    				if(e.getSource() == btn2){
    					System.out.println("Arrow -> North");
    				}
    			}
    		});
    		btn3.addActionListener(new ActionListener(){
    			public void actionPerformed(ActionEvent e){
    				if(e.getSource() == btn3){
    					System.out.println("Arrow -> East");
    				}
    			}
    		});
    		btn4.addActionListener(new ActionListener(){
    			public void actionPerformed(ActionEvent e){
    				if(e.getSource() == btn4){
    					System.out.println("Arrow -> South");
    				}
    			}
    		});
    	}
    }
    
    // class that shows a slider
    class _JSlider extends JPanel{
    	
    	JSlider jslider;
    	JLabel reportValue;
    	
    	_JSlider(){
    		this.setLayout(new GridLayout(2,1));
    		reportValue = new JLabel();
    		// orientation: horizonal; min val: -10; max val: 20; default: 0
    		jslider = new JSlider(SwingConstants.HORIZONTAL, 0, 255, 0);
    		// goes to the closest tick
    		//jslider.setSnapToTicks(true);
    		//jslider.setPaintTrack(true);
    		// makes the ticks visible
    		jslider.setPaintTicks(true);
    		// makes the numbers visible
    		jslider.setPaintLabels(true);
    		// sets the spacing of the ticks
    		jslider.setMajorTickSpacing(25);
    		
    		reportValue.setForeground(Color.black);
    		// allows the bgcolor to show thru
    		reportValue.setOpaque(true);
    		this.add(jslider);
    		this.add(reportValue);
    		    		
    		// if the slider is clicked on and moved..
    		jslider.addChangeListener(new ChangeListener(){
    			public void stateChanged(ChangeEvent ce){
    				int value = jslider.getValue();
    				// shows the value of the slider
    				reportValue.setText(Integer.toString(value));
    				// shades according to the slider value
    				reportValue.setBackground(new Color(value, value, value));
    				reportValue.setForeground(new Color(255 - value,255 - value,255 - value));
    				jslider.setBackground(new Color(255 - value, 255 - value, 255 - value));
    			}
    		});
    	}
    }   
}