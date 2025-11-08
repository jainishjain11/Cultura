package com.example.cultura;

import android.content.res.Configuration;
import android.database.Cursor;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.SearchView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

public class SearchActivity extends AppCompatActivity {

    SearchView searchInput; // Changed from EditText to SearchView
    Button searchButton;
    private ImageButton backButton;
    TextView searchResult;
    FestivalDatabase festivalDatabase;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_search);
        backButton = findViewById(R.id.backButton);
        backButton.setOnClickListener(v -> finish());
        setSystemBarsMerged();
        searchInput = findViewById(R.id.searchInput);
        searchButton = findViewById(R.id.searchButton);
        searchResult = findViewById(R.id.searchResult);
        festivalDatabase = new FestivalDatabase(this);

        searchButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String festivalName = searchInput.getQuery().toString().trim(); // Use getQuery() for SearchView
                if (!festivalName.isEmpty()) {
                    searchFestival(festivalName);
                } else {
                    Toast.makeText(SearchActivity.this, "Enter a festival name", Toast.LENGTH_SHORT).show();
                }
            }
        });

        // Handle search directly from the SearchView
        searchInput.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                searchFestival(query);
                return false;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                return false;
            }
        });
    }

    private void searchFestival(String name) {
        Cursor cursor = festivalDatabase.getFestivalByName(name);

        if (cursor != null && cursor.moveToFirst()) {
            String details = "Name: " + cursor.getString(1) + "\n"
                    + "Date: " + cursor.getString(2) + "\n"
                    + "Rituals: " + cursor.getString(3) + "\n"
                    + "Food: " + cursor.getString(4) + "\n"
                    + "Attire: " + cursor.getString(5) + "\n"
                    + "Music & Dance: " + cursor.getString(6) + "\n"
                    + "Spiritual Aspect: " + cursor.getString(7) + "\n"
                    + "Taboos: " + cursor.getString(8) + "\n"
                    + "History: " + cursor.getString(9) + "\n"
                    + "Community: " + cursor.getString(10) + "\n"
                    + "Greetings: " + cursor.getString(11);

            searchResult.setText(details);
        } else {
            searchResult.setText("Festival not found.");
        }
        if (cursor != null) {
            cursor.close();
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
