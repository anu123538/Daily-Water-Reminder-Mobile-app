package com.example.dailywaterreminder;
import android.content.Intent;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.ProgressBar;
import androidx.appcompat.app.AppCompatActivity;

public class Summary extends AppCompatActivity {

    private TextView tvTotal, tvRemaining, tvPercent, tvMessage;
    private Button btnBack;
    private Button btnHealth;

    private ProgressBar progressBar;

    private int totalDrank; // received from Tracker
    private final int dailyGoal = 8; // glasses

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_summary);


        tvTotal = findViewById(R.id.tvTotal);
        tvRemaining = findViewById(R.id.tvRemaining);
        tvPercent = findViewById(R.id.tvPercent);
        tvMessage = findViewById(R.id.tvMessage);
        btnBack = findViewById(R.id.btnBack);
        progressBar = findViewById(R.id.progressBar);
        btnHealth=findViewById(R.id.btnHealth);



        totalDrank = getIntent().getIntExtra("count", 0);


        progressBar.setMax(dailyGoal);
        progressBar.setProgress(totalDrank);


        tvTotal.setText("Total Drank: " + totalDrank + " glasses");
        int remaining = dailyGoal - totalDrank;
        tvRemaining.setText("Remaining: " + remaining + " glasses");
        int percent = (int) ((totalDrank * 100.0f) / dailyGoal);
        tvPercent.setText("Goal Completion: " + percent + "%");


        if (percent == 100) {
            tvMessage.setText("🎉 Congratulations! You reached your goal!");
        } else if (percent >= 50) {
            tvMessage.setText("👍 More than halfway there!");
        } else {
            tvMessage.setText("💧 Keep going, you can do it!");
        }
        btnHealth.setOnClickListener(v -> {
            Intent intent = new Intent(Summary.this, HealthTips.class);
            startActivity(intent);
        });


        btnBack.setOnClickListener(v -> finish());
    }
}
