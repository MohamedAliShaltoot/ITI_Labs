/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.chathandeler;

import java.io.DataInputStream;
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
        dis = new DataInputStream(cs.getInputStream());
        ps = new PrintStream(cs.getOutputStream());
        ChatHandler.clientsVector.add(this);
        start();
    }
    
    public void run()
    {
        while(true)
        {
            String str = dis.readLine();
            sendMessageToAll(str);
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
