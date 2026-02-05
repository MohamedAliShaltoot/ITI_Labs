package com.example.architecturedesignpattern.db;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

import com.example.architecturedesignpattern.data.model.Product;

@Database(entities = {Product.class}, version = 1)
public abstract class AppDataBase extends RoomDatabase {

    public abstract ProductsDao productsDao();

    private static AppDataBase instance = null;

    public static AppDataBase getInstance(Context context) {
        if (instance == null) {
            instance = Room.databaseBuilder(context.getApplicationContext(), AppDataBase.class, "products_db")
                    .allowMainThreadQueries()
                    .build();
        }
        return instance;
        }
    }



