import java.awt.*;
import java.awt.datatransfer.*;
import java.io.*;
import java.util.*;
import javax.swing.*;

public class MCS implements Runnable{
	
	int runDelay = 0;
	boolean processLast;	
	String command;
	String last = "";
	String runString = "";
	String hour,minute,second;
	Thread thread;
	
	// objects for copying and pasting
	static Clipboard clipboard;
    static SecurityManager securitymanager;
    static StringSelection stringselection;
    static Toolkit toolkit;
    static MCS mcs;
    
	public static void main(String[] args){mcs = new MCS();}
	
	MCS(){
		char chars[] = {252};
		outL("MCS 0.23 - Mark's Command System           (LISG)" + new String(chars));
		outL("");
		initialTime();
		while(true){try{process(getCmd());}catch(Exception e){outL(" - Error: MCS() failed!");}}}	
	
	public void run(){
		int length = runString.length();
		int counter = 0;
		while(counter < length){
			out(runString.charAt(counter));
			counter++;
			try{Thread.sleep(runDelay);}catch(Exception e){}}
		out("\n> ");}
	
	// files (deletion)//
	public void process(String s){
		int length = s.length();
		String original = new String(s.trim());
		
		s = s.toLowerCase().trim();
		processLast = true;
		
		if(c(s,"test")){
			out("Value = ");			
			String[] stringmain = simplify(get());
			outL(stringmain[0]+"("+stringmain[1]+")");}// = "+string1[0]+"("+string1[1]+")");}
		else if(c(s,"last")){
			outL(" - Last Command: " + last);
			processLast = false;}
		else if(c(s,"last()")){
			outL(" - Executing Last Command");
			outL("> " + last);
			process(last);}
		else if(c(s,"help") || c(s,"commands") || c(s,"cmds")){
			clear();
			outL("\n\n+> Commands are inputted after the '>'");
			outL("+> Press [Enter] to execute the command.\n");
			outL(" - about: a short bit of information about the program.");
			outL(" - animate: animates a string (delays).");
			outL(" - ascii: generates an ascii character chart.");
			outL(" - clear: clears the screen.");
			outL(" - cls: same as \"clear\".");
			outL(" - cmds/commands: same as \"help\".");
			outL(" - copy: copies text to the clipboard.");
			outL(" - exit: ends the program.");
			outL(" - help: displays a list of commands available.");
			outL(" - lance: what everyone should know.");
			outL(" - last: shows what the last command was.");
			outL(" - last(): executes the last command.");
			outL(" - math: displays a list of math commands.");
			outL(" - os: commands specific to the operating system.");
			outL(" - programs: generates a listing of available programs.");
			outL(" - run: command to launch other programs.");
			outL(" - sys: commands dealing with the system.");
			outL(" - user: commands dealing with the current user.");
			outL(" - test: used for test purposes.");
			outL("\n[Press Enter]");
			getEnter();	
			clear();}
		else if(c(s,"run")){outL(" - run [program]");}
		else if(c(s,"programs") || c(s,"program")){
			outL(" - *musiclibrary");
			outL(" - digitalclock");
			outL(" - primefactors");
			outL(" - filesorter");
			outL(" - javacalc");
			outL(" - passgen");
			outL(" - reverse");
			outL(" - screensaver");}
		else if((length >= 5) && (c(s.substring(0,4),"run "))){
			if(c(s.substring(4,length),"digitalclock")){
				outL(" - Starting Up: DigitalClockApp");
				outL(" - Please Wait..");
				try{DigitalClockApp temp = new DigitalClockApp();
				temp.setVisible(true);
				temp.toFront();
				}catch(Exception e){outL(" - Error initializing DigitalClockApp.");}}
			else if(c(s.substring(4,length),"primefactors")){
				outL(" - Starting Up: FactorizationApp");
				outL(" - Please Wait..");
				try{FactorizationApp temp = new FactorizationApp();
				temp.setVisible(true);
				temp.toFront();
				}catch(Exception e){outL(" - Error initializing FactorizationApp.");}}
			else if(c(s.substring(4,length),"filesorter")){
				outL(" - Starting Up: FileSorterApp");
				outL(" - Please Wait..");
				try{SortLibrary2 temp = new SortLibrary2();
				temp.setVisible(true);
				temp.toFront();
				}catch(Exception e){outL(" - Error initializing FileSorterApp.");}}
			else if(c(s.substring(4,length),"javacalc")){
				outL(" - Starting Up: JavaCalcApp");
				outL(" - Please Wait..");
				try{JavaCalcApp temp = new JavaCalcApp();
				temp.setVisible(true);
				temp.toFront();
				}catch(Exception e){outL(" - Error initializing JavaCalcApp.");}}
			else if(c(s.substring(4,length),"musiclibrary")){
				outL(" - Error: MusicLibrary App has been removed.");}
			else if(c(s.substring(4,length),"passgen")){
				outL(" - Starting Up: RandPassGenApp");
				outL(" - Please Wait..");
				try{PasswordGen temp = new PasswordGen();
				temp.setVisible(true);
				temp.toFront();
				}catch(Exception e){outL(" - Error initializing RandPassGenApp.");}}
			else if(c(s.substring(4,length),"reverse")){
				outL(" - Starting Up: TextReverseApp");
				outL(" - Please Wait..");
				try{Reverse temp = new Reverse();
				temp.setVisible(true);
				temp.toFront();
				}catch(Exception e){outL(" - Error initializing TextReverseApp.");}}			
			else if(c(s.substring(4,length),"screensaver")){
				outL(" - Starting Up: ScreenSaverApp");
				outL(" - Please Wait..");
				try{DblBuffrApp temp = new DblBuffrApp();
				temp.setVisible(true);
				temp.toFront();
				}catch(Exception e){outL(" - Error initializing ScreenSaverApp.");}}
			else{outL(" - Error: Program not found.");}}		
		else if(c(s,"copy")){outL(" - copy [text1]");}
		else if((length > 4) && (c(s.substring(0,4),"copy"))){
			SendToClipboard s2c = new SendToClipboard(original.substring(5,length));}
		else if(c(s,"ascii")){
			for(int x = 1; x < 255; x++){if(((x < 7) || (x > 10)) && (x != 13)){						
				out(" <char> ");
				out((char)x);
				out("  <value> ");
				outL(Integer.toString(x));}}}
		else if((length >= 6) && c(s.substring(0,6),"ascii(")){
			int index = s.indexOf(")");
			if(index==(length-1)){try{
				int value = Integer.parseInt(s.substring(6,length-1));
				char[] Char = {(char)value};
				out("  <char>  ");outL(Integer.toString(value));
				out("  <value> ");outL(new String(Char));
				}catch(Exception e){outL(" - Error: Exception at ascii().");}}
			else{outL(" - Error: Incorrect syntax. Try again.");}}
		else if(c(s,"e")){outL(" - e:  " + Double.toString(StrictMath.E));}
		else if(c(s,"pi")){outL(" - Pi: " + Double.toString(StrictMath.PI));}
		else if(c(s,"math")){
			outL(" - [e;Pi]\n");
			outL(" - add(value1,value2)");
			outL(" - sub(value1,value2)");
			outL(" - mult(value1,value2)");
			outL(" - div(value1,value2)\n");
			outL(" - abs(value1)");
			outL(" - sqrt(value1)");
			outL(" - sqr(value1)\n");
			outL(" - deg(value1)");
			outL(" - rad(value1)\n");
			outL(" - sin(value1)");
			outL(" - cos(value1)");
			outL(" - tan(value1)\n");
			outL(" - exp(value1)");
			outL(" - ln(value1)");
			outL(" - log(value1)");
			outL(" - log(base,value1)");
			getEnter();
			outL(" - dist");
			outL(" - triangle");
			outL(" - quad");
			outL(" - value! [factorial]");
			//getEnter();
			outL(" and more to come..");}
		else if(c(s,"rand") || c(s,"random")){outL(" - rand(highestValue)");}
		else if((length >= 5) && (c(s.substring(0,5),"rand("))){
			int index[] = {s.indexOf("("),s.indexOf(")")};
			double value1 = 0;
			String val = "";			
			if((index[0]==4) && (index[1]!=-1)){
				value1 = Double.parseDouble(s.substring(index[0]+1,index[1]));
				value1 = (StrictMath.random()*(value1));
				val = cleanNum(Double.toString(value1));
				runThread(val,50);}
			else{
				outL(" - Error: Incorrect syntax. Try again.");
				process("rand");}}
		else if((length >=4) && (c(s.substring(0,4),"line"))){
			String choice = "";
			outL("   1. Slope (two points)");
			outL("   2. Line (point-slope)");
			out("   Choice? ");
			choice = get();
			if(c(choice,"1")){try{
				double x1,y1,x2,y2;
				out("    Point 1: X = ");x1 = Double.parseDouble(get());
				out("    Point 1: Y = ");y1 = Double.parseDouble(get());
				out("    Point 2: X = ");x2 = Double.parseDouble(get());
				out("    Point 2: Y = ");y2 = Double.parseDouble(get());
				outL("   ("+cleanNum(Double.toString(y2-y1))+")/("
					+cleanNum(Double.toString(x2-x1))+") = "
					+cleanNum(Double.toString((y2-y1)/(x2-x1))));
			}catch(Exception e){outL(" - Error: An exception has occurred.");}}
			if(c(choice,"2")){try{
				double x,y,m;
				String sign = "";
				out("    X = ");x = Double.parseDouble(get());
				out("    Y = ");y = Double.parseDouble(get());
				out("    m = ");m = Double.parseDouble(get());
				if((-m*x + y) < 0)
					sign = " - ";
				else if((-m*x + y) == 0)
					sign = "";
				else sign = " + ";
				sign += cleanNum(Double.toString(-m*x+y));
				if(m == 1)
					outL("\n   y = "+cleanNum(Double.toString(m))+"x"+sign);
				else
					outL("\n   y = x"+sign);
			}catch(Exception e){outL(" - Error: An exception has occurred.");}}}
		else if((length >=8) && (c(s.substring(0,8),"triangle"))){
			String choice = "";
			outL("   1. Area (base, height)");
			outL("   2. Area (sideA,sideB,sideC)");
			out("   Choice? ");
			choice = get();
			if(c(choice,"1")){try{
				double base, height;
				out("    base = ");base = Double.parseDouble(get());
				out("    height = ");height = Double.parseDouble(get());
				outL("   (1/2) * "+cleanNum(Double.toString(base))+" * "
								 +cleanNum(Double.toString(height))+" = "
								 +cleanNum(Double.toString(.5*base*height)));
			}catch(Exception e){outL(" - Error: An exception has occurred.");}}
			else if(c(choice,"2")){try{
				double sidea,sideb,sidec,es;
				String S,A,B,C;
				A=B=C=S="";
				out("    Side A = ");sidea = Double.parseDouble(A = get());
				out("    Side B = ");sideb = Double.parseDouble(B = get());
				out("    Side C = ");sidec = Double.parseDouble(C = get());
				S = cleanNum(Double.toString(es = (sidea+sideb+sidec)/2));
				outL("   sqrt("+S+"("+S+"-"+A+")("+S+"-"+B+")("+S+"-"+C+")) = "+
				 "\n   sqrt("+cleanNum(Double.toString(es*(es-sidea)*(es-sideb)*(es-sidec)))+") = "+
				 cleanNum(Double.toString(StrictMath.sqrt(es*(es-sidea)*(es-sideb)*(es-sidec)))));
			}catch(Exception e){outL(" - Error: An exception has occurred.");}}}
		else if(c(s,"factorial")){outL(" - value!");}
		else if(s.endsWith("!")){
			long value;
			String val;
			val="";
			try{
				value = Long.parseLong(s.substring(0,length-1));
				val = Long.toString(value);
				if(value == 0){outL("  "+val+"! = 1");}
				else if(value >= 21){outL(" - Error: Value not allowed.");}
				else if(value < 0){outL(" - Error: Incorrect syntax. Try again.");}
				else{outL("  "+val+"! = "+Long.toString(factorial(value)));}
			}catch(Exception e){outL(" - Error: An exception has occurred.");}}
		else if((length >=4) && (c(s.substring(0,4),"quad"))){
			char plm[] = {241};
			char sqa[] = {253};
			double a,b,c,disc;
			String aye,bee,cee,plusMinus,square;
			String first, last;
			String[] temp;
			aye=bee=cee=first=last="";
			plusMinus = new String(plm);
			square = new String(sqa);			
			outL("   ax"+square+" + bx + c = 0");
			try{
			out("   a = ");a = Double.parseDouble(aye = get());
			out("   b = ");b = Double.parseDouble(bee = get());
			out("   c = ");c = Double.parseDouble(cee = get());
			disc = (b*b-4*a*c);
			// handle the first portion
			first = cleanNum(Double.toString(-b/(2*a)));
			if(Double.parseDouble(first) == 0)
				first = "   x[1,2] = ";
			else first = "   x[1,2] = " + first + " ";
			// handle the second portion
			temp = simplify(cleanNum(Double.toString(StrictMath.abs(disc))));
			if(temp[0].equals("0")){temp[0] = "1";}//else{temp[0]+=" * ";}
			if(temp[1].equals("0")){temp[1] = "";}else{temp[1]=" * sqrt("+temp[1]+")";}
			last = plusMinus+" ("+temp[0]+"/"+cleanNum(Double.toString(2*a))+temp[1]+")";
			if(disc < 0){last+="i";}
			else if(disc == 0){last="(Double Root)";}
			outL(first+last);
			}catch(Exception e){outL(" - Error: An exception has occurred.");}}
		else if((length >=4) && (c(s.substring(0,4),"dist"))){
			double xone,yone,xtwo,ytwo,droot,dfinl;
			char[] chars = {253};
			String sqrsym = new String(chars);
			String x1,y1,x2,y2, root, finl;
			String[] temp;	
			x1 = y1 = x2 = y2 = root = finl = "";			
			outL(" Point 1: (x1,y1)");outL(" Point 2: (x2,y2)");		
			outL("\n dist = sqrt((x1-x2)" + sqrsym + "+(y1-y2)" + sqrsym + ")");outL("");
			try{
			out(" x1 = "); xone = Double.parseDouble(x1 = get());
			out(" y1 = "); yone = Double.parseDouble(y1 = get());
			out("\n x2 = "); xtwo = Double.parseDouble(x2 = get());
			out(" y2 = ");	 ytwo = Double.parseDouble(y2 = get());
			droot = ((xone - xtwo)*(xone - xtwo)+(yone-ytwo)*(yone-ytwo));
			dfinl = StrictMath.sqrt(droot);
			root = Double.toString(droot);finl = Double.toString(dfinl);
			temp = simplify(cleanNum(root));
			if(temp[0].equals("0")){temp[0] = "";}else{temp[0]+=" * ";}
			if(temp[1].equals("0")){temp[1] = "1";}else{temp[1]="sqrt("+temp[1]+")";}
			runThread("dist := sqrt(("+cleanNum(x1)+"-"+cleanNum(x2)+")"
					+sqrsym+"+("+cleanNum(y1)+"-"+cleanNum(y2)+")"+sqrsym+")"
					+"\n\t= "+temp[0]+temp[1]+" = "+cleanNum(finl),50);
			}catch(Exception e){outL(" - Error: An exception has occurred.");}}
		else if(c(s,"pow") || c(s,"power")){outL(" - pow(value1,value2)");}
		else if((length >=4) && (c(s.substring(0,4),"pow("))){
			int index[] = {s.indexOf("("),s.indexOf(")"),s.indexOf(",")};
			double value1 = 0, value2 = 0, base = 0;
			String val = "", val2 = "",val3 = "", func = "";			
			if((index[0]==3) && (index[1]!=-1)){try{
				base = Double.parseDouble(s.substring(index[0]+1,index[2]));
				value1 = Double.parseDouble(s.substring(index[2]+1,index[1]));
				value2 = StrictMath.pow(base,value1);
				val = cleanNum(Double.toString(value2));
				val2 = cleanNum(Double.toString(value1));
				val3 = cleanNum(Double.toString(base));
				func = "pow(" + val3 + ",";								
				runThread(func + val2 + ") = " + val,80);
				}catch(Exception e){outL(" - Error: An exception has occurred.");}}
			else{
				outL(" - Error: Incorrect syntax. Try again.");
				process("pow");}}
		else if(c(s,"log")){
			outL(" - log(value1): base 10 logarithm");
			outL(" - log(base,value1)");}
		else if((length >=4) && (c(s.substring(0,4),"log("))){
			int index[] = {s.indexOf("("),s.indexOf(")"),s.indexOf(",")};
			double value1 = 0, value2 = 0, base = 0;
			String val = "", val2 = "", func = "";			
			if((index[0]==3) && (index[1]!=-1)){try{
				if(index[2]==-1){
					value1 = Double.parseDouble(s.substring(index[0]+1,index[1]));
					value2 = (StrictMath.log10(value1));
					func =  "log(10,";}
				else{
					base = Double.parseDouble(s.substring(index[0]+1,index[2]));
					value1 = Double.parseDouble(s.substring(index[2]+1,index[1]));
					value2 = (StrictMath.log(value1) / StrictMath.log(base));	
					func = "log(" + Double.toString(base) + ",";}				
				val = cleanNum(Double.toString(value2));
				val2 = cleanNum(Double.toString(value1));
				runThread(func + val2 + ") = " + val,80);
				}catch(Exception e){outL(" - Error: An exception has occurred.");}}
			else{
				outL(" - Error: Incorrect syntax. Try again.");
				process("log");}}
		else if(c(s,"exp")){outL(" - exp(value1)");}
		else if((length >= 4) && (c(s.substring(0,4),"exp("))){
			int index[] = {s.indexOf("("),s.indexOf(")")};
			double value1 = 0, value2 = 0;
			String val = "", val2 = "";			
			if((index[0]==3) && (index[1]!=-1)){try{
				value1 = Double.parseDouble(s.substring(index[0]+1,index[1]));
				value2 = StrictMath.exp(value1);
				val = cleanNum(Double.toString(value2));
				val2 = cleanNum(Double.toString(value1));
				runThread("e^(" + val2 + ") = " + val,80);
				}catch(Exception e){outL(" - Error: An exception has occurred.");}}
			else{
				outL(" - Error: Incorrect syntax. Try again.");
				process("exp");}}
		else if(c(s,"ln")){outL(" - ln(value1)");}
		else if((length >= 3) && (c(s.substring(0,3),"ln("))){
			int index[] = {s.indexOf("("),s.indexOf(")")};
			double value1 = 0, value2 = 0;
			String val = "", val2 = "";			
			if((index[0]==2) && (index[1]!=-1)){try{
				value1 = Double.parseDouble(s.substring(index[0]+1,index[1]));
				value2 = StrictMath.log(value1);
				val = cleanNum(Double.toString(value2));
				val2 = cleanNum(Double.toString(value1));
				runThread("ln(" + val2 + ") = " + val,80);
				}catch(Exception e){outL(" - Error: An exception has occurred.");}}
			else{
				outL(" - Error: Incorrect syntax. Try again.");
				process("ln");}}
		else if(c(s,"sin") || c(s,"sine")){
			char chars[] = {225};
			outL(" - sin(" + new String(chars) + "), where " + new String(chars) + " is measured in radians.");}
		else if(c(s,"cos") || c(s,"cosine")){
			char chars[] = {225};
			outL(" - cos(" + new String(chars) + "), where " + new String(chars) + " is measured in radians.");}
		else if(c(s,"tan") || c(s,"tangent")){
			char chars[] = {225};
			outL(" - tan(" + new String(chars) + "), where " + new String(chars) + " is measured in radians.");}
		else if((length >= 4) && ((c(s.substring(0,4),"cos("))
								||(c(s.substring(0,4),"sin("))
								||(c(s.substring(0,4),"tan(")))){
			int index[] = {s.indexOf("("),s.indexOf(")"),s.indexOf("cos("),s.indexOf("sin("),s.indexOf("tan(")};
			double value1 = 0, value2 = 0;
			String val = "", val2 = "", func = "";			
			if((index[0]==3) && (index[1]!=-1)){try{
				value1 = Double.parseDouble(s.substring(index[0]+1,index[1]));
				if(index[2]!=-1){
					func = "cos(";
					value2 = StrictMath.cos(value1);}
				else if(index[3]!=-1){
					func = "sin(";
					value2 = StrictMath.sin(value1);}
				else if(index[4]!=-1){
					func = "tan(";
					value2 = StrictMath.tan(value1);}
				val = cleanNum(Double.toString(value2));
				val2 = cleanNum(Double.toString(value1));
				char[] chars = {248};
				runThread(func + val2 + ") = " + val,80);
				}catch(Exception e){outL(" - Error: An exception has occurred.");}}
			else{outL(" - Error: Incorrect syntax. Try again.");}}
		else if(c(s,"deg") || c(s,"degree") || c(s,"degrees")){
			outL(" - deg(radianValue)");
			outL(" - Pi can be used, but only if the arguement begins with it: deg(Pi*3.4)");
			outL(" -  else, multiply Pi in ahead of time");}
		else if(c(s,"rad") || c(s,"radian") || c(s,"radians")){outL(" - rad(degreeValue)");}
		else if((length >= 4) && (c(s.substring(0,4),"deg("))){
			int index[] = {s.indexOf("("),s.indexOf(")"),s.indexOf("(pi*")};
			double value1 = 0, value2 = 0;
			String val = "", val2 = "";			
			if((index[0]==3) && (index[1]!=-1)){try{
				if(index[2]==-1){value1 = Double.parseDouble(s.substring(index[0]+1,index[1]));}
				else{value1 = StrictMath.PI * Double.parseDouble(s.substring(index[0]+4,index[1]));}				
				value2 = StrictMath.toDegrees(value1);
				val = cleanNum(Double.toString(value2));
				val2 = cleanNum(Double.toString(value1));
				char[] chars = {248};
				runThread("deg(" + val2 + ") = " + val + new String(chars),80);
				}catch(Exception e){outL(" - Error: An exception has occurred.");}}
			else{
				outL(" - Error: Incorrect syntax. Try again.");
				process("deg");}}
		else if((length >= 4) && (c(s.substring(0,4),"rad("))){
			int index[] = {s.indexOf("("),s.indexOf(")")};
			double value1 = 0, value2 = 0;
			String val = "", val2 = "";			
			if((index[0]==3) && (index[1]!=-1)){try{
				value1 = Double.parseDouble(s.substring(index[0]+1,index[1]));
				value2 = StrictMath.toRadians(value1);
				val = cleanNum(Double.toString(value2));
				val2 = cleanNum(Double.toString(value1));
				char[] chars = {248};
				runThread("rad(" + val2 + new String(chars) + ") = " + val,80);
				}catch(Exception e){outL(" - Error: An exception has occurred.");}}
			else{
				outL(" - Error: Incorrect syntax. Try again.");
				process("rad");}}
		else if(c(s,"sqr") || c(s,"square")){outL(" - sqr(value1)");}
		else if((length >= 4) && (c(s.substring(0,4),"sqr("))){
			int index[] = {s.indexOf("("),s.indexOf(")")};
			double value1 = 0, value2 = 0;
			String val = "", val2 = "";			
			if((index[0]==3) && (index[1]!=-1)){try{
				value1 = Double.parseDouble(s.substring(index[0]+1,index[1]));
				value2 = value1 * value1;
				val = cleanNum(Double.toString(value2));
				val2 = cleanNum(Double.toString(value1));
				char[] chars = {253};
				runThread(val2 + (new String(chars)) + " = " + val,80);
				}catch(Exception e){outL(" - Error: An exception has occurred.");}}
			else{
				outL(" - Error: Incorrect syntax. Try again.");
				process("sqr");}}
		else if(c(s,"sqrt") || c(s,"squareroot")){outL(" - sqrt(value1)");}
		else if((length >= 5) && (c(s.substring(0,5),"sqrt("))){
			int index[] = {s.indexOf("("),s.indexOf(")")};
			double value1 = 0,value2 = 0;
			String val = "";
			String temp[];			
			if((index[0]==4) && (index[1]!=-1)){try{
				value1 = Double.parseDouble(s.substring(index[0]+1,index[1]));
				value2 = StrictMath.sqrt(value1);
				val = cleanNum(Double.toString(value2));
				temp = simplify(cleanNum(Double.toString(value1)));
				if(temp[0].equals("0")){temp[0] = "";}else{temp[0]+=" * ";}
				if(temp[1].equals("0")){temp[1] = "1";}else{temp[1]="sqrt("+temp[1]+")";}
			
				runThread("sqrt(" + cleanNum(Double.toString(value1)) + ") = " + temp[0] 
					+ temp[1] + " = " + val,50);
				}catch(Exception e){outL(" - Error: An exception has occurred.");}}
			else{
				outL(" - Error: Incorrect syntax. Try again.");
				process("sqrt");}}
		else if(c(s,"abs")){outL(" - abs(value1)");}
		else if((length >= 4) && (c(s.substring(0,4),"abs("))){
			int index[] = {s.indexOf("("),s.indexOf(")")};
			double value1 = 0, value2 = 0;
			String val = "";			
			if((index[0]==3) && (index[1]!=-1)){try{
				value1 = Double.parseDouble(s.substring(index[0]+1,index[1]));
				value2 = StrictMath.abs(value1);
				val = cleanNum(Double.toString(value2));
				runThread("|" + Double.toString(value1) + "| = " + val,80);
				}catch(Exception e){outL(" - Error: An exception has occurred.");}}
			else{
				outL(" - Error: Incorrect syntax. Try again.");
				process("abs");}}
		else if(c(s,"add") || c(s,"addition")){outL(" - add(value1,value2)");}
		else if(c(s,"sub") || c(s,"subtract") || c(s,"subtraction")){outL(" - sub(value1,value2)");}
		else if(c(s,"mult") || c(s,"multiply") || c(s,"multiplication")){outL(" - mult(value1,value2)");}
		else if(c(s,"div") || c(s,"divide") || c(s,"division")){outL(" - div(value1,value2)");}
		else if((length >= 5)
			&&((c(s.substring(0,4),"add("))
			 ||(c(s.substring(0,4),"sub("))
			 ||(c(s.substring(0,5),"mult("))
			 ||(c(s.substring(0,4),"div(")))){
			 					 	
				int index[] = {s.indexOf(","),s.indexOf(")"),s.indexOf("(")};
				double values[] = new double[3];
				String operand = "";
				String val[] = new String[3];
				if((index[0]!=-1) && (index[1]!=-1)){try{
					values[0] = Double.parseDouble(s.substring(index[2]+1,index[0]));
					values[1] = Double.parseDouble(s.substring(index[0]+1,index[1]));
					if(s.charAt(0) == 'a'){
						values[2] = values[0] + values[1];
						operand = " + ";}
					else if(s.charAt(0) == 's'){
						values[2] = values[0] - values[1];
						operand = " - ";}
					else if(s.charAt(0) == 'm'){
						values[2] = values[0] * values[1];
						operand = " * ";}
					else if(s.charAt(0) == 'd'){
						values[2] = values[0] / values[1];
						operand = " / ";}				
					val[0] = cleanNum(Double.toString(values[0]));
					val[1] = cleanNum(Double.toString(values[1]));
					val[2] = cleanNum(Double.toString(values[2]));
					runThread(val[0] + operand + 
							  val[1] + " = " +
							  val[2], 80);
					}catch(Exception e){outL(" - Error: An exception has occurred.");}}
				else{outL(" - Error: Incorrect syntax. Try again.");}}
		// end math functions		
		else if(c(s,"lisg")){
			processLast = false;
			outL("\n> " + "Dude" + ", you seem to be having trouble.");
			outL("\n> Unfortunately, I");
			outL(">                  * DO NOT *");
			outL("> give a shit about you.");
			outL("\n> So fuck off!");
			outL("\n\n> [Press Enter]");
			getEnter();}
		else if(c(s,"lance")){runThread("Lance is SO gh3y!", 150);}
		else if(c(s,"mcs")){
			processLast = false;
			runThread("Created By:\n>\t\t\t* Mark McKelvy 2004 *\n", 150);}
		else if(c(s,"animate")){outL(" - animate(delay(ms),string)");}
		else if((s.length() > 8) && (c(s.substring(0,8),"animate("))){
			int index[] = {s.indexOf("("), s.indexOf(","), -1};
			if(c(s.substring(length - 1,length),")")){index[2] = length - 1;}
			if((index[0]==7) && (index[1]!=-1) && (index[2]!=-1)){try{
				runThread(original.substring(index[1]+1,index[2]), Integer.parseInt(original.substring(index[0]+1,index[1])));
				}catch(Exception e){outL(" - Error: An exception has occurred.");}}
			else{
				outL(" - Error: Incorrect syntax, try again.");
				process("animate");}}
		else if(c(s,"sys")){outL(" - [SysDate; SysTime; RunTime]");}
		else if(c(s,"sysdate")){outL(" - Current System Date: " + (new Date()).toString());}
		else if(c(s,"runtime")){
			outL(" - Run Time: " + runTime());
		}
		else if(c(s,"systime")){
			String temp_hour,temp_minute,temp_second,temp_AmPm = " AM";
			Calendar rightNow = Calendar.getInstance();
			temp_hour = Integer.toString(rightNow.get(Calendar.HOUR));
			temp_minute = Integer.toString(rightNow.get(Calendar.MINUTE));
			temp_second = Integer.toString(rightNow.get(Calendar.SECOND));
			if(rightNow.get(Calendar.HOUR) != rightNow.get(Calendar.HOUR_OF_DAY)){
				temp_AmPm = " PM";}
			if(temp_minute.length() == 1)
				temp_minute = "0" + temp_minute;
			if(temp_second.length() == 1)
				temp_second = "0" + temp_second;								
			outL(" - Current System Time: " + temp_hour + ":" + temp_minute + ":" + temp_second + temp_AmPm);}
		else if(c(s,"date")){outL(" - Error: try \"sysdate\" instead.");}
		else if(c(s,"time")){outL(" - Error: try \"systime\" instead.");}
		else if(c(s,"user")){outL(" - [UserName; UserDir]");}
		else if(c(s,"username")){outL(" - Username: " + System.getProperty("user.name"));}
		else if(c(s,"userdir")){outL(" - User Directory: " + System.getProperty("user.home"));}
		else if(c(s,"os")){outL(" - [OSVersion; OSName; OSArchitecture]");}
		else if(c(s,"osversion")){outL(" - Operating system version: " + System.getProperty("os.version"));}
		else if(c(s,"osname")){outL(" - Operating system name: " + System.getProperty("os.name"));}
		else if(c(s,"osarchitecture")){outL(" - Operating system architecture: " + System.getProperty("os.arch"));}
		else if(c(s,"about")){
			char chars[] = {184};
        	outL(">\n>\n>\tMCS - Mark's Command System" + new String(chars) + " (LISG)");
        	outL(">\n>\tMade with Java SDK v1.5.0");
        	runThread("\tOctober 12, 2004", 150);}
        else if((c(s,"clear")) || (c(s,"cls"))){
        	processLast = false;
        	clear();}        
		else if(c(s,"exit")){
			outL("> ");
			out("> ");
			System.exit(0);}		
		else if(c(s,"love")){
			processLast = false;
			runThread("What is love? Baby don't hurt me!",40);}
		else if(c(s,"stfu")){
			processLast = false;
			runThread(" - GODDAMNIT, SHUT THE FUCK UP!!!",40);}
		else if(c(s,"spec cmds")){
			processLast = false;
			clear();
			outL(" - lisg");
			outL(" - love");
			outL(" - mcs: a secondary \"about\" command");
			outL(" - safety string");
			outL("\n[Press Enter]");
			getEnter();
			clear();}
		else if(c(s,"safety string")){outL(" - Everything is ok");}
		else{outL(" - Error: Command not recognized. Try again.");}
		if((processLast) && (!c(s,"last()"))){last = s;}
	}
	// this function will take a number and assume it is under the radical sign
	// it will return a string representing the numbers that can be factored
	// out of the radical sign
	public String[] simplify(String str){
		boolean twice = false;
		final long MAX = 1000000;
		long n;
		Long temp = new Long(0);
		String result[] = new String[2];
		Vector results[] = new Vector[2];
		Vector factors = new Vector();
		results[0]=new Vector();
		results[1]=new Vector();
		DirectSearchFactorization dsf = new DirectSearchFactorization (MAX);
	    try{
	      n = Long.parseLong (str);
	      if(n <= MAX){factors = dsf.getPrimeFactors(n);}
	    }catch(Exception e){outL(" - Error: An exception has occurred at getPrimeFactors().");}
		try{
		for(int x = 0; x < (factors.size() - 1); x++){
	    	temp = new Long((Long)factors.get(x + 1));
	    	if(temp.equals(((Long)factors.get(x))) && !twice){
	    		results[0].addElement((Long)factors.get(x));
	    		twice = true;}
	    	else if(temp.equals(((Long)factors.get(x))) && twice){
	    		results[1].addElement((Long)factors.get(x));}
	    	else{twice = false;}}
	   	for(int x = 0; x < (factors.size()); x++){
	   		temp = new Long((Long)factors.get(x));
	   		if(x >= 1 && x < (factors.size() - 1)){
	   			if(!temp.equals(((Long)factors.get(x + 1)))
	   			&& !temp.equals(((Long)factors.get(x - 1)))){
	   				results[1].addElement((Long)factors.get(x));}}
	   		else if(x == 0){
	   			if((factors.size() == 1)){
	   				results[1].addElement(Long.toString((Long)factors.get(x)));}
	   			else if(!temp.equals(((Long)factors.get(x + 1)))){
	   				results[1].addElement((Long)factors.get(x));}}
	   		else if(x == (factors.size() - 1)){
	   			if(!temp.equals(((Long)factors.get(x - 1)))){
	   				results[1].addElement((Long)factors.get(x));}}	   			
	   	}
	   	}catch(Exception e){outL(" - Error: An exception has occurred at simplify() - 1.");}
	    result[0] = Long.toString((combine(results[0])));
	    result[1] = Long.toString((combine(results[1])));
	    double d = StrictMath.log(Long.parseLong(result[1])) / StrictMath.log(2);
	    if(d == (long)d && (Long.parseLong(result[1]) != 2)){
	    	String[] tempstring;
	    	try{
	    		tempstring = simplify(result[1]);
	    		result[0] = combine(tempstring[0], result[0]);
	    		result[1] = tempstring[1];
	    	}catch(Exception e){outL(" - Error: An exception has occurred at simplify().");
	    						outL(" - Error: [recursive call]");}
	    	return result;
	    }
	    else{
	    	return result;
	    }	    
	}
	// this function takes a vector of numbers and multiplies
	// the elements together
	public String combine(String str1, String str2){
		return (new String(Long.toString(Long.parseLong(str1)*Long.parseLong(str2))));
	}
	public Long combine(Vector vect){
		int size = vect.size();
		Long total = new Long(0);		
		try{
		if(size > 1){
			total = (Long)vect.firstElement();
			for(int x = 1; x < size; x++){
				total *= (Long)vect.get(x);}}
		else if(size == 1){
			int end = vect.toString().length();
			total = Long.parseLong(vect.toString().substring(1,end-1));}
		else{total = new Long(0);}
		}catch(Exception e){outL(" - Error: An exception has occurred at combine(vect).");}
		return total;}
	// calculates the factorial of a number
	public long factorial(long number){
		long fact = 0;   // Local variable returned by function.
		try{
 		if(number > 1){// If n is not one, make another recursive call.
   			fact = number * factorial(number - 1);}
 		else{
 			// Exit condition
   			fact = 1; 
   			// If n is one, recursion stops and flow of logic
   			// begins "backing out" of recursive calls.
   			}
   		// Return fact to the next level of recursion.
   		}catch(Exception e){outL(" - Error: An exception has occurred at factorial().");}   
 		return(fact);}
	public String cleanNum(String str){try{
		if(str.length() > 2 && c(str.substring(str.length()-2,str.length()),".0")){
			str = str.substring(0,str.length()-2);}
		}catch(Exception e){outL(" - Error: Exception at: cleanNum().");}
		return str;}
	public String runTime(){
		int h,m,s,th,tm,ts;
		Calendar rightNow = Calendar.getInstance();
		String tH,tM,tS;
		tH=tM=tS="";
		try{		
		th = rightNow.get(Calendar.HOUR_OF_DAY);
		tm = rightNow.get(Calendar.MINUTE);
		ts = rightNow.get(Calendar.SECOND);
		h = Integer.parseInt(hour);
		m = Integer.parseInt(minute);
		s = Integer.parseInt(second);
		if(ts < s){
			ts += 60;
			tm--;}
		if(tm < m){
			tm += 60;
			th--;}
		if(th < h){
			th += 24;}
		ts = StrictMath.abs(ts - s);
		tm = StrictMath.abs(tm - m);
		th = StrictMath.abs(th - h);
		if(ts == 1){tS = " second";}
		else{tS = " seconds";}
		if(tm == 1){tM = " minute";}
		else{tM = " minutes";}
		if(th == 1){tH = " hour";}
		else{tH = " hours";}
		tS = Integer.toString(ts) + tS;
		tM = Integer.toString(tm) + tM;
		tH = Integer.toString(th) + tH;
		}catch(Exception e){outL(" - Error: Exception at: runTime().");}
		return (new String(tH + " " + tM + " " + tS));}
	public void initialTime(){try{
		Calendar rightNow = Calendar.getInstance();
		hour = Integer.toString(rightNow.get(Calendar.HOUR_OF_DAY));
		minute = Integer.toString(rightNow.get(Calendar.MINUTE));
		second = Integer.toString(rightNow.get(Calendar.SECOND));
		}catch(Exception e){outL(" - Error: Exception at: initialTime().");}}
	public void runThread(String str, int delay){try{
		runString = str;
		runDelay = delay;
		if(thread == null){
			thread = new Thread(this);
			thread.start();}
		thread = null;
		}catch(Exception e){outL(" - Error: Exception at: runThread().");}}
	public boolean c(String one, String two){
		if(one!=null && two!=null){
			one = one.toLowerCase();
			two = two.toLowerCase();
			return one.equals(two);
		}else{return false;}
		}	
	public String getCmd(){
		out("> ");
		return get();}	
	public static String get(){
		BufferedReader d = new BufferedReader(new InputStreamReader(System.in));
		String temp = "";
		try{temp = d.readLine();}catch(Exception e){outL(" - Error: Exception at: get().");}
		return temp;}	
	public void getEnter(){try{
		(new BufferedReader(new InputStreamReader(System.in))).readLine();
		}catch(Exception e){outL(" - Error: Exception at: getEnter().");}}
	final void clear(){
		for(int x = 0; x < 25; x++)
			outL("");}	
	final static void outL(String str){System.out.println(str);}	
	final static void outL(char Char){System.out.println(Char);}	
	final static void out(String str){System.out.print(str);}	
	final static void out(char Char){System.out.print(Char);}	
    final class SendToClipboard extends JFrame implements ClipboardOwner{
        boolean ok2proceed = true;
        SendToClipboard(String info){
        	toolkit = this.getToolkit();
            // used to check for clipboard access
            securitymanager = System.getSecurityManager();
            // throws SecurityException if access the system clipboard not allowed.
            if(securitymanager != null){
                try{securitymanager.checkSystemClipboardAccess();
                }catch(SecurityException e){ok2proceed = false;}            }
            if(ok2proceed){try{
                // a datatransfer type object must be used for setting objects on the system clipboard
                stringselection = new StringSelection(info);
                // "gets" the system clipboard
                clipboard = toolkit.getSystemClipboard();
                // sets the string on the clipboard, using the parameters of a datatransfer object
                // and a clipboard owner (this)
                clipboard.setContents(stringselection, this);
                System.out.println("\n - Copy Successful.");
                }catch(Exception e){outL(" - Error: Exception at: SendToClipboard.");}}
            else{System.out.println("\n - Error: Text was not sent to clipboard.");}
        }
        public void lostOwnership(Clipboard c, Transferable t){}
    }
}