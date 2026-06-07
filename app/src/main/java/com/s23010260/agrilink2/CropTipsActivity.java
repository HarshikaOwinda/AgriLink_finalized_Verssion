package com.s23010260.agrilink2;

import android.database.Cursor;
import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class CropTipsActivity extends AppCompatActivity {

    DatabaseHelper db;
    LinearLayout adminTipsContainer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_crop_tips);

        db = new DatabaseHelper(this);

        adminTipsContainer =
                findViewById(R.id.adminTipsContainer);

        loadAdminTips();
    }

    private void loadAdminTips() {

        Cursor cursor = db.getAllCropTips();

        if (cursor != null && cursor.moveToFirst()) {

            do {

                String title = cursor.getString(
                        cursor.getColumnIndexOrThrow("title"));

                String description = cursor.getString(
                        cursor.getColumnIndexOrThrow("description"));

                LinearLayout card = new LinearLayout(this);
                card.setOrientation(LinearLayout.VERTICAL);
                card.setPadding(30, 30, 30, 30);
                card.setBackgroundResource(R.drawable.card_bg);

                LinearLayout.LayoutParams params =
                        new LinearLayout.LayoutParams(
                                LinearLayout.LayoutParams.MATCH_PARENT,
                                LinearLayout.LayoutParams.WRAP_CONTENT);

                params.setMargins(0, 0, 0, 20);

                card.setLayoutParams(params);

                TextView titleView = new TextView(this);
                titleView.setText("🌿 " + title);
                titleView.setTextSize(22);
                titleView.setTextColor(
                        getResources().getColor(android.R.color.black));

                TextView descView = new TextView(this);
                descView.setText(description);
                descView.setTextSize(16);

                card.addView(titleView);
                card.addView(descView);

                adminTipsContainer.addView(card);

            } while (cursor.moveToNext());
        }

        if (cursor != null)
            cursor.close();
    }
}