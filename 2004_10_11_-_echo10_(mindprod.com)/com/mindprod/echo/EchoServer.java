/* EchoServer.java */

package com.mindprod.echo;

import java.io.IOException;
import java.io.InputStream;
import java.net.ServerSocket;
import java.net.Socket;

/**
 * Simple echo server that just dumps what it receives on
 * the server console.
 * It does not echo it back to the sender in an HTML sandwich.
 * Send things to it with http://localhost:808/xxxx
 * May be use freely for non-military use.
 *
 * @author Roedy Green  copyright 2004 Canadian Mind Products.
 * @version 1.0
 * @since 2004-04-03
 */
public class EchoServer
   {
   /**
   * Port the server expects data on.
   */
   public static final int PORT = 8081;

   /**
    * How to display Cr control characters.
    * Set to 15 to dislay as Crs.
    */
   public static final char SHOW_CR_AS = 3;

   /**
    * main runs until you Ctrl-C kill it echoing messages
    * that it receives on the port.
    *
    * @param args   not used.
    */
   public static void main( String[] args )
      {
      int streamCount = 0;
      try
         {
         System.out.println( "EchoServer waiting on port " + PORT + " ...");
         ServerSocket echo = new ServerSocket( PORT );
         while ( true )
            {
            Socket socket = echo.accept();
            ( new EchoClientThread( ++streamCount, socket) ).start();
            }
         }
      catch ( IOException e )
         {
         System.err.println( e );
         System.exit( 1 );
         }
      }

   /**
    * Inner class, one per stream.
    *
    * @author Roedy Green
    */
   static class EchoClientThread extends Thread
      {
      private int    id;
      private Socket socket;

      /**
       * Contructor
       *
       * @param id     Unique number to identify this thread.
       * @param socket opened Socket no receive on.
       */
      public EchoClientThread( int id, Socket socket )
         {
         this.id = id;
         this.socket = socket;
         }

      /**
       * Thread that reads the stream and closes the socket for
       * one message.
       */
      public void run()
         {
         System.out.println( ">>starting socket " + id );
         try
            {
            InputStream in = socket.getInputStream();
            int c;
            while ( (c = in.read()) >= 0 )
               {

               if ( c == '\r' )
                  {
                  c = SHOW_CR_AS /* show Cr as heart in IBMOEM font */;
                  }
               // echo to console
               System.out.print( (char)c );
               }
            System.out.println( ">>closing socket " + id );
            in.close();
            socket.close();
            }
         catch ( IOException e )
            {
            System.err.println( e );
            }
         }
      }
   }