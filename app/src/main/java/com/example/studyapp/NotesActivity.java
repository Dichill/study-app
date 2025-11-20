package com.example.studyapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

/**
 * Activity for creating and saving personal study notes.
 * Assumes the layout is named R.layout.activity_notes.
 */
public class NotesActivity extends AppCompatActivity {
    private EditText noteTitleInput;
    private EditText noteContentInput;
    private StorageHelper storage;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_notes);


        // Initialize storage helper
        storage = new StorageHelper(this);

        // 1. Link UI components
        noteTitleInput = findViewById(R.id.noteTitleInput);
        noteContentInput = findViewById(R.id.noteContentInput);
        Button saveNoteBtn = findViewById(R.id.saveNoteBtn);

        // 2. Set the click listener for the save button
        saveNoteBtn.setOnClickListener(v -> saveNote());
    }

    /**
     * Validates the input fields and saves the note data to persistent storage.
     */
    private void saveNote() {
        String title = noteTitleInput.getText().toString().trim();
        String content = noteContentInput.getText().toString().trim();

        // --- Step 1: Input Validation ---
        // Require at least the main content to be present
        if (content.isEmpty()) {
            noteContentInput.setError("Notes shouldn't be empty, meow!");
            Toast.makeText(this, "Please enter content for your note.", Toast.LENGTH_SHORT).show();
            return;
        }

        // If title is empty, use a placeholder
        if (title.isEmpty()) {
            title = "Untitled Note";
        }

        // --- Step 2: Saving the data ---
        boolean success = storage.saveNote(title, content);

        // --- Step 3: Feedback to the user ---
        if (success) {
            Toast.makeText(this, "Note saved! You're so productive! 😻", Toast.LENGTH_LONG).show();
            // Clear inputs for the user to quickly create another note
            noteTitleInput.setText("");
            noteContentInput.setText("");
            noteTitleInput.requestFocus();
        } else {
            Toast.makeText(this, "Save failure! Check if your StorageHelper is working correctly.", Toast.LENGTH_LONG).show();
        }
    }
}