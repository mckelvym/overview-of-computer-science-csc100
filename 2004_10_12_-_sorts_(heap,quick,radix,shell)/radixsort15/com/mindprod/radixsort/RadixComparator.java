// RadixComparator.java

// delegate object to hand to RadixSort for callback compare

/*
copyright (c) 1996-2000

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
import java.util.Comparator;

// Comparator may be com.mindprod.radixsort.Comparator or java.util.Comparator.

public interface RadixComparator extends Comparator
   {

   // Treat key as if it were a string of bytes
   // number returned must lie in the range 0..255!
   public abstract int getKeyByteAt(Object a, int offset);

   // to sort fixed length Latin1 strings you might write:
   // return ((String)a).charAt(offset)&0xff;

   // to sort fixed length Unicode strings you might write:
   //  if (offset%2 == 0 /* e.g. even */)
   //     return (((String)a).charAt(offset/2)>>>8)&0xff; // high byte
   //   else
   //     return ((String)a).charAt(offset/2)&0xff; // low byte

   // To sort binary integers you have to split them up into 4
   // unsigned bytes treating the most significant byte as offset 0.
   // If you were trying to sort signed ints, you would have
   // to add a bias to them to make them all appear positive
   // before breaking them up.

   // To sort doubles, you would have to extract the bits with
   // Double.doubleToLongBits, then deal with negatives by
   //  inverting the data portion of negative numbers.
   //  1-bit sign
   //  11-bit base 2 exponent biased+1023
   //  52-bit fraction, lead 1 implied
   // Then split them into 8 unsigned bytes and provide a bias to make them
   // all unsigned positive.

   } // end interface RadixComparator

