// dangerous, does not work
import java.applet.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class CounterThreadApp extends JFrame implements	Runnable{
	static JButton start = new JButton("Start"), stop = new JButton("Stop");
	static JLabel label = new JLabel();
	static _Thread thread;
	
	public static void main(String[] args){
		CounterThreadApp cta = (new CounterThreadApp());
		cta.setVisible(true);}

	CounterThreadApp(){
		this.setSize(280,80);
		this.getContentPane().setLayout(new GridLayout(1,3));
		this.getContentPane().add(label);
		this.getContentPane().add(start);
		this.getContentPane().add(stop);

		label.setForeground(Color.blue);
		this.getContentPane().setBackground(Color.white);
		label.setText(Integer.toString(0));

		this.addWindowListener(new WindowAdapter(){
			public void windowClosing(WindowEvent e){
				//stopThread();
				System.out.println(" - Closing...");
				System.exit(0);}});
		start.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent e){
				if(e.getSource() == start){
					startThread();}}});
		stop.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent e){
				if(e.getSource() == stop){
					stopThread();}}});
		(new Thread(this)).start();
	}

	public void run(){
		while(true){
			if(thread != null){updateLabel();}
			try{Thread.sleep(2);}catch(InterruptedException e){}}}

	public synchronized void updateLabel(){
		label.setText(Integer.toString(thread.getValue()));}

	public synchronized void startThread(){
		if(thread == null){(thread = new _Thread()).start();}
		else{(new JOptionPane()).showMessageDialog(this, "Thread is already running.");}}

	public synchronized void stopThread(){if(thread != null){
		//thread = new Thread((Runnable)null);
		thread=null;
		//try{thread.stop();}
		//catch(Exception e){e.printStackTrace();}
		//thread = null;}}
		}}
}

class _Thread implements Runnable{
	private int theCounter = 0;
	private Thread thread = null;
	_Thread(){
		thread = new Thread(this);}
	public void start(){
		thread.start();}
	public void run(){
		while(true){theCounter++;}}
	public int getValue(){
		return theCounter;}
	public void kill(){
		try{thread.stop();}
		catch(Exception ie){ie.printStackTrace();}
		finally{thread = new Thread((Runnable)null);}}
}