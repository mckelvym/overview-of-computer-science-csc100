import java.awt.*;
import java.net.*;
//import java.applet.*;
import javax.swing.*;

public class ButtonLink extends JApplet{
	
	Bookmark bmlist[] = new Bookmark[3];
	
	public void init(){
		bmlist[0] = new Bookmark("Laura's Home Page","http://www.lne.com/lemay");
		bmlist[1] = new Bookmark("Google","http://www.google.com");
		bmlist[2] = new Bookmark("Java Home","http://java.sun.com");
		
		this.setLayout(new GridLayout(bmlist.length,1,10,10));
		for(int x = 0; x < bmlist.length; x++){
			this.add(new Button(bmlist[x].name));}
	}
	public boolean action(Event evt, Object arg){
		if(evt.target instanceof Button){
			LinkTo((String)arg);
			return true;}
		else return false;
	}
	void LinkTo(String name){
		URL theURL = null;
		for(int x = 0; x < bmlist.length; x++){
			if(name.equals(bmlist[x].name)){
				theURL = bmlist[x].url;}}
		if(theURL != null){
			getAppletContext().showDocument(theURL);}
	}
}

class Bookmark{
	String name;
	URL url;
	
	Bookmark(String name, String theURL){
		this.name = name;
		try{this.url = new URL(theURL);}
		catch(MalformedURLException e){System.out.println("Bad URL: " + theURL);}
	}
}