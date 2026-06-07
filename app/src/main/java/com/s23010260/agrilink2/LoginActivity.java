package com.s23010260.agrilink2;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.content.SharedPreferences;

import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    EditText email, password;
    Button loginBtn;
    TextView signupLink;

    DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        email = findViewById(R.id.login_email);
        password = findViewById(R.id.login_password);
        loginBtn = findViewById(R.id.login_button);
        signupLink = findViewById(R.id.signup_redirect);

        db = new DatabaseHelper(this);

        loginBtn.setOnClickListener(v -> {

            String em = email.getText().toString();
            String pw = password.getText().toString();

            if (db.checkLogin(em, pw)) {

                //  SAVE USER SESSION HERE
                SharedPreferences sp = getSharedPreferences("UserSession", MODE_PRIVATE);
                SharedPreferences.Editor editor = sp.edit();
                editor.putString("email", em);
                editor.apply();

                String role = db.getUserRole(em);

                Toast.makeText(this, "Login Success: " + role, Toast.LENGTH_SHORT).show();

                // ROLE BASED NAVIGATION
                if (role.equals("Farmer")) {
                    startActivity(new Intent(this, FarmerDashboardActivity.class));
                } else if (role.equals("Buyer")) {
                    startActivity(new Intent(this, BuyerDashboardActivity.class));
                } else {
                    startActivity(new Intent(this, AdminActivity.class));
                }

                finish();

            } else {
                Toast.makeText(this, "Invalid Login", Toast.LENGTH_SHORT).show();
            }
        });

        signupLink.setOnClickListener(v ->
                startActivity(new Intent(this, SignupActivity.class)));
    }
}
