// TestRadixSort.java
// Demonstrate how to use the RadixSort class

/*
copyright (c) 1996-2004
  Roedy Green
  Canadian Mind Products
  #327 - 964 Heywood Avenue
  Victoria, BC Canada V8V 2Y5
  tel: (250) 361-9093
  mailto:roedyg@mindprod.com
  http://mindprod.com

May be freely distributed for any purpose but military.

*/
package com.mindprod.radixsort;
import java.util.Random;

public class TestRadixSort
   {
   // Test RadixSort by sorting N random Strings
   public static void main (String[] args)
      {
      final int N = 100000;

      String[ ] anArray = new String [N];
      Random wheel = new Random(149);
      for ( int i=0; i<anArray.length; i++ )
         {
         // keys of form A9999
         anArray[i] = "A" + (wheel.nextInt() & Integer.MAX_VALUE % 10000);
         }
      System.out.println("Start RadixSort items=" + N);
      long start = System.currentTimeMillis();

      RadixSort.sort(anArray, new Latin1Comparator(), 5);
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
   } // end class TestRadixSort

// Callback delegate to describe collating sequence
// to RadixSort
class Latin1Comparator implements RadixComparator
   {

   public final int getKeyByteAt ( Object a, int offset)
      {
      String theString = (String) a;
      if ( offset >= theString.length() ) return 0;
      // only use low order 8 bits in sort key
      return theString.charAt(offset) & 0xff;
      } // end getKeyByteAt

   // Comparator two Strings. Callback for sort.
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
      }// end equals

   } // end class Latin1Comparator
