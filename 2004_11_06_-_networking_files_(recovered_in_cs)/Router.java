import java.io.*;
import java.net.*;
import java.rmi.*;
import java.rmi.registry.*;
import java.rmi.server.*;
import java.util.*;
import javax.swing.*;


class InPortTBL
{		
	Socket RouterSocket;
	int LineCost;

	public InPortTBL()
	{			
		LineCost = 999;
		RouterSocket = null;
	}
}

class RoutingTBL
{		
	String IPAddress;
	int	Cost;
	int NumHops;
	Socket RouterSocket;

	public RoutingTBL()
	{
		IPAddress = null;
		Cost = 0;
		NumHops = 0;
		RouterSocket = null;
	}
}

class SearchPKed
{
	boolean flag;
	int index;

	public SearchPKed()
	{
		flag = false;
		index = 0;
	}
}

class RoutingPacket
{		
	String IPAddress;
	int	Cost;
	int NumHops;
	
	public RoutingPacket()
	{
		IPAddress = null;
		Cost = 0;
		NumHops = 0;		
	}
}

class RoutingPacketMSG
{
	String IPAddress;
	String Message;

	public RoutingPacketMSG()
	{
		IPAddress = null;
		Message = null;
	}
}

class GetMSG extends Thread
{
	static String DestIP = "Empty";
	static String DestMessage = "Empty";

	public void run() 
	{			
		BufferedReader CMDLINE = new BufferedReader(new InputStreamReader(System.in));
		
		while (!DestIP.equals("QUIT"))
		{
			try
			{   
				System.out.println("Enter the IP of the Destination Router.");
				DestIP = CMDLINE.readLine();

				if (!DestIP.equals("QUIT"))
				{
					System.out.println("Enter the Message to be passed.");
					DestMessage = CMDLINE.readLine();		
				}
			}
			catch (IOException e)
			{
				System.out.println("Couldn't execute thread...Bailing Out.");
				System.exit(0);
			}
		}
	}
    
	public static String getDestIP()
	{
		return DestIP;
	}

	public static String getDestMessage()
	{
		return DestMessage;
	}

	public static void setDestMessage(String InMSG)
	{
		DestMessage = InMSG;
	}
}

public class Router 
{	
	static String MSGPacket = "Empty";
	static String IPAddress = "Empty";
	//static String Message = "Empty";
	static Socket mySocket = null;
	static BufferedReader input = null;
	static PrintWriter output = null;
	static int cmd = 999;
	static int numRoutingTBL = 0;
	static int numInPortTBL = 0;
	static int NumOutPorts = 0;
	static ServerSocket serverSocket = null;
	static Socket clientSocket = null;
	static InPortTBL InPortTBL[] = new InPortTBL[30];
	static RoutingTBL RoutingTBL[] = new RoutingTBL[8];
	static GetMSG ThreadedUser = new GetMSG();		
		
	/*
		Method main
 	
		Inputs:  none
		Outputs:  none
		Purpose:
			This function IS the router, as of now it only connects to the AI
			and retreives packets from the AI which inform it of its surroundings.
		
		Missing Components: 
			everything else.
	*/
	public static void main(String[] args) throws IOException
	{
		ConnectToAI();		

		ThreadedUser.start();
		
		ListenToAI();		
	}

