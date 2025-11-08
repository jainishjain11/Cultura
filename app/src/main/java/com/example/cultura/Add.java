package com.example.cultura;

import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.Toast;
import android.app.DatePickerDialog;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

import java.util.Calendar;

public class Add extends AppCompatActivity {

    EditText festivalName, festivalDate, ritualsDescription, specialFood, traditionalAttire,
            musicDance, spiritualAspect, taboos, festivalHistory, communityInvolvement, greetingsWishes;
    Button submitButton;
    private ImageButton backButton;
    FestivalDatabase festivalDatabase;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add);

        backButton = findViewById(R.id.backButton);
        backButton.setOnClickListener(v -> finish());

        // Initialize EditTexts and Button first
        festivalName = findViewById(R.id.festivalName);
        festivalDate = findViewById(R.id.festivalDate);
        ritualsDescription = findViewById(R.id.ritualsDescription);
        specialFood = findViewById(R.id.specialFood);
        traditionalAttire = findViewById(R.id.traditionalAttire);
        musicDance = findViewById(R.id.musicDance);
        spiritualAspect = findViewById(R.id.spiritualAspect);
        taboos = findViewById(R.id.taboos);
        festivalHistory = findViewById(R.id.festivalHistory);
        communityInvolvement = findViewById(R.id.communityInvolvement);
        greetingsWishes = findViewById(R.id.greetingsWishes);
        submitButton = findViewById(R.id.submitButton);

        // Set OnClickListener for DatePicker after initialization
        festivalDate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Calendar calendar = Calendar.getInstance();
                int year = calendar.get(Calendar.YEAR);
                int month = calendar.get(Calendar.MONTH);
                int day = calendar.get(Calendar.DAY_OF_MONTH);

                DatePickerDialog datePickerDialog = new DatePickerDialog(Add.this,
                        (view, selectedYear, selectedMonth, selectedDay) -> {
                            String selectedDate = selectedYear + "-" + (selectedMonth + 1) + "-" + selectedDay;
                            festivalDate.setText(selectedDate);
                        }, year, month, day);
                datePickerDialog.show();
            }
        });

        // Call the method after defining it
        setSystemBarsMerged();

        festivalDatabase = new FestivalDatabase(this);

        submitButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String name = festivalName.getText().toString().trim();
                String date = festivalDate.getText().toString().trim();
                String rituals = ritualsDescription.getText().toString().trim();
                String food = specialFood.getText().toString().trim();
                String attire = traditionalAttire.getText().toString().trim();
                String dance = musicDance.getText().toString().trim();
                String spiritual = spiritualAspect.getText().toString().trim();
                String taboosText = taboos.getText().toString().trim();
                String history = festivalHistory.getText().toString().trim();
                String community = communityInvolvement.getText().toString().trim();
                String wishes = greetingsWishes.getText().toString().trim();

                boolean inserted = festivalDatabase.insertFestival(name, date, rituals, food, attire, dance, spiritual, taboosText, history, community, wishes);

                if (inserted) {
                    Toast.makeText(Add.this, "Festival Saved Successfully!", Toast.LENGTH_SHORT).show();
                    festivalName.setText("");
                    festivalDate.setText("");
                    ritualsDescription.setText("");
                    specialFood.setText("");
                    traditionalAttire.setText("");
                    musicDance.setText("");
                    spiritualAspect.setText("");
                    taboos.setText("");
                    festivalHistory.setText("");
                    communityInvolvement.setText("");
                    greetingsWishes.setText("");
                } else {
                    Toast.makeText(Add.this, "Error Saving Festival", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

    // Move this method outside onCreate()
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
}
