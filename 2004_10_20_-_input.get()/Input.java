import java.io.*;

public class Input{
	public static String get(){
		BufferedReader d = new BufferedReader(new InputStreamReader(System.in));
		String temp = "";
		try{temp = d.readLine();}catch(Exception e){outL(" - Error: Exception reading line.");}
		return temp;}
	public static void outL(String str){
		System.out.println(str);}
}