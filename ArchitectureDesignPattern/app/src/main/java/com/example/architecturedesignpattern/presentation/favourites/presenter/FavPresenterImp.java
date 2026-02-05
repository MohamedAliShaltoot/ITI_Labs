package com.example.architecturedesignpattern.presentation.favourites.presenter;

import android.content.Context;

import androidx.lifecycle.LiveData;

import com.example.architecturedesignpattern.data.ProductRespository;
import com.example.architecturedesignpattern.data.datasource.local.ProductLocalDataSource;
import com.example.architecturedesignpattern.presentation.favourites.view.FavView;
import com.example.architecturedesignpattern.data.model.Product;

import java.util.List;

public class FavPresenterImp implements FavPresenter {

    private ProductRespository productRespository;
   private FavView favView;

    public FavPresenterImp(Context context, FavView favView) {

        productRespository = new ProductRespository(context);
       this.favView = favView;
    }

    public LiveData<List<Product> > getFavProducts(){
        return productRespository.getFavProducts();
    }

    @Override
    public void deleteProductFromFav(Product product) {
        productRespository.deleteProduct(product);
        favView.onProductDeleted();
    }




}
