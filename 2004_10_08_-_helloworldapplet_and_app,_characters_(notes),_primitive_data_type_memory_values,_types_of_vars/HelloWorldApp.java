import java.io.*;
class HelloWorldApp{
	
	static String sp = "    ";
	static BufferedReader d = new BufferedReader(new InputStreamReader(System.in));
    
	public static void main(String[] args){
		out("Hello World");
		out("");
		out("Integer Types");
		out(sp+"Byte:  8  bits -128                 to 127");
		out(sp+"Short: 16 bits -32768               to 32767");
		out(sp+"Int:   32 bits -2147483648          to -2147483647");
		out(sp+"Long:  64 bits -9223372036854775808 to");
		out(sp+"               -9223372036854775807");		
		out("");
		out("Float Types");
		out(sp+"Float:  32 bits");
		out(sp+"Double: 64 bits");
		out("");
		out("Float Types");
		out(sp+"Char: 16 bits");
		out("");
		out("Boolean Types");
		out(sp+"Boolean: true/false");
		out("");
		out("Press Enter");
        try{String temp = d.readLine();}catch(Exception e){}
	}
	
	public static void out(String str){
		System.out.println(str);
	}
}