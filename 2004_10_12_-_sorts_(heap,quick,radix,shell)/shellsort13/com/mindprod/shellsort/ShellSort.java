// ShellSort.java version 1.2
package com.mindprod.shellsort;
import java.util.Comparator;

/*
Source for simple ShellSort

copyright (c) 1996-2000
   Roedy Green
   Canadian Mind Products
   #327 - 964 Heywood Avenue
   Victoria, BC Canada V8V 2Y5
   tel: (250) 361-9093
   mailto:roedyg@mindprod.com
   http://mindprod.com

May be freely distributed for any purpose but military.

Version 1.0 initial release.

Version 1.1 1998 December 28 - JDK1.2 style Comparator interface

Version 1.2 2002 February 19 - use java.util.Comparator by default.

version 1.3 2002 March 30 - tidy code a bit.

This simple ShellSort demonstrates the use of a delegate object to
implement a callback.

This sort works particularly well if there are less than 2000 things to be
sorted.  Because it is small and simple, it has little startup overhead.
if data are already Unfortunately it is "unstable" meaning it may disturb
the existing order of items with equal keys.

RadixSort is faster than HeapSort which in turn is faster than QuickSort
which in turn is faster than ShellSort.

*/

// ShellSort to sort user's array of objects.

// Here is how the sort works.  You have a list of numbers to sort, and a set
// of separation distances: a1, a2, ...  an, where ai > a(i+1).  First you
// compare pairs of numbers ai apart and swap as necessary.  Then, you
// compare pairs a2 apart, swapping as necessary, etc.  until you compare and
// swap immediately adjacent values.  The efficiency of the sort will of
// course depend on a good choice for the values a1 through an.  In this
// implementation we use ai+1 = ai * 3 + 1.
// This version is based on code from Lanny Ripple <ljripple@amoco.com>
// Unfortunately the sort is not "stable", namely it may disturb
// the existing order of equal keys.
public class ShellSort
   {

   private static final String EmbeddedCopyright =
   "copyright (c) 1998-2004 Roedy Green, Canadian Mind Products, http://mindprod.com";

   private static final boolean DEBUGGING  = false;

   // Sort the user's array
   public static void sort (Object [] userArray, Comparator delegate )
      {
      ShellSort s = new ShellSort();
      s.userArray = userArray;
      s.delegate = delegate;
      if ( s.isAlreadySorted() ) return;
      // ShellSort proper
      // h is the separation between items we compare.
      int h = 1;
      while ( h < userArray.length )
         {
         h = 3 * h + 1;
         }

      while ( h > 0 )
         {
         h = (h - 1)/3;
         for ( int i = h; i < userArray.length; ++i )
            {
            Object item = userArray[i];
            int j=0;
            for ( j = i - h;
                j >= 0 && delegate.compare(item, userArray[j]) < 0;
                j -= h )
               {
               userArray[j+h] = userArray[j];
               } // end inner for
            userArray[j+h] = item;
            } // end outer for
         } // end while

      if ( DEBUGGING )
         {
         if ( ! s.isAlreadySorted() ) System.out.println("Sort failed");
         }
      } // end sort

   // callback object we are passed that has
   // a compare(Object a, Object b) method.
   private Comparator delegate;

   // pointer to the array of user's objects we are sorting
   private Object [] userArray;

   // check if user's array is already sorted
   private boolean isAlreadySorted()
      {
      for ( int i=1; i<userArray.length; i++ )
         {
         if ( delegate.compare(userArray[i],userArray[i-1]) < 0 )
            return false;
         }
      return true;
      } // end isAlreadySorted

   } // end class ShellSort

