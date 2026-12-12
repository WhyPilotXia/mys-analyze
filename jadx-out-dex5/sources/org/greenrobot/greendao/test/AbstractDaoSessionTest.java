package org.greenrobot.greendao.test;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class AbstractDaoSessionTest<T extends org.greenrobot.greendao.AbstractDaoMaster, S extends org.greenrobot.greendao.AbstractDaoSession> extends org.greenrobot.greendao.test.DbTest {
    protected T daoMaster;
    private final java.lang.Class<T> daoMasterClass;
    protected S daoSession;

    public AbstractDaoSessionTest(java.lang.Class<T> cls) {
        this(cls, true);
    }

    @Override // org.greenrobot.greendao.test.DbTest
    public void setUp() throws java.lang.Exception {
        super.setUp();
        try {
            this.daoMaster = this.daoMasterClass.getConstructor(org.greenrobot.greendao.database.Database.class).newInstance(this.db);
            this.daoMasterClass.getMethod("createAllTables", org.greenrobot.greendao.database.Database.class, java.lang.Boolean.TYPE).invoke(null, this.db, java.lang.Boolean.FALSE);
            this.daoSession = (S) this.daoMaster.newSession();
        } catch (java.lang.Exception e) {
            throw new java.lang.RuntimeException("Could not prepare DAO session test", e);
        }
    }

    public AbstractDaoSessionTest(java.lang.Class<T> cls, boolean z) {
        super(z);
        this.daoMasterClass = cls;
    }
}