	/*
		Method ListenToAI
		
		Input: None
		Output: None
		
		Purpose:
			This function monitors the port connection to the AI.  When a PACKET comes
			across the line, it is first taken off the line and Tokenized, delimited by ','.
			From there, the packet is analyzed and the appropriate instruction executed.	 
			
		**This is the function that should be threaded**
	*/
	synchronized public static void ListenToAI() 
	{		
		//variable that holds the packet transported on the line.
		String Packet = null;
		//default router to router port (initialization value ONLY)
		int port = 3000;
		SearchPKed Results = new SearchPKed();

		try
		{				
			//starts up the BufferedReader to the AI port.
			input = new BufferedReader(new InputStreamReader(mySocket.getInputStream()));
			
			//this loop ensures that the Router's thread check this port FOREVER
			while(true)
			{				
				Packet = input.readLine();

				//data is received...
				if (Packet != null)
				{
					//Tokenize the packet.
					StringTokenizer ConnectionTOKs = new StringTokenizer(Packet,",");
					
					//first see command
					cmd = Integer.parseInt(ConnectionTOKs.nextToken());
					//The thread flows through the IF-tree until it finds the appropriate
					//command match.
					if (cmd == 1)	//Bind to a port (Server-like connection)
					{	
						int LineCost = 0;

						//get the port number from the Packet (converted to an Integer)
						port = Integer.parseInt(ConnectionTOKs.nextToken());
						ConnectionTOKs.nextToken();
						LineCost = Integer.parseInt(ConnectionTOKs.nextToken());
						//prepare a server-type connection.
						ServerishConnection(port,LineCost);
					}
					else if (cmd == 2)	//Connect to a port (Client-like connection)
					{
						//get the port number from the Packet (converted to an Integer)
						port = Integer.parseInt(ConnectionTOKs.nextToken());
						//get the IPAddress from the Packet.
						String IPAddr = ConnectionTOKs.nextToken();
						//get the cost from the Packet (converted to an Integer)
						int Cost = Integer.parseInt(ConnectionTOKs.nextToken());
						//prepare a client-type connection.
						ClientishConnection(port,IPAddr,Cost);
					}
					else if (cmd == 3)	//Print out Routing table.
					{						
						PrintRoutingTBL();
					}
					//this cmd sets everyone to start message passing.
					else if (cmd == 4)
					{	
						MSGPacket = GetMSG.getDestMessage();
						IPAddress = GetMSG.getDestIP();

						if (!MSGPacket.equals("Empty"))
						{
							MSGPacket = IPAddress + "," + MSGPacket;
							Results = SearchRTableIP(IPAddress);
						}						

						ProcessMSG(Results,MSGPacket);
						
						GetMSG.setDestMessage("Empty");
					}				
					else if (cmd == 5)	//normal router functionality.
					{
						String MSGPacket = GrabMSGoffPort();
						
						if (!MSGPacket.equals("Empty"))
						{
							StringTokenizer MSGPacketTOKs = new StringTokenizer(MSGPacket,",");
						
							String IPAddr = MSGPacketTOKs.nextToken();
							String MSG = MSGPacketTOKs.nextToken();

							System.out.println(MSG);

							Results = SearchRTableIP(IPAddr);							
						}
						
						ProcessMSG(Results,MSGPacket);

						SendDoneACK();
					}
					else if (cmd == 7)	//Build Routing Table (SENDING)
					{
						String ThePacket = null;
						String RPacket = "Empty";
												
						int sendNum = Integer.parseInt(ConnectionTOKs.nextToken());

						if (sendNum < numRoutingTBL)
						{							
							RPacket = RoutingTBL[sendNum].IPAddress + "," + RoutingTBL[sendNum].Cost + 
								"," + RoutingTBL[sendNum].NumHops;

							//if don't have InPorts, no need to send anything...
							for (int index = 0; index < numInPortTBL; index++)
							{
								ThePacket = null;
								ThePacket = RPacket + "," + InPortTBL[index].LineCost;
								SendRPacket(ThePacket,index);
								System.out.println("Sending" + RPacket+ "!");
							}							
						}
						else
						{
							//if you have no entry, just send an "Empty" Packet on InPorts
							for (int index = 0; index < numInPortTBL; index++)
								SendRPacket(RPacket,index);
						}	
						
						SendDoneACK();
					}
					else if (cmd == 8)  //RIP building
					{
						String RPacket = "Empty";
						boolean app = false;

						//don't use index=0 because the Connection at index 0 is yourself
						//you have no port connection to yourself,and you don't send to self
						//so there is nothing to get!!! DUH!
						for (int index = 1; index <= NumOutPorts; index++)
						{	
							RPacket = GetRPacketOffPort(index);
																			
							//System.out.print(RPacket);
							//instead of printing it out, do a comparison...
							//in this case, it should be based on OSPF

							if (!RPacket.equals("Empty"))
							{
								System.out.println("Valid Received Packet:" + RPacket);
								
								StringTokenizer RPacketTOKs = new StringTokenizer(RPacket,",");
								String IP = RPacketTOKs.nextToken();
								int Cost = Integer.parseInt(RPacketTOKs.nextToken());
								int Hops = Integer.parseInt(RPacketTOKs.nextToken());
								int LineCost = Integer.parseInt(RPacketTOKs.nextToken());
								Socket Handle = RoutingTBL[index].RouterSocket;

								int ToTCost = Cost+LineCost;
								
								//	app = AppendRTable(IP,ToTCost,Hops,Hops,Handle,true);                                
								app = AppendRTable(IP,ToTCost,Hops,ToTCost,Handle,false);
							}
						}
						if (app)
							numRoutingTBL++;
												
						SendDoneACK();

					}
					//}
				}//end if data received chunk.
			}
		}
		catch (IOException e)
		{			
			System.out.println("Error");
		}
	}

