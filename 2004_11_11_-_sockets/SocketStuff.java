import java.net.*;
import java.io.*;
import java.text.*;

public class SocketStuff{
	
	public static void main(String[] args) throws Exception{new SocketStuff();}
	
	SocketStuff() throws Exception{
		InputStream inputS;
		Socket socket = new Socket();
		socket.connect(new InetSocketAddress("www.google.com", 80));
		IO.outL("Socket IP: " + socket.getInetAddress().toString());
		IO.outL("Socket Hostname: " + socket.getInetAddress().getHostName());
		IO.outL("Connected Port: " + Integer.toString(socket.getPort()));
		IO.outL("Socket Connected: " + socket.isConnected());
		IO.outL("Socket bound: " + Boolean.toString(socket.isBound()));
		IO.outL("Socket closed: " + Boolean.toString(socket.isClosed()));
		IO.outL("Input shutdown: " + Boolean.toString(socket.isInputShutdown()));
		IO.outL("KeepAlive: " + Boolean.toString(socket.getKeepAlive()));
		IO.outL("");
		IO.outL("Local Address: " + socket.getLocalAddress().toString());
		IO.outL("Localbound Port: " + Integer.toString(socket.getLocalPort()));
		IO.outL("Local Socket Address: " + socket.getLocalSocketAddress().toString());
		IO.outL("");
		IO.outL("OOBInline enabled: " + Boolean.toString(socket.getOOBInline()));
		/*inputS = socket.getInputStream();
		for(int x = 0; x < 20; x++){
			IO.out(x);
			IO.out((char)inputS.read());
		}
		inputS.close();*/
		//socket.setKeepAlive(true);
		socket.close();
		IO.outL("");
		//SimpleDateFormat sdf = new SimpleDateFormat();
		//sdf.applyPattern("yyyy - MM - dd hh:mm:ss:SS aa");
		//IO.outL(sdf.toPattern());
		
		// SequenceInputStream for reading mult streams in sequence
	}
}