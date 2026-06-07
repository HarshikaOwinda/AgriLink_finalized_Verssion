package com.s23010260.agrilink2;

import android.content.Intent;
import android.os.Bundle;
import android.widget.LinearLayout;

import androidx.appcompat.app.AppCompatActivity;

public class MarketplaceActivity extends AppCompatActivity {

    LinearLayout btnSell, btnBuy, btnMyPosts;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_marketplace);

        btnSell = findViewById(R.id.btnSell);
        btnBuy = findViewById(R.id.btnBuy);
        btnMyPosts = findViewById(R.id.btnMyPosts);

        btnSell.setOnClickListener(v ->
                startActivity(new Intent(
                        MarketplaceActivity.this,
                        SellProductActivity.class
                )));

        btnBuy.setOnClickListener(v ->
                startActivity(new Intent(
                        MarketplaceActivity.this,
                        BuyProductsActivity.class
                )));

        btnMyPosts.setOnClickListener(v ->
                startActivity(new Intent(
                        MarketplaceActivity.this,
                        MyPostsActivity.class
                )));
    }
}