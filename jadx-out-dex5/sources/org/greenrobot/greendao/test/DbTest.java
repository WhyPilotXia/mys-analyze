package org.greenrobot.greendao.test;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class DbTest extends android.test.AndroidTestCase {
    public static final java.lang.String DB_NAME = "greendao-unittest-db.temp";
    private android.app.Application application;
    protected org.greenrobot.greendao.database.Database db;
    protected final boolean inMemory;
    protected final java.util.Random random;

    public DbTest() {
        this(true);
    }

    public <T extends android.app.Application> T createApplication(java.lang.Class<T> cls) {
        android.test.AndroidTestCase.assertNull("Application already created", this.application);
        try {
            T t = (T) android.app.Instrumentation.newApplication(cls, getContext());
            t.onCreate();
            this.application = t;
            return t;
        } catch (java.lang.Exception e) {
            throw new java.lang.RuntimeException("Could not create application " + cls, e);
        }
    }

    public org.greenrobot.greendao.database.Database createDatabase() {
        android.database.sqlite.SQLiteDatabase sQLiteDatabaseOpenOrCreateDatabase;
        if (this.inMemory) {
            sQLiteDatabaseOpenOrCreateDatabase = android.database.sqlite.SQLiteDatabase.create(null);
        } else {
            getContext().deleteDatabase(DB_NAME);
            sQLiteDatabaseOpenOrCreateDatabase = getContext().openOrCreateDatabase(DB_NAME, 0, null);
        }
        return new org.greenrobot.greendao.database.StandardDatabase(sQLiteDatabaseOpenOrCreateDatabase);
    }

    public <T extends android.app.Application> T getApplication() {
        android.test.AndroidTestCase.assertNotNull("Application not yet created", this.application);
        return (T) this.application;
    }

    public void logTableDump(java.lang.String str) {
        org.greenrobot.greendao.database.Database database = this.db;
        if (database instanceof org.greenrobot.greendao.database.StandardDatabase) {
            org.greenrobot.greendao.DbUtils.logTableDump(((org.greenrobot.greendao.database.StandardDatabase) database).getSQLiteDatabase(), str);
            return;
        }
        org.greenrobot.greendao.DaoLog.w("Table dump unsupported for " + this.db);
    }

    public void setUp() throws java.lang.Exception {
        super.setUp();
        this.db = createDatabase();
    }

    public void tearDown() throws java.lang.Exception {
        if (this.application != null) {
            terminateApplication();
        }
        this.db.close();
        if (!this.inMemory) {
            getContext().deleteDatabase(DB_NAME);
        }
        super.tearDown();
    }

    public void terminateApplication() {
        android.test.AndroidTestCase.assertNotNull("Application not yet created", this.application);
        this.application.onTerminate();
        this.application = null;
    }

    public DbTest(boolean z) {
        this.inMemory = z;
        this.random = new java.util.Random();
    }
}
