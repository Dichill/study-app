package com.example.studyapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {
    private EditText usernameInput;
    private EditText passwordInput;
    private StorageHelper storage;

    // Hardcoded credentials for simulation
    private static final String VALID_USERNAME = "Catlover";
    private static final String VALID_PASSWORD = "12345678";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Assumes your XML is saved as R.layout.activity_login
        setContentView(R.layout.activity_login);

        storage = new StorageHelper(this);

        // Check if user is already logged in (optional check)
        if (!storage.getName().isEmpty()) {
            // Already logged in, go straight to dashboard
            startActivity(new Intent(this, DashboardActivity.class));
            finish();
            return;
        }

        // 1. Link the UI components using the IDs from your XML
        usernameInput = findViewById(R.id.usernameInput);
        passwordInput = findViewById(R.id.passwordInput);
        Button loginBtn = findViewById(R.id.loginBtn);

        // 2. Set the click listener with validation and authentication logic
        loginBtn.setOnClickListener(v -> {
            attemptLogin();
        });
    }

    private void attemptLogin() {
        String username = usernameInput.getText().toString().trim();
        String password = passwordInput.getText().toString().trim();

        // --- Step 1: Input Validation ---
        if (username.isEmpty()) {
            usernameInput.setError("A purr-fect username is needed!");
            Toast.makeText(this, "Please enter your username.", Toast.LENGTH_SHORT).show();
            return;
        }
        if (password.isEmpty()) {
            passwordInput.setError("Password required!");
            Toast.makeText(this, "Please enter your password.", Toast.LENGTH_SHORT).show();
            return;
        }

        // --- Step 2: Simulated Authentication ---
        if (username.equals(VALID_USERNAME) && password.equals(VALID_PASSWORD)) {
            // Success
            storage.saveName(username); // Save the username/session
            Toast.makeText(this, "Login successful! Welcome, " + username + "!", Toast.LENGTH_LONG).show();

            // Navigate to the dashboard
            startActivity(new Intent(this, DashboardActivity.class));
            finish();
        } else {
            // Failure
            Toast.makeText(this, "Meow-ssing credentials! Please check your username and password.", Toast.LENGTH_LONG).show();
            passwordInput.setText(""); // Clear password field on failure
        }
    }
}