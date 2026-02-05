package com.example.architecturedesignpattern.network;

import com.example.architecturedesignpattern.data.model.ProductResponse;

import retrofit2.Call;
import retrofit2.http.GET;

public interface ProductService {

    @GET("products")
    Call<ProductResponse> getProducts();
    //ProductResponse getProducts();

}
