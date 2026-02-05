package com.example.architecturedesignpattern.data.datasource.remote;

import com.example.architecturedesignpattern.data.model.Product;
import com.example.architecturedesignpattern.data.model.ProductResponse;
import com.example.architecturedesignpattern.network.Network;
import com.example.architecturedesignpattern.network.ProductService;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ProductRemoteDataSource {
    private ProductService productService;
    public ProductRemoteDataSource(){
        productService= Network.getInstance().productService;
    }

    public void getProducts(ProductNetworkResponse callBack){
        productService.getProducts().enqueue(
                new Callback<ProductResponse>() {
                    @Override
                    public void onResponse(Call<ProductResponse> call, Response<ProductResponse> response) {
                        if (response.isSuccessful()) {
                            List<Product> products = response.body().products;
                            callBack.onSuccess(products);
                        }
                    }

                    @Override
                    public void onFailure(Call<ProductResponse> call, Throwable t) {
                        callBack.onFailure(t.toString());
                      //  Toast.makeText(AllProductsActivity.this, t.toString(), Toast.LENGTH_SHORT).show();
                    }

                }
        );
    }
}
