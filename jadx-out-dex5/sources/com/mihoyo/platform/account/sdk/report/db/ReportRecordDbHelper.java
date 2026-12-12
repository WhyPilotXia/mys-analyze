package com.mihoyo.platform.account.sdk.report.db;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
class ReportRecordDbHelper extends android.database.sqlite.SQLiteOpenHelper {
    public static final java.lang.String DATABASE_NAME = "PORTE_EVENT_REPORT.db";
    public static final int DATABASE_VERSION = 1;
    public static final java.lang.String SQL_CREATE_ENTRIES = "CREATE TABLE porte_event_report (_id INTEGER PRIMARY KEY,event TEXT)";
    public static final java.lang.String SQL_DELETE_ENTRIES = "DROP TABLE IF EXISTS porte_event_report";

    public ReportRecordDbHelper(android.content.Context context) {
        super(context, DATABASE_NAME, (android.database.sqlite.SQLiteDatabase.CursorFactory) null, 1);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(android.database.sqlite.SQLiteDatabase sQLiteDatabase) throws android.database.SQLException {
        sQLiteDatabase.execSQL(SQL_CREATE_ENTRIES);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onDowngrade(android.database.sqlite.SQLiteDatabase sQLiteDatabase, int i, int i2) {
        try {
            super.onDowngrade(sQLiteDatabase, i, i2);
        } catch (java.lang.Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(android.database.sqlite.SQLiteDatabase sQLiteDatabase, int i, int i2) {
    }
}
