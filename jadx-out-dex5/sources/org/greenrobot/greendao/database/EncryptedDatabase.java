package org.greenrobot.greendao.database;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class EncryptedDatabase implements org.greenrobot.greendao.database.Database {
    private final net.sqlcipher.database.SQLiteDatabase delegate;

    public EncryptedDatabase(net.sqlcipher.database.SQLiteDatabase sQLiteDatabase) {
        this.delegate = sQLiteDatabase;
    }

    @Override // org.greenrobot.greendao.database.Database
    public void beginTransaction() {
        this.delegate.beginTransaction();
    }

    @Override // org.greenrobot.greendao.database.Database
    public void close() {
        this.delegate.close();
    }

    @Override // org.greenrobot.greendao.database.Database
    public org.greenrobot.greendao.database.DatabaseStatement compileStatement(java.lang.String str) {
        return new org.greenrobot.greendao.database.EncryptedDatabaseStatement(this.delegate.compileStatement(str));
    }

    @Override // org.greenrobot.greendao.database.Database
    public void endTransaction() {
        this.delegate.endTransaction();
    }

    @Override // org.greenrobot.greendao.database.Database
    public void execSQL(java.lang.String str) throws android.database.SQLException {
        this.delegate.execSQL(str);
    }

    @Override // org.greenrobot.greendao.database.Database
    public java.lang.Object getRawDatabase() {
        return this.delegate;
    }

    public net.sqlcipher.database.SQLiteDatabase getSQLiteDatabase() {
        return this.delegate;
    }

    @Override // org.greenrobot.greendao.database.Database
    public boolean inTransaction() {
        return this.delegate.inTransaction();
    }

    @Override // org.greenrobot.greendao.database.Database
    public boolean isDbLockedByCurrentThread() {
        return this.delegate.isDbLockedByCurrentThread();
    }

    @Override // org.greenrobot.greendao.database.Database
    public boolean isOpen() {
        return this.delegate.isOpen();
    }

    @Override // org.greenrobot.greendao.database.Database
    public android.database.Cursor rawQuery(java.lang.String str, java.lang.String[] strArr) {
        return this.delegate.rawQuery(str, strArr);
    }

    @Override // org.greenrobot.greendao.database.Database
    public void setTransactionSuccessful() {
        this.delegate.setTransactionSuccessful();
    }

    @Override // org.greenrobot.greendao.database.Database
    public void execSQL(java.lang.String str, java.lang.Object[] objArr) throws android.database.SQLException {
        this.delegate.execSQL(str, objArr);
    }
}
