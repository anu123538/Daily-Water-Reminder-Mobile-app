package com.example.dailywaterreminder;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class Tracker extends AppCompatActivity {

    private TextView tvCounter;
    private Button btnDrink, btnReset, btnSummary, btnBack;
    private ImageView waterImage;

    private int count = 0;              // Number of glasses drank
    private final int goal = 8;         // Daily goal

    private static final String PREFS_NAME = "WaterPrefs";
    private static final String COUNT_KEY = "WaterCount";

    // Placeholder image array to avoid compile errors
    private int[] waterImages;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tracker);

        // Link views
        tvCounter = findViewById(R.id.tvCounter);
        btnDrink = findViewById(R.id.btnDrink);
        btnReset = findViewById(R.id.btnReset);
        btnSummary = findViewById(R.id.btnSummary);
        btnBack = findViewById(R.id.btnBack);
        waterImage = findViewById(R.id.images);

        // TEMPORARY: Use the same placeholder image for all 9 steps
        waterImages = new int[]{
                R.drawable.images, // make sure images.png exists in drawable
                R.drawable.images,
                R.drawable.images,
                R.drawable.images,
                R.drawable.images,
                R.drawable.images,
                R.drawable.images,
                R.drawable.images,
                R.drawable.images
        };

        // Load saved count
        SharedPreferences prefs = getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        count = prefs.getInt(COUNT_KEY, 0);

        // Initialize counter and image
        updateCounterAndImage();

        // Drink button
        btnDrink.setOnClickListener(v -> {
            if (count < goal) {
                count++;
                updateCounterAndImage();
                saveCount();
            }
            if (count == goal) showGoalReachedDialog();
        });

        // Reset button
        btnReset.setOnClickListener(v -> {
            count = 0;
            updateCounterAndImage();
            saveCount();
        });

        // Summary button
        btnSummary.setOnClickListener(v -> {
            Intent intent = new Intent(Tracker.this, Summary.class);
            intent.putExtra("count", count);  // pass current glasses drank
            startActivity(intent);
        });

        // Back button
        btnBack.setOnClickListener(v -> finish());
    }

    // Update counter and corresponding water image
    private void updateCounterAndImage() {
        tvCounter.setText("Water Drank: " + count + " / " + goal + " glasses");

        // Safe, fast image loading from placeholder array
        if (count >= 0 && count < waterImages.length) {
            waterImage.setImageResource(waterImages[count]);
        }

        waterImage.animate().alpha(1f).setDuration(150).start();
    }

    // Show dialog when goal is reached
    private void showGoalReachedDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("🎉 Goal Achieved! 🎉")
                .setMessage("You drank " + goal + " glasses of water today!\nKeep it up! 💧")
                .setPositiveButton("OK", (dialog, which) -> dialog.dismiss())
                .setCancelable(false);

        AlertDialog dialog = builder.create();

        // Increase text size for better readability
        dialog.setOnShowListener(d -> {
            TextView messageView = dialog.findViewById(android.R.id.message);
            if (messageView != null) messageView.setTextSize(20);

            Button button = dialog.getButton(AlertDialog.BUTTON_POSITIVE);
            if (button != null) button.setTextSize(18);
        });

        dialog.show();
    }

    // Save current count in SharedPreferences
    private void saveCount() {
        SharedPreferences.Editor editor =
                getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE).edit();
        editor.putInt(COUNT_KEY, count);
        editor.apply();
    }
}
