import java.math.*;
import java.util.*;

//----------------------------------
// Factorization by trial division
// Knuth, section 4.5.4, Algorithm A
//----------------------------------

public class DirectSearchFactorization {

  private long max = 0;
  private Vector trialDivisors = null;
  private long nDivisions = 0;

  // Constructor
  public DirectSearchFactorization (long max) {

    this.max = max;
    // The trial divisors include all primes <= sqrt (n).
    // The trial divisors must also contain at least one
    // value such that d(k) >= sqrt (n).
	int sqrtn = (int) Math.ceil (Math.sqrt (max));
    trialDivisors = SieveOfEratosthenes.getPrimes (sqrtn);
    trialDivisors.addElement (new Long (sqrtn));}

  public long getNumDivisions () {
    return nDivisions;}

  // Get prime factors
  public Vector getPrimeFactors (long n) {

    if (n > max) {
      String s = n + " > " + max;
      throw new IllegalArgumentException (s);}

    Vector factors = new Vector ();
    nDivisions = 0;
    // Step 1
    int k = 0;
    long divisor;
    Long divisorObj;
    long quotient;
    long remainder;
    // Step 2
	while(n > 1){
	  // Step 3
      divisorObj = (Long) trialDivisors.elementAt (k);
      divisor = divisorObj.longValue ();
      quotient = (long) Math.floor (n / divisor);
      remainder = n % divisor;
      nDivisions++;
      // Step 4
      if (remainder == 0){
        // Step 5
        factors.addElement (new Long (divisor));
        n = quotient;}
      else{
        // Step 6
        if(quotient > divisor){k++;}
        else{
          // Step 7
          factors.addElement (new Long (n));
          break;}
      }
    }
    return factors;
  }
  public void out(String str){
  	System.out.println(str);}
}
