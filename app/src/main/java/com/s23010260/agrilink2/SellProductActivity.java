package com.s23010260.agrilink2;

import android.Manifest;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.location.Location;
import android.location.LocationManager;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;

public class SellProductActivity extends AppCompatActivity {

    EditText name, qty, price, address, phoneNumber;

    Button submitBtn, btnLocation, btnImage;

    DatabaseHelper db;

    int userId;
    double lat = 0.0, lng = 0.0;

    Uri imageUri = null;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sell_product);

        // UI
        name = findViewById(R.id.productName);
        qty = findViewById(R.id.quantity);
        price = findViewById(R.id.price);
        address = findViewById(R.id.address);
        phoneNumber = findViewById(R.id.phoneNumber);

        submitBtn = findViewById(R.id.btnSubmit);
        btnLocation = findViewById(R.id.btnLocation);
        btnImage = findViewById(R.id.btnImage);

        db = new DatabaseHelper(this);

        // GET USER
        SharedPreferences sp = getSharedPreferences("UserSession", MODE_PRIVATE);
        String email = sp.getString("email", "");
        userId = db.getUserId(email);

        // ================= LOCATION =================
        btnLocation.setOnClickListener(v -> {

            if (ActivityCompat.checkSelfPermission(
                    this,
                    Manifest.permission.ACCESS_FINE_LOCATION)
                    != PackageManager.PERMISSION_GRANTED) {

                ActivityCompat.requestPermissions(
                        this,
                        new String[]{Manifest.permission.ACCESS_FINE_LOCATION},
                        1
                );
                return;
            }

            LocationManager lm = (LocationManager) getSystemService(LOCATION_SERVICE);
            Location location = null;

            if (lm != null) {
                location = lm.getLastKnownLocation(LocationManager.GPS_PROVIDER);
            }

            if (location != null) {
                lat = location.getLatitude();
                lng = location.getLongitude();

                address.setText(lat + ", " + lng);

                Toast.makeText(this, "Location captured", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Unable to get location", Toast.LENGTH_SHORT).show();
            }
        });

        // ================= IMAGE =================
        btnImage.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_PICK);
            intent.setType("image/*");
            startActivityForResult(intent, 1);
        });

        // ================= SUBMIT =================
        submitBtn.setOnClickListener(v -> {

            String n = name.getText().toString().trim();
            String qtyStr = qty.getText().toString().trim();
            String priceStr = price.getText().toString().trim();
            String addr = address.getText().toString().trim();
            String phone = phoneNumber.getText().toString().trim();

            if (n.isEmpty() || qtyStr.isEmpty() || priceStr.isEmpty()
                    || addr.isEmpty() || phone.isEmpty()) {

                Toast.makeText(this, "Fill all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            int q;
            double p;

            try {
                q = Integer.parseInt(qtyStr);
                p = Double.parseDouble(priceStr);
            } catch (Exception e) {
                Toast.makeText(this, "Invalid number format", Toast.LENGTH_SHORT).show();
                return;
            }

            String imagePath = (imageUri != null) ? imageUri.toString() : "";

            // INSERT CALL
            long result = db.insertPost(
                    userId,
                    n,
                    q,
                    p,
                    addr,
                    phone,
                    lat,
                    lng,
                    imagePath,
                    "PUBLISHED"
            );

            if (result != -1) {
                Toast.makeText(this, "Posted Successfully", Toast.LENGTH_SHORT).show();
                finish();
            } else {
                Toast.makeText(this, "Error saving post", Toast.LENGTH_SHORT).show();
            }
        });
    }

    // ================= IMAGE RESULT =================
    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == 1 && resultCode == RESULT_OK && data != null) {
            imageUri = data.getData();
            Toast.makeText(this, "Image selected", Toast.LENGTH_SHORT).show();
        }
    }
}