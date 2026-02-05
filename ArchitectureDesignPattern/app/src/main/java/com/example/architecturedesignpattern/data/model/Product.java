package com.example.architecturedesignpattern.data.model;


import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "products")
public class Product {
    @ColumnInfo(name = "id")
    @PrimaryKey(autoGenerate = true)
    public int id;
    @ColumnInfo(name = "title")
    public String title;
    @ColumnInfo(name = "brand")
    public String brand;
    public double price;
    public double rating;
    @ColumnInfo(name = "description")
    public String description;
    @ColumnInfo(name = "thumbnail")
    public String thumbnail;

    public Product(int id, String title, String brand, double price,
                   double rating, String description, String thumbnail) {
this.id = id;
        this.title = title;
        this.brand = brand;
        this.price = price;
        this.rating = rating;
        this.description = description;
        this.thumbnail = thumbnail;
    }
}
