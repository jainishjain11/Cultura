package com.example.cultura; // Change this to your actual package name

import android.content.Intent;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.Button;
import android.widget.ImageButton;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

public class SettingsActivity extends AppCompatActivity {
    private ImageButton backButton;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings); // Change this if your XML file name is different
        setSystemBarsMerged();
        backButton = findViewById(R.id.backButton);
        backButton.setOnClickListener(v -> finish());
        // Back Button
        ImageButton backButton = findViewById(R.id.backButton);
        backButton.setOnClickListener(v -> finish()); // Closes the activity and returns to the previous one

        // Initialize and set click listeners for each button
        setButtonClickListener(R.id.btnAdd, Add.class);
        setButtonClickListener(R.id.btnBase, Base.class);
        setButtonClickListener(R.id.btnCreateEvents, CreateEventsActivity.class);
        setButtonClickListener(R.id.btnDatabaseHelper, DatabaseHelper.class);
        setButtonClickListener(R.id.btnDonation, DonationActivity.class);
        setButtonClickListener(R.id.btnEvents, Events.class);
        setButtonClickListener(R.id.btnHealthConnect, HealthConnectActivity.class);
        setButtonClickListener(R.id.btnHome, Home.class);
        setButtonClickListener(R.id.btnLearnMore, LearnMoreActivity.class);
        setButtonClickListener(R.id.btnMainActivity, MainActivity.class);
        setButtonClickListener(R.id.btnOngoingEvents, OngoingEventsActivity.class);
        setButtonClickListener(R.id.btnPreventHeritage, PreventHeritageSitesActivity.class);
        setButtonClickListener(R.id.btnProfile, Profile.class);
        setButtonClickListener(R.id.btnQuestions, questions.class);
        setButtonClickListener(R.id.btnReportIssue, ReportIssue.class);
        setButtonClickListener(R.id.btnSearch, SearchActivity.class);
        setButtonClickListener(R.id.btnStore, Store.class);
        setButtonClickListener(R.id.btnTrackRecord, TrackRecord.class);
        setButtonClickListener(R.id.btnUpcomingEvents, UpcomingEventsActivity.class);

        // Logout Button
        Button logoutButton = findViewById(R.id.btnLogout);
        logoutButton.setOnClickListener(v -> {
            // Implement logout logic here (e.g., clear user session, navigate to login)
            Intent intent = new Intent(SettingsActivity.this, a.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK); // Clears back stack
            startActivity(intent);
            finish(); // Closes the current activity
        });
    }

    private void setSystemBarsMerged() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            Window window = getWindow();
            window.getDecorView().setSystemUiVisibility(
                    View.SYSTEM_UI_FLAG_LAYOUT_STABLE |
                            View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN |
                            View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION
            );

            int currentNightMode = getResources().getConfiguration().uiMode & Configuration.UI_MODE_NIGHT_MASK;
            if (currentNightMode == Configuration.UI_MODE_NIGHT_NO) {
                window.setStatusBarColor(ContextCompat.getColor(this, R.color.main));
                window.setNavigationBarColor(ContextCompat.getColor(this, R.color.main));
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                    window.getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR);
                }
            } else {
                window.setStatusBarColor(ContextCompat.getColor(this, R.color.main));
                window.setNavigationBarColor(ContextCompat.getColor(this, R.color.main));
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                    window.getDecorView().setSystemUiVisibility(0);
                }
            }
        }
    }

    // Helper function to set button click listeners
    private void setButtonClickListener(int buttonId, Class<?> targetActivity) {
        Button button = findViewById(buttonId);
        if (button != null) {
            button.setOnClickListener(v -> {
                Intent intent = new Intent(SettingsActivity.this, targetActivity);
                startActivity(intent);
            });
        }
    }
}