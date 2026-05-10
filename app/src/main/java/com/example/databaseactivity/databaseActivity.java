package com.example.databaseactivity;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

import java.util.ArrayList;

public class databaseActivity extends SQLiteOpenHelper {
    public static  final String db="Student_Details";
    public static final String tb="Student";
    public static final String col1="Regno";
    public static final String col2="Name";

    ArrayList arr=new ArrayList(10);

    public databaseActivity(@Nullable Context context) {
        super(context,db,null,1);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String query;
        query="create table "+tb+"("+col1+" text,"+col2+" text)";
        db.execSQL(query);

    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

    }
    public void insert(String Regno,String Name){
        SQLiteDatabase db=getWritableDatabase();
        ContentValues cv=new ContentValues();
        cv.put(col1,Regno);
        cv.put(col2,Name);
        db.insert(tb,null,cv);

    }
    public ArrayList view(){
        SQLiteDatabase db=getReadableDatabase();
        Cursor cs=db.rawQuery("select * from "+tb,null);
        while(cs.moveToNext())
        {
            arr.add(cs.getString(0)+"\t\t "+cs.getString(1));
        }
        return arr;
    }
}