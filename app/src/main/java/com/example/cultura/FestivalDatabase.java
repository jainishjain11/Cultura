package com.example.cultura;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class FestivalDatabase extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "FestivalDB";
    private static final int DATABASE_VERSION = 1;
    private static final String TABLE_NAME = "festivals";

    private static final String COLUMN_ID = "id";
    private static final String COLUMN_NAME = "name";
    private static final String COLUMN_DATE = "date";
    private static final String COLUMN_RITUALS = "rituals";
    private static final String COLUMN_FOOD = "food";
    private static final String COLUMN_ATTIRE = "attire";
    private static final String COLUMN_DANCE = "dance";
    private static final String COLUMN_SPIRITUAL = "spiritual";
    private static final String COLUMN_TABOOS = "taboos";
    private static final String COLUMN_HISTORY = "history";
    private static final String COLUMN_COMMUNITY = "community";
    private static final String COLUMN_WISHES = "wishes";

    public FestivalDatabase(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String createTable = "CREATE TABLE " + TABLE_NAME + " (" +
                COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COLUMN_NAME + " TEXT NOT NULL, " +
                COLUMN_DATE + " TEXT, " +
                COLUMN_RITUALS + " TEXT, " +
                COLUMN_FOOD + " TEXT, " +
                COLUMN_ATTIRE + " TEXT, " +
                COLUMN_DANCE + " TEXT, " +
                COLUMN_SPIRITUAL + " TEXT, " +
                COLUMN_TABOOS + " TEXT, " +
                COLUMN_HISTORY + " TEXT, " +
                COLUMN_COMMUNITY + " TEXT, " +
                COLUMN_WISHES + " TEXT)";
        db.execSQL(createTable);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_NAME);
        onCreate(db);
    }
    public Cursor getFestivalByName(String name) {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM festivals WHERE name = ?", new String[]{name});
    }


    public boolean insertFestival(String name, String date, String rituals, String food, String attire, String dance,
                                  String spiritual, String taboos, String history, String community, String wishes) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_NAME, name);
        values.put(COLUMN_DATE, date);
        values.put(COLUMN_RITUALS, rituals);
        values.put(COLUMN_FOOD, food);
        values.put(COLUMN_ATTIRE, attire);
        values.put(COLUMN_DANCE, dance);
        values.put(COLUMN_SPIRITUAL, spiritual);
        values.put(COLUMN_TABOOS, taboos);
        values.put(COLUMN_HISTORY, history);
        values.put(COLUMN_COMMUNITY, community);
        values.put(COLUMN_WISHES, wishes);

        long result = db.insert(TABLE_NAME, null, values);
        return result != -1;
    }

    public Cursor searchFestival(String festivalName) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_NAME + " WHERE " + COLUMN_NAME + "=?", new String[]{festivalName});

        if (cursor != null && cursor.getCount() > 0) {
            return cursor;
        } else {
            return null; // Handle this case in your calling function
        }
    }
}
