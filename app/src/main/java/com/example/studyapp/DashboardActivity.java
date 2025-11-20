package com.example.studyapp; // Replace with your actual package name

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

/**
 * MainActivity now acts as the main menu/entry point for the application.
 * It handles clicks on the Flashcard and Notes buttons.
 */
public class DashboardActivity extends AppCompatActivity {

    // 1. UI Elements
    private TextView welcomeTxt;
    private Button flashcardBtn;
    private Button notesBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Assuming your new XML is the primary layout (e.g., activity_main.xml)
        setContentView(R.layout.activity_dashboard);

        findViews();
        setupListeners();
    }

    /**
     * Finds and assigns all UI elements using their IDs from the XML.
     */
    private void findViews() {
        // Welcome text, mainly for reference, doesn't need click listeners
        welcomeTxt = findViewById(R.id.welcomeTxt);
        flashcardBtn = findViewById(R.id.flashcardBtn);
        notesBtn = findViewById(R.id.notesBtn);
    }

    /**
     * Sets up click listeners for the navigation buttons.
     */
    private void setupListeners() {
        // Handler for the Flashcards button
        flashcardBtn.setOnClickListener(v -> {
            // In a real application, you would launch the flashcard activity here:
            Intent intent = new Intent(DashboardActivity.this, FlashcardActivity.class);
            startActivity(intent);
            Toast.makeText(this, "Starting Purr-fect Flashcard section...", Toast.LENGTH_SHORT).show();
        });

        // Handler for the Notes button
        notesBtn.setOnClickListener(v -> {
            // In a real application, you would launch the notes/editor activity here:
            Intent intent = new Intent(DashboardActivity.this, NotesActivity.class);
            startActivity(intent);
            Toast.makeText(this, "Starting Paw-cos Notes section...", Toast.LENGTH_SHORT).show();
        });
    }

    // All previous flashcard-related methods and data structures have been removed
    // to reflect the new main menu functionality.

}