import java.io.*;

class EchoArgs{
	
	EchoArgs(){
		char[] charTemp1 = new char[26];
		char[] charTemp2 = new char[26];
		for(int x = 0; x < 26; x++){
			charTemp1[x] = (char)(x + 65);
			charTemp2[x] = (char)(x + 97);
		}
		for(int x = 0; x < 26; x++){
			out(charTemp1[x]);
		}
		out("\n");
		for(int x = 0; x < 26; x++){
			out(charTemp2[x]);
		}
	}
	
	public static void main(String[] args){
		BufferedReader d = new BufferedReader(new InputStreamReader(System.in));
		String temp;
		for(int x = 0; x < args.length; x++){
			System.out.println("Arguement " + x + ": " + args[x]);
		}
		out("Input: ");
		try{temp = d.readLine();}catch(Exception e){temp = "null";}
		if(temp.equals("fucker")){
			temp = "a curse word";
		}
		out("\nYou typed: " + temp + "\n\n");
		new EchoArgs();
		out("\n\n");
		out("Press Enter");
		try{temp = d.readLine();}catch(Exception e){temp = "null";}		
	}
	public static void out(String str){
		System.out.print(str);
	}
	public static void out(char str){
		System.out.print(str);
	}
}