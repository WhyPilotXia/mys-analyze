package org.greenrobot.greendao;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class DbUtils {
    public static int copyAllBytes(java.io.InputStream inputStream, java.io.OutputStream outputStream) throws java.io.IOException {
        byte[] bArr = new byte[4096];
        int i = 0;
        while (true) {
            int i2 = inputStream.read(bArr);
            if (i2 == -1) {
                return i;
            }
            outputStream.write(bArr, 0, i2);
            i += i2;
        }
    }

    public static int executeSqlScript(android.content.Context context, org.greenrobot.greendao.database.Database database, java.lang.String str) throws java.io.IOException {
        return executeSqlScript(context, database, str, true);
    }

    public static int executeSqlStatements(org.greenrobot.greendao.database.Database database, java.lang.String[] strArr) throws android.database.SQLException {
        int i = 0;
        for (java.lang.String str : strArr) {
            java.lang.String strTrim = str.trim();
            if (strTrim.length() > 0) {
                database.execSQL(strTrim);
                i++;
            }
        }
        return i;
    }

    public static int executeSqlStatementsInTx(org.greenrobot.greendao.database.Database database, java.lang.String[] strArr) {
        database.beginTransaction();
        try {
            int iExecuteSqlStatements = executeSqlStatements(database, strArr);
            database.setTransactionSuccessful();
            return iExecuteSqlStatements;
        } finally {
            database.endTransaction();
        }
    }

    public static void logTableDump(android.database.sqlite.SQLiteDatabase sQLiteDatabase, java.lang.String str) {
        android.database.Cursor cursorQuery = sQLiteDatabase.query(str, null, null, null, null, null, null);
        try {
            org.greenrobot.greendao.DaoLog.d(android.database.DatabaseUtils.dumpCursorToString(cursorQuery));
        } finally {
            cursorQuery.close();
        }
    }

    public static byte[] readAllBytes(java.io.InputStream inputStream) throws java.io.IOException {
        java.io.ByteArrayOutputStream byteArrayOutputStream = new java.io.ByteArrayOutputStream();
        copyAllBytes(inputStream, byteArrayOutputStream);
        return byteArrayOutputStream.toByteArray();
    }

    public static byte[] readAsset(android.content.Context context, java.lang.String str) throws java.io.IOException {
        java.io.InputStream inputStreamOpen = context.getResources().getAssets().open(str);
        try {
            return readAllBytes(inputStreamOpen);
        } finally {
            inputStreamOpen.close();
        }
    }

    public static void vacuum(org.greenrobot.greendao.database.Database database) throws android.database.SQLException {
        database.execSQL("VACUUM");
    }

    public static int executeSqlScript(android.content.Context context, org.greenrobot.greendao.database.Database database, java.lang.String str, boolean z) throws java.io.IOException {
        java.lang.String[] strArrSplit = new java.lang.String(readAsset(context, str), "UTF-8").split(";(\\s)*[\n\r]");
        int iExecuteSqlStatementsInTx = z ? executeSqlStatementsInTx(database, strArrSplit) : executeSqlStatements(database, strArrSplit);
        org.greenrobot.greendao.DaoLog.i("Executed " + iExecuteSqlStatementsInTx + " statements from SQL script '" + str + "'");
        return iExecuteSqlStatementsInTx;
    }
}
