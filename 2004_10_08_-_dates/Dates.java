import java.util.Date;
import java.io.*;

class Dates{
	static BufferedReader d = new BufferedReader(new InputStreamReader(System.in));
	public static void main(String[] args){
		out("Today: ");
		out(new Date());
		out("");
		out("My Birthday: ");
		out(new Date(85, 9, 24, 23, 26, 34));
		out("");
		out("new Date(year, month, day, hour, minute)");
		out("");
		out("- Years are represented as 'y-1900'");
		out("- Months range from 0 to 11");
		out("- Days of months range from 1 to 31");
		out("- Hours range from 0 to 23");
		out("");
		out("Press Enter");
        try{String temp = d.readLine();}catch(Exception e){}		
	}
	public static void out(Date d){
		System.out.println(" -> " + d);
	}
	public static void out(String str){
		System.out.println(str);
	}
}