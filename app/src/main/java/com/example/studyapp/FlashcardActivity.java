package com.example.studyapp;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/**
 * Activity for reviewing flashcards with a card-flipping animation.
 * It loads cards from SharedPreferences via StorageHelper and allows the user
 * to flip the card and navigate between them.
 */
public class FlashcardActivity extends AppCompatActivity {
    private StorageHelper storage;
    private JSONArray flashcards;
    private int currentCardIndex = 0;
    private boolean isQuestionSide = true;

    private TextView cardQuestion;
    private TextView cardAnswer;
    private TextView cardCountText;
    private Button prevCardBtn;
    private Button nextCardBtn;
    private CardView cardContainer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_flashcard);

        storage = new StorageHelper(this);

        // 1. Link UI components
        cardQuestion = findViewById(R.id.cardQuestion);
        cardAnswer = findViewById(R.id.cardAnswer);
        cardCountText = findViewById(R.id.cardCountText);
        prevCardBtn = findViewById(R.id.prevCardBtn);
        nextCardBtn = findViewById(R.id.nextCardBtn);
        cardContainer = findViewById(R.id.cardContainer);
        Button flipCardBtn = findViewById(R.id.flipCardBtn);

        // 2. Set up listeners for flipping and navigation
        flipCardBtn.setOnClickListener(v -> flipCard());
        cardContainer.setOnClickListener(v -> flipCard()); // Allow tapping the card to flip
        prevCardBtn.setOnClickListener(v -> navigateCard(-1));
        nextCardBtn.setOnClickListener(v -> navigateCard(1));

        // Set the camera distance for a better 3D effect (needed for smooth rotation)
        // This ensures the card doesn't look flat during the flip animation
        float scale = getResources().getDisplayMetrics().density;
        cardContainer.setCameraDistance(8000 * scale);

        // Load the cards and initialize the UI
        loadFlashcards();
    }

    /**
     * Loads all saved flashcards from storage and handles the case where no cards exist.
     */
    private void loadFlashcards() {
        flashcards = storage.getFlashcards();
        if (flashcards.length() == 0) {
            Toast.makeText(this, "No flashcards found! Go to the creator to make some.", Toast.LENGTH_LONG).show();
            // If no cards, hide the card view and buttons, and finish the activity
            cardContainer.setVisibility(View.GONE);
            prevCardBtn.setEnabled(false);
            nextCardBtn.setEnabled(false);
            // Optionally, you could finish() here to return to the dashboard
            return;
        }
        updateCardUI();
    }

    /**
     * Updates the UI with the current flashcard's data, resetting the card to the question side.
     */
    @SuppressLint("StringFormatInvalid")
    private void updateCardUI() {
        try {
            JSONObject currentCard = flashcards.getJSONObject(currentCardIndex);

            // 1. Update text content
            cardQuestion.setText(currentCard.getString("question"));
            cardAnswer.setText(currentCard.getString("answer"));

            // 2. Reset card state to the Question side
            isQuestionSide = true;
            cardQuestion.setVisibility(View.VISIBLE);
            cardAnswer.setVisibility(View.GONE);
            cardQuestion.setRotationY(0); // Ensure the question side is not rotated

            // 3. Update counter and navigation button states
            cardCountText.setText(getString(R.string.card_count_format, currentCardIndex + 1, flashcards.length()));
            prevCardBtn.setEnabled(currentCardIndex > 0);
            nextCardBtn.setEnabled(currentCardIndex < flashcards.length() - 1);

        } catch (JSONException e) {
            Toast.makeText(this, "Error loading card data.", Toast.LENGTH_SHORT).show();
        }
    }

    /**
     * Implements the core card-flipping animation using ViewPropertyAnimator.
     * The flip is split into two halves for a smooth 3D effect.
     */
    private void flipCard() {
        // Determine which side is currently visible and which is hidden
        View visibleView = isQuestionSide ? cardQuestion : cardAnswer;
        View invisibleView = isQuestionSide ? cardAnswer : cardQuestion;

        // Animation 1: Rotate the visible side out (0 to 90 degrees)
        visibleView.animate()
                .rotationY(90)
                .alpha(0) // Fade out during the turn
                .setDuration(250)
                .withEndAction(() -> {
                    // Once rotated 90 degrees (invisible), swap visibility
                    visibleView.setVisibility(View.GONE);
                    invisibleView.setVisibility(View.VISIBLE);

                    // Animation 2: Rotate the new side in (from -90 to 0 degrees)
                    invisibleView.setRotationY(-90);
                    invisibleView.animate()
                            .rotationY(0)
                            .alpha(1) // Fade back in
                            .setDuration(250)
                            .start();

                    // Toggle the state flag
                    isQuestionSide = !isQuestionSide;
                })
                .start();
    }

    /**
     * Navigates to the next or previous card, provided it's a valid index.
     * @param direction -1 for previous, 1 for next.
     */
    private void navigateCard(int direction) {
        int newIndex = currentCardIndex + direction;

        // Check bounds before navigating
        if (newIndex >= 0 && newIndex < flashcards.length()) {
            currentCardIndex = newIndex;
            updateCardUI();
        }
    }
}