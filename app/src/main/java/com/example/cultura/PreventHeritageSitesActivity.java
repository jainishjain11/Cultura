package com.example.cultura;

import android.content.Intent;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.ImageButton;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

import com.google.android.material.button.MaterialButton;

public class PreventHeritageSitesActivity extends AppCompatActivity {
    private ImageButton backButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_prevent_heritage_sites);
        setSystemBarsMerged();
        backButton = findViewById(R.id.backButton);
        backButton.setOnClickListener(v -> finish());

        // Report Issue Button - Open Report Issue Page
        MaterialButton reportIssueButton = findViewById(R.id.reportIssueButton);
        reportIssueButton.setOnClickListener(v -> {
            Intent intent = new Intent(PreventHeritageSitesActivity.this, ReportIssue.class);
            startActivity(intent);
        });

        // Donate Button - Open Donation Page
        MaterialButton donateButton = findViewById(R.id.donateButton);
        donateButton.setOnClickListener(v -> {
            Intent intent = new Intent(PreventHeritageSitesActivity.this, DonationActivity.class);
            startActivity(intent);
        });

        // Learn More Button - Open Learn More Page
        MaterialButton learnMoreButton = findViewById(R.id.learnMoreButton);
        learnMoreButton.setOnClickListener(v -> {
            Intent intent = new Intent(PreventHeritageSitesActivity.this, LearnMoreActivity.class);
            startActivity(intent);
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
}
