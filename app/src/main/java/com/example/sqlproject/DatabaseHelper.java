package com.example.sqlproject;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;

public class DatabaseHelper extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "UserDB.db";
    private static final int DATABASE_VERSION = 1;
    private static final String TABLE_NAME = "users";
    private static final String COL_ID = "id";
    private static final String COL_USERNAME = "username";
    private static final String COL_PASSWORD = "password";

    public DatabaseHelper(Context context){
        super(context,DATABASE_NAME, null,DATABASE_VERSION);

    }

    @Override
    public void onCreate(SQLiteDatabase db){
        String createTable = "CREATE TABLE " +TABLE_NAME+"("+
                COL_ID + "INTEGER PRIMARY KEY AUTOINCREMENT,"+
                COL_USERNAME + "TEXT UNIQUE,"+
                COL_PASSWORD + "TEXT)";
        db.execSQL(createTable);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion){
        db.execSQL("DROP TABLE IF EXISTS " +TABLE_NAME);
        onCreate(db);
    }

    //Add new user (Registration)
    public boolean addUser(String username,String password){
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_USERNAME,username);
        values.put(COL_PASSWORD,password);

        long result = db.insert(TABLE_NAME,null, values);
        Log.d("Registration","Insert:"+ result);
        return false;
    }


    //Check user credentials (login)
    public boolean checkUser(String username, String password){
        SQLiteDatabase db = this.getReadableDatabase();
        String[] columns = {COL_ID};
        String selection = COL_USERNAME+"=? AND"+COL_PASSWORD+"=?";
        String[] selectionArgs = {username,password};

        Cursor cursor = db.query(TABLE_NAME,columns,selection,selectionArgs,null,null,null);
        int count = cursor.getCount();
        cursor.close();
        return count > 0;
    }

    //Update password
    public boolean updatePassword(String username, String newPassword){
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_PASSWORD, newPassword);

        int rowsAffected = db.update(TABLE_NAME, values,
                COL_USERNAME + "=?", new String[]{username});
        return rowsAffected > 0;
    }

    //Get user by username
    public User getUser(String username){
        SQLiteDatabase db = this.getReadableDatabase();
        String query = "SELECT * FROM " +TABLE_NAME + " WHERE " +COL_USERNAME +"=?";
        Cursor cursor = db.rawQuery(query, new String[]{username});

        User user = null;
        if (cursor.moveToFirst()){
            user = new User();
            user.setId(cursor.getInt(cursor.getColumnIndex(COL_ID)));
            user.setUsername(cursor.getString(cursor.getColumnIndex(COL_USERNAME)));
            user.setPassword(cursor.getString(cursor.getColumnIndex(COL_PASSWORD)));
        }
        cursor.close();
        return user;

    }

}
