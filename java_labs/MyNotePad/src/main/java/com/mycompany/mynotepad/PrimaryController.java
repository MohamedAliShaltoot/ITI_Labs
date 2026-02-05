/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package com.mycompany.mynotepad;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.IndexRange;
import javafx.scene.control.MenuItem;
import javafx.scene.control.TextArea;
import javafx.stage.FileChooser;
import javafx.stage.Stage;


/**
 * FXML Controller class
 *
 * @author Mohamed_Ali
 */
public class PrimaryController implements Initializable {

    @FXML
    private MenuItem exitMenuItem;
    @FXML
    private MenuItem openMenuItem;
    @FXML
    private TextArea textArea;
    @FXML
    private MenuItem sameFileLL;
    @FXML
    private MenuItem openMenuItemHL;
    @FXML
    private MenuItem saveHL;
    @FXML
    private MenuItem cutText;
    @FXML
    private MenuItem copyText;
    @FXML
    private MenuItem pasteText;
    @FXML
    private MenuItem deleteText;
    @FXML
    private MenuItem selectAllText;
    @FXML
    private MenuItem aboutApp;
    @FXML
    private MenuItem newFile;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }    

    @FXML
    private void closeTheApp(ActionEvent event) {
        Platform.exit();
    }
 private Stage getStage() {
        return (Stage) textArea.getScene().getWindow();
    }

    @FXML
    private void openTheFileChosenByLowLevel(ActionEvent event) {
      FileChooser fc = new FileChooser();
    File myChosenFile = fc.showOpenDialog(null);
    if(myChosenFile!= null){
        try {
            //stream
            FileInputStream fis = new FileInputStream(myChosenFile);
            int available = fis.available();
            byte[] b = new byte[available];
            fis.read(b);
            String text = new String(b);
            textArea.setText(text);
            fis.close();
    } catch (FileNotFoundException ex) {
            System.getLogger(PrimaryController.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
    } catch (IOException ex) {
            System.getLogger(PrimaryController.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
    }
    }

    }

    @FXML
    private void saveLowLevelFile(ActionEvent event) {
         FileChooser fc = new FileChooser();
        File file = fc.showSaveDialog(getStage());

        if (file != null) {
            FileOutputStream fos = null;
            try {
                fos = new FileOutputStream(file);
                byte[] b = textArea.getText().getBytes();
                fos.write(b);
                fos.close();
            } catch (FileNotFoundException ex) {
                System.getLogger(PrimaryController.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            } catch (IOException ex) {
                System.getLogger(PrimaryController.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            }
        }

    }

    @FXML
    private void readFromHighLevelFile(ActionEvent event) {
        FileChooser fc = new FileChooser();
        File myChosenFile = fc.showOpenDialog(null);
        if(myChosenFile!= null){
            try {
                //stream
        FileInputStream fis = new FileInputStream(myChosenFile);
        DataInputStream dis = new DataInputStream(fis);
        String input = dis.readUTF();
        textArea.setText(input);
        dis.close();
        fis.close();

        } catch (FileNotFoundException ex) {
                System.getLogger(PrimaryController.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        } catch (IOException ex) {
                System.getLogger(PrimaryController.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        }
    }

    @FXML
    private void saveHighLevelFile(ActionEvent event) {
           String userText = textArea.getText();
            FileChooser fc = new FileChooser();
            File file = fc.showSaveDialog(null);
            if(file!= null){
            //output stream
                try {
                    FileOutputStream fos = new FileOutputStream(file);
                    DataOutputStream dos = new DataOutputStream(fos);
                    dos.writeUTF(userText);
                    dos.close();
                    fos.close();
            } catch (FileNotFoundException ex) {
                    System.getLogger(PrimaryController.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            } catch (IOException ex) {
                    System.getLogger(PrimaryController.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            }
            }
    }

    @FXML
    private void onCutPressed(ActionEvent event) {
     
              textArea.cut();


    }

    @FXML
    private void onCopyPressed(ActionEvent event) {
        textArea.copy();
    }

    @FXML
    private void onPastePressed(ActionEvent event) {
        textArea.paste();
    }

    @FXML
    private void onDeletePressed(ActionEvent event) {
        IndexRange range = textArea.getSelection();
        textArea.deleteText(range);

    }

    @FXML
    private void onSelectAllPressed(ActionEvent event) {
        textArea.selectAll();

    }

    @FXML
    private void infoAboutApp(ActionEvent event) {
           Alert alert = new Alert(AlertType.INFORMATION);
        alert.initOwner(getStage());
        alert.setTitle("About");
        alert.setHeaderText("NoteNotPad");
        alert.setContentText(
                "NoteNotPad\n"
                + "Version: 1.0.0\n"
                + "Simple Note App That Can Create And Save Notes\n"
        );

        alert.showAndWait();

    }

    @FXML
    private void onNewPressed(ActionEvent event) {
        textArea.clear();
    }
    
}


