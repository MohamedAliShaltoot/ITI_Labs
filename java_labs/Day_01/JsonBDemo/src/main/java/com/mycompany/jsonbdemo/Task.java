/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.jsonbdemo;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

/**
 *
 * @author Mohamed_Ali
 */



public class Task {

    public static void main(String[] args) {
 String jsonString = "{\"name\":\"Ahmed Aboulroos\", \"age\":25}";

        Gson gson = new GsonBuilder()
                .setPrettyPrinting()
                .create();

        Student student = gson.fromJson(jsonString, Student.class);
        System.out.println(student);

        String jsonOut = gson.toJson(student);
        System.out.println(jsonOut);    }
}