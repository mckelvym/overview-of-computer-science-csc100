import javax.swing.*;

public class Fibonacci extends JFrame{
	
	static int counter = 1;
	static int limiter = 0;
	
	public static void main(String[] args){
		new Fibonacci();}
		
	Fibonacci(){
		long A = 0;
		long B = 1;
		try{limiter = Integer.parseInt((new JOptionPane()).showInputDialog(this, "Number of iterations?"));}
		catch(Exception e){limiter = 0;}
		A = next(A, B);
		IO.outL(B);}
		
	private static long next(long A, long B){
		if(B == 1){IO.outL(A);}
		else{IO.outL(B);}
		if(counter >= limiter){System.exit(0);}
		counter++;
		B = next(B, A + B);		
		return A;}	
}
