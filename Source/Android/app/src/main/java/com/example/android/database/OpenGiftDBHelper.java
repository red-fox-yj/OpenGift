//package com.example.android.database;
//
//import android.content.Context;
//import android.database.sqlite.SQLiteDatabase;
//import android.database.sqlite.SQLiteOpenHelper;
//import androidx.annotation.Nullable;
//
//public class OpenGiftDBHelper extends SQLiteOpenHelper {
//
//    public OpenGiftDBHelper(@Nullable Context context, @Nullable String name, @Nullable SQLiteDatabase.CursorFactory factory, int version) {
//        super(context, name, factory, version);
//    }
//
//    @Override
//    public void onCreate(SQLiteDatabase sqLiteDatabase) {
//        // create table Orders(Id integer primary key, CustomName text, OrderPrice integer, Country text);
//        String sql = "create table model_B1(name varchar(20))";
//        sqLiteDatabase.execSQL(sql);
//    }
//
//    @Override
//    public void onUpgrade(SQLiteDatabase sqLiteDatabase, int i, int i1) {
//        String sql = "DROP TABLE IF EXISTS " + TABLE_NAME;
//        sqLiteDatabase.execSQL(sql);
//        onCreate(sqLiteDatabase);
//    }
//}
