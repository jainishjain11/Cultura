package com.example.cultura;


import android.content.res.Configuration;
import android.database.Cursor;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import androidx.appcompat.app.AppCompatActivity;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

public class Profile extends AppCompatActivity {

    private TextView nameTextView, ageTextView, phoneTextView, addressTextView, roleTextView, genderTextView, emailTextView;
    private DatabaseHelper databaseHelper;
    ImageButton backButton;
    private String userUid; // Store UID

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);
        setSystemBarsMerged();

        backButton = findViewById(R.id.backButton);

        databaseHelper = new DatabaseHelper(this);

        nameTextView = findViewById(R.id.textName);
        ageTextView = findViewById(R.id.textAge);
        phoneTextView = findViewById(R.id.textPhone);
        addressTextView = findViewById(R.id.textAddress);
        roleTextView = findViewById(R.id.textRole);
        genderTextView = findViewById(R.id.textGender);
        emailTextView = findViewById(R.id.textEmail);

        // Get UID from Intent
        userUid = getIntent().getStringExtra("USER_UID");
        if (userUid == null || userUid.isEmpty()) {
            Toast.makeText(this, "Error: No UID received", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }


        backButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackPressed();
            }
        });

        // Fetch user data
        loadUserData();
    }

    private void loadUserData() {
        Cursor cursor = databaseHelper.getUserData(userUid); // Change getUserDetails to getUserData

        if (cursor != null && cursor.moveToFirst()) {
            try {
                nameTextView.setText("Name : " + cursor.getString(cursor.getColumnIndexOrThrow("name")));
                ageTextView.setText("Age : " + cursor.getString(cursor.getColumnIndexOrThrow("age")));
                phoneTextView.setText("Phone : " + cursor.getString(cursor.getColumnIndexOrThrow("phone")));
                addressTextView.setText("Address : " + cursor.getString(cursor.getColumnIndexOrThrow("address")));
                roleTextView.setText("Role : " + cursor.getString(cursor.getColumnIndexOrThrow("role")));
                genderTextView.setText("Gender : " + cursor.getString(cursor.getColumnIndexOrThrow("gender")));
                emailTextView.setText("Email : " + cursor.getString(cursor.getColumnIndexOrThrow("email")));
            } catch (IllegalArgumentException e) {
                Toast.makeText(this, "Database column missing: " + e.getMessage(), Toast.LENGTH_LONG).show();
            } finally {
                cursor.close();
            }
        } else {
            Toast.makeText(this, "User data not found", Toast.LENGTH_SHORT).show();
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
