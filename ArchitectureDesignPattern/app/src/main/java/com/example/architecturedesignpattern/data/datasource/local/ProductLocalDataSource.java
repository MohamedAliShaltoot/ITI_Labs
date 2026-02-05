package com.example.architecturedesignpattern.data.datasource.local;

import android.content.Context;

import androidx.lifecycle.LiveData;

import com.example.architecturedesignpattern.db.AppDataBase;
import com.example.architecturedesignpattern.db.ProductsDao;
import com.example.architecturedesignpattern.data.model.Product;

import java.util.List;

public class ProductLocalDataSource {

    public ProductsDao productsDao;

    public ProductLocalDataSource(Context context) {
        productsDao = AppDataBase.getInstance(context).productsDao();

    }

   public void insertProduct(Product product) {
        new Thread(new Runnable() {
            @Override
            public void run() {
                productsDao.inertProduct(product);
            }
        }).start();

    }

    public void deleteProduct(Product product){
        new Thread(new Runnable() {
            @Override
            public void run() {
                productsDao.deleteProduct(product);
            }
        }).start();

}

    public LiveData<List<Product>> getProducts() {

        return productsDao.getProducts();
    }

}
