/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.chatserrrrrver;



import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class ChatSerrrrrver {

    ServerSocket serverSocket;

    public ChatSerrrrrver() {
        try {
            serverSocket = new ServerSocket(5006);
            System.out.println("Server started on port 5006...");

            while (true) {
                Socket s = serverSocket.accept();
                System.out.println("New client connected!");
                new ChatHandler(s);
            }

        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new ChatSerrrrrver();
    }
}