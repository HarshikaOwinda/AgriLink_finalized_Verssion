package com.s23010260.agrilink2;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ProductDetailActivity extends AppCompatActivity {

    ImageView image, backBtn;
    TextView name, price, location, phone;
    Button buyBtn;

    String productName;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_product_detail);

        image = findViewById(R.id.detailImage);
        name = findViewById(R.id.detailName);
        price = findViewById(R.id.detailPrice);
        location = findViewById(R.id.detailLocation);
        phone = findViewById(R.id.detailPhone);
        backBtn = findViewById(R.id.backBtn);
        buyBtn = findViewById(R.id.buyBtn);

        Intent intent = getIntent();

        productName = intent.getStringExtra("name");
        String p = intent.getStringExtra("price");
        String l = intent.getStringExtra("location");
        String img = intent.getStringExtra("image");
        String phoneNumber = intent.getStringExtra("phone");

        name.setText(productName);
        price.setText(p);
        location.setText(l);

        // PHONE DISPLAY
        if (phoneNumber != null && !phoneNumber.isEmpty()) {
            phone.setText("Call: " + phoneNumber);
        } else {
            phone.setText("Phone not available");
        }

        // IMAGE
        if (img != null && !img.isEmpty()) {
            image.setImageURI(Uri.parse(img));
        } else {
            image.setImageResource(R.drawable.logo);
        }

        // BACK
        backBtn.setOnClickListener(v -> finish());

        // BUY = CALL FARMER (NOT ORDER)
        buyBtn.setOnClickListener(v -> {

            if (phoneNumber == null || phoneNumber.isEmpty()) return;

            Intent callIntent = new Intent(Intent.ACTION_DIAL);
            callIntent.setData(Uri.parse("tel:" + phoneNumber));
            startActivity(callIntent);
        });
    }
}