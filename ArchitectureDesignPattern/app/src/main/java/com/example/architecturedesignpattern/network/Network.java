package com.example.architecturedesignpattern.network;

import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class Network {
public ProductService productService;
private static Network instance;
private static final String BASE_URL = "https://dummyjson.com/";


private Network(){
    Retrofit retrofit = new Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build();
    productService = retrofit.create(ProductService.class);
}


    public static Network getInstance(){
        if(instance == null){
            instance = new Network();
        }
        return instance;

    }

}
