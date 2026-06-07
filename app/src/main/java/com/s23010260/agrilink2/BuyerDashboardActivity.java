package com.s23010260.agrilink2;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.LinearLayout;

import androidx.appcompat.app.AppCompatActivity;

public class BuyerDashboardActivity extends AppCompatActivity {

    LinearLayout weatherCard,
            mapCard,
            marketCard,
            ordersCard,
            profileCard,
            ToolsCard;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_buyer_dashboard);

        // CONNECT UI
        weatherCard = findViewById(R.id.weatherCard);
        mapCard = findViewById(R.id.mapCard);
        marketCard = findViewById(R.id.marketCard);
        ordersCard = findViewById(R.id.ordersCard);
        profileCard = findViewById(R.id.profileCard);
        ToolsCard = findViewById(R.id.ToolsCard);

        // WEATHER PAGE
        weatherCard.setOnClickListener(v -> {

            Intent intent = new Intent(
                    BuyerDashboardActivity.this,
                    WeatherActivity.class
            );

            startActivity(intent);
        });

        // GOOGLE MAPS
        mapCard.setOnClickListener(v -> {

            Uri gmmIntentUri =
                    Uri.parse("geo:0,0?q=agriculture shops near me");

            Intent mapIntent =
                    new Intent(Intent.ACTION_VIEW, gmmIntentUri);

            mapIntent.setPackage("com.google.android.apps.maps");

            startActivity(mapIntent);
        });

        // MARKETPLACE
        marketCard.setOnClickListener(v -> {

            Intent intent = new Intent(
                    BuyerDashboardActivity.this,
                    BuyProductsActivity.class
            );

            startActivity(intent);
        });

        // MY ORDERS
        ordersCard.setOnClickListener(v -> {

            Intent intent = new Intent(
                    BuyerDashboardActivity.this,
                    MyOrdersActivity.class
            );

            startActivity(intent);
        });

        // PROFILE
        profileCard.setOnClickListener(v -> {

            Intent intent = new Intent(
                    BuyerDashboardActivity.this,
                    LoginActivity.class
            );

            startActivity(intent);
        });

        // TOOLS
      ToolsCard.setOnClickListener(v ->
                startActivity(new Intent(
                        BuyerDashboardActivity.this,
                        FarmerToolsActivity.class)));
    }
}