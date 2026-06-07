package com.s23010260.agrilink2;

import android.database.Cursor;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class AdminUsersActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    ArrayList<User> userList;
    UserAdapter adapter;
    DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_users);

        recyclerView = findViewById(R.id.usersRecycler);

        db = new DatabaseHelper(this);
        userList = new ArrayList<>();

        loadUsers();

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        adapter = new UserAdapter(this, userList);
        recyclerView.setAdapter(adapter);
    }

    private void loadUsers() {

        Cursor cursor = db.getAllUsers();

        if (cursor != null && cursor.moveToFirst()) {

            do {
                int id = cursor.getInt(cursor.getColumnIndexOrThrow("id"));
                String email = cursor.getString(cursor.getColumnIndexOrThrow("email"));
                String role = cursor.getString(cursor.getColumnIndexOrThrow("role"));


                userList.add(new User(id, email, role));

            } while (cursor.moveToNext());
        }

        if (cursor != null) cursor.close();
    }
}