/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.databaseui;

/**
 *
 * @author Mohamed_Ali
 */
public class Contact {
    
    private int id;
    private String firtsName;
    private String middleName;
    private String lastName;
    private String email;
    private String phone;

    public Contact(int id, String firtsName, String middleName, String lastName, String email, String phone) {
        this.id = id;
        this.firtsName = firtsName;
        this.middleName = middleName;
        this.lastName = lastName;
        this.email = email;
        this.phone = phone;
    }

    public Contact() {
    }

    public int getId() {
        return id;
    }

    public String getFirstName() {
        return firtsName;
    }

    public String getMiddleName() {
        return middleName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setFirstName(String firtsName) {
        this.firtsName = firtsName;
    }

    public void setMiddleName(String middleName) {
        this.middleName = middleName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }
    
    
}
