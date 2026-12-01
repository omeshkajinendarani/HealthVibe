package com.example.healthvibe;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText etUserName, etDailyGoal, etActivityGoal;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etUserName = findViewById(R.id.etUserName);
        etDailyGoal = findViewById(R.id.etDailyGoal);
        etActivityGoal = findViewById(R.id.etActivityGoal);
        Button btnStartTracking = findViewById(R.id.btnStartTracking);

        btnStartTracking.setOnClickListener(v -> {
            String name = etUserName.getText().toString().trim();
            String goalStr = etDailyGoal.getText().toString().trim();
            String activityGoal = etActivityGoal.getText().toString().trim();

            if (TextUtils.isEmpty(name)) {
                etUserName.setError("Please enter your name");
                Toast.makeText(this, "Please enter your name", Toast.LENGTH_SHORT).show();
                return;
            }

            int goalMl = 2500;
            if (!TextUtils.isEmpty(goalStr)) {
                try {
                    goalMl = Integer.parseInt(goalStr);
                    if (goalMl <= 0) goalMl = 2500;
                } catch (NumberFormatException e) {
                    goalMl = 2500;
                }
            }

            // Explicit Intent to navigate from Setup Screen to Dashboard
            Intent intent = new Intent(MainActivity.this, DashboardActivity.class);
            intent.putExtra("USER_NAME", name);
            intent.putExtra("GOAL_ML", goalMl);
            intent.putExtra("ACTIVITY_GOAL", TextUtils.isEmpty(activityGoal) ? "30 Mins Walk" : activityGoal);
            startActivity(intent);
        });
    }
}
