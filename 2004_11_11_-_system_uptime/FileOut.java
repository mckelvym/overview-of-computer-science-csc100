import java.io.*;
import java.util.*;

public final class FileOut{
	
	private File file;
	private PrintWriter printWriter;
	
	// constructors
	FileOut(){file = null;}
	FileOut(String x){file = new File(x);}
	FileOut(File x){file = x;}
	
	// set the filename
	final void setFile(String x){file = new File(x);}
	final void setFile(File x){file = x;}
	
	// get the filename
	final String getFileName(){return file.toString();}
	
	// get the file
	final File getFile(){return file;}
	
	// opens file for writing
	final void open() throws IOException{printWriter = (new PrintWriter(new FileWriter(file)));}
	final void open(String x) throws IOException{
		file = new File(x);
		printWriter = (new PrintWriter(new FileWriter(file)));}
	final void open(File x) throws IOException{
		file = x;
		printWriter = (new PrintWriter(new FileWriter(file)));}
	
	// blanks
	final void write() throws IOException{printWriter.print(" ");}
	final void writeln() throws IOException{printWriter.println();}
		
	// boolean
	final void write(boolean x) throws IOException{printWriter.print(x);}
	final void writeln(boolean x) throws IOException{printWriter.println(x);}
	
	// Boolean
	final void write(Boolean x) throws IOException{printWriter.print(Boolean.toString(x));}
	final void writeln(Boolean x) throws IOException{printWriter.println(Boolean.toString(x));}
	
	// char
	final void write(char x) throws IOException{printWriter.print(x);}
	final void writeln(char x) throws IOException{printWriter.println(x);}
	
	// char[]
	final void write(char[] x) throws IOException{printWriter.print(x);}
	final void writeln(char[] x) throws IOException{printWriter.println(x);}
	
	// Character
	final void write(Character x) throws IOException{printWriter.print(Character.toString(x));}
	final void writeln(Character x) throws IOException{printWriter.println(Character.toString(x));}
	
	// double
	final void write(double x) throws IOException{printWriter.print(x);}
	final void writeln(double x) throws IOException{printWriter.println(x);}
	
	// Double
	final void write(Double x) throws IOException{printWriter.print(Double.toString(x));}
	final void writeln(Double x) throws IOException{printWriter.println(Double.toString(x));}
	
	// float
	final void write(float x) throws IOException{printWriter.print(x);}
	final void writeln(float x) throws IOException{printWriter.println(x);}
	
	// Float
	final void write(Float x) throws IOException{printWriter.print(Float.toString(x));}
	final void writeln(Float x) throws IOException{printWriter.println(Float.toString(x));}
	
	// int
	final void write(int x) throws IOException{printWriter.print(x);}
	final void writeln(int x) throws IOException{printWriter.println(x);}
	
	// Integer
	final void write(Integer x) throws IOException{printWriter.print(Integer.toString(x));}
	final void writeln(Integer x) throws IOException{printWriter.println(Integer.toString(x));}
	
	// long
	final void write(long x) throws IOException{printWriter.print(x);}
	final void writeln(long x) throws IOException{printWriter.println(x);}
	
	// Long
	final void write(Long x) throws IOException{printWriter.print(Long.toString(x));}
	final void writeln(Long x) throws IOException{printWriter.println(Long.toString(x));}
		
	// Object
	final void write(Object x) throws IOException{printWriter.print(x);}
	final void writeln(Object x) throws IOException{printWriter.println(x);}
	
	// String
	final void write(String x) throws IOException{printWriter.print(x);}	
	final void writeln(String x) throws IOException{printWriter.println(x);}	
	
	// Vector
	final void write(Vector x) throws IOException{printWriter.print(x.toString());}
	final void writeln(Vector x) throws IOException{printWriter.println(x.toString());} 
	
	// close the file being written
	final void close(){printWriter.close();}
}