import java.awt.*;
import java.awt.datatransfer.*;
import javax.swing.*;

public class Bisection implements Runnable{
	
	double[] Return;
	Thread thread;
	Function function;
	
	public static void main(String[] args){new Bisection();}
	
	Bisection(){
		IO.outL("Bisection Method for Polynomials");
		IO.outL("");
		while(true){try{process();}catch(Exception e){IO.outL(" - Error: Bisection() failed!");}}}	
	
	public void run(){
		while(true){
			try{Thread.sleep(0);}catch(Exception e){}}}
	
	protected void process(){try{
		int choice = 0;
		if(function == null){
			String str;
			IO.outL("function == null");
			IO.out("Define a new polynomial? ");
			str = (IO.get()).trim();
			if(c(str,"y") || c(str,"yes"))
				function = getFunction();}
		IO.outL("\n1. Set Polynomial");
		IO.outL("2. View Polynomial");
		IO.outL("3. Evaluate Polynomial [f(x)]");
		IO.outL("4. Find zeroes (Binomial Method - w/ recursion)");
		IO.outL("5. Find zeroes (Binomial Method - w/o recursion)");
		IO.outL("0. Exit");
		IO.out("\nChoice? ");
		choice = Integer.parseInt(IO.get());
		if(choice == 1){
			function = getFunction();
			if(function != null){IO.outL("\n f(x) = " + function.toString());}}
		else if(choice == 2){
			if(function != null){IO.outL(" f(x) = " + function.toString());}
			else{IO.outL(" - Error: function == null.");}}
		else if(choice == 3){
			if(function != null){
				IO.out("\nx = ");
				IO.outL("f(x) = " + cleanNum(Double.toString(function.f(Double.parseDouble(IO.get())))));
				IO.getEnter();}
			else{IO.outL(" - Error: function == null.");}
		}
		else if(choice == 4)
			bisectionMethodInitializer(true);
		else if(choice == 5)
			bisectionMethodInitializer(false);
		else if(choice == 99){
			double[] array = {2, -4, 0, 1};
			function = new Function(3, array);
			IO.outL(" - Initialized..");
		}
		else if(choice == 0){System.exit(0);}
		else{IO.outL(" - Error: Incorrect choice.");}		
		}catch(Exception e){IO.outL(" - Error: Exception at process().");}
	}
	protected void bisectionMethodInitializer(boolean recursion){
		if(function != null){
			double leftBound;
			double rightBound;
			double limit;
			double[] range;	
	
			do{ // get the right and left guess values
				IO.out("\nLeft Guess =  ");
				leftBound = Double.parseDouble(IO.get());
				IO.out("Right Guess = ");
				rightBound = Double.parseDouble(IO.get());
				if(function.f(leftBound)*function.f(rightBound) >= 0){
					IO.outL(" - Error: There is not a zero between these values.");
					IO.outL(" - Error: Try another guess.");}
			}while(function.f(leftBound)*function.f(rightBound) >= 0);
			//.swap the variables if the right is less than the left
			if(leftBound > rightBound){
				double temp;
				temp = leftBound;
				leftBound = rightBound;
				rightBound = temp;}
			do{ // get the degree of precision
				IO.out("Range of precision (as decimal) = ");
				limit = Double.parseDouble(IO.get());
				if(limit > 1){IO.outL(" - Error: Precision range must be <= 1");}
			}while(limit > 1);
			// find the root
			if(recursion){range = recBisectMeth(leftBound, rightBound, limit, 1);}
			else{range = nrecBisectMeth(leftBound, rightBound, limit, 1);}			
			// output the findings
			if(recursion){IO.out("\nRecursive Loops: ");}
			else{IO.out("\nIterative Loops: ");}
			IO.outL(cleanNum(Double.toString(range[2])));
			IO.out("Precision threshhold: ");IO.outL(cleanNum(Double.toString(limit)));
			IO.out("f(x) = ");IO.outL(function.toString());
			IO.outL("Range = [" + cleanNum(Double.toString(range[0])) + ", " 
				+ cleanNum(Double.toString(range[1])) + "]");
			IO.out("\nRoot between: ");IO.outL(cleanNum(Double.toString(range[0])));
			IO.outL("              " + cleanNum(Double.toString(range[1])));
			IO.getEnter();IO.outL();
		}
		else{IO.outL(" - Error: function == null.");}
	}
	// find the interval of a root of a polynomial using iteration
	protected double[] nrecBisectMeth(double leftBound, double rightBound, double threshHold, int loops){
		// check if the range is within the threshhold, if not, continue iteration
		while(StrictMath.abs(leftBound - rightBound) > threshHold){
			// change the rightBound to the center
			if(function.f((leftBound + rightBound)/2) > 0){
				rightBound = ((leftBound + rightBound)/2);}
			// change the leftBound to the center
			else if(function.f((leftBound + rightBound)/2) < 0){
				leftBound = ((leftBound + rightBound)/2);}
			else{IO.outL(" - *Possible Error*");}
			loops++;}
		Return = new double[3];
		Return[0] = leftBound;
		Return[1] = rightBound;
		Return[2] = loops;
		return Return;
	}
	// find the interval of a root of a polynomial using recursion
	protected double[] recBisectMeth(double leftBound, double rightBound, double threshHold, int loops){
		// check if the range is within the threshhold, if not, continue recusion
		if(StrictMath.abs(leftBound - rightBound) > threshHold){
			// change the rightBound to the center
			if(function.f((leftBound + rightBound)/2) > 0){
				recBisectMeth(leftBound, ((leftBound + rightBound)/2), threshHold, loops + 1);}
			// change the lefttBound to the center
			else if(function.f((leftBound + rightBound)/2) < 0){
				recBisectMeth(((leftBound + rightBound)/2), rightBound, threshHold, loops + 1);}
			else{IO.outL(" - *Possible Error*");}}			
	    else{
	    	Return = new double[3];
	    	Return[0] = leftBound;
	    	Return[1] = rightBound;
	    	Return[2] = loops;}
		return Return;
	}	
	// if the number is of any floating point type and has a trailing '.0' such as 3.0
	// it will trim the '.0' from the number
	protected String cleanNum(String str){try{
		if(str.length() > 2 && c(str.substring(str.length()-2,str.length()),".0")){
			str = str.substring(0,str.length()-2);}
		}catch(Exception e){IO.outL(" - Error: Exception at: cleanNum().");}
		return str;}
	// compares to strings, regardless of case, and returns true if they are equal
	protected boolean c(String one, String two){
		if(one!=null && two!=null){
			one = one.toLowerCase();
			two = two.toLowerCase();
			return one.equals(two);
		}else{return false;}}
	// asks user to input a polynomial of degree n, where n is defined by the user
	protected Function getFunction(){
		int degree;
		double[] coefficients;
		do{	
			IO.out("\nDegree of Polynomial? ");
			degree = Integer.parseInt(IO.get());IO.outL();
			// the degree must be larger than or equal to zero
			if(degree < 0){
				IO.outL(" - Error: Degree cannot be less than zero.");
			}
		}while(degree < 0); // keeps looping until the degree is larger or equal to zero
		coefficients = new double[degree+1];
		// asks user for coefficients of each term
		for(int x = degree; x >= 0; x--){
			if(x == 1){IO.out(" - Coefficient of x =   ");}
			else if(x == 0){IO.out(" - Constant (c) =       ");}
			else{IO.out(" - Coefficient of x^" + Integer.toString(x) + " = ");}
			coefficients[x] = Double.parseDouble(IO.get());}			
		return (new Function(degree, coefficients));}
	// class that represents a polynomial function	
	protected class Function{
		private int degree;
		private double[] coefficients;
				
