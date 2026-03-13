package com.example.quicktow.activities;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RatingBar;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.quicktow.DatabaseHelper;
import com.example.quicktow.R;

public class RatingActivity extends AppCompatActivity {

    private RatingBar ratingBar;
    private EditText feedbackCommentsEditText;
    private Button submitFeedbackButton;
    private DatabaseHelper dbHelper;
    private String providerId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_rating);

        dbHelper = new DatabaseHelper(this);

        ratingBar = findViewById(R.id.rating_bar);
        feedbackCommentsEditText = findViewById(R.id.feedback_comments);
        submitFeedbackButton = findViewById(R.id.submit_feedback_button);

        providerId = getIntent().getStringExtra("providerId");
        if (providerId == null) {
            Toast.makeText(this, "Provider ID not found.", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        submitFeedbackButton.setOnClickListener(v -> submitFeedback());
    }

    private void submitFeedback() {
        float rating = ratingBar.getRating();
        String feedback = feedbackCommentsEditText.getText().toString().trim();

        if (rating == 0) {
            Toast.makeText(this, "Please provide a rating.", Toast.LENGTH_SHORT).show();
            return;
        }

        long id = dbHelper.addRating(providerId, rating, feedback);

        if (id != -1) {
            Toast.makeText(RatingActivity.this, "Feedback submitted successfully.", Toast.LENGTH_SHORT).show();
            finish();
        } else {
            Toast.makeText(RatingActivity.this, "Failed to submit feedback.", Toast.LENGTH_SHORT).show();
        }
    }
}
