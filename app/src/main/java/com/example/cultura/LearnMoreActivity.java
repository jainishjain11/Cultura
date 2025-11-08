package com.example.cultura;

import android.content.Intent;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

import com.google.android.material.button.MaterialButton;

public class LearnMoreActivity extends AppCompatActivity {

    private ImageView heritageImage;
    private TextView topTextView, infoTextView;
    private MaterialButton backButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setSystemBarsMerged();
        setContentView(R.layout.activity_learn_more);



        // Initialize UI elements
        heritageImage = findViewById(R.id.heritage_image);
        topTextView = findViewById(R.id.topTextView);
        infoTextView = findViewById(R.id.infoTextView);
        backButton = findViewById(R.id.homeButton);

        // Set image resource (Make sure heritage_image.jpg is in res/drawable)
        heritageImage.setImageResource(R.drawable.img_22);

        // Set text dynamically if needed
        topTextView.setText("Learn About Heritage Sites");
        infoTextView.setText("Heritage sites are cultural and natural landmarks that have historical, aesthetic, or social value. They serve as a bridge between the past and the future, preserving our history for generations to come.");

        // Handle Back Button Click
        backButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish(); // Closes the activity and returns to the previous screen
            }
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