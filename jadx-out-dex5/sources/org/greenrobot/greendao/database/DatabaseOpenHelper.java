package org.greenrobot.greendao.database;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class DatabaseOpenHelper extends android.database.sqlite.SQLiteOpenHelper {
    private final android.content.Context context;
    private org.greenrobot.greendao.database.DatabaseOpenHelper.EncryptedHelper encryptedHelper;
    private boolean loadSQLCipherNativeLibs;
    private final java.lang.String name;
    private final int version;

    public interface EncryptedHelper {
        org.greenrobot.greendao.database.Database getEncryptedReadableDb(java.lang.String str);

        org.greenrobot.greendao.database.Database getEncryptedReadableDb(char[] cArr);

        org.greenrobot.greendao.database.Database getEncryptedWritableDb(java.lang.String str);

        org.greenrobot.greendao.database.Database getEncryptedWritableDb(char[] cArr);
    }

    public DatabaseOpenHelper(android.content.Context context, java.lang.String str, int i) {
        this(context, str, null, i);
    }

    private org.greenrobot.greendao.database.DatabaseOpenHelper.EncryptedHelper checkEncryptedHelper() throws java.lang.ClassNotFoundException {
        if (this.encryptedHelper == null) {
            try {
                java.lang.Class.forName("net.sqlcipher.database.SQLiteOpenHelper");
                try {
                    this.encryptedHelper = (org.greenrobot.greendao.database.DatabaseOpenHelper.EncryptedHelper) java.lang.Class.forName("org.greenrobot.greendao.database.SqlCipherEncryptedHelper").getConstructor(org.greenrobot.greendao.database.DatabaseOpenHelper.class, android.content.Context.class, java.lang.String.class, java.lang.Integer.TYPE, java.lang.Boolean.TYPE).newInstance(this, this.context, this.name, java.lang.Integer.valueOf(this.version), java.lang.Boolean.valueOf(this.loadSQLCipherNativeLibs));
                } catch (java.lang.Exception e) {
                    throw new org.greenrobot.greendao.DaoException(e);
                }
            } catch (java.lang.ClassNotFoundException unused) {
                throw new org.greenrobot.greendao.DaoException("Using an encrypted database requires SQLCipher, make sure to add it to dependencies: https://greenrobot.org/greendao/documentation/database-encryption/");
            }
        }
        return this.encryptedHelper;
    }

    public org.greenrobot.greendao.database.Database getEncryptedReadableDb(java.lang.String str) {
        return checkEncryptedHelper().getEncryptedReadableDb(str);
    }

    public org.greenrobot.greendao.database.Database getEncryptedWritableDb(java.lang.String str) {
        return checkEncryptedHelper().getEncryptedWritableDb(str);
    }

    public org.greenrobot.greendao.database.Database getReadableDb() {
        return wrap(getReadableDatabase());
    }

    public org.greenrobot.greendao.database.Database getWritableDb() {
        return wrap(getWritableDatabase());
    }

    public void onCreate(org.greenrobot.greendao.database.Database database) {
    }

    public void onOpen(org.greenrobot.greendao.database.Database database) {
    }

    public void onUpgrade(org.greenrobot.greendao.database.Database database, int i, int i2) {
    }

    public void setLoadSQLCipherNativeLibs(boolean z) {
        this.loadSQLCipherNativeLibs = z;
    }

    public org.greenrobot.greendao.database.Database wrap(android.database.sqlite.SQLiteDatabase sQLiteDatabase) {
        return new org.greenrobot.greendao.database.StandardDatabase(sQLiteDatabase);
    }

    public DatabaseOpenHelper(android.content.Context context, java.lang.String str, android.database.sqlite.SQLiteDatabase.CursorFactory cursorFactory, int i) {
        super(context, str, cursorFactory, i);
        this.loadSQLCipherNativeLibs = true;
        this.context = context;
        this.name = str;
        this.version = i;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(android.database.sqlite.SQLiteDatabase sQLiteDatabase) {
        onCreate(wrap(sQLiteDatabase));
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onOpen(android.database.sqlite.SQLiteDatabase sQLiteDatabase) {
        onOpen(wrap(sQLiteDatabase));
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(android.database.sqlite.SQLiteDatabase sQLiteDatabase, int i, int i2) {
        onUpgrade(wrap(sQLiteDatabase), i, i2);
    }

    public org.greenrobot.greendao.database.Database getEncryptedReadableDb(char[] cArr) {
        return checkEncryptedHelper().getEncryptedReadableDb(cArr);
    }

    public org.greenrobot.greendao.database.Database getEncryptedWritableDb(char[] cArr) {
        return checkEncryptedHelper().getEncryptedWritableDb(cArr);
    }

    @android.annotation.SuppressLint({"NewApi"})
    public DatabaseOpenHelper(android.content.Context context, java.lang.String str, android.database.sqlite.SQLiteDatabase.CursorFactory cursorFactory, int i, android.database.DatabaseErrorHandler databaseErrorHandler) {
        super(context, str, cursorFactory, i, databaseErrorHandler);
        this.loadSQLCipherNativeLibs = true;
        this.context = context;
        this.name = str;
        this.version = i;
    }
}
