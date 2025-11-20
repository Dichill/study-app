package com.example.studyapp;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.appcompat.app.AppCompatActivity;

/**
 * The initial activity shown to the user. It displays the welcome screen
 * (R.layout.activity_splash) for a set duration before navigating to the LoginActivity.
 */
public class WelcomeActivity extends AppCompatActivity {

    // Duration the splash screen will be displayed (2500 milliseconds = 2.5 seconds)
    private static final int SPLASH_DELAY_MS = 2500;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);



        // Use a Handler to delay the execution of the next task
        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            // 1. Create an Intent to navigate to the Login Activity
            Intent intent = new Intent(WelcomeActivity.this, LoginActivity.class);
            startActivity(intent);

            // 2. Finish the splash activity so the user can't press back to it
            finish();
        }, SPLASH_DELAY_MS);
    }
}