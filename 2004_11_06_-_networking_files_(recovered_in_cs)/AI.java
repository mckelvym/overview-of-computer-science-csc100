import java.io.*;
import java.net.*;
import java.rmi.*;
import java.rmi.registry.*;
import java.rmi.server.*;
import java.util.*;
import javax.swing.*;

public class IPEntry
{		
	String IPAddress;
	Socket RouterSocket;

	public IPEntry()
	{			
		IPAddress = null;
		RouterSocket = null;
	}
}

public class AI 
{	
	static String startIP = "localhost";
	//Ai variable declarations
	static Socket clientSocket = null;		
	static ServerSocket serverSocket = null;
	static int NumRouters = 0;
	static BufferedReader input = null;
	static PrintWriter output = null;
	static IPEntry IPtable[];	
	static int RouterPort = 3050;
	static String Packet = null;

	public static void main(String[] args) throws IOException
	{		
		String Algorithm = null;

		System.out.println("Enter the number corresponding to the Routing Table Algorithm.\n(0 = OSPF, 1 = RIP)");
		
		BufferedReader CMDLINE = new BufferedReader(new InputStreamReader(System.in));
	
		try
		{            
			Algorithm = CMDLINE.readLine();
		}
		catch (IOException e)
		{
			System.out.println("You Must Select either 0 or 1.");
			System.exit(0);
		}

		System.out.println("A.I. initiated.");	
		ReadInTopology();		
		SupervisedTableConstruction(Algorithm);
		System.out.println("\nIf either OSPF or RIP would have been applied on");
		System.out.println("the routers, A complete routing table would have");
		System.out.println("been displayed on each router screen...=0)");
		//uncomment to see the IPTable.
		//SeeIPTable();
		SeeRoutingTables();        
		
		//at this point ALL the routers are connected to the AI
		//and ALL IPs are in the IPTable.
		//this loop would contain the code to listen for router distresses.

		while (true)
		{
			PrimeSend();
			SendMSG();
			WaitForACK();
		}
	} 

	public static void PrimeSend()
	{
		Packet = "4";		

		for (int x = 0; x < NumRouters; x++)
		{
			Socket Router = IPtable[x].RouterSocket;			
			SendOut(Router,Packet);
		}
	}

	public static void SendMSG()
	{
		Packet = "5";		

		for (int x = 0; x < NumRouters; x++)
		{

			Socket Router = IPtable[x].RouterSocket;			
			SendOut(Router,Packet);
		}
	}

	public static void SeeIPTable()
	{
		for (int x = 0; x < NumRouters; x++)
		{
			System.out.println(x + ") " + IPtable[x].IPAddress + "," + IPtable[x].RouterSocket);
		}
	}

	public static void SupervisedTableConstruction(String Algorithm)
	{
		int numCycles = NumRouters - 1;		
		for (int counter = 0; counter < numCycles; counter++)
		{
			for (int Entry = 0; Entry <= numCycles; Entry++)
			{
				//Tell all routers to send data on their outLines
				for (int index = 0; index < NumRouters; index++)
					TellALLtoSendRInfo(Algorithm, index, Entry);
			
				//wait for all to say they sent their data.
				WaitForACK();				

				//Tell all routers to receive data on their inLines.
				for (int index = 0; index < NumRouters; index++)
					TellALLtoRecRInfo(Algorithm, index, Entry);

				//Wait for all to say they received their data.
				WaitForACK();				
			}
		}
	}

	public static void TellALLtoSendRInfo(String ALG, int index, int Entry)
	{
		Packet = null;

		Packet = "7," + Entry + "," + ALG;
		
//		if (ALG.equals("1"))
//			Packet = "7," + Entry;
//		else
//			Packet = "9," + Entry;

		Socket Router = IPtable[index].RouterSocket;
		
		SendOut(Router, Packet);
	}

	public static void TellALLtoRecRInfo(String ALG, int index, int Entry)
	{
		Packet = null;

		Packet = "8," + Entry + "," + ALG;
		
//		if (ALG.equals("1"))
//			Packet = "8," + Entry;
//		else
//			Packet = "10," + Entry;

		Socket Router = IPtable[index].RouterSocket;
		
		SendOut(Router,Packet);
	}

	public static void WaitForACK()
	{
		for (int counter = 0; counter < NumRouters; counter++)
		{	
			Socket Router = IPtable[counter].RouterSocket;
			Packet = null;

			Packet = ReadIn(Router);

			//System.out.println("Waiting For router," + counter);
		}
	}