	public static void ProcessMSG(SearchPKed Results, String MSGPacket)
	{
		if (Results.flag)
		{
			int value = Results.index;		
			SendOut(RoutingTBL[value].RouterSocket,MSGPacket);											
		}

		for (int counter = 1; counter < numRoutingTBL; counter++)
		{
			if (Results.index != counter)
				SendOut(RoutingTBL[counter].RouterSocket,"Empty");
		}
	}

	public static boolean AppendRTable(String IP, int Cost, int Hops, int Value, Socket Handle, boolean Case)
	{	
		boolean appended = false;
		SearchPKed result = new SearchPKed();
		
		result = SearchRTableIP(IP);

		if (result.flag)
		{
			if (Compare(Value, result.index, Case))
				ADDEntry(result.index,IP,Cost,Handle,Hops);
		}
		else			
		{
			System.out.println("Adding an Entry");
			ADDEntry(result.index,IP,Cost,Handle,Hops);			
			appended = true;
		}

		return appended;
	}

	public static SearchPKed SearchRTableIP(String IP)
	{
		SearchPKed results = new SearchPKed();

		boolean found = false;
		results.flag = found;
		int counter = 0;

		for (counter = 0; ((counter < numRoutingTBL) && (found == false)); counter++)
		{
			String InIP = RoutingTBL[counter].IPAddress;

			if (InIP.equals(IP))
			{
				found = true;
				results.flag = found;
				results.index = counter;				
			}
		}	
	
		if (found == false)
			results.index = counter;

		return results;
	}

	public static void ADDEntry(int index, String IP, int Cost, Socket Handle, int Hops )
	{	
		RoutingTBL[index] = new RoutingTBL();
		RoutingTBL[index].IPAddress = IP;
		RoutingTBL[index].Cost = Cost;
		RoutingTBL[index].NumHops = Hops +1;
		RoutingTBL[index].RouterSocket = Handle;
	}

	public static boolean Compare(int Value, int index, boolean Case)
	{
		boolean yes = false;
		//execute if case == true...IE what to do RIP compare.
		if (Case)
		{
			if (RoutingTBL[index].NumHops > Value)
				yes = true;
		}
		else
		{
			if (RoutingTBL[index].Cost  > Value)
				yes = true;
		}
		
		return yes;
	}

	public static String GetRPacketOffPort(int index) throws IOException
	{
		String RPacket = "Empty";

		Socket RouterHandle = RoutingTBL[index].RouterSocket;
     		
		RPacket = ReadIn(RouterHandle);

		return RPacket;
	}

    

	public static void SendRPacket(String RPacket,int index) throws IOException
	{
		Socket OutSocket = InPortTBL[index].RouterSocket;
		SendOut(OutSocket,RPacket);
	}

	public static void SendDoneACK()
	{
		String MSG = "ACK";
		SendOut(mySocket,MSG);
	}

	public static String GrabMSGoffPort() throws IOException
	{
		String MSG = "Empty";
		Socket RouterHandle = null;

		for (int counter = 0; ((counter < numInPortTBL) && (MSG.equals("Empty"))); counter++)
		{
			RouterHandle = InPortTBL[counter].RouterSocket;
			MSG = ReadIn(RouterHandle);

		}

		return MSG;
	}
	
