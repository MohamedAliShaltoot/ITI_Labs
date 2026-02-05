package com.example.architecturedesignpattern.presentation.favourites.presenter;

import androidx.lifecycle.LiveData;

import com.example.architecturedesignpattern.data.model.Product;

import java.util.List;

public interface FavPresenter {
    LiveData<List<Product>> getFavProducts();

    void deleteProductFromFav(Product product);

}
