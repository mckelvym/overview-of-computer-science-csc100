import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.net.*;
import javax.swing.*;
//import java.applet.*;

public class ButtonLink2 extends JApplet{
	
	JTextField jtf;
	JLabel jl;
	JButton jbutton;
	URL url;
	String temp;
	
	public void init(){
		jtf = new JTextField();
		jbutton = new JButton("GoTo");
		jl = new JLabel();
		
		this.setLayout(new GridLayout(3,1,10,20));
		this.add(jtf);
		this.add(jl);
		this.add(jbutton);
		
		jbutton.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent e){
				if(e.getSource() == jbutton)
					handleIt();
			}
		});
		/*jtf.addKeyListener(new KeyListener(){
			public void keyPressed(KeyEvent ke){
				if((ke.isControlDown()) && (ke.getKeyCode() == KeyEvent.VK_ENTER)){
					jtf.setText("www." + jtf.getText() + ".com");
				}			
				handleIt();
			}
			public void keyReleased(KeyEvent ke){}
			public void keyTyped(KeyEvent ke){}
		});*/
	}
	void handleIt(){
		temp = jtf.getText();
		if(!compare(temp.substring(0,6),"http://"))
			temp = "http://" + temp;
		if(!((temp.indexOf(".com") <= 0)
		&& (temp.indexOf(".edu") <= 0)
		&& (temp.indexOf(".net") <= 0)
		&& (temp.indexOf(".org") <= 0)
		&& (temp.indexOf(".gov") <= 0)
		&& (temp.indexOf(".co.uk") <= 0)
		&& (temp.indexOf(".mil") <= 0))){
			try{url = new URL(temp);}
			catch(MalformedURLException me){url = null;}
			if(url!=null){
				/*try{
					InputStream in = url.openStream();
					DataInputStream dataIS = new DataInputStream(new BufferedInputStream(in));
					String line;
					while((line = dataIS.readLine()) != null){
						jl.setText(jl.getText() + line);
						System.out.println(line);
					}
				}catch(IOException io){System.out.println("IO Error: " + io.getMessage());}*/
				
				try{getAppletContext().showDocument(url);}
				catch(Exception e){jl.setText("Error");}}
			else{jtf.setText("Error");}			
		}	
	}
	boolean compare(String str1, String str2){
		return str1.equals(str2);
	}
}
