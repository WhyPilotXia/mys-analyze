package com.mihoyo.platform.account.sdk.db;

@kotlin.jvm.internal.r0({"SMAP\nAccountDao.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AccountDao.kt\ncom/mihoyo/platform/account/sdk/db/AccountDao\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,341:1\n1855#2,2:342\n*S KotlinDebug\n*F\n+ 1 AccountDao.kt\ncom/mihoyo/platform/account/sdk/db/AccountDao\n*L\n271#1:342,2\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class AccountDao {
    private static final int ERR_CODE_DELETE = -4;
    private static final int ERR_CODE_QUERY = -3;
    private static final int ERR_CODE_SAVE = -2;

    @D60.l
    public static final com.mihoyo.platform.account.sdk.db.AccountDao INSTANCE = new com.mihoyo.platform.account.sdk.db.AccountDao();

    @D60.m
    private static android.database.sqlite.SQLiteDatabase db;

    private AccountDao() {
    }

    private final java.lang.String generateKey(java.lang.String str, int i) {
        if (i != com.mihoyo.platform.account.sdk.constant.LoginType.TAP_LOGIN.getType()) {
            return str;
        }
        return "tap_" + str;
    }

    public static /* synthetic */ java.lang.String getLatest$default(com.mihoyo.platform.account.sdk.db.AccountDao accountDao, boolean z, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        return accountDao.getLatest(z);
    }

    public final boolean accountExist(@D60.l java.lang.String str, int i) {
        android.database.Cursor cursorQuery;
        kotlin.jvm.internal.K.p(str, "primaryId");
        try {
            java.lang.String strGenerateKey = generateKey(str, i);
            android.database.sqlite.SQLiteDatabase sQLiteDatabase = db;
            if (sQLiteDatabase != null && (cursorQuery = sQLiteDatabase.query(com.mihoyo.platform.account.sdk.db.AccountDbEntry.TABLE_NAME, new java.lang.String[]{com.mihoyo.platform.account.sdk.db.AccountDbEntry.COLUMN_MID, "data"}, "mid=?", new java.lang.String[]{strGenerateKey}, null, null, null)) != null && cursorQuery.moveToFirst()) {
                cursorQuery.close();
                return true;
            }
        } catch (java.lang.Exception e) {
            com.mihoyo.platform.account.sdk.utils.PorteLogUtils.INSTANCE.e(Ky.q.i(e));
            com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE.alarm("db", (16 & 2) != 0 ? null : "query", -3, Ky.q.i(e), (16 & 16) != 0 ? null : null);
        }
        return false;
    }

    public final void cleanUp() {
        try {
            android.database.sqlite.SQLiteDatabase sQLiteDatabase = db;
            if (sQLiteDatabase != null) {
                sQLiteDatabase.delete(com.mihoyo.platform.account.sdk.db.AccountDbEntry.TABLE_NAME, null, null);
            }
        } catch (java.lang.Exception e) {
            com.mihoyo.platform.account.sdk.utils.PorteLogUtils.INSTANCE.e(Ky.q.i(e));
            com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE.alarm("db", (16 & 2) != 0 ? null : "delete", -4, Ky.q.i(e), (16 & 16) != 0 ? null : null);
        }
    }

    public final int currentNumbers() {
        android.database.sqlite.SQLiteDatabase sQLiteDatabase;
        android.database.Cursor cursorQuery;
        int i = 0;
        try {
            sQLiteDatabase = db;
        } catch (java.lang.Exception e) {
            com.mihoyo.platform.account.sdk.utils.PorteLogUtils.INSTANCE.e(Ky.q.i(e));
            com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE.alarm("db", (16 & 2) != 0 ? null : "query", -3, Ky.q.i(e), (16 & 16) != 0 ? null : null);
        }
        if (sQLiteDatabase != null && (cursorQuery = sQLiteDatabase.query(com.mihoyo.platform.account.sdk.db.AccountDbEntry.TABLE_NAME, new java.lang.String[]{com.mihoyo.platform.account.sdk.db.AccountDbEntry.COLUMN_MID, "data"}, null, null, null, null, null)) != null) {
            while (cursorQuery.moveToNext()) {
                i++;
            }
            cursorQuery.close();
            return i;
        }
        return 0;
    }

    public final void delete(@D60.l java.lang.String str, int i) {
        kotlin.jvm.internal.K.p(str, "primaryId");
        delete(generateKey(str, i));
    }

    public final void deleteOldestOne() {
        android.database.Cursor cursorQuery;
        try {
            android.database.sqlite.SQLiteDatabase sQLiteDatabase = db;
            if (sQLiteDatabase == null || (cursorQuery = sQLiteDatabase.query(com.mihoyo.platform.account.sdk.db.AccountDbEntry.TABLE_NAME, new java.lang.String[]{com.mihoyo.platform.account.sdk.db.AccountDbEntry.COLUMN_MID, com.mihoyo.platform.account.sdk.db.AccountDbEntry.COLUMN_TIMESTAMP, "data"}, null, null, null, null, com.mihoyo.platform.account.sdk.db.AccountDbEntry.COLUMN_TIMESTAMP)) == null || !cursorQuery.moveToFirst()) {
                return;
            }
            java.lang.String string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow(com.mihoyo.platform.account.sdk.db.AccountDbEntry.COLUMN_MID));
            cursorQuery.close();
            android.database.sqlite.SQLiteDatabase sQLiteDatabase2 = db;
            if (sQLiteDatabase2 != null) {
                sQLiteDatabase2.delete(com.mihoyo.platform.account.sdk.db.AccountDbEntry.TABLE_NAME, "mid=?", new java.lang.String[]{string});
            }
        } catch (java.lang.Exception e) {
            com.mihoyo.platform.account.sdk.utils.PorteLogUtils.INSTANCE.e(Ky.q.i(e));
            com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE.alarm("db", (16 & 2) != 0 ? null : "delete", -4, Ky.q.i(e), (16 & 16) != 0 ? null : null);
        }
    }

    @D60.l
    public final java.util.List<java.lang.String> getAll() {
        android.database.sqlite.SQLiteDatabase sQLiteDatabase;
        android.database.Cursor cursorQuery;
        java.lang.String strDecrypt;
        java.util.ArrayList arrayList = new java.util.ArrayList();
        java.util.ArrayList arrayList2 = new java.util.ArrayList();
        try {
            sQLiteDatabase = db;
        } catch (java.lang.Exception e) {
            com.mihoyo.platform.account.sdk.utils.PorteLogUtils.INSTANCE.e(Ky.q.i(e));
            com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE.alarm("db", (16 & 2) != 0 ? null : "query", -3, Ky.q.i(e), (16 & 16) != 0 ? null : null);
        }
        if (sQLiteDatabase != null && (cursorQuery = sQLiteDatabase.query(com.mihoyo.platform.account.sdk.db.AccountDbEntry.TABLE_NAME, new java.lang.String[]{com.mihoyo.platform.account.sdk.db.AccountDbEntry.COLUMN_MID, com.mihoyo.platform.account.sdk.db.AccountDbEntry.COLUMN_TIMESTAMP, "data"}, null, null, null, null, com.mihoyo.platform.account.sdk.db.AccountDbEntry.COLUMN_TIMESTAMP)) != null) {
            while (cursorQuery.moveToNext()) {
                java.lang.String string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("data"));
                try {
                    com.mihoyo.platform.account.sdk.utils.CryptoUtils cryptoUtils = com.mihoyo.platform.account.sdk.utils.CryptoUtils.INSTANCE;
                    kotlin.jvm.internal.K.o(string, "encData");
                    strDecrypt = cryptoUtils.decrypt(string);
                } catch (java.lang.Exception e2) {
                    java.lang.String string2 = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow(com.mihoyo.platform.account.sdk.db.AccountDbEntry.COLUMN_MID));
                    kotlin.jvm.internal.K.o(string2, "key");
                    arrayList2.add(string2);
                    com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE.alarm("db", (16 & 2) != 0 ? null : "query", -3, Ky.q.i(e2), (16 & 16) != 0 ? null : null);
                    strDecrypt = null;
                }
                if (strDecrypt != null) {
                    arrayList.add(strDecrypt);
                }
            }
            cursorQuery.close();
            java.util.Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                INSTANCE.delete((java.lang.String) it.next());
            }
            return arrayList;
        }
        return arrayList;
    }

    @D60.l
    public final java.lang.String getLatest(boolean z) {
        java.lang.String[] strArr;
        android.database.Cursor cursorQuery;
        java.lang.String strDecrypt = null;
        java.lang.String str = z ? null : "type<>?";
        if (z) {
            strArr = null;
        } else {
            try {
                strArr = new java.lang.String[]{java.lang.String.valueOf(com.mihoyo.platform.account.sdk.constant.LoginType.TAP_LOGIN.getType())};
            } catch (java.lang.Exception e) {
                com.mihoyo.platform.account.sdk.utils.PorteLogUtils.INSTANCE.e(Ky.q.i(e));
                com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE.alarm("db", (16 & 2) != 0 ? null : "query", -3, Ky.q.i(e), (16 & 16) != 0 ? null : null);
            }
        }
        android.database.sqlite.SQLiteDatabase sQLiteDatabase = db;
        if (sQLiteDatabase != null && (cursorQuery = sQLiteDatabase.query(com.mihoyo.platform.account.sdk.db.AccountDbEntry.TABLE_NAME, new java.lang.String[]{com.mihoyo.platform.account.sdk.db.AccountDbEntry.COLUMN_MID, com.mihoyo.platform.account.sdk.db.AccountDbEntry.COLUMN_TIMESTAMP, "data"}, str, strArr, null, null, com.mihoyo.platform.account.sdk.db.AccountDbEntry.COLUMN_TIMESTAMP)) != null && cursorQuery.moveToLast()) {
            java.lang.String string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("data"));
            try {
                com.mihoyo.platform.account.sdk.utils.CryptoUtils cryptoUtils = com.mihoyo.platform.account.sdk.utils.CryptoUtils.INSTANCE;
                kotlin.jvm.internal.K.o(string, "encData");
                strDecrypt = cryptoUtils.decrypt(string);
            } catch (java.lang.Exception e2) {
                java.lang.String string2 = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow(com.mihoyo.platform.account.sdk.db.AccountDbEntry.COLUMN_MID));
                kotlin.jvm.internal.K.o(string2, "key");
                delete(string2);
                com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE.alarm("db", (16 & 2) != 0 ? null : "query", -3, Ky.q.i(e2), (16 & 16) != 0 ? null : null);
            }
            cursorQuery.close();
            return strDecrypt == null ? "" : strDecrypt;
        }
        return "";
    }

    public final void init(@D60.l android.content.Context context) {
        kotlin.jvm.internal.K.p(context, "context");
        db = new com.mihoyo.platform.account.sdk.db.AccountDbHelper(context).getWritableDatabase();
    }

    @D60.l
    public final java.lang.String query(@D60.l java.lang.String str, int i) {
        android.database.Cursor cursorQuery;
        java.lang.String strDecrypt;
        kotlin.jvm.internal.K.p(str, "primaryId");
        try {
            java.lang.String strGenerateKey = generateKey(str, i);
            android.database.sqlite.SQLiteDatabase sQLiteDatabase = db;
            if (sQLiteDatabase != null && (cursorQuery = sQLiteDatabase.query(com.mihoyo.platform.account.sdk.db.AccountDbEntry.TABLE_NAME, new java.lang.String[]{com.mihoyo.platform.account.sdk.db.AccountDbEntry.COLUMN_MID, "data"}, "mid=?", new java.lang.String[]{strGenerateKey}, null, null, null)) != null && cursorQuery.moveToFirst()) {
                java.lang.String string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("data"));
                try {
                    com.mihoyo.platform.account.sdk.utils.CryptoUtils cryptoUtils = com.mihoyo.platform.account.sdk.utils.CryptoUtils.INSTANCE;
                    kotlin.jvm.internal.K.o(string, "encData");
                    strDecrypt = cryptoUtils.decrypt(string);
                } catch (java.lang.Exception e) {
                    java.lang.String string2 = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow(com.mihoyo.platform.account.sdk.db.AccountDbEntry.COLUMN_MID));
                    kotlin.jvm.internal.K.o(string2, "cursor.getString(cursor.…countDbEntry.COLUMN_MID))");
                    delete(string2);
                    com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE.alarm("db", (16 & 2) != 0 ? null : "query", -3, Ky.q.i(e), (16 & 16) != 0 ? null : null);
                    strDecrypt = null;
                }
                cursorQuery.close();
                return strDecrypt == null ? "" : strDecrypt;
            }
        } catch (java.lang.Exception e2) {
            com.mihoyo.platform.account.sdk.utils.PorteLogUtils.INSTANCE.e(Ky.q.i(e2));
            com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE.alarm("db", (16 & 2) != 0 ? null : "query", -3, Ky.q.i(e2), (16 & 16) != 0 ? null : null);
        }
        return "";
    }

    @D60.l
    public final java.lang.String queryByAid(@D60.l java.lang.String str) {
        android.database.Cursor cursorQuery;
        java.lang.String strDecrypt;
        kotlin.jvm.internal.K.p(str, com.mihoyo.platform.account.sdk.db.AccountDbEntry.COLUMN_AID);
        try {
            android.database.sqlite.SQLiteDatabase sQLiteDatabase = db;
            if (sQLiteDatabase != null && (cursorQuery = sQLiteDatabase.query(com.mihoyo.platform.account.sdk.db.AccountDbEntry.TABLE_NAME, new java.lang.String[]{com.mihoyo.platform.account.sdk.db.AccountDbEntry.COLUMN_AID, "type", "data"}, "aid=? and type<>?", new java.lang.String[]{str, java.lang.String.valueOf(com.mihoyo.platform.account.sdk.constant.LoginType.TAP_LOGIN.getType())}, null, null, null)) != null && cursorQuery.moveToFirst()) {
                java.lang.String string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("data"));
                try {
                    com.mihoyo.platform.account.sdk.utils.CryptoUtils cryptoUtils = com.mihoyo.platform.account.sdk.utils.CryptoUtils.INSTANCE;
                    kotlin.jvm.internal.K.o(string, "encData");
                    strDecrypt = cryptoUtils.decrypt(string);
                } catch (java.lang.Exception e) {
                    java.lang.String string2 = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow(com.mihoyo.platform.account.sdk.db.AccountDbEntry.COLUMN_MID));
                    kotlin.jvm.internal.K.o(string2, "cursor.getString(cursor.…countDbEntry.COLUMN_MID))");
                    delete(string2);
                    com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE.alarm("db", (16 & 2) != 0 ? null : "query", -3, Ky.q.i(e), (16 & 16) != 0 ? null : null);
                    strDecrypt = null;
                }
                cursorQuery.close();
                return strDecrypt == null ? "" : strDecrypt;
            }
        } catch (java.lang.Exception e2) {
            com.mihoyo.platform.account.sdk.utils.PorteLogUtils.INSTANCE.e(Ky.q.i(e2));
            com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE.alarm("db", (16 & 2) != 0 ? null : "query", -3, Ky.q.i(e2), (16 & 16) != 0 ? null : null);
        }
        return "";
    }

    public final void replace(@D60.l java.lang.String str, @D60.l java.lang.String str2, int i, @D60.l java.lang.String str3, @D60.l java.lang.String str4) {
        kotlin.jvm.internal.K.p(str, "primaryId");
        kotlin.jvm.internal.K.p(str2, com.mihoyo.platform.account.sdk.db.AccountDbEntry.COLUMN_AID);
        kotlin.jvm.internal.K.p(str3, com.mihoyo.platform.account.sdk.db.AccountDbEntry.COLUMN_TIMESTAMP);
        kotlin.jvm.internal.K.p(str4, "data");
        try {
            android.content.ContentValues contentValues = new android.content.ContentValues();
            try {
                contentValues.put(com.mihoyo.platform.account.sdk.db.AccountDbEntry.COLUMN_MID, generateKey(str, i));
                contentValues.put(com.mihoyo.platform.account.sdk.db.AccountDbEntry.COLUMN_AID, str2);
                contentValues.put("type", java.lang.String.valueOf(i));
                contentValues.put(com.mihoyo.platform.account.sdk.db.AccountDbEntry.COLUMN_TIMESTAMP, str3);
                java.lang.String strEncrypt = com.mihoyo.platform.account.sdk.utils.CryptoUtils.INSTANCE.encrypt(str4);
                if (strEncrypt == null) {
                    com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE.alarm("db", (16 & 2) != 0 ? null : "save", -2, "account data encrypt failed!", (16 & 16) != 0 ? null : null);
                    return;
                }
                contentValues.put("data", strEncrypt);
                android.database.sqlite.SQLiteDatabase sQLiteDatabase = db;
                if (sQLiteDatabase != null) {
                    sQLiteDatabase.replace(com.mihoyo.platform.account.sdk.db.AccountDbEntry.TABLE_NAME, null, contentValues);
                }
            } catch (java.lang.Exception e) {
                e = e;
                com.mihoyo.platform.account.sdk.utils.PorteLogUtils.INSTANCE.e(Ky.q.i(e));
                com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE.alarm("db", (16 & 2) != 0 ? null : "save", -2, Ky.q.i(e), (16 & 16) != 0 ? null : null);
            }
        } catch (java.lang.Exception e2) {
            e = e2;
        }
    }

    private final void delete(java.lang.String str) {
        try {
            android.database.sqlite.SQLiteDatabase sQLiteDatabase = db;
            if (sQLiteDatabase != null) {
                sQLiteDatabase.delete(com.mihoyo.platform.account.sdk.db.AccountDbEntry.TABLE_NAME, "mid=?", new java.lang.String[]{str});
            }
        } catch (java.lang.Exception e) {
            com.mihoyo.platform.account.sdk.utils.PorteLogUtils.INSTANCE.e(Ky.q.i(e));
            com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE.alarm("db", (16 & 2) != 0 ? null : "delete", -4, Ky.q.i(e), (16 & 16) != 0 ? null : null);
        }
    }
}
