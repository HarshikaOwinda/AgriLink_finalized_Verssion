package com.s23010260.agrilink2;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;

public class GpsActivity extends AppCompatActivity {

    private static final int LOCATION_PERMISSION_REQUEST = 100;

    EditText locationNameInput, descriptionInput;
    Button saveLocationBtn;
    LinearLayout locationsContainer;
    FrameLayout backBtn;

    DatabaseHelper db;
    FusedLocationProviderClient fusedLocationClient;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_gps);

        locationNameInput = findViewById(R.id.locationNameInput);
        descriptionInput = findViewById(R.id.descriptionInput);
        saveLocationBtn = findViewById(R.id.saveLocationBtn);
        locationsContainer = findViewById(R.id.locationsContainer);
        backBtn = findViewById(R.id.backBtn);

        db = new DatabaseHelper(this);
        fusedLocationClient = LocationServices.getFusedLocationProviderClient(this);

        backBtn.setOnClickListener(v -> finish());

        saveLocationBtn.setOnClickListener(v -> saveCurrentLocation());

        loadSavedLocations();
    }

    private void saveCurrentLocation() {

        String name = locationNameInput.getText().toString().trim();
        String description = descriptionInput.getText().toString().trim();

        if (name.isEmpty()) {
            locationNameInput.setError("Enter location name");
            return;
        }

        if (ContextCompat.checkSelfPermission(
                this,
                Manifest.permission.ACCESS_FINE_LOCATION)
                != PackageManager.PERMISSION_GRANTED) {

            ActivityCompat.requestPermissions(
                    this,
                    new String[]{Manifest.permission.ACCESS_FINE_LOCATION},
                    LOCATION_PERMISSION_REQUEST);

            return;
        }

        fusedLocationClient.getLastLocation()
                .addOnSuccessListener(location -> {

                    if (location == null) {

                        Toast.makeText(
                                this,
                                "Unable to get location",
                                Toast.LENGTH_SHORT
                        ).show();

                        return;
                    }

                    long result = db.insertFarmLocation(
                            name,
                            description,
                            location.getLatitude(),
                            location.getLongitude()
                    );

                    if (result != -1) {

                        Toast.makeText(
                                this,
                                "Location Saved",
                                Toast.LENGTH_SHORT
                        ).show();

                        locationNameInput.setText("");
                        descriptionInput.setText("");

                        loadSavedLocations();

                    } else {

                        Toast.makeText(
                                this,
                                "Save Failed",
                                Toast.LENGTH_SHORT
                        ).show();
                    }
                });
    }

    private void loadSavedLocations() {

        locationsContainer.removeAllViews();

        Cursor cursor = db.getAllFarmLocations();

        while (cursor.moveToNext()) {

            int id = cursor.getInt(
                    cursor.getColumnIndexOrThrow(
                            DatabaseHelper.COL_LOCATION_ID));

            String name = cursor.getString(
                    cursor.getColumnIndexOrThrow(
                            DatabaseHelper.COL_LOCATION_NAME));

            String description = cursor.getString(
                    cursor.getColumnIndexOrThrow(
                            DatabaseHelper.COL_LOCATION_DESCRIPTION));

            double latitude = cursor.getDouble(
                    cursor.getColumnIndexOrThrow(
                            DatabaseHelper.COL_LOCATION_LATITUDE));

            double longitude = cursor.getDouble(
                    cursor.getColumnIndexOrThrow(
                            DatabaseHelper.COL_LOCATION_LONGITUDE));

            createLocationCard(
                    id,
                    name,
                    description,
                    latitude,
                    longitude
            );
        }

        cursor.close();
    }

    private void createLocationCard(
            int id,
            String name,
            String description,
            double latitude,
            double longitude) {

        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setPadding(30, 30, 30, 30);

        LinearLayout.LayoutParams params =
                new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT);

        params.setMargins(0, 0, 0, 20);

        card.setLayoutParams(params);
        card.setBackgroundColor(0x80FFFFFF);

        TextView title = new TextView(this);
        title.setText("📍 " + name);
        title.setTextSize(18);
        title.setTypeface(null, android.graphics.Typeface.BOLD);

        TextView desc = new TextView(this);
        desc.setText(description);

        Button openMapBtn = new Button(this);
        openMapBtn.setText("Open Map");

        Button deleteBtn = new Button(this);
        deleteBtn.setText("Delete");

        openMapBtn.setOnClickListener(v -> {

            String uri =
                    "geo:" + latitude + "," + longitude +
                            "?q=" + latitude + "," + longitude;

            Intent intent =
                    new Intent(Intent.ACTION_VIEW, Uri.parse(uri));

            intent.setPackage("com.google.android.apps.maps");

            startActivity(intent);
        });

        deleteBtn.setOnClickListener(v -> {

            db.deleteFarmLocation(id);

            Toast.makeText(
                    this,
                    "Location Deleted",
                    Toast.LENGTH_SHORT
            ).show();

            loadSavedLocations();
        });

        card.addView(title);
        card.addView(desc);
        card.addView(openMapBtn);
        card.addView(deleteBtn);

        locationsContainer.addView(card);
    }
}