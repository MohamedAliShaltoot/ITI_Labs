/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.chatserrrrrver;




import java.io.DataInputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.net.Socket;
import java.util.Vector;

/**
 *
 * @author Mohamed_Ali
 */

class ChatHandler extends Thread
{
    DataInputStream dis;
    PrintStream ps;
    static Vector<ChatHandler> clientsVector = 
                                new Vector<ChatHandler>();
    
    public ChatHandler(Socket cs)
    {
        try {
            dis = new DataInputStream(cs.getInputStream());
        } catch (IOException ex) {
            System.getLogger(ChatHandler.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        try {
            ps = new PrintStream(cs.getOutputStream());
        } catch (IOException ex) {
            System.getLogger(ChatHandler.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        ChatHandler.clientsVector.add(this);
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
                System.getLogger(ChatHandler.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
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
