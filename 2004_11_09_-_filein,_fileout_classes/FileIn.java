import java.io.*;
import java.util.*;

public final class FileIn{
	
	private File file;
	private BufferedReader bufferedReader;
	
	// constructors
	FileIn(){file = null;}
	FileIn(String x){file = new File(x);}
	FileIn(File x){file = x;}
	
	// set the filename
	final void setFile(String x){file = new File(x);}
	final void setFile(File x){file = x;}
	
	// get the filename
	final String getFileName(){return file.toString();}
	
	// get the file
	final File getFile(){return file;}
            
	// opens file for writing
	final void open() throws FileNotFoundException{bufferedReader = new BufferedReader(new FileReader(file));}
	final void open(String x) throws FileNotFoundException{
		file = new File(x);bufferedReader = new BufferedReader(new FileReader(file));}
	final void open(File x) throws FileNotFoundException{
		file = x;bufferedReader = new BufferedReader(new FileReader(file));}	
	
	// read a character in its decimal form
	final int readint() throws IOException{
		if(bufferedReader.ready()){return bufferedReader.read();}
		else{return -1;}}
		
	// read a character in character form
	final char readchar() throws IOException{
		if(bufferedReader.ready()){return (char)(bufferedReader.read());}
		else{return '\0';}}
	
	// read a character in String form
	final String read() throws IOException{
		if(bufferedReader.ready()){
			char[] array = {(char)bufferedReader.read()};
			return (new String(array));}
		else{return null;}}
	
	// read a line from the file
	final String readln() throws IOException{
		if(bufferedReader.ready()){return bufferedReader.readLine();}
		else{return null;}}
	
	// close the file being read
	final void close() throws IOException{bufferedReader.close();}
}