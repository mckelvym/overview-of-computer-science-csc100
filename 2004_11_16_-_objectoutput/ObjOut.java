//import java.awt.*;
import java.io.*;
import java.util.*;
import javax.swing.*;

public class ObjOut implements Runnable{
	
	public static void main(String[] args) throws Exception{
		new ObjOut();}
		
	ObjOut() throws Exception{
		FileOutputStream fos = new FileOutputStream("temp.dat");
        ObjectOutputStream oos = new ObjectOutputStream(fos);

        oos.writeObject(new JTextField("gkisgayisgay"));
        
        oos.close();
        
        FileInputStream fis = new FileInputStream("temp.dat");
        ObjectInputStream ois = new ObjectInputStream(fis);

        JTextField jtf = (JTextField) ois.readObject();
        
        ois.close();

		IO.outL(jtf.getText());
	}
	
	public void run(){}
}