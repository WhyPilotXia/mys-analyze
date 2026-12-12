package org.greenrobot.greendao;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class AbstractDaoSession {
    private final org.greenrobot.greendao.database.Database db;
    private final java.util.Map<java.lang.Class<?>, org.greenrobot.greendao.AbstractDao<?, ?>> entityToDao = new java.util.HashMap();
    private volatile org.greenrobot.greendao.rx.RxTransaction rxTxIo;
    private volatile org.greenrobot.greendao.rx.RxTransaction rxTxPlain;

    public AbstractDaoSession(org.greenrobot.greendao.database.Database database) {
        this.db = database;
    }

    public <V> V callInTx(java.util.concurrent.Callable<V> callable) throws java.lang.Exception {
        this.db.beginTransaction();
        try {
            V vCall = callable.call();
            this.db.setTransactionSuccessful();
            return vCall;
        } finally {
            this.db.endTransaction();
        }
    }

    public <V> V callInTxNoException(java.util.concurrent.Callable<V> callable) {
        this.db.beginTransaction();
        try {
            try {
                V vCall = callable.call();
                this.db.setTransactionSuccessful();
                return vCall;
            } catch (java.lang.Exception e) {
                throw new org.greenrobot.greendao.DaoException("Callable failed", e);
            }
        } finally {
            this.db.endTransaction();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> void delete(T t) {
        getDao(t.getClass()).delete(t);
    }

    public <T> void deleteAll(java.lang.Class<T> cls) throws android.database.SQLException {
        getDao(cls).deleteAll();
    }

    public java.util.Collection<org.greenrobot.greendao.AbstractDao<?, ?>> getAllDaos() {
        return java.util.Collections.unmodifiableCollection(this.entityToDao.values());
    }

    public org.greenrobot.greendao.AbstractDao<?, ?> getDao(java.lang.Class<? extends java.lang.Object> cls) {
        org.greenrobot.greendao.AbstractDao<?, ?> abstractDao = this.entityToDao.get(cls);
        if (abstractDao != null) {
            return abstractDao;
        }
        throw new org.greenrobot.greendao.DaoException("No DAO registered for " + cls);
    }

    public org.greenrobot.greendao.database.Database getDatabase() {
        return this.db;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> long insert(T t) {
        return getDao(t.getClass()).insert(t);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> long insertOrReplace(T t) {
        return getDao(t.getClass()).insertOrReplace(t);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T, K> T load(java.lang.Class<T> cls, K k) {
        return (T) getDao(cls).load(k);
    }

    public <T, K> java.util.List<T> loadAll(java.lang.Class<T> cls) {
        return (java.util.List<T>) getDao(cls).loadAll();
    }

    public <T> org.greenrobot.greendao.query.QueryBuilder<T> queryBuilder(java.lang.Class<T> cls) {
        return (org.greenrobot.greendao.query.QueryBuilder<T>) getDao(cls).queryBuilder();
    }

    public <T, K> java.util.List<T> queryRaw(java.lang.Class<T> cls, java.lang.String str, java.lang.String... strArr) {
        return (java.util.List<T>) getDao(cls).queryRaw(str, strArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> void refresh(T t) {
        getDao(t.getClass()).refresh(t);
    }

    public <T> void registerDao(java.lang.Class<T> cls, org.greenrobot.greendao.AbstractDao<T, ?> abstractDao) {
        this.entityToDao.put(cls, abstractDao);
    }

    public void runInTx(java.lang.Runnable runnable) {
        this.db.beginTransaction();
        try {
            runnable.run();
            this.db.setTransactionSuccessful();
        } finally {
            this.db.endTransaction();
        }
    }

    @org.greenrobot.greendao.annotation.apihint.Experimental
    public org.greenrobot.greendao.rx.RxTransaction rxTx() {
        if (this.rxTxIo == null) {
            this.rxTxIo = new org.greenrobot.greendao.rx.RxTransaction(this, rx.schedulers.Schedulers.io());
        }
        return this.rxTxIo;
    }

    @org.greenrobot.greendao.annotation.apihint.Experimental
    public org.greenrobot.greendao.rx.RxTransaction rxTxPlain() {
        if (this.rxTxPlain == null) {
            this.rxTxPlain = new org.greenrobot.greendao.rx.RxTransaction(this);
        }
        return this.rxTxPlain;
    }

    public org.greenrobot.greendao.async.AsyncSession startAsyncSession() {
        return new org.greenrobot.greendao.async.AsyncSession(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> void update(T t) {
        getDao(t.getClass()).update(t);
    }
}
