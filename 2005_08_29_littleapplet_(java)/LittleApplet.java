import java.awt.*;
import java.applet.*;
import javax.swing.*;

public class LittleApplet extends JApplet{
	
	JTextArea jta;
	String[] s = {">", 
				  ">>", 
				  ">>>", 
				  ">>>>",
				  ">>>>>",
				  ">>>>>>",
				  ">>>>>>>",
				  ">>>>>>>>",
				  ">>>>>>>>>",
				  ">>>>>>>>>>",
				  ">>>>>>>>>",
				  ">>>>>>>>",
				  ">>>>>>>",
				  ">>>>>>",
				  ">>>>>",
				  ">>>>",
				  ">>>",
				  ">>",
				  ">",
				  " "};
	
	public void init()
	{
		this.getContentPane().add(jta = new JTextArea(5, 10));
		jta.setEnabled(false);
		jta.setDisabledTextColor(Color.BLACK);
		jta.setLineWrap(true);
		new T(jta);
	}
	
	class T extends Thread{
		private int i = 0;
		private JTextArea t;
		
		T(JTextArea t){
			this.t = t;
			start();
		}
		public void run(){
			while(true){
				i = check(i);
				t.setText(s[i] + "\n");
				i = check(i);
				t.append(s[i] + "\n");
				i = check(i);
				t.append(s[i] + "\n");
				i = check(i);
				t.append(s[i] + "\n");
				i = check(i);
				t.append(s[i] + "\n");
				try{
					Thread.sleep(120);
				}
				catch(InterruptedException ie){}
			}
		}
		private int check(int counter){
			if(counter < (s.length))
					counter++;
			if(counter >= (s.length))
					counter = 0;
			return counter;
		}
	}	
}