package org.greenrobot.greendao.test;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class AbstractDaoTest<D extends org.greenrobot.greendao.AbstractDao<T, K>, T, K> extends org.greenrobot.greendao.test.DbTest {
    protected D dao;
    protected org.greenrobot.greendao.InternalUnitTestDaoAccess<T, K> daoAccess;
    protected final java.lang.Class<D> daoClass;
    protected org.greenrobot.greendao.identityscope.IdentityScope<K, T> identityScopeForDao;
    protected org.greenrobot.greendao.Property pkColumn;

    public AbstractDaoTest(java.lang.Class<D> cls) {
        this(cls, true);
    }

    public void clearIdentityScopeIfAny() {
        org.greenrobot.greendao.identityscope.IdentityScope<K, T> identityScope = this.identityScopeForDao;
        if (identityScope == null) {
            org.greenrobot.greendao.DaoLog.d("No identity scope to clear");
        } else {
            identityScope.clear();
            org.greenrobot.greendao.DaoLog.d("Identity scope cleared");
        }
    }

    public void logTableDump() {
        logTableDump(this.dao.getTablename());
    }

    public void setIdentityScopeBeforeSetUp(org.greenrobot.greendao.identityscope.IdentityScope<K, T> identityScope) {
        this.identityScopeForDao = identityScope;
    }

    @Override // org.greenrobot.greendao.test.DbTest
    public void setUp() throws java.lang.Exception {
        super.setUp();
        try {
            setUpTableForDao();
            org.greenrobot.greendao.InternalUnitTestDaoAccess<T, K> internalUnitTestDaoAccess = new org.greenrobot.greendao.InternalUnitTestDaoAccess<>(this.db, this.daoClass, this.identityScopeForDao);
            this.daoAccess = internalUnitTestDaoAccess;
            this.dao = internalUnitTestDaoAccess.getDao();
        } catch (java.lang.Exception e) {
            throw new java.lang.RuntimeException("Could not prepare DAO Test", e);
        }
    }

    public void setUpTableForDao() throws java.lang.Exception {
        try {
            this.daoClass.getMethod("createTable", org.greenrobot.greendao.database.Database.class, java.lang.Boolean.TYPE).invoke(null, this.db, java.lang.Boolean.FALSE);
        } catch (java.lang.NoSuchMethodException unused) {
            org.greenrobot.greendao.DaoLog.i("No createTable method");
        }
    }

    public AbstractDaoTest(java.lang.Class<D> cls, boolean z) {
        super(z);
        this.daoClass = cls;
    }
}
