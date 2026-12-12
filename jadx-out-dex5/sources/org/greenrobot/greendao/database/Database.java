package org.greenrobot.greendao.database;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public interface Database {
    void beginTransaction();

    void close();

    org.greenrobot.greendao.database.DatabaseStatement compileStatement(java.lang.String str);

    void endTransaction();

    void execSQL(java.lang.String str) throws android.database.SQLException;

    void execSQL(java.lang.String str, java.lang.Object[] objArr) throws android.database.SQLException;

    java.lang.Object getRawDatabase();

    boolean inTransaction();

    boolean isDbLockedByCurrentThread();

    boolean isOpen();

    android.database.Cursor rawQuery(java.lang.String str, java.lang.String[] strArr);

    void setTransactionSuccessful();
}