	/*
	 Method ReadInTopology
 	
	 Inputs:  
	 none
	 Outputs:
	 none
	 Purpose:
	 This function reads the topology from the "topology.conf" file.
	 First, we read the number of routers in the system from the file.
	 Next, we call port creation and wait till all routers are connected.
	 Then, we read in the connectivity, line by line, and connect the routers,
	 on the fly.
	 */
	public static void ReadInTopology()  
	{	
		String CodeLine;
		int Line = 0;	
		String Start = null , Destination = null , Cost = null;
    
		try
		{   
			BufferedReader br = 
				new BufferedReader(new FileReader("c:\\Documents and Settings\\CS100\\Desktop\\data.txt"));
	
			while((CodeLine=(br.readLine()))!=null)
			{              
				if(Line == 0)
				{
					NumRouters=Integer.parseInt(CodeLine);
					IPtable = new IPEntry[NumRouters];					
					portCreation(NumRouters);
				}          	 
				else 
				{
					StringTokenizer CodeLineTOKs = new StringTokenizer(CodeLine,",");
					while(CodeLineTOKs.hasMoreTokens())
					{
						Start = CodeLineTOKs.nextToken();
						Destination = CodeLineTOKs.nextToken();
						Cost = CodeLineTOKs.nextToken();
			
						int IPIndex = Integer.parseInt(Destination); 			
						Packet = RouterPort + "," + IPtable[IPIndex-1].IPAddress + "," + Cost;
						
						SetConnection(1,Destination,Packet);
						SetConnection(2,Start,Packet);
						RouterPort++;
					}						        					
				}
				Line++;
			}
			System.out.println("Topology Setup Complete!");			
		}
    
		catch(Exception e)
		{
			System.out.println("Topology Setup Failed!");
		}
	}

	public static void SeeRoutingTables()
	{
		Packet = "3";		

		for (int x = 0; x < NumRouters; x++)
		{

			Socket Router = IPtable[x].RouterSocket;
			
			SendOut(Router,Packet);
		}
	}

	/*
	 Method portCreation
 	
	 Inputs:  
	 ports: the number of connections you want to open
	 Outputs:
	 none
	 Purpose:
	 This function contains a loop that calls createServerSocket and 
	 acceptConnect to create the necessary number of ports based
	 on the user specified amount. 
	 Update:
	 (10/24/04) Save RouterIP and Socket to IPEntry table.
	 */	
	public static void portCreation (int NumRequired)
	{
		int port = 2000;
		int NumConnected = 0;
		Socket RouterConnection = null;

		while(NumConnected < NumRequired)
		{
			createServerSocket(port);
			RouterConnection = acceptConnection(NumConnected, port);	
			GetIPfromRouter(NumConnected,RouterConnection);								
			port++;
			NumConnected++;		
		}
	}

	public static void GetIPfromRouter(int index, Socket RouterConnection)
	{   
		IPtable[index] = new IPEntry();
		IPtable[index].IPAddress = ReadIn(RouterConnection);
		IPtable[index].RouterSocket = RouterConnection;
	}
	
	/*
	 Method createServerSocket
		
	 Inputs:
	 pport:  the port that a connection is to be established on
	 Outputs:
	 none
	 Purpose:
	 The createServerSocket method opens the specified port (pport)
	 for the server to listen on. If the port is busy if returns an 
	 error message.
	 */		
	public static void createServerSocket(int pport)
	{
		try 
		{
			serverSocket = new ServerSocket(pport,0);
		} 
		catch (IOException e) 
		{
			System.out.println("Could not listen on port: " + pport);
			//System.exit(0);
		}		
	}
	
	/*
	 Method acceptConnection
		
	 Inputs:
	 pport: the port you want to listen on
	 Outputs:
	 none
	 Purpose:
	 The acceptConnection method listens on the ports specified by 
	 pport until a client asks to connect to that port.
	 Update: 
	 (10-24-04)  after accepting a connection, it is necessary to
	 fill up the queue for the port (since JAVA doesn't let the
	 backlog equal 0...1 by default [STUPID JAVA!!!])
	 */
	
	public static Socket acceptConnection(int counter, int pport)
	{
		//these variables are used for the display output.
		int PendingRouters = NumRouters - counter;	//routers connections needed.
		int EstRouters = counter;					//router connections made.

		System.out.println("Waiting for " + PendingRouters + " routers to connect..."); 

		try 
		{				
			//accepts valid connection
			clientSocket = serverSocket.accept();
			//plugs socket queue. (no other purpose)
			Socket tempSocket = new Socket(startIP,pport);
			EstRouters++;
		} 
		catch (IOException e) 
		{
			System.out.println("Accept failed: "+ pport);
			//System.exit(0);
		}

		System.out.println("Router " + EstRouters + " connected!");

		return clientSocket;		
	}
	
	public static void SetConnection(int cmd, String RouterIndex ,String Packet)
	{
		int index = Integer.parseInt(RouterIndex);
		Socket Router = IPtable[index-1].RouterSocket;
		Packet = cmd + "," + Packet;

		SendOut(Router,Packet);
	}

	public static void SendOut(Socket Router, String Packet)
	{
		try
		{
			output = new PrintWriter(Router.getOutputStream());
			output.println(Packet);
			output.flush();							

		}
		catch (IOException e)
		{
			System.out.println("Connection to send Command.");
		}
	}

	public static String ReadIn(Socket Router)
	{
		String Packet = null;

		try
		{	
			input = new BufferedReader( new InputStreamReader(Router.getInputStream()));
			Packet = input.readLine();		
		}
		catch(Exception e)
		{			
			System.out.println("Could not get a reader buffer."); 
		}
		
		return Packet;
	}
}