	public static void SendMSGtoNextRouter(int Index, String MSGPacket)
	{
		Socket OutSocket = RoutingTBL[Index].RouterSocket;
		SendOut(OutSocket,MSGPacket);
	}

	/*
	 Method PrintRoutingTBL
		
	 Input: None
	 Output: None
		
	 Purpose:
		This function prints the elements of the Router's Routing table
		to the display in the form...
		"IPAddress, Cost"
	*/
	public static void PrintRoutingTBL()
	{
		for (int x = 0; x < numRoutingTBL; x++)
		{
			System.out.print(x + ")");

			System.out.println(RoutingTBL[x].IPAddress + " " + RoutingTBL[x].Cost + ":" + RoutingTBL[x].NumHops);
		}
		System.out.println(numInPortTBL+ "," +numRoutingTBL);
		System.out.println("DONE");
	}

	/*
	 Method ServerishConnection
		
	 Input: Designated Router Port Number
	 Output: None
		
	 Purpose:
		The purpose of this function is to begin construction of a Server
		port.  This port is for incoming Router Connections.
	*/
	public static void ServerishConnection(int DesignatedPort, int LinePort)
	{
		//begin creating the Server connection
		portCreation(DesignatedPort, LinePort);
		//increment the InPort index by 1.
		numInPortTBL++;		
	}

	/*
	 Method ClientishConnection
		
	 Input: Designated Port number, IP of Router (Server), Cost of link
	 Output: None
		
	 Purpose:
		The purpose of this function is to begin construction of a Client
		port.  This port is for outgoing Router Connections.
	*/
	public static void ClientishConnection(int DesignatedPort, String IPAddr, int Cost)
	{
		//create a new Routing tablel entry.
		RoutingTBL[numRoutingTBL] = new RoutingTBL();
		//Save the Router IP to the RoutingTable.
		RoutingTBL[numRoutingTBL].IPAddress = IPAddr;
		//Save the cost of the line to the RoutingTable
		RoutingTBL[numRoutingTBL].Cost = Cost;
		RoutingTBL[numRoutingTBL].NumHops = 1;
		//Save the handle to the Socket connection to the RoutingTable.
		RoutingTBL[numRoutingTBL].RouterSocket = createClientSocket(IPAddr,DesignatedPort);
		//increment the routing table index by 1.
		NumOutPorts++;
		numRoutingTBL++;		
	}

	/* The functions in this block of code servers to create the Serverish Connections*/
	/*-----------------------------------------------------------------------------------*/
	public static void portCreation (int DesignatedPort, int LineCost)
	{		
		InPortTBL[numInPortTBL] = new InPortTBL();
		Socket RouterConnection = null;
		createServerSocket(DesignatedPort);
		RouterConnection = acceptConnection(DesignatedPort);	
		InPortTBL[numInPortTBL].RouterSocket = RouterConnection;	
		InPortTBL[numInPortTBL].LineCost = LineCost;			
	}

	public static void createServerSocket(int DesignatedPort)
	{
		try 
		{			
			serverSocket = new ServerSocket(DesignatedPort,0);
		} 
		catch (IOException e) 
		{
			System.out.println("Could not listen on port: " + DesignatedPort);			
		}		
	}

	public static Socket acceptConnection(int DesignatedPort)
	{
		try 
		{	
			//accepts valid connection
			clientSocket = serverSocket.accept();
			//plugs socket queue. (no other purpose)
			Socket tempSocket = new Socket("localhost",DesignatedPort);
		} 
		catch (IOException e) 
		{
			System.out.println("Accept failed: "+ DesignatedPort);			
		}

		return clientSocket;		
	}
	/*-----------------------------------------------------------------------------*/
	/*end serverish connection section*/

	//beginning Clientish Connection section
	/*------------------------------------------------------------------------------*/
	public static Socket createClientSocket(String ip,int port)
	{
		boolean connected = false;

		while (!connected)
		{			
			try 
			{
				clientSocket = new Socket(ip,port);
				connected = true;
			}

			catch(IOException e)
			{
				System.out.println("Connect Failed, Router port: " + port + " not available.");
				port++;
			}
		}		
		return clientSocket;
	}
	/*------------------------------------------------------------------------------------*/
	//end Clientish Connection

