import java.io.*;

public class StringFolly{
	static BufferedReader b = new BufferedReader(new InputStreamReader(System.in));
	public static void main(String[] args){
		out("\"str1\" == \"str1\"?  ");
		out(("Str1" == "Str1"));
		{
			String str1 =  new String("str1");
			out("\nstr1 == \"str1\"?    ");
			out(str1 == "str1");
			out("\nstr1 == str1       ");
			out(str1 == str1);
			outln("\n");
			out("str1 instanceof String?    ");
			out(str1 instanceof String);
		}
		out("\n\"str1\" instanceof String?  ");
		out("str1" instanceof String);
		outln("\n");
		outln("Condtional (ternary) Operator:");
		outln("   test ? trueresult : falseresult");
		outln("");
		outln("Example of for loops:");
		outln("   for(i=400; notPrime(i); i+=2);");
		outln("");
		outln("While loops:");
		outln("  while(condition){bodyOfLoop;}");
		outln("Do-While loops:");
		outln("  do{bodyOfLoop;} while(condition);");
		outln("");
		outln("Breaking out of loops:");
		outln("  break - halts execution, continue - restarts loop");	
		outln("");
		get_clear(25);
		outln("out:");
		outln("    for(int i=0; i<10; i++){");
		outln("       while(x<50){");
		outln("           if(i*x==400)");
		outln("              break out;");
		outln("           ...");
		outln("       }");
		outln("       ...");
		outln("    }");
		outln("");
		outln("Constants can only be created for class or instance variables,");
		outln("not local variables.");
		outln("");
		outln("To declare a constant, use final:");
		outln("final float pi = 3.141592..");
		get_clear(25);
		System.out.println("");
        System.out.println("Press Enter");
        try{String temp = b.readLine();}catch(Exception e){}
		
	}
	public static void outln(String str){
		System.out.println(str);
	}
	public static void out(String str){
		System.out.print(str);
	}
	public static void out(boolean bool){
		System.out.print(Boolean.toString(bool));
	}
	public static void get_clear(int amt){
		BufferedReader d = new BufferedReader(new InputStreamReader(System.in));
		try{d.readLine();}catch(Exception e){}
		//try{System.in.read();}catch(Exception e){}
		for(int i=1; i<=amt; i++)
			outln("");		
	}
}