// Mark McKelvy
// Original: Data Structures 3:00 MWF
// Original: 2/15/03
// Original: C++ Implementation
// Radix Sort Program

// 2004/09/17
// java

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.event.*;

public class Radix extends JFrame{
	
	static int size = 0;
	static String[] listData;
	static int xpos, ypos, sizex = 500, sizey = 500;
	static Dimension screen;
	static Toolkit toolkit;
	static Radix radix;
	
	static JButton bInput, bSort;
	
	public static void main(String[] args){
		// create a new instance of this frame and show it.
		radix = new Radix();
		radix.setVisible(true);
	}
	
	Radix(){
		// set title, size
		super("Radix Sort Program");
		this.setSize(sizex, sizey);
		// get the toolkit (used for screen size)
		toolkit = this.getToolkit();
		screen = toolkit.getScreenSize();
		// convert pixel width and height into an integer
		xpos = (int)(screen.getWidth());
		ypos = (int)(screen.getHeight());
		// centers this frame on the screen
		this.setLocation((xpos - sizex)/2, (ypos - sizey)/2);
		
		// allocate memory for buttons
		bInput = new JButton("Input");
		bSort = new JButton("Sort");
		
		// add objects to the main frame
		this.getContentPane().setLayout(new GridLayout(5,3));
		this.getContentPane().add(bInput);
		this.getContentPane().add(bSort);
		
		// button that shows the input frame and hides this one
		bInput.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent e){
				if(e.getSource() == bInput){
					// hides the main frame and allocates memory + shows the GetInput frame
					radix.setVisible(false);
					GetInput gi = new GetInput();
					gi.setVisible(true);
				}
			}
		});
		
		// button that shows the sorted frame and hides this one
		bSort.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent e){
				if(e.getSource() == bSort){
					// hides the main frame and allocates memory + shows the ShowSort frame
					radix.setVisible(false);
					ShowSort si = new ShowSort();
					si.setVisible(true);
				}
			}
		});
		
		// if this window is closed, then the program exits.
		this.addWindowListener(new WindowAdapter(){
			public void windowClosing(WindowEvent we){
				System.exit(0);
			}
		});
	}
	
	// this class handles the sorting
	class RadixSort{
		
		int currentIteration = 0, maxStringLength = 0;
		String bin[][];
		
		// default constructor, empty
		RadixSort(){
		}
		
		// this function actually sorts data given to it in a String array
		String[] Sort(String array[]){
			bin = new String[10][10];
			for(int x = 0; x <= size; x++){
				if(maxStringLength < array[x].length()){
					maxStringLength = array[x].length();
				}
			}
			for(currentIteration = maxStringLength; currentIteration >= 0; currentIteration--){
				for(x = 0; x <= size; x++){
					if(array[x].length() >= currentIteration){
						outL("array[x] -> " + array[x]);
						outL("");
					}
				}
			}			
			return array;		
		}
	}
	
	// shows the sort that has taken place
	class ShowSort extends JFrame{
		
		String oldArray[];
		int sizex = 500, sizey = 300;
		JList oldList, newList;
		JScrollPane oldPane, newPane;
		
		// default constructor
		ShowSort(){
			super("Sorted:");
			// set the size and position on the screen
			this.setSize(sizex, sizey);
			this.setLocation((xpos - sizex)/2, (ypos - sizey)/2);
			
			// initialize objects
			oldArray = new String[size];
			oldArray = listData;
			// sends the data in the list to the RadixSort class
			listData = (new RadixSort()).Sort(listData);
			// the list and scrollable lists are allocated 
			oldList = new JList(oldArray);
			newList = new JList(listData);
			oldPane = new JScrollPane(oldList);
			newPane = new JScrollPane(newList);
			
			// add objects to this frame
			this.getContentPane().setLayout(new GridLayout(1,2));
			this.getContentPane().add(oldPane);
			this.getContentPane().add(newPane);
			
			// if this window is closed, show the main frame again first
			this.addWindowListener(new WindowAdapter(){
				public void windowClosing(WindowEvent we){
					radix.setVisible(true);
				}
			});
		}
	}
	
	// this class is used to get data from the user
	class GetInput extends JFrame{
		
		JPopupMenu popupmenu;
		JMenuItem popup_remove;
		// gridbag
		JPanel top, bottom;
		JButton enter;
		JTextField numInput;
		JList numList;
		JScrollPane scrollPane;
		int sizex = 400, sizey = 400;
		
		// default constructor
		GetInput(){
			super("Input:");
			// set the size and position on the screen
			this.setSize(sizex, sizey);
			this.setLocation((xpos - sizex)/2, (ypos - sizey)/2);
			
			// initialize objects
			enter = new JButton("Enter");
			numInput = new JTextField(10);
			top = new JPanel();
			bottom = new JPanel();
			listData = new String[0];
			// make sure to reset the list length
			size = 0;
			numList = new JList(listData);
			scrollPane = new JScrollPane(numList);
			popupmenu = new JPopupMenu("Options..");
			popup_remove = new JMenuItem("Remove Entry");
			
			// add components to the frame, etc.
			this.getContentPane().setLayout(new GridLayout(2,1));
			top.setLayout(new GridLayout(1,2));
			bottom.setLayout(new GridLayout(1,1));
			this.getContentPane().add(top);
			this.getContentPane().add(bottom);
			top.add(numInput);
			top.add(enter);
			bottom.add(scrollPane);
			
			// set up the popupmenu
			popupmenu.add(popup_remove);
			numList.add(popupmenu);
			
			// for showing a popup menu when the list is right-clicked
			numList.addMouseListener(new MouseListener(){
                public void mouseReleased(MouseEvent e){
                    if(e.isPopupTrigger()){
                        // show the menu at the location [right] clicked
                        popupmenu.show(numList, e.getX(), e.getY());
                    }
                }
                public void mouseEntered(MouseEvent e){}
                public void mouseExited(MouseEvent e){}
                public void mousePressed(MouseEvent e){}
                public void mouseClicked(MouseEvent e){}
            });
            
            // handles removing of the data item selected in the list
            popup_remove.addActionListener(new ActionListener(){
            	public void actionPerformed(ActionEvent e){
            		if(e.getSource() == popup_remove){
            			// makes sure that an entry is selected
            			if(numList.getSelectedIndex() != -1){
            				// create a temp list to overwrite the other
            				int temp = numList.getSelectedIndex();
            				int counter = 0;
            				String[] tempString = new String[size];
            				tempString = listData;
            				listData = new String[size - 1];
            				// copies the original list, except for the entry being deleted
            				for(int x = 0; x < size; x++){
            					if(x != temp){
            						listData[counter] = new String(tempString[x]);
            						counter++;
            					}
            				}
            				// account for the deletion in the size as well
            				size--; 
            				// update the scrollable list
            				numList.setListData(listData);		           				
            			}
            		}
            	}
            });
            
            numInput.addKeyListener(new KeyListener(){
				public void keyPressed(KeyEvent ke){}
				public void keyReleased(KeyEvent ke){
					// if "enter" is pressed, act as if the button enter was clicked
					if(ke.getKeyCode() == KeyEvent.VK_ENTER){
						enter.doClick();
					}
					String temp = numInput.getText();
					int length = temp.length();
					if( (ke.getKeyCode() != KeyEvent.VK_0)
					  &&(ke.getKeyCode() != KeyEvent.VK_1) 
					  &&(ke.getKeyCode() != KeyEvent.VK_2) 
					  &&(ke.getKeyCode() != KeyEvent.VK_3) 
					  &&(ke.getKeyCode() != KeyEvent.VK_4) 
					  &&(ke.getKeyCode() != KeyEvent.VK_5) 
					  &&(ke.getKeyCode() != KeyEvent.VK_6) 
					  &&(ke.getKeyCode() != KeyEvent.VK_7) 
					  &&(ke.getKeyCode() != KeyEvent.VK_8) 
					  &&(ke.getKeyCode() != KeyEvent.VK_9)
					  &&(ke.getKeyCode() != KeyEvent.VK_BACK_SPACE) ){
						numInput.setText(temp.substring(0, length - 1));
					}			
				}
				public void keyTyped(KeyEvent ke){}
			});
			
			// this will take the data in the text field and turn it into a list
			// as well as display it in a jlist object
			enter.addActionListener(new ActionListener(){
				public void actionPerformed(ActionEvent e){
					if(e.getSource() == enter){
						if(!numInput.getText().equals("")){
							String[] temp = new String[size];
							temp = listData;
							size++;
							listData = new String[size];
							listData[0] = new String(numInput.getText());
							numInput.setText("");
							for(int x = 1; x < size; x++)
								listData[x] = new String(temp[x - 1]);
							numList.setListData(listData);
						}
					}
				}
			});
			
			// if this window is closed, then the original window is shown again
			this.addWindowListener(new WindowAdapter(){
				public void windowClosing(WindowEvent we){
					radix.setVisible(true);
				}
			});
		}
	}
	
	// **
	// for error msgs and debugging
	void out(String str){
		System.out.print(str);
	}
	void out(int Int){
		System.out.print(Int);
	}
	void outL(String str){
		System.out.println(str);
	}
	void outL(int Int){
		System.out.println(Int);
	}
	// **
}
/*
int array[50];
int bin[10][50];

// function from which all other functions are called
void driver()
{
	int a = 0, b = 0, i = 0, j = 0, x = 1;
	int num_elements = 0, divisor = 1;
	const int increase = 10;

	// goes through the sort j < x times, running at least once, then changing
	// x to a new value according to the length of the numbers in the array
	for (j = 0; j < x; j++)
	{	
		display_pass(j);
		default_array_values(a = 0, b = 0);
		infile(num_elements = 0);
		x = num_passes(array, increase);
		press_any_key();
		move_to_bin (num_elements, divisor, j, i = 0, b = 0, increase);		
		cout_bins(a = 0, b = 0, num_elements);
		press_any_key();
		collect_from_bins(j, num_elements, a = 0, b = 0);
		output_to_file(a = 0, num_elements);
	}
	// this 'for' loop is one iteration of radix

	return;
}

// sorts numbers from array[] to their correct position in bin[][]
void move_to_bin (const int &num_elements, int &divisor, int &j, int &i, int &b, const int &increase)
{
	bool used = false;		// flag
	int temp = 0;			// current isolated number & bin[row]

	for (i = 0; i < (num_elements); i++)
	{
		// isolate the kth digit and set it to temp
		temp = ((array[i] / divisor) % (increase));
		used = false;
		// find a place in the bin for it
		for (b = 0; b < (num_elements - 1); b++)
		{
			// start on row temp, and move across the row until '\0' is found
			if ((bin[temp][b] == '\0') && (!used))
			{
				// copy the number from the array to that spot
				bin[temp][b] = array[i];
				// set of the 'used' flag and exit loop
				used = true;
			}
		}		
	}
	// increase the divisor & prepare to isolate the next digit to the left
	divisor *= increase;
	
	return;
}


// collects the data from bin[][] and puts it back into array[]
void collect_from_bins(const int &j, const int &num_elements, int &a, int &b)
{
	int pass = 0;
			
	cout << endl << endl << "Pass " << j + 1 << " (Sorted):" << endl << endl;
	pass = 0;
	// collect data from bins and put back into the array
	for (a = 0; a < (num_elements); a++)
	{
		for (b = 0; b < (num_elements); b++)
		{
			// if there is data, put it into the array and increment pass
			if (bin[a][b] != '\0')
			{
				array[pass] = bin[a][b];
				pass++;
			}
		}
	}
	
	return;
}


*/