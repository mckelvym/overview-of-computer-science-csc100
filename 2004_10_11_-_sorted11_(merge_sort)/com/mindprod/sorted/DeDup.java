package com.mindprod.sorted;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;

/**
 * DeDup an ArrayList, leaving it in original order.
 * Subsequent duplicates are discarded.
 * @version 1.1 2004-07-22
 * @since 2004-07-22
 */
public class DeDup
   {


   /**
   * DeDup an arrayList
   * @param ArrayList a ArrayList to deDup
   * @param comparator Comparator to define what you mean by a duplicate.
   */
   public static void DeDup( ArrayList a, Comparator comparator )
      {
      int size = a.size();
      Integer[] order = new Integer[ size ];

      for ( int i=0; i<size; i++ )
         {
         order[i] = new Integer( i );
         }
      Arrays.sort ( order, new IndirectComparator ( comparator ) );

      for ( int i=size-1; i>=0; i-- )
         {
         order[i] = new Integer( i );
         }

      } // end DeDup

   private class IndirectComparator implements Comparator

      {
      /**
       * constructor
       * @param comparator User's comparator for two objects
       * @param arraylist where actual objects are.
       */
      public IndirectComparator( Comparator comparator, ArrayList arrayList )
         {
         this.comparator = comparator;
         this.arrayList = arrayList;
         }

      private Comparator comparator;
      private ArrayList arrayList;

      /**
       * Indirectly compare two objects with user's comparator.
       *
       * @param pFirst first object a to be compared
       *
       * @param pSecond second object b to be compared
       *
       * @return +1 if a>b, 0 if a=b, -1 if a<b
       */
      public final int compare ( Object pFirst, Object pSecond )
         {
         Object aFirst = arrayList.get(( (Integer)pFirst ).intValue());
         Object aSecond = arrayList.get[( (Integer)pSecond ).intValue());
         return comparator.compare ( aFirst, aSecond );
         } // end compare

      } // end IndirectComparator

}