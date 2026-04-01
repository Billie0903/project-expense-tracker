package com.example.projectexpensetracker;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.Cursor;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {

    // Database Info
    private static final String DATABASE_NAME = "ProjectDB";
    private static final int DATABASE_VERSION = 1;

    // Table & Column Names
    public static final String TABLE_PROJECTS = "projects";
    public static final String COL_ID = "id";
    public static final String COL_NAME = "name";
    public static final String COL_DESC = "description";
    public static final String COL_START = "start_date";
    public static final String COL_END = "end_date";
    public static final String COL_MANAGER = "manager";
    public static final String COL_STATUS = "status";
    public static final String COL_BUDGET = "budget";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    // This creates the table the very first time the app runs
    @Override
    public void onCreate(SQLiteDatabase db) {
        String CREATE_TABLE = "CREATE TABLE " + TABLE_PROJECTS + "("
                + COL_ID + " TEXT PRIMARY KEY,"
                + COL_NAME + " TEXT,"
                + COL_DESC + " TEXT,"
                + COL_START + " TEXT,"
                + COL_END + " TEXT,"
                + COL_MANAGER + " TEXT,"
                + COL_STATUS + " TEXT,"
                + COL_BUDGET + " TEXT" + ")";
        db.execSQL(CREATE_TABLE);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_PROJECTS);
        onCreate(db);
    }

    // The method to actually save a project
    public long addProject(String id, String name, String desc, String start, String end, String manager, String status, String budget) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_ID, id);
        values.put(COL_NAME, name);
        values.put(COL_DESC, desc);
        values.put(COL_START, start);
        values.put(COL_END, end);
        values.put(COL_MANAGER, manager);
        values.put(COL_STATUS, status);
        values.put(COL_BUDGET, budget);

        return db.insert(TABLE_PROJECTS, null, values);
    }
    public Cursor getAllProjects() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM " + TABLE_PROJECTS, null);
    }
}