/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.jsonwriterexample;

/**
 *
 * @author Mohamed_Ali
 */
import javax.json.*;
import java.io.FileWriter;
import java.io.IOException;

public class JsonWriterDemo {

    public static void main(String[] args) throws IOException {

        JsonArray skills = Json.createArrayBuilder()
                .add("Java")
                .add("Flutter")
                .add("SQL")
                .build();

        JsonObject jsonObject = Json.createObjectBuilder()
                .add("id", 1)
                .add("name", "Mohamed")
                .add("skills", skills)
                .build();

       
        JsonWriter writer = Json.createWriter(
        new FileWriter("D:/age/user.json")
);

        writer.writeObject(jsonObject);
        writer.close();

        System.out.println("JSON written to file successfully.");
    }
}

