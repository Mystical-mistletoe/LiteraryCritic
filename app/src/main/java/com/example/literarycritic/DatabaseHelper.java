package com.example.literarycritic;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {
    private static final String DB_NAME = "book_literary_critic.db";
    private static final String TABLE_BOOKS = "books";
    private static final int DB_VERSION = 3;
    private static final String TABLE_USERS = "users";
    private static final String BOOK_COLUMNS =
            "_id, title, author, genre, year, " +
                    "pages, status, description, " +
                    "created_at";


    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE " + TABLE_USERS + " ("
                + "_id INTEGER PRIMARY KEY AUTOINCREMENT, "
                + "username TEXT NOT NULL UNIQUE COLLATE NOCASE, "
                + "password_hash TEXT NOT NULL, "
                + "created_at INTEGER NOT NULL)");

        db.execSQL("CREATE TABLE " + TABLE_BOOKS + " ("
                + "_id INTEGER PRIMARY KEY AUTOINCREMENT, "
                + "title TEXT NOT NULL, "
                + "author TEXT NOT NULL, "
                + "genre TEXT, "
                + "year INTEGER NOT NULL DEFAULT 0, "
                + "pages INTEGER NOT NULL DEFAULT 0, "
                + "status INTEGER NOT NULL DEFAULT 0, "
                + "description TEXT, "
                + "created_at INTEGER NOT NULL)"
        );
    }
    @Override
    public void onConfigure(SQLiteDatabase db) {
        super.onConfigure(db);
        // включение внешних ключей, чтобы при удалении книги удалялись ее рецензии.
        db.setForeignKeyConstraintsEnabled(true);
    }
    public DatabaseHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }
    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_BOOKS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_USERS);
        onCreate(db);
    }
    public long registerUser(String username, String password)
    {
        String name = username == null ? "" : username.trim();
        ContentValues values = new ContentValues();
        values.put("username", name);
        values.put("password_hash", hashPassword(password));
        values.put("created_at", System.currentTimeMillis());
        return getWritableDatabase().insert(TABLE_USERS, null, values);
    }

    private String hashPassword(String password) {
        return password;
        //TO DO
    }
}