		// initializes the size and coefficients
		Function(int deg, double[] coef){
			degree = deg;
			coefficients = coef;}
		
		// returns a string representation of the current polynomial
		public String toString(){
			int tempDegree = degree;
			String str = new String();
			try{
				while(tempDegree >= 0){
					// doesn't prepend a '+' if the first term is positive
					if((tempDegree == degree) && (coefficients[degree] > 0)){
						if(cleanNum(Double.toString(coefficients[tempDegree])).equals("1")){
							str += "x^" + Integer.toString(tempDegree);}
						else{str += cleanNum(Double.toString(coefficients[tempDegree])) + "x^"
						 + Integer.toString(tempDegree);}	
					}
					// shows only an 'x' for the term of degree 1
					else if(tempDegree == 1){
						if(coefficients[tempDegree] > 0 && coefficients[tempDegree] != 1)
							str += " + " + cleanNum(Double.toString(coefficients[tempDegree]));
						else if(coefficients[tempDegree] == 1)
							str += " + ";
						else if(coefficients[tempDegree] < 0)
							str += " - " + cleanNum(Double.toString(StrictMath.abs(coefficients[tempDegree])));
						str += "x";
					}
					// only shows the value of the constant for the term of degree 0
					else if(tempDegree == 0){
						if((coefficients[tempDegree] != 0) && (coefficients[tempDegree] > 0))
							str += " + " + cleanNum(Double.toString(coefficients[tempDegree]));
						if((coefficients[tempDegree] != 0) && (coefficients[tempDegree] < 0))
							str += " - " + cleanNum(Double.toString(StrictMath.abs(coefficients[tempDegree])));
					}
					// otherwise adds a '+' or '-' for all other terms, and the 'x^(current_degree)'
					else{
						if(coefficients[tempDegree] < 0){
							str += " - " + cleanNum(Double.toString(StrictMath.abs(coefficients[tempDegree])))
							 + "x^" + Integer.toString(tempDegree);}
						else if(coefficients[tempDegree] > 0 && coefficients[tempDegree] != 1){
							str += " + " + cleanNum(Double.toString(coefficients[tempDegree]))
							 + "x^" + Integer.toString(tempDegree);}
						else if(coefficients[tempDegree] == 1)
							str += " + x^" + Integer.toString(tempDegree);
					}
					// continue down the row until the the degree is less than zero
					tempDegree--;}
			}catch(Exception e){IO.outL(" - Error: Exception at Function.toString().");}
			return str;			
		}
		
		// evaluates f(x) with the value x and returns the value as a double
		public double f(double x){
			int tempDegree = degree;
			double value = 0;
			double temp = 1;
			try{
				while(tempDegree >= 0){
					for(int i = 1; i <= tempDegree; i++){
						temp *= x;}
					value += temp * coefficients[tempDegree];
					temp = 1;
					tempDegree--;				
				}
			}catch(Exception e){IO.outL(" - Error: Exception at Function.f(double x).");}
			return value;}
	}
}

// this function will take a number and assume it is under the radical sign
	// it will return a string representing the numbers that can be factored
	// out of the radical sign
	/*public String combine(String str1, String str2){
		return (new String(Long.toString(Long.parseLong(str1)*Long.parseLong(str2))));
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
	public void runThread(String str, int delay){try{
		runString = str;
		runDelay = delay;
		if(thread == null){
			thread = new Thread(this);
			thread.start();}
		thread = null;
		}catch(Exception e){outL(" - Error: Exception at: runThread().");}}
	public String getCmd(){
		out("> ");
		return get();}	*/