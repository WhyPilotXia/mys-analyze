package org.greenrobot.greendao.database;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public interface DatabaseStatement {
    void bindBlob(int i, byte[] bArr);

    void bindDouble(int i, double d);

    void bindLong(int i, long j);

    void bindNull(int i);

    void bindString(int i, java.lang.String str);

    void clearBindings();

    void close();

    void execute();

    long executeInsert();

    java.lang.Object getRawStatement();

    long simpleQueryForLong();
}
