/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.chathandeeel;

import java.io.DataInputStream;
import java.io.PrintStream;
import java.net.Socket;
import java.util.Vector;



import java.io.DataInputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.net.Socket;
import java.util.Vector;

/**
 *
 * @author Mohamed_Ali
 */

class ChatHandeeel extends Thread
{
    DataInputStream dis;
    PrintStream ps;
    static Vector<ChatHandeeel> clientsVector = 
                                new Vector<ChatHandeeel>();
    
    public ChatHandeeel(Socket cs)
    {
        try {
            dis = new DataInputStream(cs.getInputStream());
        } catch (IOException ex) {
            System.getLogger(ChatHandeeel.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        try {
            ps = new PrintStream(cs.getOutputStream());
        } catch (IOException ex) {
            System.getLogger(ChatHandeeel.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        ChatHandeeel.clientsVector.add(this);
        start();
    }
    
    public void run()
    {
        while(true)
        {
            try {
                String str = dis.readLine();
                sendMessageToAll(str);
            } catch (IOException ex) {
                System.getLogger(ChatHandeeel.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            }
        }
    }
    
    void sendMessageToAll(String msg)
    {
        // for(ChatHandler ch : clientsVector)
        for(int i=0 ; i<clientsVector.size() ; i++)
        {
            clientsVector.get(i).ps.println(msg);
        }
    }
}
