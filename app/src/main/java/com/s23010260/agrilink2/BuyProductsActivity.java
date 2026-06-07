package com.s23010260.agrilink2;

import android.database.Cursor;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class BuyProductsActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    EditText searchBar;

    DatabaseHelper db;
    ArrayList<Product> productList;
    ProductAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_buy_products);

        recyclerView = findViewById(R.id.recyclerProducts);
        searchBar = findViewById(R.id.searchBar);

        db = new DatabaseHelper(this);
        productList = new ArrayList<>();

        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        loadProducts();

        adapter = new ProductAdapter(this, productList);
        recyclerView.setAdapter(adapter);

        searchBar.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void onTextChanged(CharSequence s, int start, int before, int count) {
                adapter.filter(s.toString());
            }
            @Override public void afterTextChanged(Editable s) {}
        });
    }

    private void loadProducts() {

        Cursor cursor = db.getAllPosts();

        if (cursor != null && cursor.moveToFirst()) {

            do {

                int id = cursor.getInt(cursor.getColumnIndexOrThrow("id"));
                String name = cursor.getString(cursor.getColumnIndexOrThrow("product_name"));
                double price = cursor.getDouble(cursor.getColumnIndexOrThrow("price"));
                String location = cursor.getString(cursor.getColumnIndexOrThrow("address"));
                String phone = cursor.getString(cursor.getColumnIndexOrThrow("phone"));

                // SAFE IMAGE LOAD
                String image = "";
                int imgIndex = cursor.getColumnIndex("image");

                if (imgIndex != -1 && !cursor.isNull(imgIndex)) {
                    image = cursor.getString(imgIndex);
                }

                productList.add(new Product(id, name, price, location, phone, image));

            } while (cursor.moveToNext());
        }

        if (cursor != null) cursor.close();
    }
}