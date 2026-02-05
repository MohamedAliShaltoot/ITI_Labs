package com.example.architecturedesignpattern.presentation.allproducts.view;

import com.example.architecturedesignpattern.data.model.Product;

import java.util.List;

public interface AllProductView {

    void onProductFetchSuccess(List<Product> product);
    void onProductFetchError(String errorMsg);
}
