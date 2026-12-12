package org.greenrobot.greendao;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class AbstractDaoMaster {
    protected final java.util.Map<java.lang.Class<? extends org.greenrobot.greendao.AbstractDao<?, ?>>, org.greenrobot.greendao.internal.DaoConfig> daoConfigMap = new java.util.HashMap();
    protected final org.greenrobot.greendao.database.Database db;
    protected final int schemaVersion;

    public AbstractDaoMaster(org.greenrobot.greendao.database.Database database, int i) {
        this.db = database;
        this.schemaVersion = i;
    }

    public org.greenrobot.greendao.database.Database getDatabase() {
        return this.db;
    }

    public int getSchemaVersion() {
        return this.schemaVersion;
    }

    public abstract org.greenrobot.greendao.AbstractDaoSession newSession();

    public abstract org.greenrobot.greendao.AbstractDaoSession newSession(org.greenrobot.greendao.identityscope.IdentityScopeType identityScopeType);

    public void registerDaoClass(java.lang.Class<? extends org.greenrobot.greendao.AbstractDao<?, ?>> cls) {
        this.daoConfigMap.put(cls, new org.greenrobot.greendao.internal.DaoConfig(this.db, cls));
    }
}
