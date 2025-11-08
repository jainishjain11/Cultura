package com.example.cultura;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

public class a extends AppCompatActivity {

    private static final int LOGIN_REQUEST_CODE = 1;
    private static final int ALL_PERMISSIONS_REQUEST_CODE = 103;
    private static final int LOCATION_REQUEST_CODE = 100;
    private static final int CAMERA_PERMISSION_REQUEST_CODE = 101;
    private static final int STORAGE_PERMISSION_REQUEST_CODE = 102;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Merge system bars with the application background
        setSystemBarsMerged();
        requestStoragePermission();

        setContentView(R.layout.activity_a);

        // Find views
        View rootLayout = findViewById(R.id.rootLayout);
        Button btnSignup = findViewById(R.id.btnSignup);
        Button btnLogin = findViewById(R.id.btnLogin);
        TextView title = findViewById(R.id.title);
        TextView subtitle = findViewById(R.id.subtitle);

        TextView stayFitText = findViewById(R.id.stayFitText);
        TextView textView = findViewById(R.id.textView);

        // Request permissions when the screen is opened
        requestAllPermissions();

        // Get the current theme mode (light or dark)
        int currentNightMode = getResources().getConfiguration().uiMode & Configuration.UI_MODE_NIGHT_MASK;

        if (currentNightMode == Configuration.UI_MODE_NIGHT_NO) {
            // Light theme
            rootLayout.setBackgroundColor(ContextCompat.getColor(this, R.color.main));
            btnSignup.setTextColor(getResources().getColor(android.R.color.white));
            btnLogin.setTextColor(getResources().getColor(android.R.color.white));
            title.setTextColor(getResources().getColor(android.R.color.black));
            subtitle.setTextColor(getResources().getColor(android.R.color.black));
            stayFitText.setTextColor(getResources().getColor(android.R.color.black));
            textView.setTextColor(getResources().getColor(android.R.color.black));
        } else {
            // Dark theme
            rootLayout.setBackgroundColor(getResources().getColor(android.R.color.black));
            btnSignup.setTextColor(getResources().getColor(android.R.color.black));
            btnLogin.setTextColor(getResources().getColor(android.R.color.black));
            title.setTextColor(getResources().getColor(android.R.color.white));
            subtitle.setTextColor(getResources().getColor(android.R.color.white));
            stayFitText.setTextColor(getResources().getColor(android.R.color.white));
            textView.setTextColor(getResources().getColor(android.R.color.white));
        }

        // Button click listeners
        btnSignup.setOnClickListener(v -> {
            Intent intent = new Intent(a.this, Signup.class);
            startActivity(intent);

            // Apply fade-in and fade-out transition
            overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
        });

        btnLogin.setOnClickListener(v -> {
            Intent intent = new Intent(a.this, login.class);
            startActivityForResult(intent, LOGIN_REQUEST_CODE);

            // Apply fade-in and fade-out transition
            overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
        });
    }

    private void requestStoragePermission() {
        // For Android 13 and above, use specific permissions for media
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.READ_MEDIA_IMAGES) != PackageManager.PERMISSION_GRANTED) {
                ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.READ_MEDIA_IMAGES}, STORAGE_PERMISSION_REQUEST_CODE);
            }
        } else {
            // Fallback for Android versions below 13
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.READ_EXTERNAL_STORAGE) != PackageManager.PERMISSION_GRANTED) {
                ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.READ_EXTERNAL_STORAGE}, STORAGE_PERMISSION_REQUEST_CODE);
            }
        }
    }

    /**
     * Sets system bars (status bar and navigation bar) to match the app background color
     * and adjusts text/icon colors accordingly.
     */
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

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);

        switch (requestCode) {
            case LOCATION_REQUEST_CODE:
                if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                    // Location permission granted
                    Toast.makeText(this, "Location Permission Granted", Toast.LENGTH_SHORT).show();
                } else {
                    // Location permission denied
                    Toast.makeText(this, "Location Permission Denied", Toast.LENGTH_SHORT).show();
                }
                break;

            case CAMERA_PERMISSION_REQUEST_CODE:
                if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                    // Camera permission granted
                    Toast.makeText(this, "Camera Permission Granted", Toast.LENGTH_SHORT).show();
                } else {
                    // Camera permission denied
                    Toast.makeText(this, "Camera Permission Denied", Toast.LENGTH_SHORT).show();
                }
                break;

            case STORAGE_PERMISSION_REQUEST_CODE:
                if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                    // Storage permission granted
                    Toast.makeText(this, "Storage Permission Granted", Toast.LENGTH_SHORT).show();
                } else {
                    // Storage permission denied
                    Toast.makeText(this, "Storage Permission Denied", Toast.LENGTH_SHORT).show();
                }
                break;
        }
    }

    private void requestAllPermissions() {
        String[] permissions = new String[]{
                Manifest.permission.ACCESS_FINE_LOCATION,
                Manifest.permission.CAMERA,
                Manifest.permission.ACCESS_NOTIFICATION_POLICY,
                Manifest.permission.POST_NOTIFICATIONS,
                Manifest.permission.READ_MEDIA_IMAGES,  // Ensure this is added
                Manifest.permission.WRITE_EXTERNAL_STORAGE  // Ensure this is added for older versions
        };

        // Check if permissions are not already granted
        boolean allPermissionsGranted = true;
        for (String permission : permissions) {
            if (ContextCompat.checkSelfPermission(this, permission) != PackageManager.PERMISSION_GRANTED) {
                allPermissionsGranted = false;
                break;
            }
        }

        // If not all permissions are granted, request them
        if (!allPermissionsGranted) {
            ActivityCompat.requestPermissions(this, permissions, ALL_PERMISSIONS_REQUEST_CODE);
        } else {
            Toast.makeText(this, "All permissions are already granted!", Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == LOGIN_REQUEST_CODE && resultCode == RESULT_OK) {
            // Show a success message
            Toast.makeText(this, "Login successful!", Toast.LENGTH_SHORT).show();

            // Redirect to Home.java
            Intent intent = new Intent(a.this, Home.class);
            startActivity(intent);

            // Apply fade-in and fade-out transition
            overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
        }
    }
}
