package com.example.cultura;

import android.content.Intent;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import android.widget.EditText;
import java.util.UUID;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

public class Signup extends AppCompatActivity {
    EditText email, password, confirmPassword;
    Button btnSignup;
    TextView btnLogin;
    DatabaseHelper databaseHelper; // Corrected: Use class-level variable

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_signup);
        setSystemBarsMerged();

        email = findViewById(R.id.email);
        password = findViewById(R.id.password);
        confirmPassword = findViewById(R.id.confirmPassword);
        btnSignup = findViewById(R.id.btnSignup);
        btnLogin = findViewById(R.id.btnLogin);

        databaseHelper = new DatabaseHelper(this); // Corrected: Initialize correctly

        btnSignup.setOnClickListener(view -> {
            String userEmail = email.getText().toString().trim();
            String userPassword = password.getText().toString().trim();
            String confirmPass = confirmPassword.getText().toString().trim();

            if (userEmail.isEmpty() || userPassword.isEmpty() || confirmPass.isEmpty()) {
                Toast.makeText(Signup.this, "Fill all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            if (!userPassword.equals(confirmPass)) {
                Toast.makeText(Signup.this, "Passwords do not match!", Toast.LENGTH_SHORT).show();
                return;
            }

            String uid = UUID.randomUUID().toString();  // Generate unique UID

            boolean isInserted = databaseHelper.insertUserData(uid, userEmail, userPassword);
            if (isInserted) {
                Toast.makeText(Signup.this, "Signup Successful!", Toast.LENGTH_SHORT).show();
                Intent intent = new Intent(Signup.this, questions.class);
                intent.putExtra("USER_UID", uid);
                startActivity(intent);
            } else {
                Toast.makeText(Signup.this, "Signup Failed!", Toast.LENGTH_SHORT).show();
            }
        });

        btnLogin.setOnClickListener(view -> startActivity(new Intent(Signup.this, login.class)));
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
