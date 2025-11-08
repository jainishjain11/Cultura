package com.example.cultura;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;

import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.List;

public class EventDatabaseHelper extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "events.db";
    private static final int DATABASE_VERSION = 1;
    private static final String TABLE_EVENTS = "events";

    private static final String COLUMN_ID = "id";
    private static final String COLUMN_USER_UID = "user_uid";
    private static final String COLUMN_NAME = "name";
    private static final String COLUMN_DATE = "date";
    private static final String COLUMN_TIME = "time";
    private static final String COLUMN_CATEGORY = "category";
    private static final String COLUMN_TYPE = "type";
    private static final String COLUMN_LOCATION = "location";
    private static final String COLUMN_DESCRIPTION = "description";
    private static final String COLUMN_MAX_ATTENDEES = "max_attendees";
    private static final String COLUMN_ORGANIZER_NAME = "organizer_name";
    private static final String COLUMN_ORGANIZER_CONTACT = "organizer_contact";
    private static final String COLUMN_IMAGE = "image";

    private static EventDatabaseHelper instance;

    private EventDatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    public static synchronized EventDatabaseHelper getInstance(Context context) {
        if (instance == null) {
            instance = new EventDatabaseHelper(context.getApplicationContext());
        }
        return instance;
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String CREATE_EVENTS_TABLE = "CREATE TABLE " + TABLE_EVENTS + " ("
                + COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + COLUMN_USER_UID + " TEXT, "
                + COLUMN_NAME + " TEXT, "
                + COLUMN_DATE + " TEXT, "
                + COLUMN_TIME + " TEXT, "
                + COLUMN_CATEGORY + " TEXT, "
                + COLUMN_TYPE + " TEXT, "
                + COLUMN_LOCATION + " TEXT, "
                + COLUMN_DESCRIPTION + " TEXT, "
                + COLUMN_MAX_ATTENDEES + " INTEGER, "
                + COLUMN_ORGANIZER_NAME + " TEXT, "
                + COLUMN_ORGANIZER_CONTACT + " TEXT, "
                + COLUMN_IMAGE + " BLOB)";
        db.execSQL(CREATE_EVENTS_TABLE);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_EVENTS);
        onCreate(db);
    }

    public boolean insertEvent(String userUID, String name, String date, String time, String category, String type,
                               String location, String description, int maxAttendees, String organizer, String contact, Bitmap image) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_USER_UID, userUID);
        values.put(COLUMN_NAME, name);
        values.put(COLUMN_DATE, date);
        values.put(COLUMN_TIME, time);
        values.put(COLUMN_CATEGORY, category);
        values.put(COLUMN_TYPE, type);
        values.put(COLUMN_LOCATION, location);
        values.put(COLUMN_DESCRIPTION, description);
        values.put(COLUMN_MAX_ATTENDEES, maxAttendees);
        values.put(COLUMN_ORGANIZER_NAME, organizer);
        values.put(COLUMN_ORGANIZER_CONTACT, contact);

        if (image != null) {
            ByteArrayOutputStream stream = new ByteArrayOutputStream();
            image.compress(Bitmap.CompressFormat.PNG, 100, stream);
            values.put(COLUMN_IMAGE, stream.toByteArray());
        }

        long result = db.insert(TABLE_EVENTS, null, values);
        db.close();
        return result != -1;
    }

    public List<EventModel> getAllEvents() {
        List<EventModel> eventList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT name, description, date, image FROM " + TABLE_EVENTS, null);

        if (cursor.moveToFirst()) {
            do {
                String name = cursor.getString(0);
                String description = cursor.getString(1);
                String date = cursor.getString(2);
                byte[] image = cursor.getBlob(3);

                eventList.add(new EventModel(name, description, date, image));
            } while (cursor.moveToNext());
        }
        cursor.close();
        return eventList;
    }

    public Cursor getUpcomingEvents() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM " + TABLE_EVENTS + " ORDER BY " + COLUMN_DATE + " ASC", null);
    }

    public Bitmap getImage(int eventId) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_EVENTS, new String[]{COLUMN_IMAGE}, COLUMN_ID + "=?",
                new String[]{String.valueOf(eventId)}, null, null, null);
        if (cursor != null && cursor.moveToFirst()) {
            byte[] imageBytes = cursor.getBlob(0);
            cursor.close();
            return BitmapFactory.decodeByteArray(imageBytes, 0, imageBytes.length);
        }
        return null;
    }

    public void deleteEvent(int eventId) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLE_EVENTS, COLUMN_ID + "=?", new String[]{String.valueOf(eventId)});
        db.close();
    }
}