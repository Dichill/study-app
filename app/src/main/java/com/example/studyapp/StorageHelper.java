package com.example.studyapp;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/**
 * Helper class to manage persistent storage for flashcards and notes
 * using SharedPreferences.
 */
public class StorageHelper {

    private static final String PREF_NAME = "PurrfectStudyData";
    private static final String KEY_FLASHCARDS = "flashcards_array";
    private static final String KEY_NOTES = "notes_array";

    private final SharedPreferences sharedPreferences;

    public StorageHelper(Context context) {
        sharedPreferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
    }

    // -----------------------------------------------------------------
    // FLASHCARD MANAGEMENT
    // -----------------------------------------------------------------

    /**
     * Retrieves all saved flashcards as a JSONArray.
     * @return JSONArray of flashcard objects, or an empty array if none exist or error occurs.
     */
    public JSONArray getFlashcards() {
        String jsonString = sharedPreferences.getString(KEY_FLASHCARDS, "[]");
        try {
            return new JSONArray(jsonString);
        } catch (JSONException e) {
            Log.e("StorageHelper", "Error parsing flashcards JSON: " + e.getMessage());
            return new JSONArray();
        }
    }

    /**
     * Saves a new flashcard to the storage.
     * @param question The question text.
     * @param answer The answer text.
     * @return true if save was successful, false otherwise.
     */
    public boolean saveFlashcard(String question, String answer) {
        try {
            JSONArray flashcards = getFlashcards();
            JSONObject newCard = new JSONObject();
            newCard.put("question", question);
            newCard.put("answer", answer);

            flashcards.put(newCard);

            SharedPreferences.Editor editor = sharedPreferences.edit();
            editor.putString(KEY_FLASHCARDS, flashcards.toString());
            return editor.commit(); // commit returns true on success
        } catch (JSONException e) {
            Log.e("StorageHelper", "Error creating flashcard JSON: " + e.getMessage());
            return false;
        }
    }

    // -----------------------------------------------------------------
    // NOTE MANAGEMENT
    // -----------------------------------------------------------------

    /**
     * Retrieves all saved notes as a JSONArray.
     * @return JSONArray of note objects, or an empty array if none exist or error occurs.
     */
    public JSONArray getNotes() {
        String jsonString = sharedPreferences.getString(KEY_NOTES, "[]");
        try {
            return new JSONArray(jsonString);
        } catch (JSONException e) {
            Log.e("StorageHelper", "Error parsing notes JSON: " + e.getMessage());
            return new JSONArray();
        }
    }

    /**
     * Saves a new note to the storage.
     * @param title The title of the note.
     * @param content The main content of the note.
     * @return true if save was successful, false otherwise.
     */
    public boolean saveNote(String title, String content) {
        try {
            JSONArray notes = getNotes();
            JSONObject newNote = new JSONObject();
            newNote.put("title", title);
            newNote.put("content", content);
            newNote.put("timestamp", System.currentTimeMillis()); // useful for sorting

            notes.put(newNote);

            SharedPreferences.Editor editor = sharedPreferences.edit();
            editor.putString(KEY_NOTES, notes.toString());
            return editor.commit(); // commit returns true on success
        } catch (JSONException e) {
            Log.e("StorageHelper", "Error creating note JSON: " + e.getMessage());
            return false;
        }
    }

    public void saveName(String username) {

    }

    public String getName() {
        return "";
    }


    public boolean updateNote(int noteIndex, String newTitle, String newContent) {
        return false;
    }
}