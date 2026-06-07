package com.s23010260.agrilink2;

import android.content.Intent;
import android.os.Bundle;
import android.provider.MediaStore;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class FarmerToolsActivity extends AppCompatActivity {

    LinearLayout flashlightCard,
            gpsCard,
            stepCounterCard;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_farmer_tools);

        // Initialize cards
        flashlightCard = findViewById(R.id.flashlightCard);
        gpsCard = findViewById(R.id.gpsCard);
        stepCounterCard = findViewById(R.id.stepCounterCard);

        // FLASHLIGHT
        flashlightCard.setOnClickListener(v ->
                startActivity(new Intent(
                        FarmerToolsActivity.this,
                        FlashlightActivity.class)));

        // GPS save
        gpsCard.setOnClickListener(v ->
                startActivity(new Intent(
                        FarmerToolsActivity.this,
                        GpsActivity.class)));

        // STEP COUNTER
        stepCounterCard.setOnClickListener(v ->
                startActivity(new Intent(
                        FarmerToolsActivity.this,
                        StepCounterActivity.class)));
    }
}