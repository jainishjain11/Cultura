package com.example.cultura;

import android.content.Intent;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

public class questions extends AppCompatActivity {

    private EditText nameEditText, ageEditText, phoneEditText, addressEditText;
    private RadioGroup roleGroup, genderGroup;
    private Button saveButton;
    private DatabaseHelper databaseHelper;
    private String userUid; // Store UID instead of email

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_questions);

        databaseHelper = new DatabaseHelper(this);
        setSystemBarsMerged();

        nameEditText = findViewById(R.id.name);
        ageEditText = findViewById(R.id.age);
        phoneEditText = findViewById(R.id.editPhoneNumber);
        addressEditText = findViewById(R.id.address);
        roleGroup = findViewById(R.id.radioGroupUserRole);
        genderGroup = findViewById(R.id.radioGender);
        saveButton = findViewById(R.id.btnNext);

        // Get UID from previous activity
        userUid = getIntent().getStringExtra("USER_UID");
        if (userUid == null || userUid.isEmpty()) {
            Toast.makeText(this, "Error: No UID received", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        saveButton.setOnClickListener(v -> saveUserData());
    }

    private void saveUserData() {
        String name = nameEditText.getText().toString().trim();
        String age = ageEditText.getText().toString().trim();
        String phone = phoneEditText.getText().toString().trim();
        String address = addressEditText.getText().toString().trim();

        int selectedRoleId = roleGroup.getCheckedRadioButtonId();
        int selectedGenderId = genderGroup.getCheckedRadioButtonId();

        if (name.isEmpty() || age.isEmpty() || phone.isEmpty() || address.isEmpty() || selectedRoleId == -1 || selectedGenderId == -1) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        RadioButton selectedRoleButton = findViewById(selectedRoleId);
        RadioButton selectedGenderButton = findViewById(selectedGenderId);
        String role = selectedRoleButton.getText().toString();
        String gender = selectedGenderButton.getText().toString();

        if (!phone.matches("\\d{10}")) {
            Toast.makeText(this, "Enter a valid 10-digit phone number", Toast.LENGTH_SHORT).show();
            return;
        }

        // Check if user exists before updating
        if (!databaseHelper.doesUserExist(userUid)) {
            Toast.makeText(this, "User does not exist!", Toast.LENGTH_SHORT).show();
            return;
        }

        // Update user details in SQLite using UID
        boolean isUpdated = databaseHelper.updateUserDetails(userUid, name, age, phone, address, role, gender);
        if (isUpdated) {
            Toast.makeText(this, "Data saved successfully, Now proceed to login page", Toast.LENGTH_SHORT).show();

            // Navigate to Home.java
            Intent intent = new Intent(questions.this, login.class);
            intent.putExtra("USER_UID", userUid);
            startActivity(intent);
            finish();
        } else {
            Toast.makeText(this, "Failed to save data", Toast.LENGTH_SHORT).show();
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
