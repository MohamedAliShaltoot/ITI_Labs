/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.databaseui;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import org.apache.derby.jdbc.ClientDriver;

/**
 *
 * @author Mohamed_Ali
 */
public class DAO {
    public static int ji;
    private static Connection conn;
      static {
        try {
            DriverManager.registerDriver(new ClientDriver());
            conn = DriverManager.getConnection(
                "jdbc:derby://localhost:1527/database_list", 
                "root", 
                "root"
            );
            System.out.println("Database connected successfully!");
        } catch (SQLException ex) {
            System.err.println("Database connection failed: " + ex.getMessage());
            ex.printStackTrace();
            throw new RuntimeException("Failed to connect to database", ex);
        }
    }
   public static int insertContact(Contact contact) throws SQLException {
    String sql = "INSERT INTO CONTACTLIST (ID, FIRSTNAME, MIDDLENAME, LASTNAME, EMAIL, PHONE) VALUES (?, ?, ?, ?, ?, ?)";
    PreparedStatement pst = conn.prepareStatement(sql);
    
    pst.setInt(1, contact.getId());
    pst.setString(2, contact.getFirstName());
    pst.setString(3, contact.getMiddleName());
    pst.setString(4, contact.getLastName());
    pst.setString(5, contact.getEmail());
    pst.setString(6, contact.getPhone());
    
    int result = pst.executeUpdate();
    pst.close();
    return result;
}

    
    public static int updateContact(Contact contact) throws SQLException {
        String sql = "UPDATE CONTACTLIST SET FIRSTNAME=?, MIDDLENAME=?, LASTNAME=?, EMAIL=?, PHONE=? WHERE ID=?";
        PreparedStatement pst = conn.prepareStatement(sql);
        
        pst.setString(1, contact.getFirstName());
        pst.setString(2, contact.getMiddleName());
        pst.setString(3, contact.getLastName());
        pst.setString(4, contact.getEmail());
        pst.setString(5, contact.getPhone());
        pst.setInt(6, contact.getId());
        
        int result = pst.executeUpdate();
        pst.close();
        return result;
    }
    
     public static int deleteContact(int id) throws SQLException {
        String sql = "DELETE FROM CONTACTLIST WHERE ID=?";
        PreparedStatement pst = conn.prepareStatement(sql);
        pst.setInt(1, id);
        
        int result = pst.executeUpdate();
        pst.close();
        return result;
    }
     
       public static Contact getContactById(int id) throws SQLException {
        String sql = "SELECT * FROM CONTACTLIST WHERE ID=?";
        PreparedStatement pst = conn.prepareStatement(sql);
        pst.setInt(1, id);
        
        ResultSet rs = pst.executeQuery();
        Contact contact = null;
        
        if (rs.next()) {
            contact = new Contact(
                rs.getInt("ID"),
                rs.getString("FIRSTNAME"),
                rs.getString("MIDDLENAME"),
                rs.getString("LASTNAME"),
                rs.getString("EMAIL"),
                rs.getString("PHONE")
            );
        }
        
        rs.close();
        pst.close();
        return contact;
    }
         public static List<Contact> getAllContacts() throws SQLException {
        String sql = "SELECT * FROM CONTACTLIST ORDER BY ID";
        PreparedStatement pst = conn.prepareStatement(sql);
        ResultSet rs = pst.executeQuery();
        
        List<Contact> contacts = new ArrayList<>();
        
        while (rs.next()) {
            Contact contact = new Contact(
                rs.getInt("ID"),
                rs.getString("FIRSTNAME"),
                rs.getString("MIDDLENAME"),
                rs.getString("LASTNAME"),
                rs.getString("EMAIL"),
                rs.getString("PHONE")
            );
            contacts.add(contact);
        }
        
        rs.close();
        pst.close();
        return contacts;
    }
         
         public static Contact getFirstContact() throws SQLException {
        String sql = "SELECT * FROM CONTACTLIST ORDER BY ID FETCH FIRST 1 ROWS ONLY";
        PreparedStatement pst = conn.prepareStatement(sql);
        ResultSet rs = pst.executeQuery();
        
        Contact contact = null;
        if (rs.next()) {
            contact = new Contact(
                rs.getInt("ID"),
                rs.getString("FIRSTNAME"),
                rs.getString("MIDDLENAME"),
                rs.getString("LASTNAME"),
                rs.getString("EMAIL"),
                rs.getString("PHONE")
            );
        }
        
        rs.close();
        pst.close();
        return contact;
    }
          public static Contact getLastContact() throws SQLException {
        String sql = "SELECT * FROM CONTACTLIST ORDER BY ID DESC FETCH FIRST 1 ROWS ONLY";
        PreparedStatement pst = conn.prepareStatement(sql);
        ResultSet rs = pst.executeQuery();
        
        Contact contact = null;
        if (rs.next()) {
            contact = new Contact(
                rs.getInt("ID"),
                rs.getString("FIRSTNAME"),
                rs.getString("MIDDLENAME"),
                rs.getString("LASTNAME"),
                rs.getString("EMAIL"),
                rs.getString("PHONE")
            );
        }
        
        rs.close();
        pst.close();
        return contact;
    }
           public static Contact getPreviousContact(int currentId) throws SQLException {
        String sql = "SELECT * FROM CONTACTLIST WHERE ID < ? ORDER BY ID DESC FETCH FIRST 1 ROWS ONLY";
        PreparedStatement pst = conn.prepareStatement(sql);
        pst.setInt(1, currentId);
        ResultSet rs = pst.executeQuery();
        
        Contact contact = null;
        if (rs.next()) {
            contact = new Contact(
                rs.getInt("ID"),
                rs.getString("FIRSTNAME"),
                rs.getString("MIDDLENAME"),
                rs.getString("LASTNAME"),
                rs.getString("EMAIL"),
                rs.getString("PHONE")
            );
        }
        
        rs.close();
        pst.close();
        return contact;
    }
            public static Contact getNextContact(int currentId) throws SQLException {
        String sql = "SELECT * FROM CONTACTLIST WHERE ID > ? ORDER BY ID FETCH FIRST 1 ROWS ONLY";
        PreparedStatement pst = conn.prepareStatement(sql);
        pst.setInt(1, currentId);
        ResultSet rs = pst.executeQuery();
        
        Contact contact = null;
        if (rs.next()) {
            contact = new Contact(
                rs.getInt("ID"),
                rs.getString("FIRSTNAME"),
                rs.getString("MIDDLENAME"),
                rs.getString("LASTNAME"),
                rs.getString("EMAIL"),
                rs.getString("PHONE")
            );
        }
        
        rs.close();
        pst.close();
        return contact;
    }
            public static boolean contactExists(int id) throws SQLException {
        String sql = "SELECT COUNT(*) FROM CONTACTLIST WHERE ID=?";
        PreparedStatement pst = conn.prepareStatement(sql);
        pst.setInt(1, id);
        ResultSet rs = pst.executeQuery();
        
        boolean exists = false;
        if (rs.next()) {
            exists = rs.getInt(1) > 0;
        }
        
        rs.close();
        pst.close();
        return exists;
    }
            public static void closeConnection() {
        try {
            if (conn != null && !conn.isClosed()) {
                conn.close();
                System.out.println("Database connection closed.");
            }
        } catch (SQLException ex) {
            System.err.println("Error closing connection: " + ex.getMessage());
        }
    }
}
