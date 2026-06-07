package com.s23010260.agrilink2;

import android.content.Intent;
import android.os.Bundle;
import android.widget.LinearLayout;

import androidx.appcompat.app.AppCompatActivity;

public class FarmerDashboardActivity extends AppCompatActivity {

    LinearLayout weatherCard,
            mapCard,
            tipsCard,
            marketCard,
            farmerToolsCard,
            farmJournalCard,
            profileCard;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_farmer_dashboard);

        weatherCard = findViewById(R.id.weatherCard);
        mapCard = findViewById(R.id.mapCard);
        tipsCard = findViewById(R.id.tipsCard);
        marketCard = findViewById(R.id.marketCard);
        farmerToolsCard = findViewById(R.id.farmerToolsCard);
        farmJournalCard = findViewById(R.id.farmJournalCard);
        profileCard = findViewById(R.id.profileCard);

        // WEATHER
        weatherCard.setOnClickListener(v ->
                startActivity(new Intent(
                        FarmerDashboardActivity.this,
                        WeatherActivity.class)));

        // MAPS
        mapCard.setOnClickListener(v ->
                startActivity(new Intent(
                        FarmerDashboardActivity.this,
                        MapsActivity.class)));

        // CROP TIPS
        tipsCard.setOnClickListener(v ->
                startActivity(new Intent(
                        FarmerDashboardActivity.this,
                        CropTipsActivity.class)));

        // MARKETPLACE
        marketCard.setOnClickListener(v ->
                startActivity(new Intent(
                        FarmerDashboardActivity.this,
                        MarketplaceActivity.class)));

        // FARMER TOOLS
        farmerToolsCard.setOnClickListener(v ->
                startActivity(new Intent(
                        FarmerDashboardActivity.this,
                        FarmerToolsActivity.class)));

        // FARM JOURNAL
        farmJournalCard.setOnClickListener(v ->
                startActivity(new Intent(
                        FarmerDashboardActivity.this,
                        MyOrdersActivity.class)));

        // LOGOUT
        profileCard.setOnClickListener(v -> {
            Intent intent = new Intent(
                    FarmerDashboardActivity.this,
                    LoginActivity.class);

            intent.setFlags(
                    Intent.FLAG_ACTIVITY_NEW_TASK |
                            Intent.FLAG_ACTIVITY_CLEAR_TASK);

            startActivity(intent);
            finish();
        });
    }
}