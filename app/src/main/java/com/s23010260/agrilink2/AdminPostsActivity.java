package com.s23010260.agrilink2;

import android.database.Cursor;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class AdminPostsActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    ArrayList<Product> postList;
    AdminPostAdapter adapter;
    DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_posts);

        recyclerView = findViewById(R.id.adminPostsRecycler);

        db = new DatabaseHelper(this);
        postList = new ArrayList<>();

        loadPosts();

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        adapter = new AdminPostAdapter(this, postList);
        recyclerView.setAdapter(adapter);
    }

    private void loadPosts() {

        Cursor cursor = db.getAllPosts();

        if (cursor != null && cursor.moveToFirst()) {

            do {
                int id = cursor.getInt(cursor.getColumnIndexOrThrow("id"));
                String name = cursor.getString(cursor.getColumnIndexOrThrow("product_name"));
                double price = cursor.getDouble(cursor.getColumnIndexOrThrow("price"));
                String address = cursor.getString(cursor.getColumnIndexOrThrow("address"));
                String phone = cursor.getString(cursor.getColumnIndexOrThrow("phone"));
                String image = cursor.getString(cursor.getColumnIndexOrThrow("image"));

                postList.add(new Product(id, name, price, address, phone, image));

            } while (cursor.moveToNext());
        }

        if (cursor != null) cursor.close();
    }
}