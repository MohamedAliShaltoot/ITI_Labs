/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.serverrr;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.net.InetAddress;
import java.net.Socket;
import java.net.UnknownHostException;

/**
 *
 * @author Mohamed_Ali
 */
public class MyClient {

    Socket mySocket;
    DataInputStream dis;
    PrintStream ps;
    
    public static void main(String[] args) {
        new MyClient();
    }
    
    public MyClient(){
        try {
            mySocket = new Socket(InetAddress.getLocalHost(), 5005);
            dis = new DataInputStream(mySocket.getInputStream());
            ps = new PrintStream(mySocket.getOutputStream());
            ps.println("AVADA KADAVRAA");
            String replyMsg = dis.readLine();
            System.out.println("Server Reply: "+replyMsg);
            
            ps.close();
            dis.close();
            mySocket.close();
        } catch (UnknownHostException ex) {
            System.getLogger(MyClient.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        } catch (IOException ex) {
            System.getLogger(MyClient.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }
}

