package com.mihoyo.platform.account.sdk.db;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class AccountDbHelper extends android.database.sqlite.SQLiteOpenHelper {
    private static final int DATABASE_VERSION = 3;
    private static final java.lang.String SQL_CREATE_ENTRIES = "CREATE TABLE IF NOT EXISTS porte_account_table (mid TEXT PRIMARY KEY, aid TEXT, type TEXT, timestamp TEXT, data TEXT)";
    private static java.lang.String dbName = "PORTE_ACCOUNT.db";

    public AccountDbHelper(android.content.Context context) {
        super(context, dbName, (android.database.sqlite.SQLiteDatabase.CursorFactory) null, 3);
    }

    public static void setEnv(com.mihoyo.platform.account.sdk.PorteEnv porteEnv) {
        dbName = java.lang.String.format("PORTE_ACCOUNT_%s.db", porteEnv.toString());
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
    public void onUpgrade(android.database.sqlite.SQLiteDatabase sQLiteDatabase, int i, int i2) throws android.database.SQLException {
        if (i == 1) {
            sQLiteDatabase.execSQL("ALTER TABLE porte_account_table ADD COLUMN type TEXT");
            sQLiteDatabase.execSQL("ALTER TABLE porte_account_table ADD COLUMN timestamp TEXT");
            sQLiteDatabase.execSQL("ALTER TABLE porte_account_table ADD COLUMN aid TEXT");
        } else if (i == 2) {
            sQLiteDatabase.execSQL("ALTER TABLE porte_account_table ADD COLUMN aid TEXT");
        }
    }
}
