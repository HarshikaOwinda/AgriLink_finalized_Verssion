package com.s23010260.agrilink2;

import android.database.Cursor;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class AdminCropTipsActivity extends AppCompatActivity {

    EditText tipTitle, tipDescription;
    Button btnSaveTip;
    RecyclerView tipsRecycler;

    DatabaseHelper db;

    ArrayList<CropTip> cropTipList;
    CropTipAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_crop_tips);

        tipTitle = findViewById(R.id.tipTitle);
        tipDescription = findViewById(R.id.tipDescription);
        btnSaveTip = findViewById(R.id.btnSaveTip);
        tipsRecycler = findViewById(R.id.tipsRecycler);

        db = new DatabaseHelper(this);

        cropTipList = new ArrayList<>();

        tipsRecycler.setLayoutManager(
                new LinearLayoutManager(this)
        );

        loadCropTips();

        btnSaveTip.setOnClickListener(v -> {

            String title = tipTitle.getText().toString().trim();
            String description = tipDescription.getText().toString().trim();

            if (title.isEmpty() || description.isEmpty()) {
                Toast.makeText(
                        this,
                        "Fill all fields",
                        Toast.LENGTH_SHORT
                ).show();
                return;
            }

            long result = db.insertCropTip(
                    title,
                    description
            );

            if (result != -1) {

                Toast.makeText(
                        this,
                        "Crop Tip Added",
                        Toast.LENGTH_SHORT
                ).show();

                tipTitle.setText("");
                tipDescription.setText("");

                loadCropTips();

            } else {

                Toast.makeText(
                        this,
                        "Failed",
                        Toast.LENGTH_SHORT
                ).show();
            }
        });
    }

    private void loadCropTips() {

        cropTipList.clear();

        Cursor cursor = db.getAllCropTips();

        if (cursor != null && cursor.moveToFirst()) {

            do {

                int id = cursor.getInt(
                        cursor.getColumnIndexOrThrow("id")
                );

                String title = cursor.getString(
                        cursor.getColumnIndexOrThrow("title")
                );

                String description = cursor.getString(
                        cursor.getColumnIndexOrThrow("description")
                );

                cropTipList.add(
                        new CropTip(
                                id,
                                title,
                                description
                        )
                );

            } while (cursor.moveToNext());

            cursor.close();
        }

        adapter = new CropTipAdapter(
                this,
                cropTipList
        );

        tipsRecycler.setAdapter(adapter);
    }
}