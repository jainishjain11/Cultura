package com.example.cultura;

import android.content.Intent;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.button.MaterialButton;

public class ReportIssue extends AppCompatActivity {

    private static final int PICK_IMAGE_REQUEST = 1; // Request code for image selection

    private EditText nameInput, emailInput, descriptionInput;
    private ImageView selectedImageView;
    private Uri selectedImageUri = null; // Store selected image URI

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setSystemBarsMerged();
        setContentView(R.layout.activity_report_issue);

        // Apply system bar insets
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(android.R.id.content), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Initialize UI elements
        nameInput = findViewById(R.id.nameInput);
        emailInput = findViewById(R.id.emailInput);
        descriptionInput = findViewById(R.id.descriptionInput);
        selectedImageView = findViewById(R.id.selectedImageView);

        // Handle Back Button Click
        findViewById(R.id.backButton).setOnClickListener(v -> finish());

        // Handle Upload Image Button Click - Opens Gallery
        findViewById(R.id.uploadImageButton).setOnClickListener(v -> openGallery());

        // Handle Submit Button Click
        MaterialButton submitButton = findViewById(R.id.submitButton);
        submitButton.setOnClickListener(v -> submitReport());
    }

    // Open gallery to select an image
    private void openGallery() {
        Intent intent = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
        startActivityForResult(intent, PICK_IMAGE_REQUEST);
    }

    // Handle the selected image
    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == PICK_IMAGE_REQUEST && resultCode == RESULT_OK && data != null) {
            selectedImageUri = data.getData(); // Get selected image URI

            if (selectedImageUri != null) {
                selectedImageView.setImageURI(selectedImageUri); // Display selected image
                selectedImageView.setVisibility(View.VISIBLE); // Make ImageView visible
            }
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

    // Handle Report Submission
    private void submitReport() {
        String name = nameInput.getText().toString().trim();
        String email = emailInput.getText().toString().trim();
        String description = descriptionInput.getText().toString().trim();

        // Validate fields
        if (TextUtils.isEmpty(name)) {
            nameInput.setError("Name is required");
            return;
        }
        if (TextUtils.isEmpty(email) || !android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            emailInput.setError("Enter a valid email");
            return;
        }
        if (TextUtils.isEmpty(description)) {
            descriptionInput.setError("Description is required");
            return;
        }

        // Check if an image is selected
        String imageMessage = (selectedImageUri != null) ? "Image attached." : "No image attached.";

        // Simulate report submission (Replace with actual backend API later)
        Toast.makeText(this, "✅ Report Submitted!\n" + imageMessage, Toast.LENGTH_LONG).show();

        // Redirect to Prevent Heritage Sites Page
        Intent intent = new Intent(ReportIssue.this, PreventHeritageSitesActivity.class);
        startActivity(intent);
        finish(); // Close this activity
    }
}