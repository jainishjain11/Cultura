package com.example.cultura;

import android.content.Intent;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import android.content.res.Configuration;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

public class Home extends AppCompatActivity {
    private TextView nameTextView;
    private DatabaseHelper databaseHelper;
    private String userUid;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        setSystemBarsMerged();



        // Initialize UI elements
        nameTextView = findViewById(R.id.nameTextView);
        databaseHelper = new DatabaseHelper(this);

        SharedPreferences sharedPreferences = getSharedPreferences("UserSession", MODE_PRIVATE);
        userUid = sharedPreferences.getString("USER_UID", null);

        if (userUid == null || userUid.isEmpty()) {
            Toast.makeText(this, "No UID found! Please log in again.", Toast.LENGTH_SHORT).show();
            return;
        }

        loadUserData();

        // Buttons
        Button searchButton = findViewById(R.id.Search_button);
        Button ongoingEventsButton = findViewById(R.id.Ongoing_events_Button);
        Button createEventsButton = findViewById(R.id.Create_events_Button);
        Button preventHeritageSitesButton = findViewById(R.id.Prevent_Heritage_Sites_Button);
        Button donationButton = findViewById(R.id.Donation_Button);
        Button upcomingButton = findViewById(R.id.Upcoming_Button);
        Button healthConnectButton = findViewById(R.id.btn_health_connect);

        // ImageView buttons
        ImageView profileIcon = findViewById(R.id.profile);
        ImageView homeIcon = findViewById(R.id.home);
        ImageView EventsIcon = findViewById(R.id.events);
        ImageView settingsIcon = findViewById(R.id.setting);
        ImageView addIcon = findViewById(R.id.add);
        ImageView storeIcon = findViewById(R.id.store);
        ImageView trackRecordIcon = findViewById(R.id.Trackrecord);

        // Set Click Listeners for Buttons
        searchButton.setOnClickListener(view -> openActivity(SearchActivity.class));
        ongoingEventsButton.setOnClickListener(view -> openActivity(OngoingEventsActivity.class));
        createEventsButton.setOnClickListener(view -> openActivity(CreateEventsActivity.class));
        preventHeritageSitesButton.setOnClickListener(view -> openActivity(PreventHeritageSitesActivity.class));
        donationButton.setOnClickListener(view -> openActivity(DonationActivity.class));
        upcomingButton.setOnClickListener(view -> openActivity(UpcomingEventsActivity.class));
        healthConnectButton.setOnClickListener(view -> openActivity(HealthConnectActivity.class));

        // Set Click Listeners for ImageView Buttons
        homeIcon.setOnClickListener(view -> {
            if (this instanceof Home) {
                Toast.makeText(this, "You are already on the Home page", Toast.LENGTH_SHORT).show();
            } else {
                openActivity(Home.class);
            }
        });

        settingsIcon.setOnClickListener(view -> openActivity(SettingsActivity.class));
        storeIcon.setOnClickListener(view -> openActivity(Store.class));
        addIcon.setOnClickListener(view -> openActivity(MoodDetectionActivity.class));
        trackRecordIcon.setOnClickListener(view -> openActivity(TrackRecord.class));
        EventsIcon.setOnClickListener(view -> openActivity(Events.class));

        // Open Profile with UID
        profileIcon.setOnClickListener(view -> openProfile());
    }

    private void loadUserData() {
        Cursor cursor = databaseHelper.getUserData(userUid);
        if (cursor != null && cursor.moveToFirst()) {
            int nameIndex = cursor.getColumnIndex("name"); // ✅ Correct index for name
            if (nameIndex != -1) {
                String name = cursor.getString(nameIndex);
                nameTextView.setText("  " + name);
            }
            cursor.close();
        }
    }

    private String scratchName(String name) {
        if (name.length() <= 2) return "**";
        StringBuilder scratched = new StringBuilder(name.substring(0, 1));
        for (int i = 1; i < name.length() - 1; i++) {
            scratched.append('*');
        }
        scratched.append(name.charAt(name.length() - 1));
        return scratched.toString();
    }

    private void openActivity(Class<?> activityClass) {
        Intent intent = new Intent(Home.this, activityClass);
        startActivity(intent);
    }

    private void openProfile() {
        SharedPreferences sharedPreferences = getSharedPreferences("UserSession", MODE_PRIVATE);
        String uid = sharedPreferences.getString("USER_UID", null);

        if (uid != null) {
            Intent intent = new Intent(Home.this, Profile.class);
            intent.putExtra("USER_UID", uid);
            startActivity(intent);
        } else {
            Toast.makeText(Home.this, "No UID found! Please log in again.", Toast.LENGTH_SHORT).show();
        }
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
