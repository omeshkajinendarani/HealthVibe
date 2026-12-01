package com.example.healthvibe;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

public class SummaryActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_summary);

        Toolbar toolbar = findViewById(R.id.toolbarSummary);
        setSupportActionBar(toolbar);

        TextView tvSummaryGoal = findViewById(R.id.tvSummaryGoal);
        ProgressBar pbSummary = findViewById(R.id.pbSummary);
        TextView tvSelectedEntry = findViewById(R.id.tvSelectedEntry);
        TextView tvHealthTip = findViewById(R.id.tvHealthTip);
        Button btnHealthGuidelines = findViewById(R.id.btnHealthGuidelines);
        Button btnBackDashboard = findViewById(R.id.btnBackDashboard);

        Intent intent = getIntent();
        String userName = intent.getStringExtra("USER_NAME");
        int totalWater = intent.getIntExtra("TOTAL_WATER_ML", 1500);
        int goalMl = intent.getIntExtra("GOAL_ML", 2500);
        String selectedTitle = intent.getStringExtra("SELECTED_TITLE");
        String selectedCategory = intent.getStringExtra("SELECTED_CATEGORY");
        String selectedUnit = intent.getStringExtra("SELECTED_UNIT");
        String selectedTime = intent.getStringExtra("SELECTED_TIME");

        int percent = (int) Math.min(100, Math.round((totalWater * 100.0) / Math.max(1, goalMl)));
        tvSummaryGoal.setText("Goal: " + goalMl + " ml (" + percent + "%)");
        pbSummary.setProgress(percent);

        tvSelectedEntry.setText("Selected Entry: " + selectedTitle + "\nCategory: " + selectedCategory + " (" + selectedUnit + " at " + selectedTime + ")");

        if (percent >= 100) {
            tvHealthTip.setText("Awesome job, " + userName + "! You reached your daily hydration goal. Keep maintaining balanced fluid intake.");
        } else {
            int remaining = goalMl - totalWater;
            tvHealthTip.setText("Stay hydrated for health, " + userName + "! You need " + remaining + " ml more water to complete today's goal.");
        }

        // Implicit Intent to launch official WHO public health advisory web portal
        btnHealthGuidelines.setOnClickListener(v -> {
            Uri webpage = Uri.parse("https://www.who.int/health-topics/water-sanitation-and-hygiene-wash");
            Intent webIntent = new Intent(Intent.ACTION_VIEW, webpage);
            try {
                startActivity(webIntent);
            } catch (Exception e) {
                Toast.makeText(this, "No browser found to open health guidelines", Toast.LENGTH_SHORT).show();
            }
        });

        btnBackDashboard.setOnClickListener(v -> finish());
    }
}
