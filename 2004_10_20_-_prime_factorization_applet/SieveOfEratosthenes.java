import java.util.*;

//---------------------------------------------
// This class uses the sieve of Eratosthenes to
// find prime numbers
//---------------------------------------------

public abstract class SieveOfEratosthenes {

  public static Vector getPrimes (int upTo) {
    int size = upTo + 1;
    boolean [] flags = new boolean[size];
    Vector primes = new Vector ();
    double limit = Math.sqrt (size);

    // Set flags
    for (int i = 2; i < size; i++){
      flags[i] = true;}

    // Cross out multiples of 2
    int j = 2;
    for (int i = j + j; i < size; i = i + j){
      flags[i] = false;}

    // Cross out multiples of odd numbers
    for (j = 3; j <= limit; j = j + 2) {
      if (flags[j]) 
        for (int i = j + j; i < size; i = i + j){
          flags[i] = false;}}

    // Build list of primes from what is left
    for (int i = 2; i < size; i++){
      if (flags[i]){
        primes.addElement (new Long (i));}}
    return primes;
  }
}
