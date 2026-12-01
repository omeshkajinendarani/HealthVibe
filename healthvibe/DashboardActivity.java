package com.example.healthvibe;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class DashboardActivity extends AppCompatActivity {

    private String userName = "User";
    private int dailyGoalMl = 2500;
    private String activityGoal = "30 Mins Walk";

    private TextView tvGreeting, tvHydrationStatus;
    private ProgressBar pbDashboard;
    private List<IntakeItem> intakeList;
    private IntakeAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        Toolbar toolbar = findViewById(R.id.toolbarDashboard);
        setSupportActionBar(toolbar);

        Intent incoming = getIntent();
        if (incoming != null) {
            String passedName = incoming.getStringExtra("USER_NAME");
            if (passedName != null && !passedName.isEmpty()) {
                userName = passedName;
            }
            dailyGoalMl = incoming.getIntExtra("GOAL_ML", 2500);
            String passedActivity = incoming.getStringExtra("ACTIVITY_GOAL");
            if (passedActivity != null && !passedActivity.isEmpty()) {
                activityGoal = passedActivity;
            }
        }

        tvGreeting = findViewById(R.id.tvGreeting);
        tvHydrationStatus = findViewById(R.id.tvHydrationStatus);
        pbDashboard = findViewById(R.id.pbDashboard);

        tvGreeting.setText("Hello, " + userName + "!");

        intakeList = new ArrayList<>();
        loadDefaultItems();

        RecyclerView recyclerView = findViewById(R.id.recyclerViewIntake);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        adapter = new IntakeAdapter(intakeList, item -> {
            Intent summaryIntent = new Intent(DashboardActivity.this, SummaryActivity.class);
            summaryIntent.putExtra("USER_NAME", userName);
            summaryIntent.putExtra("TOTAL_WATER_ML", calculateTotalWaterMl());
            summaryIntent.putExtra("GOAL_ML", dailyGoalMl);
            summaryIntent.putExtra("SELECTED_TITLE", item.getTitle());
            summaryIntent.putExtra("SELECTED_CATEGORY", item.getCategory());
            summaryIntent.putExtra("SELECTED_UNIT", item.getUnitLabel());
            summaryIntent.putExtra("SELECTED_TIME", item.getTimeStamp());
            startActivity(summaryIntent);
        });
        recyclerView.setAdapter(adapter);

        Button btnAddWater250 = findViewById(R.id.btnAddWater250);
        Button btnAddWater500 = findViewById(R.id.btnAddWater500);
        Button btnAddWalk = findViewById(R.id.btnAddWalk);

        btnAddWater250.setOnClickListener(v -> addNewEntry("Water Intake - 250ml", "Hydration", 250, "250 ml"));
        btnAddWater500.setOnClickListener(v -> addNewEntry("Water Intake - 500ml", "Hydration", 500, "500 ml"));
        btnAddWalk.setOnClickListener(v -> addNewEntry("Brisk Walk - 15 Mins", "Fitness", 15, "15 mins"));

        updateProgressUI();
    }

    private void loadDefaultItems() {
        intakeList.clear();
        intakeList.add(new IntakeItem("Morning Water - 500ml", "Hydration", 500, "500 ml", "08:00 AM"));
        intakeList.add(new IntakeItem("Noon Water - 1000ml", "Hydration", 1000, "1000 ml", "12:30 PM"));
        intakeList.add(new IntakeItem("Walk - 30 Mins", "Fitness", 30, "30 mins", "05:30 PM"));
    }

    private void addNewEntry(String title, String category, int value, String unitLabel) {
        String currentTime = new SimpleDateFormat("hh:mm a", Locale.getDefault()).format(new Date());
        intakeList.add(0, new IntakeItem(title, category, value, unitLabel, currentTime));
        adapter.notifyItemInserted(0);
        updateProgressUI();
        Toast.makeText(this, "Logged: " + title, Toast.LENGTH_SHORT).show();
    }

    private int calculateTotalWaterMl() {
        int total = 0;
        for (IntakeItem item : intakeList) {
            if ("Hydration".equals(item.getCategory())) {
                total += item.getAmountValue();
            }
        }
        return total;
    }

    private void updateProgressUI() {
        int totalWater = calculateTotalWaterMl();
        int percent = (int) Math.min(100, Math.round((totalWater * 100.0) / dailyGoalMl));
        tvHydrationStatus.setText("Hydration: " + totalWater + " ml / " + dailyGoalMl + " ml (" + percent + "%) • Target: " + activityGoal);
        pbDashboard.setProgress(percent);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_dashboard, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.action_reset) {
            new AlertDialog.Builder(this)
                    .setTitle("Reset Daily Logs")
                    .setMessage("Are you sure you want to clear today's water and activity logs?")
                    .setPositiveButton("Reset", (dialog, which) -> {
                        intakeList.clear();
                        adapter.notifyDataSetChanged();
                        updateProgressUI();
                        Toast.makeText(this, "Daily logs cleared", Toast.LENGTH_SHORT).show();
                    })
                    .setNegativeButton("Cancel", null)
                    .show();
            return true;
        } else if (id == R.id.action_profile) {
            finish();
            return true;
        } else if (id == R.id.action_about) {
            new AlertDialog.Builder(this)
                    .setTitle("About HealthVibe")
                    .setMessage("HealthVibe v1.0\nDaily Health & Water Intake Tracker\nCourse: HICT 31033\nDeveloper: P.G.O.J. Kaushalya (GWU/HICT/2022/63)")
                    .setPositiveButton("OK", null)
                    .show();
            return true;
        } else if (id == R.id.action_exit) {
            new AlertDialog.Builder(this)
                    .setTitle("Exit HealthVibe")
                    .setMessage("Do you want to close the application?")
                    .setPositiveButton("Exit", (dialog, which) -> finishAffinity())
                    .setNegativeButton("Cancel", null)
                    .show();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
