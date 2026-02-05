package com.mycompany.databaseui;


import java.io.IOException;
import java.sql.SQLException;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.TextField;

public class PrimaryController {

    @FXML
    private TextField idField;
    @FXML
    private TextField firstField;
    @FXML
    private TextField middleField;
    @FXML
    private TextField lastNameField;
    @FXML
    private TextField emailField;
    @FXML
    private TextField phoneField;
    @FXML
    private Button newBtn;
    @FXML
    private Button updatedBtn;
    @FXML
    private Button deleteBtn;
    @FXML
    private Button firstBtn;
    @FXML
    private Button previousBtn;
    @FXML
    private Button nextBtn;
    @FXML
    private Button lastBtn;
    
    private boolean isNewMode = false;
    private Contact currentContact;
    private boolean isUpdateMode = false;


    private void switchToSecondary() throws IOException {
        App.setRoot("secondary");
    }
public void initialize() {
        setNewMode();
       idField.setEditable(true);
        idField.setStyle("-fx-background-color: #f0f0f0;");
         try {
            Contact firstContact = DAO.getFirstContact();
            if (firstContact != null) {
                setViewMode(firstContact);
            }
        } catch (SQLException ex) {
           
            System.err.println("Could not load first contact: " + ex.getMessage());
        }
    }
   private void setNewMode() {
        isNewMode = true;
        clearFields();
        newBtn.setText("Save");
        
        
        setFieldsEditable(true);
        
        
        setNavigationButtonsDisabled(true);
        updatedBtn.setDisable(true);
        deleteBtn.setDisable(true);
    }
  
    private void setViewMode(Contact contact) {
        isNewMode = false;
        currentContact = contact;
        displayContact(contact);
        newBtn.setText("New");
        
       
        setFieldsEditable(false);
        
        
        setNavigationButtonsDisabled(false);
        updatedBtn.setDisable(false);
        deleteBtn.setDisable(false);
    }
  
    private void clearFields() {
        idField.clear();
        firstField.clear();
        middleField.clear();
        lastNameField.clear();
        emailField.clear();
        phoneField.clear();
        currentContact = null;
    }
    
    
     private void displayContact(Contact contact) {
        if (contact != null) {
            idField.setText(String.valueOf(contact.getId()));
            firstField.setText(contact.getFirstName());
            middleField.setText(contact.getMiddleName() != null ? contact.getMiddleName() : "");
            lastNameField.setText(contact.getLastName());
            emailField.setText(contact.getEmail());
            phoneField.setText(contact.getPhone());
        }
    }
    
     private void setFieldsEditable(boolean editable) {
         idField.setEditable(isNewMode);  
        firstField.setEditable(editable);
        middleField.setEditable(editable);
        lastNameField.setEditable(editable);
        emailField.setEditable(editable);
        phoneField.setEditable(editable);
        
        String style = editable ? "" : "-fx-background-color: #f0f0f0;";
        firstField.setStyle(style);
        middleField.setStyle(style);
        lastNameField.setStyle(style);
        emailField.setStyle(style);
        phoneField.setStyle(style);
    }
     
      private void setNavigationButtonsDisabled(boolean disabled) {
        firstBtn.setDisable(disabled);
        previousBtn.setDisable(disabled);
        nextBtn.setDisable(disabled);
        lastBtn.setDisable(disabled);
    }
      
      private boolean validateInput() {
        StringBuilder errors = new StringBuilder();
        
       
        if (firstField.getText().trim().isEmpty()) {
            errors.append("- First Name is required\n");
        }
        
        
        if (lastNameField.getText().trim().isEmpty()) {
            errors.append("- Last Name is required\n");
        }
        
       
        String email = emailField.getText().trim();
        if (email.isEmpty()) {
            errors.append("- Email is required\n");
        } else if (!email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
            errors.append("- Invalid email format\n");
        }
        
       
        String phone = phoneField.getText().trim();
        if (phone.isEmpty()) {
            errors.append("- Phone is required\n");
        } else if (!phone.matches("^[0-9]{10,15}$")) {
            errors.append("- Phone must be 10-15 digits\n");
        }
        
        if (errors.length() > 0) {
            showAlert(AlertType.ERROR, "Validation Error", "Please fix the following errors:", errors.toString());
            return false;
        }
        
        return true;
    }
    

    @FXML
    private void onNewpressed(ActionEvent event) {
        if (isNewMode) {
           
            if (!validateInput()) {
                return;
            }
            
            try {
                    Contact newContact = new Contact();
                    newContact.setId(Integer.parseInt(idField.getText().trim()));
                    newContact.setFirstName(firstField.getText().trim());
                    newContact.setMiddleName(middleField.getText().trim());
                    newContact.setLastName(lastNameField.getText().trim());
                    newContact.setEmail(emailField.getText().trim());
                    newContact.setPhone(phoneField.getText().trim());

                
                int result = DAO.insertContact(newContact);
                
                if (result > 0) {
                    showAlert(AlertType.INFORMATION, "Success", "Contact Saved", "Contact added successfully!");
                    
                    
                    Contact lastContact = DAO.getLastContact();
                    if (lastContact != null) {
                        setViewMode(lastContact);
                    }
                } else {
                    showAlert(AlertType.ERROR, "Error", "Save Failed", "Failed to save contact.");
                }
                
            } catch (SQLException ex) {
                showAlert(AlertType.ERROR, "Database Error", "Error saving contact", ex.getMessage());
                ex.printStackTrace();
            }
            
        } else {
            
            setNewMode();
        }
    }

