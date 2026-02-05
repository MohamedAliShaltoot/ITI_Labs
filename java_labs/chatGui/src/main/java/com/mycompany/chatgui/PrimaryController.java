/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package com.mycompany.chatgui;

import java.io.DataInputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.net.InetAddress;
import java.net.Socket;
import java.net.URL;
import java.net.UnknownHostException;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;

/**
 * FXML Controller class
 *
 * @author Mohamed_Ali
 */
public class PrimaryController implements Initializable {
    @FXML
    private TextField textField;
    @FXML
    private Button sendBtn;
    @FXML
    private TextArea textArea;
     Socket s;
    DataInputStream ear;
    PrintStream  mouth;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }   
    
    public PrimaryController(){
    
     try {
            s = new Socket(InetAddress.getLocalHost(), 5006);
            ear = new DataInputStream(s.getInputStream());
            mouth = new PrintStream(s.getOutputStream());
            
            new Thread(){
                @Override
                public void run() {
                    super.run(); 
                    while (true) {
                        try {
                             String incoming = ear.readLine();
                            //String incoming = ear.readUTF();
                             textArea.appendText(incoming + "\n");
                        } catch (IOException ex) {
                            System.getLogger(PrimaryController.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
                        }
                    }
                }
            }.start();
            
        } catch (UnknownHostException ex) {
            System.getLogger(PrimaryController.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        } catch (IOException ex) {
            System.getLogger(PrimaryController.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }


    @FXML
    private void sendData(ActionEvent event) {
        // sendBtn
         String message = textField.getText().trim();
    if (!message.isEmpty()) {
        mouth.println(">> " + message);  
        textField.clear();
    }
    }

    @FXML
    private void textAreaFun(MouseEvent event) {
    }
    
   public static void main(String[] args) {
   new PrimaryController();
   }

    @FXML
    private void onTextFieldTappedEnter(ActionEvent event) {
         sendData(event);
    }
}
