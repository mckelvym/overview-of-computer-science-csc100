// mark mckelvy

import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.*;
import javax.swing.*;

public class SortLibrary2 extends JFrame{
    
    static boolean useFI = false;
    static boolean useFO = false;
    static BufferedReader bufferedReader;
    static JButton JButton_Sort, JButton_promptOpen, JButton_promptSave, JButton_Close;
    static JLabel JLabel_Input;
    static JLabel JLabel_Output;
    static PrintWriter writer;
   // static String fileName_In = "", fileName_Out = "";
    static File FileName_In, FileName_Out;
    
    static SortFile sortfile;
    static SortLibrary2 sortLibrary2;
    
    static String title = "SortFileApp";
    static int xpos, ypos, sizex = 350, sizey = 150;
    static Dimension screen;
    static Toolkit toolkit;
        
    public static void main(String[] args) throws Exception{
        sortLibrary2 = new SortLibrary2();
        sortLibrary2.pack();
        sortLibrary2.setVisible(true);
    }
    
    public SortLibrary2(){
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
        
        this.addWindowListener(new WindowAdapter(){
            public void windowClosing(WindowEvent we){
                System.out.println("\n - SortFileApp closing..");
                System.out.print("> ");
            }
        });
        
        JButton_Sort = new JButton("Sort Data");
        JButton_promptOpen = new JButton("Open");
        JButton_promptSave = new JButton("Save As");
        JButton_Close = new JButton("Close");
        JLabel_Input = new JLabel("No File");
        JLabel_Output = new JLabel("No File");
        
        JLabel_Input.setForeground(Color.red);
        JLabel_Output.setForeground(Color.red);
        
        this.getContentPane().setLayout(new GridLayout(3,3,5,5));
        this.getContentPane().add(new JLabel("Input File:"));
        this.getContentPane().add(JLabel_Input);
        this.getContentPane().add(JButton_promptOpen);
        this.getContentPane().add(new JLabel("Output File:"));
        this.getContentPane().add(JLabel_Output);
        this.getContentPane().add(JButton_promptSave);
        this.getContentPane().add(new JLabel("Press to Sort =>"));
        this.getContentPane().add(JButton_Sort);
        this.getContentPane().add(JButton_Close);
        
        JButton_Close.addActionListener(new ActionListener(){
        	public void actionPerformed(ActionEvent e){
        		if(e.getSource() == JButton_Close){
        			System.out.println("\n - SortFileApp closing..");
        			System.out.print("> ");
        			dispose();
        		}
        	}
        });        
        JButton_Sort.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e){
                if(e.getSource() == JButton_Sort){
                	{new SortFile();}                               
                }
            }
        });
        JButton_promptOpen.addActionListener(new ActionListener(){
        	public void actionPerformed(ActionEvent e){
        		if(e.getSource() == JButton_promptOpen){
        			promptOpen();
        		}
        	}
        });
        JButton_promptSave.addActionListener(new ActionListener(){
        	public void actionPerformed(ActionEvent e){
        		if(e.getSource() == JButton_promptSave){
        			promptSave();
        		}
        	}
        });
    }
    void promptOpen(){
    	final FileDialog fd = new FileDialog(this, "Open", FileDialog.LOAD);
    	//fd.setFileNameFilter()
		fd.show();
		JLabel_Input.setText(fd.getFile());
		JLabel_Input.setForeground(Color.blue);
		FileName_In = new File(fd.getDirectory() + fd.getFile());
    }
    void promptSave(){
    	final FileDialog fd = new FileDialog(this, "Save", FileDialog.SAVE);
    	fd.show();
    	JLabel_Output.setText(fd.getFile());
    	JLabel_Output.setForeground(Color.blue);
		FileName_Out = new File(fd.getDirectory() + fd.getFile());
    }
    
    class SortFile{
        
        boolean keepGoing = true;
        int counter;
        String fileReader;
        String[] theList;
        
        SortFile(){
        	// open the file that is going to be read from,
        	// and find out how many lines of data there are
        	try{bufferedReader = new BufferedReader(new FileReader(FileName_In));}
        	catch(FileNotFoundException e){bufferedReader = null;};
            
            // find out how many songs there are
            while(keepGoing && (bufferedReader != null)){
            	// read a line
                try{fileReader = bufferedReader.readLine();}
                catch(IOException e){fileReader = null;};
                // if there is text on that line, increment the counter
                // variable that keeps track of the amt of lines
                if(fileReader != null)
                    counter++;
                else
                	// there is no more data in the file
                    keepGoing = false;}
            // close the file that was read from
            try{bufferedReader.close();}catch(IOException e){};
            // set the size of the array based upon how many lines of data
            theList = new String[counter];
            // open the file that is going to be read from
            try{bufferedReader = new BufferedReader(new FileReader(FileName_In));}
            catch(FileNotFoundException e){}
            // reset these variables for reading in the data
            keepGoing = true;
            counter = 0;
            // read information from the file
            // while there is info to be read
            while(keepGoing){
            	// reads a line of text
                try{fileReader = bufferedReader.readLine();}
                catch(IOException e){fileReader = null;};
                if (fileReader != null){
                	// copies the line read in into the array, increments the counter variable
                    theList[counter] = new String(fileReader);
                    counter++;}
                // exit the loop if there are no more lines of text
                else{keepGoing = false;}}
            // close the file being read
            try{bufferedReader.close();}catch(IOException e){};
            // sends the array to the Sort class to be sorted, and
            // reassigns the value of the array to the sorted list
            theList = Sort.getData(theList);
            
           	try{
           		// opens the output file for writing
                writer = new PrintWriter(new FileWriter(FileName_Out));
                // writes each line of data in the array
                for(int i = 0; i < counter; i++)
                    writer.println(theList[i]);
                // close the output file, finished writing
                writer.close();
            }catch(IOException e){}          
            (new JOptionPane()).showMessageDialog(sortLibrary2, 
            	JLabel_Input.getText() 
            	+ " has been sorted and saved as:\n" 
            	+ JLabel_Output.getText());  
        }        
    }
    
    static class Sort{
    	static String[] getData(String list[]){
        	ArrayList array = new ArrayList();
        	for(int x = 0; x < list.length; x++)
        		array.add(list[x]);
        	Collections.sort(array);
        	Object[] object = array.toArray();
        	for(int x = 0; x < list.length; x++)
	        	list[x] = new String(object[x].toString());
        	return list;}               
    }
}