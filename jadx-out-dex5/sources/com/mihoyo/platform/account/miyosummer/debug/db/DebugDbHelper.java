package com.mihoyo.platform.account.miyosummer.debug.db;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class DebugDbHelper extends android.database.sqlite.SQLiteOpenHelper {
    private static final int DATABASE_VERSION = 1;
    private static final java.lang.String SQL_CREATE_ENTRIES = "CREATE TABLE IF NOT EXISTS porte_mys_debug_account_table (username TEXT PRIMARY KEY, password TEXT)";
    private static java.lang.String dbName = "PORTE_MYS_DEBUG_ACCOUNT.db";

    public DebugDbHelper(android.content.Context context) {
        super(context, dbName, (android.database.sqlite.SQLiteDatabase.CursorFactory) null, 1);
    }

    public static void setEnv(com.mihoyo.platform.account.sdk.PorteEnv porteEnv) {
        dbName = java.lang.String.format("PORTE_MYS_DEBUG_ACCOUNT_%s.db", porteEnv.toString());
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(android.database.sqlite.SQLiteDatabase sQLiteDatabase) throws android.database.SQLException {
        sQLiteDatabase.execSQL(SQL_CREATE_ENTRIES);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onDowngrade(android.database.sqlite.SQLiteDatabase sQLiteDatabase, int i, int i2) {
        super.onDowngrade(sQLiteDatabase, i, i2);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(android.database.sqlite.SQLiteDatabase sQLiteDatabase, int i, int i2) {
    }
}
