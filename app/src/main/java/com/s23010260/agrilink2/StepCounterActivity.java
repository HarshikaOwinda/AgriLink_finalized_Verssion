package com.s23010260.agrilink2;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Bundle;
import android.os.Handler;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Locale;

public class StepCounterActivity extends AppCompatActivity implements SensorEventListener {

    TextView stepText, distanceText, currentValueText, timerText;
    EditText stepLengthInput;
    Button startBtn, stopBtn, okBtn;

    SensorManager sensorManager;
    Sensor stepSensor;

    int steps = 0;
    boolean isRunning = false;

    double stepLength = 0.78;

    // TIMER
    Handler handler = new Handler();
    int seconds = 0;

    Runnable timerRunnable = new Runnable() {
        @Override
        public void run() {

            if (isRunning) {
                seconds++;

                int hrs = seconds / 3600;
                int mins = (seconds % 3600) / 60;
                int secs = seconds % 60;

                timerText.setText(
                        String.format(Locale.getDefault(),
                                "%02d:%02d:%02d", hrs, mins, secs)
                );

                handler.postDelayed(this, 1000);
            }
        }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_step_counter);

        stepText = findViewById(R.id.stepText);
        distanceText = findViewById(R.id.distanceText);
        currentValueText = findViewById(R.id.currentValueText);
        timerText = findViewById(R.id.timerText);

        stepLengthInput = findViewById(R.id.stepLengthInput);
        startBtn = findViewById(R.id.startBtn);
        stopBtn = findViewById(R.id.stopBtn);
        okBtn = findViewById(R.id.okBtn);

        sensorManager = (SensorManager) getSystemService(Context.SENSOR_SERVICE);
        stepSensor = sensorManager.getDefaultSensor(Sensor.TYPE_STEP_DETECTOR);

        currentValueText.setText("Current value: " + stepLength);

        okBtn.setOnClickListener(v -> {
            String input = stepLengthInput.getText().toString().trim();

            if (!input.isEmpty()) {
                stepLength = Double.parseDouble(input);
                currentValueText.setText("Current value: " + stepLength);
            }
        });

        startBtn.setOnClickListener(v -> {

            steps = 0;
            seconds = 0;
            isRunning = true;

            stepText.setText("0");
            distanceText.setText("0.00 m");
            timerText.setText("00:00:00");

            sensorManager.registerListener(this, stepSensor, SensorManager.SENSOR_DELAY_NORMAL);

            handler.post(timerRunnable);

            Toast.makeText(this, "Tracking Started", Toast.LENGTH_SHORT).show();
        });

        stopBtn.setOnClickListener(v -> {

            isRunning = false;

            sensorManager.unregisterListener(this);

            double distance = steps * stepLength;
            distanceText.setText(String.format("%.2f m", distance));

            Toast.makeText(this, "Tracking Stopped", Toast.LENGTH_SHORT).show();
        });
    }

    @Override
    public void onSensorChanged(SensorEvent event) {
        if (isRunning) {
            steps++;
            stepText.setText(String.valueOf(steps));
        }
    }

    @Override
    public void onAccuracyChanged(Sensor sensor, int accuracy) {}

    @Override
    protected void onPause() {
        super.onPause();
        sensorManager.unregisterListener(this);
        isRunning = false;
    }
}