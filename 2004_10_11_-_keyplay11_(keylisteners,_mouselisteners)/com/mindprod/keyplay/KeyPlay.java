
package com.mindprod.keyplay;

import java.awt.Frame;
import java.awt.event.InputEvent;
import java.awt.event.KeyEvent;
import java.awt.event.MouseEvent;

/**
  * CMP KeyPlay 1.0 Keystroke and Mouse Event Tutor.
  * Application to let you experiment to learn how mouse and keystroke events
  * work.  Output appears on the console.  Just click the mouse or hit
  * keystrokes and watch what details of the events generated.
  *
  * Roedy Green
  * Canadian Mind Products
  * #327 - 964 Heywood Avenue
  * Victoria, BC Canada V8V 2Y5
  * tel: (250) 361-9093
  * mailto:roedyg@mindprod.com
  *
  * Make sure you have the latest version from http://mindprod.com/products.html#KEYPLAY
  *
  * @author  copyright (c) 1999-2004 Roedy Green, Canadian Mind Products
  * Shareware that may be copied and used freely for any purpose but military.
  *
  * Source must be in C:\com\mindprod\keyplay\KeyPlay.java
  *
  * Compile with:
  * CD \
  * javac.exe com.mindprod.keyplay.KeyPlay.java
  *
  * Execute with:
  * CD \
  * java.exe com.mindprod.keyplay.KeyPlay
  *
  * version 1.0 1999 October 15
  *             -- initial version
  *
  */
public class KeyPlay
   {

   public static void main(String[] args)
      {
      final Frame frame = new Frame("KEYPLAY 1.0 Keystroke and Mouse Tutor, output on console");
      frame.setSize(200, 200);
      frame.addKeyListener
      ( new java.awt.event.KeyAdapter()
           {
           public void keyPressed(KeyEvent e)
              {
              System.out.println("At keyPressed");
              dumpKeyEvent(e);
              }

           public void keyReleased(KeyEvent e)
              {
              System.out.println("At keyReleased");
              dumpKeyEvent(e);
              }

           public void keyTyped(KeyEvent e)
              {
              System.out.println("At keyTyped");
              dumpKeyEvent(e);
              }

           } // end anonymous class
      ); // end addKeyListener line

      frame.addMouseListener
      ( new java.awt.event.MouseAdapter()
           {

           public void mouseClicked(MouseEvent e)
              {
              System.out.println("At mouseClicked");
              dumpMouseEvent(e);
              }

           public void mouseEntered(MouseEvent e)
              {
              System.out.println("At mouseEntered");
              dumpMouseEvent(e);
              }

           public void mouseExited(MouseEvent e)
              {
              System.out.println("At mouseExited");
              dumpMouseEvent(e);
              }

           public void mousePressed(MouseEvent e)
              {
              System.out.println("At mousePressed");
              dumpMouseEvent(e);
              }

           public void mouseReleased(MouseEvent e)
              {
              System.out.println("At mouseReleased");
              dumpMouseEvent(e);
              }

           } // end anonymous class
      ); // end addKeyListener line

      frame.addWindowListener
      (
      new java.awt.event.WindowAdapter()
         {
         /**
          * Handle request to shutdown.
          *
          * @param e event giving details of closing.
          */
         public void windowClosing(java.awt.event.WindowEvent e)
            {
            System.exit(0);
            } // end WindowClosing
         } // end anonymous class
      ); // end addWindowListener line

      frame.validate();
      frame.setVisible(true);

      } // end main

   /**
    * debugging tool to track keystrokes
    */
   protected static void dumpKeyEvent (KeyEvent e)
      {
      System.out.print( " ID=" + (int) e.getID() + " ");
      switch ( e.getID() )
         {

         case KeyEvent.KEY_TYPED :
            System.out.print("KeyEvent.KEY_TYPED   ");
            break;

         case KeyEvent.KEY_PRESSED:
            System.out.print("KeyEvent.KEY_PRESSED ");
            break;

         case KeyEvent.KEY_RELEASED:
            System.out.print("KeyEvent.KEY_RELEASED");
            break;
         default:
            break;
         } // end switch

      System.out.print( "  raw KeyCode=\"" + safe((char)e.getKeyCode())   + "\" " + (int)e.getKeyCode());
      System.out.print( "  cooked KeyChar=\"" + safe((char)e.getKeyChar()) + "\" " + (int)e.getKeyChar());

      int mods = e.getModifiers();
      if ( ( mods & InputEvent.ALT_MASK )     != 0 ) System.out.print(" ALT_MASK");
      if ( ( mods & InputEvent.CTRL_MASK )    != 0 ) System.out.print(" CTRL_MASK");
      if ( ( mods & InputEvent.META_MASK )    != 0 ) System.out.print(" META_MASK");
      if ( ( mods & InputEvent.SHIFT_MASK )   != 0 ) System.out.print(" SHIFT_MASK");

      System.out.println();
      } // end dumpKeyEvent

   /**
    * convert unprintable chars to '.'
    */
   public static char safe(char c)
      {
      if ( 32 <= c && c <= 254 )
         {
         return c;
         }
      else
         {
         return '.';
         }
      } // end safe

   /**
    * debugging tool to track mouse clicks
    */
   protected static void dumpMouseEvent (MouseEvent e)
      {
      System.out.print( " ID=" + (int) e.getID() + " ");

      switch ( e.getID() )
         {

         case MouseEvent.MOUSE_CLICKED :
            System.out.print("MouseEvent.MOUSE_CLICKED ");
            break;

         case MouseEvent.MOUSE_ENTERED :
            System.out.print("MouseEvent.MOUSE_ENTERED ");
            break;

         case MouseEvent.MOUSE_EXITED :
            System.out.print("MouseEvent.MOUSE_EXITED  ");
            break;

         case MouseEvent.MOUSE_PRESSED :
            System.out.print("MouseEvent.MOUSE_PRESSED ");
            break;

         case MouseEvent.MOUSE_RELEASED :
            System.out.print("MouseEvent.MOUSE_RELEASED");
            break;

         default:
            break;
         } // end switch

      int mods = e.getModifiers();
      if ( ( mods & InputEvent.ALT_MASK )     != 0 ) System.out.print(" ALT_MASK");
      if ( ( mods & InputEvent.BUTTON1_MASK ) != 0 ) System.out.print(" BUTTON1_MASK");
      if ( ( mods & InputEvent.BUTTON2_MASK ) != 0 ) System.out.print(" BUTTON2_MASK");
      if ( ( mods & InputEvent.BUTTON3_MASK ) != 0 ) System.out.print(" BUTTON3_MASK");
      if ( ( mods & InputEvent.CTRL_MASK )    != 0 ) System.out.print(" CTRL_MASK");
      if ( ( mods & InputEvent.META_MASK )    != 0 ) System.out.print(" META_MASK");
      if ( ( mods & InputEvent.SHIFT_MASK )   != 0 ) System.out.print(" SHIFT_MASK");
      System.out.print(" (" + e.getX() + "," + e.getY() + ")");
      System.out.println();
      } // end dumpMouseEvent

   } // end KeyPlay

