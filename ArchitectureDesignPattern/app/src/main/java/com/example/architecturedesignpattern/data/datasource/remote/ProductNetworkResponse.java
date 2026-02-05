package com.example.architecturedesignpattern.data.datasource.remote;

import com.example.architecturedesignpattern.data.model.Product;

import java.util.List;

public interface ProductNetworkResponse {

    void onSuccess(List<Product> product);
    void onFailure(String errorMsg);

}
