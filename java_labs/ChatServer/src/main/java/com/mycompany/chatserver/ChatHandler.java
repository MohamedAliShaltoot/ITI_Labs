package com.mycompany.chatserver;

import java.io.DataInputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.net.Socket;
import java.util.Vector;

class ChatHandler extends Thread {

    DataInputStream dis;
    PrintStream ps;
    //DataOutputStream
    static Vector<ChatHandler> clientsVector = new Vector<>();

    public ChatHandler(Socket cs) {
        try {
            dis = new DataInputStream(cs.getInputStream());
            ps = new PrintStream(cs.getOutputStream());
        } catch (IOException ex) {
            ex.printStackTrace();
        }

        clientsVector.add(this);
        start();
    }

    @Override
    public void run() {
        while (true) {
            try {
                String str = dis.readLine();
                sendMessageToAll(str);
            } catch (IOException ex) {
                ex.printStackTrace();
                break;
            }
        }
    }

    void sendMessageToAll(String msg) {
        for (ChatHandler ch : clientsVector) {
            ch.ps.println(msg);
        }
    }
}
