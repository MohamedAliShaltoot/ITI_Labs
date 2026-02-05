package com.example.architecturedesignpattern.presentation.allproducts.presenter;

import com.example.architecturedesignpattern.data.model.Product;

public interface AllProductsPresenter {

    void getAllProducts();

    void insertProductToFav(Product product);
}



