package org.greenrobot.greendao.query;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
abstract class AbstractQuery<T> {
    protected final org.greenrobot.greendao.AbstractDao<T, ?> dao;
    protected final org.greenrobot.greendao.InternalQueryDaoAccess<T> daoAccess;
    protected final java.lang.Thread ownerThread = java.lang.Thread.currentThread();
    protected final java.lang.String[] parameters;
    protected final java.lang.String sql;

    public AbstractQuery(org.greenrobot.greendao.AbstractDao<T, ?> abstractDao, java.lang.String str, java.lang.String[] strArr) {
        this.dao = abstractDao;
        this.daoAccess = new org.greenrobot.greendao.InternalQueryDaoAccess<>(abstractDao);
        this.sql = str;
        this.parameters = strArr;
    }

    public static java.lang.String[] toStringArray(java.lang.Object[] objArr) {
        int length = objArr.length;
        java.lang.String[] strArr = new java.lang.String[length];
        for (int i = 0; i < length; i++) {
            java.lang.Object obj = objArr[i];
            if (obj != null) {
                strArr[i] = obj.toString();
            } else {
                strArr[i] = null;
            }
        }
        return strArr;
    }

    public void checkThread() {
        if (java.lang.Thread.currentThread() != this.ownerThread) {
            throw new org.greenrobot.greendao.DaoException("Method may be called only in owner thread, use forCurrentThread to get an instance for this thread");
        }
    }

    public org.greenrobot.greendao.query.AbstractQuery<T> setParameter(int i, java.lang.Object obj) {
        checkThread();
        if (obj != null) {
            this.parameters[i] = obj.toString();
        } else {
            this.parameters[i] = null;
        }
        return this;
    }

    public org.greenrobot.greendao.query.AbstractQuery<T> setParameter(int i, java.util.Date date) {
        return setParameter(i, date != null ? java.lang.Long.valueOf(date.getTime()) : null);
    }

    public org.greenrobot.greendao.query.AbstractQuery<T> setParameter(int i, java.lang.Boolean bool) {
        return setParameter(i, bool != null ? java.lang.Integer.valueOf(bool.booleanValue() ? 1 : 0) : null);
    }
}
