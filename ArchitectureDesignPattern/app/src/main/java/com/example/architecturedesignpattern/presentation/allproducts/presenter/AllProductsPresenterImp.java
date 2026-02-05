package com.example.architecturedesignpattern.presentation.allproducts.presenter;

import android.content.Context;

import com.example.architecturedesignpattern.data.ProductRespository;
import com.example.architecturedesignpattern.presentation.allproducts.view.AllProductView;
import com.example.architecturedesignpattern.data.datasource.local.ProductLocalDataSource;
import com.example.architecturedesignpattern.data.datasource.remote.ProductNetworkResponse;
import com.example.architecturedesignpattern.data.datasource.remote.ProductRemoteDataSource;
import com.example.architecturedesignpattern.data.model.Product;

import java.util.List;

public class AllProductsPresenterImp implements AllProductsPresenter {
    private ProductRespository productRespository;

    private AllProductView allProductView;

    public AllProductsPresenterImp(Context context, AllProductView allProductView) {

        productRespository = new ProductRespository(context);
        this.allProductView = allProductView;
    }

    public void getAllProducts(){
        productRespository.getProducts(
                new ProductNetworkResponse() {
                    @Override
                    public void onSuccess(List<Product> product) {
                        allProductView.onProductFetchSuccess(product);

                    }

                    @Override
                    public void onFailure(String errorMsg) {
                        allProductView.onProductFetchError(errorMsg);

                    }
                }
        );

    }

    @Override
    public void insertProductToFav(Product product) {
        productRespository.insertProduct(product);
    }




}
