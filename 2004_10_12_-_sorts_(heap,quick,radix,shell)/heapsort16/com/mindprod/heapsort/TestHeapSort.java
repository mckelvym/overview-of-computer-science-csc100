// TestHeapSort.java
// Example of how you might use the HeapSort class to sort an array of
// Strings.

// invoke with:
// c:
// cd \
// java.exe com.mindprod.heapsort.TestHeapSort

package com.mindprod.heapsort;
import java.util.Comparator;
import java.util.Random;

public class TestHeapSort
   {

   // Test HeapSort by sorting N random Strings
   public static void main (String[] args)
      {
      int N = 100000;
      String [] anArray = new String [N];
      Random wheel = new Random(149);
      for ( int i=0; i<anArray.length; i++ )
         {
         // keys of form A9999
         anArray[i] = "A" + (wheel.nextInt() & Integer.MAX_VALUE % 10000);
         }
      System.out.println("Start HeapSort items=" + N);
      long start = System.currentTimeMillis();

      HeapSort.sort(anArray, new StringComparator());

      long stop = System.currentTimeMillis();
      System.out.println("Elapsed:"
                         + (stop-start));

      // waste a little time to let user admire the results
      try
         {
         Thread.sleep(3000);
         }
      catch ( InterruptedException e )
         {

         }
      } // end main
   } // end class TestHeapSort

// Callback delegate to describe our particular collating sequence
// to HeapSort
class StringComparator implements Comparator
   {

   // Compare two Strings. Callback for sort.
   // effectively returns a-b;
   // e.g. +1 (or any +ve number) if a > b
   //       0                     if a == b
   //      -1 (or any -ve number) if a < b
   public final int compare ( Object a, Object b)
      {
      return((String)a).compareTo((String)b);
      } // end compare

   /* compare comparators */
   public final boolean equals ( Object a, Object b)
      {
      return(a == b);
      } // end equals
   } // end class StringComparator
