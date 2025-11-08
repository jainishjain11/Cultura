package com.example.cultura;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

public class login extends AppCompatActivity {
    EditText email, password;
    Button btnLogin;
    TextView btnSignup;
    DatabaseHelper databaseHelper;
    SharedPreferences sharedPreferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);
        setSystemBarsMerged();

        email = findViewById(R.id.email);
        password = findViewById(R.id.password);
        btnLogin = findViewById(R.id.login);
        btnSignup = findViewById(R.id.signup);

        databaseHelper = new DatabaseHelper(this);
        sharedPreferences = getSharedPreferences("UserSession", Context.MODE_PRIVATE);

        // Auto-login if user session exists
        String savedUID = sharedPreferences.getString("USER_UID", null);
        if (savedUID != null) {
            navigateToHome();
        }

        btnLogin.setOnClickListener(view -> {
            String userEmail = email.getText().toString().trim();
            String userPassword = password.getText().toString().trim();

            if (userEmail.isEmpty() || userPassword.isEmpty()) {
                Toast.makeText(login.this, "Enter email and password", Toast.LENGTH_SHORT).show();
                return;
            }

            // Authenticate user
            if (databaseHelper.authenticateUser(userEmail, userPassword)) {
                String uid = databaseHelper.getUserUID(userEmail);
                if (uid != null) {
                    // Save login session
                    sharedPreferences.edit().putString("USER_UID", uid).apply();
                    Toast.makeText(login.this, "Login Successful!", Toast.LENGTH_SHORT).show();
                    navigateToHome();
                } else {
                    Toast.makeText(login.this, "Error retrieving user data!", Toast.LENGTH_SHORT).show();
                }
            } else {
                Toast.makeText(login.this, "Invalid credentials!", Toast.LENGTH_SHORT).show();
            }
        });

        btnSignup.setOnClickListener(view -> startActivity(new Intent(login.this, Signup.class)));
    }

    private void navigateToHome() {
        startActivity(new Intent(login.this, Home.class));
        finish();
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
