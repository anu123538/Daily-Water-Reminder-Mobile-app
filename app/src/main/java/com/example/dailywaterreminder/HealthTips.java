package com.example.dailywaterreminder;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class HealthTips extends AppCompatActivity {

    private Button btnBack, btnTrack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_health_tips);

        btnBack = findViewById(R.id.btnBack);
        btnTrack = findViewById(R.id.btnTrack);

        // New recommended back behaviour (fix deprecated API)
        btnBack.setOnClickListener(v ->
                getOnBackPressedDispatcher().onBackPressed()
        );

        btnTrack.setOnClickListener(v ->
                startActivity(new Intent(this, Tracker.class))
        );

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            final View root = findViewById(R.id.main);
            if (root != null) {
                root.setOnApplyWindowInsetsListener((v, insets) -> {
                    v.setPadding(
                            insets.getInsets(android.view.WindowInsets.Type.systemBars()).left,
                            insets.getInsets(android.view.WindowInsets.Type.systemBars()).top,
                            insets.getInsets(android.view.WindowInsets.Type.systemBars()).right,
                            insets.getInsets(android.view.WindowInsets.Type.systemBars()).bottom
                    );
                    return insets;
                });
            }
        }
    }
}
