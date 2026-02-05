package com.example.architecturedesignpattern.presentation.favourites.view;


import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.RecyclerView;
import com.example.architecturedesignpattern.R;
import com.example.architecturedesignpattern.data.datasource.local.ProductLocalDataSource;

import com.example.architecturedesignpattern.presentation.favourites.presenter.FavPresenter;
import com.example.architecturedesignpattern.presentation.favourites.presenter.FavPresenterImp;
import com.example.architecturedesignpattern.data.model.Product;
import com.google.android.material.snackbar.Snackbar;

import java.util.List;

public class FavActivity extends AppCompatActivity implements OnFavoriteClickListener , FavView {
    RecyclerView favRecycler;
    FavAdapter favAdapter;
    ProductLocalDataSource productLocalDataSource;
    FavPresenter favPresneter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_fav_products);
        favRecycler = findViewById(R.id.rvFavMovies);
        favAdapter = new FavAdapter(this);
        favRecycler.setAdapter(favAdapter);
        favPresneter = new FavPresenterImp(getApplicationContext(), this);
        favPresneter.getFavProducts().observe(
                this,
                new Observer<List<Product>>() {
                    @Override
                    public void onChanged(List<Product> products) {
                        favAdapter.setProductList(products);
                    }
                }
        );
    }

    @Override
    public void onClick(Product product) {

        favPresneter.deleteProductFromFav(product);


    }

    @Override
    public void onProductDeleted() {
        Snackbar.make(findViewById(android.R.id.content), " deleted from favourite", Snackbar.LENGTH_SHORT).show();
    }
}