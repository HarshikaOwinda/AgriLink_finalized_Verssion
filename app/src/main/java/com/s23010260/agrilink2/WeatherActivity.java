package com.s23010260.agrilink2;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.AsyncTask;
import android.os.Bundle;
import android.view.animation.RotateAnimation;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class WeatherActivity extends AppCompatActivity
        implements SensorEventListener {

    TextView cityText, tempText, weatherText;
    TextView directionText, degreeText;

    ImageView backBtn, compassImage;

    String API_KEY = "API_KEY";

    SensorManager sensorManager;
    Sensor rotationSensor;

    float currentDegree = 0f;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_weather);

        // WEATHER UI
        cityText = findViewById(R.id.cityText);
        tempText = findViewById(R.id.tempText);
        weatherText = findViewById(R.id.weatherText);

        // COMPASS UI
        directionText = findViewById(R.id.directionText);
        degreeText = findViewById(R.id.degreeText);
        compassImage = findViewById(R.id.compassImage);

        // BACK BUTTON
        backBtn = findViewById(R.id.backBtn);

        backBtn.setOnClickListener(v -> finish());

        // LOAD WEATHER
        new GetWeather().execute();

        // SENSOR
        sensorManager =
                (SensorManager) getSystemService(Context.SENSOR_SERVICE);

        if (sensorManager != null) {
            rotationSensor =
                    sensorManager.getDefaultSensor(
                            Sensor.TYPE_ROTATION_VECTOR
                    );
        }
    }

    @Override
    protected void onResume() {
        super.onResume();

        if (rotationSensor != null) {
            sensorManager.registerListener(
                    this,
                    rotationSensor,
                    SensorManager.SENSOR_DELAY_GAME
            );
        }
    }

    @Override
    protected void onPause() {
        super.onPause();

        if (sensorManager != null) {
            sensorManager.unregisterListener(this);
        }
    }

    @Override
    public void onSensorChanged(SensorEvent event) {

        if (event.sensor.getType()
                == Sensor.TYPE_ROTATION_VECTOR) {

            float[] rotationMatrix = new float[9];

            SensorManager.getRotationMatrixFromVector(
                    rotationMatrix,
                    event.values
            );

            float[] orientation = new float[3];

            SensorManager.getOrientation(
                    rotationMatrix,
                    orientation
            );

            float degree =
                    (float) Math.toDegrees(
                            orientation[0]
                    );

            degree = (degree + 360) % 360;

            // SMOOTH COMPASS ROTATION
            RotateAnimation rotateAnimation =
                    new RotateAnimation(
                            currentDegree,
                            -degree,
                            RotateAnimation.RELATIVE_TO_SELF,
                            0.5f,
                            RotateAnimation.RELATIVE_TO_SELF,
                            0.5f
                    );

            rotateAnimation.setDuration(250);
            rotateAnimation.setFillAfter(true);

            compassImage.startAnimation(
                    rotateAnimation
            );

            currentDegree = -degree;

            // UPDATE TEXT
            directionText.setText(
                    getDirection(degree)
            );

            degreeText.setText(
                    ((int) degree) + "°"
            );
        }
    }

    @Override
    public void onAccuracyChanged(
            Sensor sensor,
            int accuracy
    ) {
    }

    private String getDirection(float degree) {

        if (degree >= 337.5 || degree < 22.5)
            return "North";

        if (degree < 67.5)
            return "North-East";

        if (degree < 112.5)
            return "East";

        if (degree < 157.5)
            return "South-East";

        if (degree < 202.5)
            return "South";

        if (degree < 247.5)
            return "South-West";

        if (degree < 292.5)
            return "West";

        return "North-West";
    }

    class GetWeather
            extends AsyncTask<Void, Void, String> {

        @Override
        protected String doInBackground(
                Void... voids
        ) {

            try {

                URL url = new URL(
                        "https://api.openweathermap.org/data/2.5/weather?q=Colombo&appid="
                                + API_KEY
                                + "&units=metric"
                );

                HttpURLConnection conn =
                        (HttpURLConnection)
                                url.openConnection();

                BufferedReader reader =
                        new BufferedReader(
                                new InputStreamReader(
                                        conn.getInputStream()
                                )
                        );

                StringBuilder result =
                        new StringBuilder();

                String line;

                while ((line =
                        reader.readLine()) != null) {

                    result.append(line);
                }

                reader.close();

                return result.toString();

            } catch (Exception e) {
                return null;
            }
        }

        @Override
        protected void onPostExecute(
                String s
        ) {

            try {

                if (s == null) {

                    weatherText.setText(
                            "Weather unavailable"
                    );

                    return;
                }

                JSONObject json =
                        new JSONObject(s);

                String city =
                        json.getString("name");

                double temp =
                        json.getJSONObject("main")
                                .getDouble("temp");

                String weather =
                        json.getJSONArray("weather")
                                .getJSONObject(0)
                                .getString("main");

                cityText.setText(city);

                tempText.setText(
                        temp + "°C"
                );

                weatherText.setText(
                        weather
                );

            } catch (Exception e) {

                weatherText.setText(
                        "Error loading weather"
                );
            }
        }
    }
}