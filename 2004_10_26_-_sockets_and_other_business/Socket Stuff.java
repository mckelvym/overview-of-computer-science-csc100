Socket connection = new Socket(hostname, portnum);
DataInputStream in = new DataInputStream(
	new BufferedInputStream(connection.getInputStream()));
DataOutputStream out = new DataOutputStream(
	new BufferedOutputStream(connection.getOutputStream()));

connection.close();

ServerSocket sconnection = new ServerSocket(8888);
sconnection.accept();

applets:
getAppletContext().showStatus("Output Message");

information about you applet:
public String getAppletInfo(){
	return "ph4c3 h8r";
}

types of modifiers:
<public protected private> static abstract synchronized <volatile transient> final native
