package com.s23010260.agrilink2;

import android.content.SharedPreferences;
import android.database.Cursor;
import android.os.Bundle;
import android.widget.*;

import androidx.appcompat.app.AppCompatActivity;

public class MyPostsActivity extends AppCompatActivity {

    ListView listView;
    DatabaseHelper db;
    int userId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_my_posts);

        listView = findViewById(R.id.myPostList);
        db = new DatabaseHelper(this);

        SharedPreferences sp = getSharedPreferences("UserSession", MODE_PRIVATE);
        String email = sp.getString("email", "");

        userId = db.getUserId(email);

        loadPosts();
    }

    private void loadPosts() {

        Cursor cursor = db.getUserPosts(userId);

        String[] from = {"product_name", "price"};
        int[] to = {android.R.id.text1, android.R.id.text2};

        SimpleCursorAdapter adapter = new SimpleCursorAdapter(
                this,
                android.R.layout.simple_list_item_2,
                cursor,
                from,
                to,
                0
        );

        listView.setAdapter(adapter);

        // 🗑 LONG PRESS DELETE
        listView.setOnItemLongClickListener((parent, view, position, id) -> {

            db.deletePost((int) id);
            loadPosts();

            Toast.makeText(this, "Deleted", Toast.LENGTH_SHORT).show();
            return true;
        });
    }
}