package com.example.cultura;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.Toast;
import android.content.res.Configuration;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

public class Store extends Base {

    private ImageButton backButton;
    private WebView webView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_store);
        setSystemBarsMerged();

        // Initialize WebView
        webView = findViewById(R.id.webview);
        webView.setWebViewClient(new WebViewClient());
        webView.getSettings().setJavaScriptEnabled(true);
        webView.loadUrl("https://culturati.in/");

        // Find buttons by ID
        backButton = findViewById(R.id.backButton);
        ImageView homeIcon = findViewById(R.id.home);
        ImageView eventsIcon = findViewById(R.id.events);
        ImageView settingsIcon = findViewById(R.id.setting);
        ImageView addIcon = findViewById(R.id.add);
        ImageView storeIcon = findViewById(R.id.store);

        // Click listeners for bottom navigation
        storeIcon.setOnClickListener(view ->
                Toast.makeText(this, "You are already on the Store page", Toast.LENGTH_SHORT).show()
        );

        settingsIcon.setOnClickListener(view -> openActivity(SettingsActivity.class));
        homeIcon.setOnClickListener(view -> openActivity(Home.class));
        addIcon.setOnClickListener(view -> openActivity(Add.class));
        eventsIcon.setOnClickListener(view -> openActivity(Events.class));

        // Back button functionality
        backButton.setOnClickListener(v -> finish());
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
            int color = ContextCompat.getColor(this, R.color.main);
            window.setStatusBarColor(color);
            window.setNavigationBarColor(color);

            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M && currentNightMode == Configuration.UI_MODE_NIGHT_NO) {
                window.getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR);
            } else if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                window.getDecorView().setSystemUiVisibility(0);
            }
        }
    }

    private void openActivity(Class<?> targetActivity) {
        Intent intent = new Intent(this, targetActivity);
        startActivity(intent);
    }

    @Override
    public void onBackPressed() {
        if (webView.canGoBack()) {
            webView.goBack();
        } else {
            super.onBackPressed();
        }
    }
}
