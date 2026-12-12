package org.greenrobot.greendao;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class InternalUnitTestDaoAccess<T, K> {
    private final org.greenrobot.greendao.AbstractDao<T, K> dao;

    public InternalUnitTestDaoAccess(org.greenrobot.greendao.database.Database database, java.lang.Class<org.greenrobot.greendao.AbstractDao<T, K>> cls, org.greenrobot.greendao.identityscope.IdentityScope<?, ?> identityScope) throws java.lang.Exception {
        org.greenrobot.greendao.internal.DaoConfig daoConfig = new org.greenrobot.greendao.internal.DaoConfig(database, cls);
        daoConfig.setIdentityScope(identityScope);
        this.dao = cls.getConstructor(org.greenrobot.greendao.internal.DaoConfig.class).newInstance(daoConfig);
    }

    public org.greenrobot.greendao.AbstractDao<T, K> getDao() {
        return this.dao;
    }

    public K getKey(T t) {
        return this.dao.getKey(t);
    }

    public org.greenrobot.greendao.Property[] getProperties() {
        return this.dao.getProperties();
    }

    public boolean isEntityUpdateable() {
        return this.dao.isEntityUpdateable();
    }

    public T readEntity(android.database.Cursor cursor, int i) {
        return this.dao.readEntity(cursor, i);
    }

    public K readKey(android.database.Cursor cursor, int i) {
        return this.dao.readKey(cursor, i);
    }
}
