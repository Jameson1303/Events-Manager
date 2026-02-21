package com.jamielewis.jubamanagementandcatering;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class LocalDatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "jmc_events.db";
    private static final int DATABASE_VERSION = 1;

    public static final String TABLE_EVENTS = "events";
    public static final String COL_ID = "id";
    public static final String COL_NAME = "name";
    public static final String COL_CATEGORY = "category";
    public static final String COL_DATETIME = "date_time";
    public static final String COL_VENUE = "venue";
    public static final String COL_CAPACITY = "capacity";
    public static final String COL_ORGANIZER = "organizer";

    public LocalDatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String createTable = "CREATE TABLE " + TABLE_EVENTS + " (" +
                COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_NAME + " TEXT, " +
                COL_CATEGORY + " TEXT, " +
                COL_DATETIME + " TEXT, " +
                COL_VENUE + " TEXT, " +
                COL_CAPACITY + " INTEGER, " +
                COL_ORGANIZER + " TEXT)";
        db.execSQL(createTable);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_EVENTS);
        onCreate(db);
    }

    public boolean addEvent(String name, String category, String dateTime, String venue, int capacity, String organizer) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put(COL_NAME, name);
        cv.put(COL_CATEGORY, category);
        cv.put(COL_DATETIME, dateTime);
        cv.put(COL_VENUE, venue);
        cv.put(COL_CAPACITY, capacity);
        cv.put(COL_ORGANIZER, organizer);
        long result = db.insert(TABLE_EVENTS, null, cv);
        return result != -1;
    }

    public Cursor getAllEvents() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM " + TABLE_EVENTS, null);
    }
}
