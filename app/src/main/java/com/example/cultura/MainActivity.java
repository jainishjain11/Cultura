package com.example.cultura;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.view.Window;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        setSystemBarsMerged();

        // 3-second delay using Handler
        new Handler().postDelayed(() -> {
            // Get shared preferences
            SharedPreferences sharedPreferences = getSharedPreferences("UserSession", Context.MODE_PRIVATE);
            String userUid = sharedPreferences.getString("USER_UID", null);

            if (userUid != null) {
                // User is already logged in, go to Home.java
                Intent intent = new Intent(MainActivity.this, Home.class);
                intent.putExtra("USER_UID", userUid);
                startActivity(intent);
            } else {
                // User is not logged in, go to A.java (Login Page)
                Intent intent = new Intent(MainActivity.this, a.class);
                startActivity(intent);
            }

            finish(); // Close MainActivity
        }, 3000); // 3-second delay (3000ms)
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