    @FXML
private void onUpdatepressed(ActionEvent event) {
    if (!isUpdateMode) {
       
        isUpdateMode = true;
        updatedBtn.setText("Save");
        
        setFieldsEditable(true);
        idField.setEditable(false); 
        
        return;
    }

    if (!validateInput()) {
        return;
    }

    try {
        currentContact.setFirstName(firstField.getText().trim());
        currentContact.setMiddleName(middleField.getText().trim());
        currentContact.setLastName(lastNameField.getText().trim());
        currentContact.setEmail(emailField.getText().trim());
        currentContact.setPhone(phoneField.getText().trim());

        int result = DAO.updateContact(currentContact);

        if (result > 0) {
            showAlert(AlertType.INFORMATION, "Success", "Contact Updated", "Contact updated successfully!");
        } else {
            showAlert(AlertType.ERROR, "Error", "Update Failed", "Failed to update contact.");
        }

    } catch (SQLException ex) {
        showAlert(AlertType.ERROR, "Database Error", "Error updating contact", ex.getMessage());
        ex.printStackTrace();
    }

    isUpdateMode = false;
    updatedBtn.setText("Update");
    setFieldsEditable(false);
}



    @FXML
    private void onDeletepressed(ActionEvent event) {
        if (currentContact == null) {
            showAlert(AlertType.WARNING, "Warning", "No Contact Selected", "Please select a contact first.");
            return;
        }
        
        Alert alert = new Alert(AlertType.CONFIRMATION);
        alert.setTitle("Delete Contact");
        alert.setHeaderText("Are you sure?");
        alert.setContentText("This action cannot be undone!");
        
        alert.showAndWait().ifPresent(response -> {
            if (response == ButtonType.OK) {
                try {
                    
                    int result = DAO.deleteContact(currentContact.getId());
                    
                    if (result > 0) {
                        showAlert(AlertType.INFORMATION, "Success", "Contact Deleted", "Contact deleted successfully!");
                        
                        
                        Contact nextContact = DAO.getNextContact(currentContact.getId());
                        if (nextContact == null) {
                            nextContact = DAO.getPreviousContact(currentContact.getId());
                        }
                        
                        if (nextContact != null) {
                            setViewMode(nextContact);
                        } else {
                            setNewMode();
                        }
                    } else {
                        showAlert(AlertType.ERROR, "Error", "Delete Failed", "Failed to delete contact.");
                    }
                    
                } catch (SQLException ex) {
                    showAlert(AlertType.ERROR, "Database Error", "Error deleting contact", ex.getMessage());
                    ex.printStackTrace();
                }
            }
        });
    }

    @FXML
    private void onFirstpressed(ActionEvent event) {
        try {
            Contact firstContact = DAO.getFirstContact();
            
            if (firstContact != null) {
                setViewMode(firstContact);
            } else {
                showAlert(AlertType.INFORMATION, "Info", "No Contacts", "No contacts found in database.");
            }
            
        } catch (SQLException ex) {
            showAlert(AlertType.ERROR, "Database Error", "Error loading contact", ex.getMessage());
            ex.printStackTrace();
        }
    }

    @FXML
   private void onPreviouspressed(ActionEvent event) {
        if (currentContact == null) {
            showAlert(AlertType.WARNING, "Warning", "No Contact Selected", "Please select a contact first.");
            return;
        }
        
        try {
            Contact previousContact = DAO.getPreviousContact(currentContact.getId());
            
            if (previousContact != null) {
                setViewMode(previousContact);
            } else {
                showAlert(AlertType.INFORMATION, "Info", "First Record", "This is the first record.");
            }
            
        } catch (SQLException ex) {
            showAlert(AlertType.ERROR, "Database Error", "Error loading contact", ex.getMessage());
            ex.printStackTrace();
        }
    }

    @FXML
     private void onNextpressed(ActionEvent event) {
        if (currentContact == null) {
            showAlert(AlertType.WARNING, "Warning", "No Contact Selected", "Please select a contact first.");
            return;
        }
        
        try {
            Contact nextContact = DAO.getNextContact(currentContact.getId());
            
            if (nextContact != null) {
                setViewMode(nextContact);
            } else {
                showAlert(AlertType.INFORMATION, "Info", "Last Record", "This is the last record.");
            }
            
        } catch (SQLException ex) {
            showAlert(AlertType.ERROR, "Database Error", "Error loading contact", ex.getMessage());
            ex.printStackTrace();
        }
    }
    

    @FXML
    private void onLastpressed(ActionEvent event) {
        try {
            Contact lastContact = DAO.getLastContact();
            
            if (lastContact != null) {
                setViewMode(lastContact);
            } else {
                showAlert(AlertType.INFORMATION, "Info", "No Contacts", "No contacts found in database.");
            }
            
        } catch (SQLException ex) {
            showAlert(AlertType.ERROR, "Database Error", "Error loading contact", ex.getMessage());
            ex.printStackTrace();
        }
    }
    private void showAlert(AlertType type, String title, String header, String content) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(header);
        alert.setContentText(content);
        alert.showAndWait();
    }
    
    
    @FXML
    private void onIdTextPressed(ActionEvent event) {
    }

    @FXML
    private void onFirstNameTextPressed(ActionEvent event) {
    }

    @FXML
    private void onMiddleNameTextPressed(ActionEvent event) {
    }

    @FXML
    private void onLastNameTextPressed(ActionEvent event) {
    }

    @FXML
    private void onEmailTextPressed(ActionEvent event) {
    }

    @FXML
    private void onPhoneTextPressed(ActionEvent event) {
    }
}
