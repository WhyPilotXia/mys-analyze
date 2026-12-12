package com.mihoyo.platform.account.sdk.report.db;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class ReportEventDao {

    @D60.l
    public static final com.mihoyo.platform.account.sdk.report.db.ReportEventDao INSTANCE = new com.mihoyo.platform.account.sdk.report.db.ReportEventDao();

    @D60.m
    private static android.database.sqlite.SQLiteDatabase db;

    private ReportEventDao() {
    }

    public final void cleanUp() {
        try {
            android.database.sqlite.SQLiteDatabase sQLiteDatabase = db;
            if (sQLiteDatabase != null) {
                sQLiteDatabase.delete(com.mihoyo.platform.account.sdk.report.db.ReportEntry.TABLE_NAME, null, null);
            }
        } catch (java.lang.Exception e) {
            com.mihoyo.platform.account.sdk.utils.PorteLogUtils.INSTANCE.reportError(Ky.q.i(e));
        }
    }

    public final int count() {
        try {
            android.database.sqlite.SQLiteDatabase sQLiteDatabase = db;
            android.database.Cursor cursorQuery = sQLiteDatabase != null ? sQLiteDatabase.query(com.mihoyo.platform.account.sdk.report.db.ReportEntry.TABLE_NAME, null, null, null, null, null, null) : null;
            try {
                android.database.Cursor cursor = cursorQuery;
                int count = cursor != null ? cursor.getCount() : 0;
                fz.c.a(cursorQuery, (java.lang.Throwable) null);
                return count;
            } finally {
            }
        } catch (java.lang.Exception e) {
            com.mihoyo.platform.account.sdk.utils.PorteLogUtils.INSTANCE.reportWarning("report count failed: " + e.getMessage());
            return 0;
        }
    }

    public final void deleteOldestEvents(int i) throws android.database.SQLException {
        try {
            java.lang.String str = "DELETE from porte_event_report where _id IN (Select _id from porte_event_report limit " + i + ')';
            android.database.sqlite.SQLiteDatabase sQLiteDatabase = db;
            if (sQLiteDatabase != null) {
                sQLiteDatabase.execSQL(str);
            }
        } catch (java.lang.Exception e) {
            com.mihoyo.platform.account.sdk.utils.PorteLogUtils.INSTANCE.reportWarning("report delete failed: " + e.getMessage());
        }
    }

    public final void init(@D60.l android.content.Context context) {
        kotlin.jvm.internal.K.p(context, "context");
        db = new com.mihoyo.platform.account.sdk.report.db.ReportRecordDbHelper(context).getWritableDatabase();
    }

    public final void insert(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "event");
        try {
            android.content.ContentValues contentValues = new android.content.ContentValues();
            contentValues.put("event", str);
            android.database.sqlite.SQLiteDatabase sQLiteDatabase = db;
            if (sQLiteDatabase != null) {
                sQLiteDatabase.insert(com.mihoyo.platform.account.sdk.report.db.ReportEntry.TABLE_NAME, null, contentValues);
            }
        } catch (java.lang.Exception e) {
            e.printStackTrace();
        }
    }

    @D60.l
    public final java.util.ArrayList<java.lang.String> queryCountEvents(int i) {
        try {
            android.database.sqlite.SQLiteDatabase sQLiteDatabase = db;
            android.database.Cursor cursorQuery = sQLiteDatabase != null ? sQLiteDatabase.query(com.mihoyo.platform.account.sdk.report.db.ReportEntry.TABLE_NAME, null, null, null, null, null, null, java.lang.String.valueOf(i)) : null;
            try {
                android.database.Cursor cursor = cursorQuery;
                if (cursor == null) {
                    java.util.ArrayList<java.lang.String> arrayList = new java.util.ArrayList<>();
                    fz.c.a(cursorQuery, (java.lang.Throwable) null);
                    return arrayList;
                }
                if (cursor.getCount() == 0) {
                    java.util.ArrayList<java.lang.String> arrayList2 = new java.util.ArrayList<>();
                    fz.c.a(cursorQuery, (java.lang.Throwable) null);
                    return arrayList2;
                }
                int columnIndex = cursor.getColumnIndex("event");
                java.util.ArrayList<java.lang.String> arrayList3 = new java.util.ArrayList<>();
                while (cursor.moveToNext()) {
                    arrayList3.add(cursor.getString(columnIndex));
                }
                fz.c.a(cursorQuery, (java.lang.Throwable) null);
                return arrayList3;
            } finally {
            }
        } catch (java.lang.Exception e) {
            com.mihoyo.platform.account.sdk.utils.PorteLogUtils.INSTANCE.reportWarning("report query failed: " + e.getMessage());
            return new java.util.ArrayList<>();
        }
    }
}
