/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.server;



import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.logging.Level;
import java.util.logging.Logger;

public class SimpleServer {

    ServerSocket soketServer;
    Socket socket;
    DataInputStream dis;
    DataOutputStream ps;

    public SimpleServer() {
        try {
            soketServer = new ServerSocket(5005);
            System.out.println("Waiting for client...");
            socket = soketServer.accept();
            System.out.println("Client connected!");

            dis = new DataInputStream(socket.getInputStream());
            ps = new DataOutputStream(socket.getOutputStream());

            String msg = dis.readUTF();
            System.out.println("Client: " + msg);

            ps.writeUTF("Server sam3k !! 7awwel");

        } catch (IOException ex) {
            Logger.getLogger(SimpleServer.class.getName()).log(Level.SEVERE, null, ex);

        } finally {
            try {
                if (ps != null) ps.close();
                if (dis != null) dis.close();
                if (socket != null) socket.close();
                if (soketServer != null) soketServer.close();

            } catch (IOException ex) {
                Logger.getLogger(SimpleServer.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
    }

    public static void main(String[] args) {
        System.out.println("Hello I'm Server!");
        new SimpleServer();
    }
}