package com.s23010260.agrilink2;

import android.content.Intent;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class SignupActivity extends AppCompatActivity {

    EditText email, password;
    Spinner roleSpinner;
    Button signupBtn;

    DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_signup);

        email = findViewById(R.id.usernameInput);
        password = findViewById(R.id.passwordInput);
        roleSpinner = findViewById(R.id.roleSpinner);
        signupBtn = findViewById(R.id.signupBtn);

        db = new DatabaseHelper(this);

        String[] roles = {"Farmer", "Buyer"};

        ArrayAdapter<String> adapter =
                new ArrayAdapter<>(this,
                        android.R.layout.simple_spinner_dropdown_item,
                        roles);

        roleSpinner.setAdapter(adapter);

        signupBtn.setOnClickListener(v -> {

            String em = email.getText().toString();
            String pw = password.getText().toString();
            String role = roleSpinner.getSelectedItem().toString();

            if (em.isEmpty() || pw.isEmpty()) {
                Toast.makeText(this, "Fill all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            boolean ok = db.registerUser(em, pw, role);

            if (ok) {
                Toast.makeText(this, "Account Created", Toast.LENGTH_SHORT).show();
                startActivity(new Intent(this, LoginActivity.class));
                finish();
            } else {
                Toast.makeText(this, "Signup Failed", Toast.LENGTH_SHORT).show();
            }
        });
    }
}