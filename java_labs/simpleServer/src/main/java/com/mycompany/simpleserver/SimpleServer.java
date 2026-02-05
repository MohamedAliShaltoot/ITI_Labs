/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.simpleserver;

/**
 *
 * @author Mohamed_Ali
 */
import java.io.*;
import java.net.*;

public class SimpleServer {

    ServerSocket soketServer;
    Socket socket;
    DataInputStream dis;
    PrintStream ps;
    
    public static void main(String[] args) {
        new SimpleServer();
    }
    
    public SimpleServer(){
        try {
            //socket server
            soketServer = new ServerSocket(5005);
            
            //accept
            socket = soketServer.accept();
            
            //lisen
            dis = new DataInputStream(socket.getInputStream());
            ps = new PrintStream(socket.getOutputStream());
            System.out.println(dis.readLine());
             ps.println("Server sam3k !! 7wall");

            
        } catch (IOException ex) {
            System.getLogger(SimpleServer.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
      finally {
     
            try {
           ps.close();
            dis.close();
              soketServer.close();

            } catch (IOException ex) {
                System.getLogger(SimpleServer.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            }
            
            
        }
    }
}
