import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class RandNum extends JApplet implements Runnable{

	static int value;
	static int tries = 0;
	static JButton jbGenerate = new JButton("Generate New Number");
	static JButton jbTry = new JButton("Try Guess");
    static JPanel inputPanel = new JPanel ();
    static JTextField jtfInput = new JTextField();
	static _JFrame jframe;
  //static Thread thread;
  
  // Run as application
  public static void main (String[] args){
  	// create a new instance of the "holder" frame (x,y,title)
    jframe = new _JFrame(250, 100, "Random Number");
    // add the instance of this applet to the holder frame
    jframe.addJApplet(new RandNum());
    // set the frame visible
    //jframe.pack();
    jframe.setVisible(true);}
    
  // Override Applet methods
  public void init(){
	
	inputPanel.setLayout(new GridLayout(1,2));
	inputPanel.add(jbTry);
	inputPanel.add(jtfInput);
	
    this.setLayout(new GridLayout(2, 1));
    this.add(inputPanel);
    this.add(jbGenerate);
    
    value = genRand();
    //this.validate();
  	
    jbTry.addActionListener(new ActionListener(){
    	public void actionPerformed(ActionEvent e){
    		if(e.getSource() == jbTry){
    			handleIt();
    		}
    	}
    });
    jbGenerate.addActionListener(new ActionListener(){
		public void actionPerformed(ActionEvent e){
			if(e.getSource() == jbGenerate){
				value = genRand();
				System.out.println(value);
				tries = 0;
				jtfInput.setText("");}}
	});	
  }
  protected void handleIt(){
  	int temp;
	try{temp = Integer.parseInt(jtfInput.getText());}catch(Exception e){temp = -1;}
	if(temp==-1){
		(new JOptionPane()).showMessageDialog(this, "You did not enter a correct value.\nTry again.");}
	else if(temp < 0){
		(new JOptionPane()).showMessageDialog(this, "Values must be >= 0.\nTry again.");}
	else if(temp > 10000){
		(new JOptionPane()).showMessageDialog(this, "Values must be <= 10000.\nTry again.");}
	else if(temp < value){
		(new JOptionPane()).showMessageDialog(this, Integer.toString(temp)
		 + " is SMALLER than the value.\nTry again.");}
	else if(temp > value){
		(new JOptionPane()).showMessageDialog(this, Integer.toString(temp)
		 + " is LARGER than the value.\nTry again.");}
	else if(temp == value){
		(new JOptionPane()).showMessageDialog(this, Integer.toString(temp)
		 + " is the value :)\nIt took you " + Integer.toString(tries) + " tries.\nThe game is resetting now.");}
	jtfInput.setText("");
	tries++;
  }
  protected int genRand(){
  	(new JOptionPane()).showMessageDialog(this, "The program has picked a random number 0-10000.\nEnter your guess.");
    return ((int)(StrictMath.random() * 10001));}
  public void run(){
  	while(true){
  		//repaint();
  		try{Thread.sleep(1);}catch(Exception e){}}}
  
}