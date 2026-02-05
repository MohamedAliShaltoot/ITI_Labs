package com.example.architecturedesignpattern.db;


import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

import com.example.architecturedesignpattern.data.model.Product;

import java.util.List;

@Dao
public interface ProductsDao {

    @Insert(onConflict = OnConflictStrategy.IGNORE)
     void inertProduct(Product product);

    @Query("SELECT * FROM products")
    LiveData<List<Product>> getProducts();

    @Delete
    void deleteProduct(Product product);
}
