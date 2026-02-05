/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.jsonwriterexample;

/**
 *
 * @author Mohamed_Ali
 */


import javax.json.*;
import java.io.StringReader;

public class JsonReaderDemo {

    public static void main(String[] args) {

        String jsonData = "{"
                + "\"id\":1,"
                + "\"name\":\"Mohamed\","
                + "\"skills\":[\"Java\",\"Flutter\",\"SQL\"]"
                + "}";

        
        JsonReader reader = Json.createReader(new StringReader(jsonData));

        
        JsonObject jsonObject = reader.readObject();
        reader.close();

        
        int id = jsonObject.getInt("id");
        String name = jsonObject.getString("name");

        JsonArray skills = jsonObject.getJsonArray("skills");

        System.out.println("ID: " + id);
        System.out.println("Name: " + name);

        System.out.println("Skills:");
        for (JsonValue skill : skills) {
            System.out.println("- " + skill.toString().replace("\"", ""));
        }
    }
}



