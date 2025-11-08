package com.example.cultura;

import android.Manifest;
import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.content.pm.PackageManager;

import android.graphics.ImageDecoder;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.provider.MediaStore;
import android.content.res.Configuration;
import android.util.Log;
import android.view.View;
import android.view.Window;
import android.widget.*;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Calendar;

public class CreateEventsActivity extends AppCompatActivity {
    private static final int PICK_IMAGE_REQUEST = 1;
    private static final int STORAGE_PERMISSION_CODE = 100;

    private EditText eventName, eventDate, eventTime, eventLocation, eventDescription, maxAttendees, organizerName, organizerContact;
    private Spinner eventCategory, eventType;
    private Button uploadImageButton, submitEventButton;
    private ImageView eventImageView;
    private Uri imageUri;
    private EventDatabaseHelper databaseHelper;
    private String userUID;

    private ImageButton backButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_create_events);
        setSystemBarsMerged();

        backButton = findViewById(R.id.backButton);
        backButton.setOnClickListener(v -> finish());
        setSystemBarsMerged();

        databaseHelper = EventDatabaseHelper.getInstance(this);
        SharedPreferences sharedPreferences = getSharedPreferences("UserSession", Context.MODE_PRIVATE);
        userUID = sharedPreferences.getString("USER_UID", null);

        if (userUID == null) {
            Toast.makeText(this, "User not logged in!", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        initializeUI();
        setupSpinners();
        setListeners();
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

    private void initializeUI() {
        eventName = findViewById(R.id.eventName);
        eventDate = findViewById(R.id.eventDate);
        eventTime = findViewById(R.id.eventTime);
        eventCategory = findViewById(R.id.eventCategory);
        eventType = findViewById(R.id.eventType);
        eventLocation = findViewById(R.id.eventLocation);
        eventDescription = findViewById(R.id.eventDescription);
        maxAttendees = findViewById(R.id.maxAttendees);
        organizerName = findViewById(R.id.organizerName);
        organizerContact = findViewById(R.id.organizerContact);
        uploadImageButton = findViewById(R.id.uploadImageButton);
        eventImageView = findViewById(R.id.eventImageView);
        submitEventButton = findViewById(R.id.submitEventButton);
    }

    private void setupSpinners() {
        String[] categories = {"Music", "Art", "Sports", "Technology", "Education", "Business"};
        String[] eventTypes = {"Concert", "Exhibition", "Workshop", "Seminar", "Meetup", "Conference"};

        eventCategory.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, categories));
        eventType.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, eventTypes));
    }

    private void setListeners() {
        eventDate.setOnClickListener(v -> showDatePicker());
        eventTime.setOnClickListener(v -> showTimePicker());
        uploadImageButton.setOnClickListener(v -> requestStoragePermission());
        submitEventButton.setOnClickListener(v -> validateAndSaveEvent());
    }

    private void requestStoragePermission() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            // Use Storage Access Framework (SAF) for Android 10 and above
            openFileChooser();
        } else {
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.READ_EXTERNAL_STORAGE) == PackageManager.PERMISSION_GRANTED) {
                openFileChooser();
            } else {
                ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.READ_EXTERNAL_STORAGE}, STORAGE_PERMISSION_CODE);
            }
        }
    }

    private void openFileChooser() {
        // Use Storage Access Framework (SAF)
        Intent intent = new Intent(Intent.ACTION_OPEN_DOCUMENT);
        intent.setType("image/*");
        intent.addCategory(Intent.CATEGORY_OPENABLE);
        startActivityForResult(intent, PICK_IMAGE_REQUEST);
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == STORAGE_PERMISSION_CODE) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                openFileChooser();
            } else {
                Toast.makeText(this, "Permission denied!", Toast.LENGTH_SHORT).show();
            }
        }
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == PICK_IMAGE_REQUEST && resultCode == RESULT_OK && data != null && data.getData() != null) {
            imageUri = data.getData();
            eventImageView.setImageURI(imageUri);
        }
    }

    private void showDatePicker() {
        Calendar calendar = Calendar.getInstance();
        new DatePickerDialog(this, (view, year, month, day) ->
                eventDate.setText(String.format("%02d/%02d/%d", day, month + 1, year)),
                calendar.get(Calendar.YEAR),
                calendar.get(Calendar.MONTH),
                calendar.get(Calendar.DAY_OF_MONTH)
        ).show();
    }

    private void showTimePicker() {
        Calendar calendar = Calendar.getInstance();
        new TimePickerDialog(this, (view, hour, minute) ->
                eventTime.setText(String.format("%02d:%02d", hour, minute)),
                calendar.get(Calendar.HOUR_OF_DAY),
                calendar.get(Calendar.MINUTE),
                false
        ).show();
    }

    private void validateAndSaveEvent() {
        String name = eventName.getText().toString().trim();
        String date = eventDate.getText().toString().trim();
        String time = eventTime.getText().toString().trim();
        String category = eventCategory.getSelectedItem().toString();
        String type = eventType.getSelectedItem().toString();
        String location = eventLocation.getText().toString().trim();
        String description = eventDescription.getText().toString().trim();
        String organizer = organizerName.getText().toString().trim();
        String contact = organizerContact.getText().toString().trim();

        if (name.isEmpty() || date.isEmpty() || time.isEmpty() || location.isEmpty() || description.isEmpty() || organizer.isEmpty() || contact.isEmpty()) {
            Toast.makeText(this, "All fields are required!", Toast.LENGTH_SHORT).show();
            return;
        }

        int maxAttendeesInt;
        try {
            maxAttendeesInt = Integer.parseInt(maxAttendees.getText().toString().trim());
        } catch (NumberFormatException e) {
            maxAttendeesInt = 0;
        }

        Bitmap imageBitmap = null;
        if (imageUri != null) {
            try {
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
                    imageBitmap = ImageDecoder.decodeBitmap(ImageDecoder.createSource(getContentResolver(), imageUri));
                } else {
                    imageBitmap = MediaStore.Images.Media.getBitmap(getContentResolver(), imageUri);
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        boolean isInserted = databaseHelper.insertEvent(userUID, name, date, time, category, type, location, description, maxAttendeesInt, organizer, contact, imageBitmap);

        Toast toast = Toast.makeText(this, isInserted ? "Event details submitted! Once approved, it will appear in the Upcoming Events section." : "Error: Could not add event", Toast.LENGTH_SHORT);
        toast.show();

        new Handler().postDelayed(() -> toast.cancel(), 3000);
    }
}
