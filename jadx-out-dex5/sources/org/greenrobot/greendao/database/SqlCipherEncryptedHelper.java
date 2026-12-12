package org.greenrobot.greendao.database;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
class SqlCipherEncryptedHelper extends net.sqlcipher.database.SQLiteOpenHelper implements org.greenrobot.greendao.database.DatabaseOpenHelper.EncryptedHelper {
    private final org.greenrobot.greendao.database.DatabaseOpenHelper delegate;

    public SqlCipherEncryptedHelper(org.greenrobot.greendao.database.DatabaseOpenHelper databaseOpenHelper, android.content.Context context, java.lang.String str, int i, boolean z) {
        super(context, str, (net.sqlcipher.database.SQLiteDatabase.CursorFactory) null, i);
        this.delegate = databaseOpenHelper;
        if (z) {
            net.sqlcipher.database.SQLiteDatabase.loadLibs(context);
        }
    }

    private org.greenrobot.greendao.database.Database wrap(net.sqlcipher.database.SQLiteDatabase sQLiteDatabase) {
        return new org.greenrobot.greendao.database.EncryptedDatabase(sQLiteDatabase);
    }

    @Override // org.greenrobot.greendao.database.DatabaseOpenHelper.EncryptedHelper
    public org.greenrobot.greendao.database.Database getEncryptedReadableDb(java.lang.String str) {
        return wrap(getReadableDatabase(str));
    }

    @Override // org.greenrobot.greendao.database.DatabaseOpenHelper.EncryptedHelper
    public org.greenrobot.greendao.database.Database getEncryptedWritableDb(java.lang.String str) {
        return wrap(getWritableDatabase(str));
    }

    public void onCreate(net.sqlcipher.database.SQLiteDatabase sQLiteDatabase) {
        this.delegate.onCreate(wrap(sQLiteDatabase));
    }

    public void onOpen(net.sqlcipher.database.SQLiteDatabase sQLiteDatabase) {
        this.delegate.onOpen(wrap(sQLiteDatabase));
    }

    public void onUpgrade(net.sqlcipher.database.SQLiteDatabase sQLiteDatabase, int i, int i2) {
        this.delegate.onUpgrade(wrap(sQLiteDatabase), i, i2);
    }

    @Override // org.greenrobot.greendao.database.DatabaseOpenHelper.EncryptedHelper
    public org.greenrobot.greendao.database.Database getEncryptedReadableDb(char[] cArr) {
        return wrap(getReadableDatabase(cArr));
    }

    @Override // org.greenrobot.greendao.database.DatabaseOpenHelper.EncryptedHelper
    public org.greenrobot.greendao.database.Database getEncryptedWritableDb(char[] cArr) {
        return wrap(getWritableDatabase(cArr));
    }
}
