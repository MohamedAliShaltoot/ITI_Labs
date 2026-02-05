package com.example.architecturedesignpattern.data;

import android.content.Context;

import androidx.lifecycle.LiveData;

import com.example.architecturedesignpattern.data.datasource.local.ProductLocalDataSource;
import com.example.architecturedesignpattern.data.datasource.remote.ProductNetworkResponse;
import com.example.architecturedesignpattern.data.datasource.remote.ProductRemoteDataSource;
import com.example.architecturedesignpattern.data.model.Product;

import java.util.List;

public class ProductRespository {
    private ProductRemoteDataSource productRemoteDataSource;
    private ProductLocalDataSource productLocalDataSource;
    public ProductRespository(Context context){
        productRemoteDataSource = new ProductRemoteDataSource();
        productLocalDataSource = new ProductLocalDataSource(context);
    }
    public void getProducts(ProductNetworkResponse productNetworkResponse){
productRemoteDataSource.getProducts(productNetworkResponse);

    }
    public LiveData<List<Product>> getFavProducts(){
        return productLocalDataSource.getProducts();
    }

    public void insertProduct(Product product){
        productLocalDataSource.insertProduct(product);
    }

    public void deleteProduct(Product product){
        productLocalDataSource.deleteProduct(product);
    }

}
