package com.mihoyo.platform.account.miyosummer.debug.db;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class DebugAccountDao {

    @D60.l
    public static final com.mihoyo.platform.account.miyosummer.debug.db.DebugAccountDao INSTANCE = new com.mihoyo.platform.account.miyosummer.debug.db.DebugAccountDao();

    @D60.m
    private static android.database.sqlite.SQLiteDatabase db;

    private DebugAccountDao() {
    }

    public final void delete(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, com.mihoyo.platform.account.miyosummer.debug.db.DebugAccountDbEntry.COLUMN_USERNAME);
        try {
            android.database.sqlite.SQLiteDatabase sQLiteDatabase = db;
            if (sQLiteDatabase != null) {
                sQLiteDatabase.delete(com.mihoyo.platform.account.miyosummer.debug.db.DebugAccountDbEntry.TABLE_NAME, "username=?", new java.lang.String[]{str});
            }
        } catch (java.lang.Exception e) {
            e.printStackTrace();
        }
    }

    @D60.m
    public final java.util.List<java.lang.String> getAll() {
        android.database.sqlite.SQLiteDatabase sQLiteDatabase;
        android.database.Cursor cursorQuery;
        java.util.ArrayList arrayList = new java.util.ArrayList();
        try {
            sQLiteDatabase = db;
        } catch (java.lang.Exception e) {
            e.printStackTrace();
        }
        if (sQLiteDatabase != null && (cursorQuery = sQLiteDatabase.query(com.mihoyo.platform.account.miyosummer.debug.db.DebugAccountDbEntry.TABLE_NAME, new java.lang.String[]{com.mihoyo.platform.account.miyosummer.debug.db.DebugAccountDbEntry.COLUMN_USERNAME, "password"}, null, null, null, null, null)) != null) {
            while (cursorQuery.moveToNext()) {
                java.lang.String string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow(com.mihoyo.platform.account.miyosummer.debug.db.DebugAccountDbEntry.COLUMN_USERNAME));
                kotlin.jvm.internal.K.o(string, com.mihoyo.platform.account.miyosummer.debug.db.DebugAccountDbEntry.COLUMN_USERNAME);
                arrayList.add(string);
            }
            cursorQuery.close();
            return Ny.N.b1(arrayList);
        }
        return null;
    }

    public final void init() {
        com.mihoyo.platform.account.sdk.PorteInfo porteInfo = com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE;
        com.mihoyo.platform.account.miyosummer.debug.db.DebugDbHelper.setEnv(porteInfo.getEnv());
        db = new com.mihoyo.platform.account.miyosummer.debug.db.DebugDbHelper(porteInfo.getApplicationContext()).getWritableDatabase();
    }

    @D60.l
    public final java.lang.String query(@D60.l java.lang.String str) {
        android.database.Cursor cursorQuery;
        kotlin.jvm.internal.K.p(str, com.mihoyo.platform.account.miyosummer.debug.db.DebugAccountDbEntry.COLUMN_USERNAME);
        try {
            android.database.sqlite.SQLiteDatabase sQLiteDatabase = db;
            if (sQLiteDatabase != null && (cursorQuery = sQLiteDatabase.query(com.mihoyo.platform.account.miyosummer.debug.db.DebugAccountDbEntry.TABLE_NAME, new java.lang.String[]{com.mihoyo.platform.account.miyosummer.debug.db.DebugAccountDbEntry.COLUMN_USERNAME, "password"}, "username=?", new java.lang.String[]{str}, null, null, null)) != null && cursorQuery.moveToFirst()) {
                java.lang.String string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("password"));
                cursorQuery.close();
                kotlin.jvm.internal.K.o(string, "password");
                return string;
            }
        } catch (java.lang.Exception e) {
            e.printStackTrace();
        }
        return "";
    }

    public final void saveOrUpdate(@D60.l java.lang.String str, @D60.l java.lang.String str2) {
        kotlin.jvm.internal.K.p(str, com.mihoyo.platform.account.miyosummer.debug.db.DebugAccountDbEntry.COLUMN_USERNAME);
        kotlin.jvm.internal.K.p(str2, "password");
        try {
            android.content.ContentValues contentValues = new android.content.ContentValues();
            contentValues.put(com.mihoyo.platform.account.miyosummer.debug.db.DebugAccountDbEntry.COLUMN_USERNAME, str);
            contentValues.put("password", str2);
            android.database.sqlite.SQLiteDatabase sQLiteDatabase = db;
            if (sQLiteDatabase != null) {
                sQLiteDatabase.replace(com.mihoyo.platform.account.miyosummer.debug.db.DebugAccountDbEntry.TABLE_NAME, null, contentValues);
            }
            android.util.Log.i("DebugAccountDao", "save " + str);
        } catch (java.lang.Exception e) {
            e.printStackTrace();
        }
    }
}
