package com.s23010260.agrilink2;

import android.content.res.ColorStateList;
import android.hardware.camera2.CameraManager;
import android.os.Bundle;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class FlashlightActivity extends AppCompatActivity {

    private CameraManager cameraManager;
    private String cameraId;

    private boolean isFlashOn = false;

    TextView statusText, titleText;
    Button toggleBtn;
    FrameLayout backBtn;
    ImageView lightIcon;
    android.widget.LinearLayout torchCard;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_flashlight);

        // UI
        statusText = findViewById(R.id.statusText);
        toggleBtn = findViewById(R.id.toggleBtn);
        backBtn = findViewById(R.id.backBtn);
        lightIcon = findViewById(R.id.lightIcon);
        torchCard = findViewById(R.id.torchCard);

        // BACK BUTTON
        backBtn.setOnClickListener(v -> finish());

        // CAMERA MANAGER
        try {
            cameraManager = (CameraManager) getSystemService(CAMERA_SERVICE);
            cameraId = cameraManager.getCameraIdList()[0];

        } catch (Exception e) {
            Toast.makeText(this,
                    "Flashlight not available",
                    Toast.LENGTH_SHORT).show();
        }

        // TOGGLE BUTTON
        toggleBtn.setOnClickListener(v -> toggleFlashlight());
    }

    private void toggleFlashlight() {

        try {

            if (!isFlashOn) {

                cameraManager.setTorchMode(cameraId, true);

                // TEXT
                statusText.setText("TORCH ON");
                toggleBtn.setText("TURN OFF");

                // BUTTON COLOR (RED)
                toggleBtn.setBackgroundTintList(
                        ColorStateList.valueOf(0xFFF44336)
                );

                // CARD BRIGHT
                torchCard.setAlpha(1.0f);

                // ICON ON
                lightIcon.setImageResource(android.R.drawable.ic_lock_idle_charging);

                isFlashOn = true;

            } else {

                cameraManager.setTorchMode(cameraId, false);

                // TEXT
                statusText.setText("TORCH OFF");
                toggleBtn.setText("TURN ON");

                // BUTTON COLOR (ORANGE)
                toggleBtn.setBackgroundTintList(
                        ColorStateList.valueOf(0xFFFF9800)
                );

                // CARD DIM
                torchCard.setAlpha(0.7f);

                // ICON OFF
                lightIcon.setImageResource(android.R.drawable.ic_lock_power_off);

                isFlashOn = false;
            }

        } catch (Exception e) {

            Toast.makeText(this,
                    "Unable to control flashlight",
                    Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    protected void onDestroy() {

        super.onDestroy();

        try {
            if (isFlashOn) {
                cameraManager.setTorchMode(cameraId, false);
            }
        } catch (Exception ignored) {}
    }
}