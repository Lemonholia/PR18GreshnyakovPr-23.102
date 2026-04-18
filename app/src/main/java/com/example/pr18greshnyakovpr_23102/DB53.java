package com.example.pr18greshnyakovpr_23102;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DB53 {
    private static final String DB_NAME = "mydb";
    private static final int DB_VERSION = 1;

    // Компании
    private static final String COMPANY_TABLE = "company";
    public static final String COMPANY_COLUMN_ID = "_id";
    public static final String COMPANY_COLUMN_NAME = "name";

    // Телефоны
    private static final String PHONE_TABLE = "phone";
    public static final String PHONE_COLUMN_ID = "_id";
    public static final String PHONE_COLUMN_NAME = "name";
    public static final String PHONE_COLUMN_COMPANY = "company";

    private final Context mCtx;
    private DBHelper mDBHelper;
    private SQLiteDatabase mDB;

    public DB53(Context ctx) { mCtx = ctx; }

    public void open() {
        mDBHelper = new DBHelper(mCtx, DB_NAME, null, DB_VERSION);
        mDB = mDBHelper.getWritableDatabase();
    }

    public void close() { if (mDBHelper != null) mDBHelper.close(); }

    public Cursor getCompanyData() {
        return mDB.query(COMPANY_TABLE, null, null, null, null, null, null);
    }

    public Cursor getPhoneData(long companyID) {
        return mDB.query(PHONE_TABLE, null, PHONE_COLUMN_COMPANY + " = " + companyID, null, null, null, null);
    }

    private class DBHelper extends SQLiteOpenHelper {
        public DBHelper(Context context, String name, SQLiteDatabase.CursorFactory factory, int version) {
            super(context, name, factory, version);
        }

        @Override
        public void onCreate(SQLiteDatabase db) {
            db.execSQL("create table " + COMPANY_TABLE + "(" + COMPANY_COLUMN_ID + " integer primary key, "
                    + COMPANY_COLUMN_NAME + " text);");

            db.execSQL("create table " + PHONE_TABLE + "(" + PHONE_COLUMN_ID + " integer primary key autoincrement, "
                    + PHONE_COLUMN_NAME + " text, " + PHONE_COLUMN_COMPANY + " integer);");

            // Заполнение
            String[] companies = {"HTC", "Samsung", "LG"};
            for (int i = 0; i < companies.length; i++) {
                ContentValues cv = new ContentValues();
                cv.put(COMPANY_COLUMN_ID, i + 1);
                cv.put(COMPANY_COLUMN_NAME, companies[i]);
                db.insert(COMPANY_TABLE, null, cv);
            }

            String[] phonesHTC = {"Sensation", "Desire", "Wildfire", "Hero"};
            String[] phonesSamsung = {"Galaxy S II", "Galaxy Nexus", "Wave"};
            String[] phonesLG = {"Optimus", "Optimus Link", "Optimus Black", "Optimus One"};

            for (String name : phonesHTC) insertPhone(db, 1, name);
            for (String name : phonesSamsung) insertPhone(db, 2, name);
            for (String name : phonesLG) insertPhone(db, 3, name);
        }

        private void insertPhone(SQLiteDatabase db, int companyId, String name) {
            ContentValues cv = new ContentValues();
            cv.put(PHONE_COLUMN_COMPANY, companyId);
            cv.put(PHONE_COLUMN_NAME, name);
            db.insert(PHONE_TABLE, null, cv);
        }

        @Override
        public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {}
    }
}