	/*
	 Method ConnectToAI
		
	 Input: None
	 Output: None
		
	 Purpose:
		The purpose of this function is to create a Client connection to the AI.  
		Therefore, it creates a socket and tries to connect, starting at the default
		AI port number, 2000.
	*/
	public static void ConnectToAI()
	{
		String IPofAI = null;

		System.out.println("Enter the IP of the AI.");
		BufferedReader CMDLINE = new BufferedReader(new InputStreamReader(System.in));
	
		try
		{            
			IPofAI = CMDLINE.readLine();
		}
		catch (IOException e)
		{
			System.out.println("I ain't got nuttin...");
			System.exit(0);
		}
	
		System.out.println("Connecting to AI...");
		int port = 2000;		
		System.out.println("Trying port " + port + "...");
		createSocket(IPofAI,port);
		System.out.println("Router Connected");
	}

	/*
	 Method createSocket
		
	 Input: The IP of the AI, the port on which to connect
	 Output: Socket handle
		
	 Purpose:
		The purpose of this function is to create a Client connection to the AI.  
		Therefore, it creates a socket and tries to connect, starting at the default
		AI port number, 2000. If port 2000 is occupied, try the next port,etc.
	*/
	public static Socket createSocket(String ip,int port)
	{
		//prep connection loop
		boolean connected = false;

		//keep trying until you get connected...
		while (!connected)
		{			
			try 
			{
				//try creating a socket connection on the designated port.
				mySocket = new Socket(ip,port);
				//call function to send Router's IP (for registration to AI's IPTable)
				sendIP(mySocket);			
				//end connection loop
				connected = true;		
			}
			//if the connection on port X fails to catch, go to port X+1 and retry.
			catch(IOException e)
			{
				System.out.println("Connect Failed, AI port: " + port + " not available.");
				port++;
				System.out.println("Trying port " + port + "...");
			}
		}		
		return mySocket;
	}

	/*
	 Method SendIP
		
	 Input: Socket handle
	 Output: None
		
	 Purpose:
		The purpose of this function is to send the Router's IPAddress to the AI.  
		It, therefore, opens an output stream, grabs its address and sends it across
		the port.
		Also Saves your data to your IP table.
	*/
	public static void sendIP(Socket OutSocket)
	{		
		try 
		{
			java.net.InetAddress myAddr = java.net.InetAddress.getLocalHost();

			output =
				new PrintWriter( OutSocket.getOutputStream());
			
			output.println(myAddr.getHostAddress());
			output.flush();

			//java.net.InetAddress myAddr = java.net.InetAddress.getLocalHost();

			//create a new Routing tablel entry.
			RoutingTBL[numRoutingTBL] = new RoutingTBL();
			//Save the Router IP to the RoutingTable.
			RoutingTBL[numRoutingTBL].IPAddress = myAddr.getHostAddress();
			//System.out.print(RoutingTBL[numRoutingTBL].IPAddress + "!!!");
			//Save the cost of the line to the RoutingTable
			RoutingTBL[numRoutingTBL].Cost = 0;
			//Save the num of hops to self.
			RoutingTBL[numRoutingTBL].NumHops = 0;
			numRoutingTBL++;		
		}
		catch(IOException e)
		{
			System.out.println("IP not found " + e.getMessage());			
		}	
	}

	public static String ReadIn(Socket RouterHandle)
	{
		String RPacket = "Empty";

		try
		{
			BufferedReader Rinput = 
				new BufferedReader(new InputStreamReader(RouterHandle.getInputStream()));

			RPacket = Rinput.readLine();
		}
		catch (IOException e)
		{
			System.out.println("Packet failed to be received.");
		}

		return RPacket;
	}

	public static void SendOut(Socket OutSocket, String ThePacket)
	{
		try 
		{
			output =
				new PrintWriter(OutSocket.getOutputStream());
			
			output.println(ThePacket);
			output.flush();
		}
		catch(IOException e)
		{
			System.out.println("Packet failed to send");			
		}
	}
}

