import java.io.*;
import java.net.*;
import javax.swing.*;

public class GetIP extends JFrame{

	static byte[] _byte;
	static InetAddress thisIp;
	static InetAddress randomHost;
	static InetAddress[] randomHost_2;
	static String hostName;
	static String hostName_2;
	
	public static void main(String args[]){
		new GetIP();}
	
	GetIP(){
		try {
		     thisIp = InetAddress.getLocalHost();
		     hostName = (new JOptionPane()).showInputDialog(this, "Hostname? (Ex: www.google.com)"); 
		     randomHost = InetAddress.getByName(hostName);
		     _byte = randomHost.getAddress();
		     hostName_2 = (new JOptionPane()).showInputDialog(this, "Hostname 2?");
		     randomHost_2 = InetAddress.getAllByName(hostName_2);
		     outL("My IP =                " + thisIp.getHostAddress());
		     outL("My HostName =          " + thisIp.getHostName());
		     outL("My CanonicalHostName = " + thisIp.getCanonicalHostName());
		     outL("");
		     outL(hostName + " Ip = " + randomHost.getHostAddress());
		     for(int x = 0; x < _byte.length; x++){
		     	out(Byte.toString(_byte[x]) + " ");}
		     outL("");
		     outL("Getting AllByHostName...");
		     for(int x = 0; x < randomHost_2.length; x++){
		     	outL(randomHost_2[x] + " Ip = " + randomHost_2[x].getHostAddress());}		     
		 }
		catch(Exception e){e.printStackTrace();}
	}
	
	private void outL(String str){System.out.println(str);}
	private void out(String str){System.out.print(str);}
}