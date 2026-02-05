package com.example.architecturedesignpattern.presentation.allproducts.view;


import android.os.Bundle;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;

import com.example.architecturedesignpattern.R;
import com.example.architecturedesignpattern.presentation.allproducts.presenter.AllProductsPresenterImp;
import com.example.architecturedesignpattern.data.model.Product;
import com.google.android.material.snackbar.Snackbar;

import java.util.List;

public class AllProductsActivity extends AppCompatActivity implements ProductOnClickListener , AllProductView {
RecyclerView recyclerView;
ProductAdapter productAdapter;

AllProductsPresenterImp allProductsPresenter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_all_products);
       recyclerView = findViewById(R.id.rv_movies);
       productAdapter = new ProductAdapter(this);
        allProductsPresenter = new AllProductsPresenterImp(getApplicationContext(), this);
        allProductsPresenter.getAllProducts();
        recyclerView.setAdapter(productAdapter);


    }

    @Override
    public void addMovieToFav(Product product) {
        allProductsPresenter.insertProductToFav(product);

Snackbar.make(findViewById(android.R.id.content), product.title + " added to favourite", Snackbar.LENGTH_SHORT).show();

    }

    @Override
    public void onProductFetchSuccess(List<Product> product) {
        Snackbar.make(findViewById(android.R.id.content), "Products loaded successfully", Snackbar.LENGTH_SHORT).show();
    }

    @Override
    public void onProductFetchError(String errorMsg) {
        Toast.makeText(AllProductsActivity.this, "Products failed to load successfully", Toast.LENGTH_SHORT).show();
    }
}