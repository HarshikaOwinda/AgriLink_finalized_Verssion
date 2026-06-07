package com.s23010260.agrilink2;

import android.content.Intent;
import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class AdminActivity extends AppCompatActivity {

    LinearLayout usersCard, postsCard, tipsCard, logoutCard;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin);

        usersCard = findViewById(R.id.usersCard);
        postsCard = findViewById(R.id.postsCard);
        tipsCard = findViewById(R.id.tipsCard);
        logoutCard = findViewById(R.id.logoutCard);

        // USERS
        usersCard.setOnClickListener(v -> {
            Intent intent = new Intent(
                    AdminActivity.this,
                    AdminUsersActivity.class
            );
            startActivity(intent);
        });

        // POSTS
        postsCard.setOnClickListener(v -> {
            Intent intent = new Intent(
                    AdminActivity.this,
                    AdminPostsActivity.class
            );
            startActivity(intent);
        });

        // CROP TIPS
        tipsCard.setOnClickListener(v -> {
            Intent intent = new Intent(
                    AdminActivity.this,
                    AdminCropTipsActivity.class
            );
            startActivity(intent);
        });

        // LOGOUT
        logoutCard.setOnClickListener(v -> {

            Toast.makeText(
                    this,
                    "Logged Out",
                    Toast.LENGTH_SHORT
            ).show();

            Intent intent = new Intent(
                    AdminActivity.this,
                    LoginActivity.class
            );

            intent.setFlags(
                    Intent.FLAG_ACTIVITY_NEW_TASK |
                            Intent.FLAG_ACTIVITY_CLEAR_TASK
            );

            startActivity(intent);
            finish();
        });
    }
}