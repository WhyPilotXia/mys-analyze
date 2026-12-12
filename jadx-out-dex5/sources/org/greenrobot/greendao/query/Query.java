package org.greenrobot.greendao.query;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class Query<T> extends org.greenrobot.greendao.query.AbstractQueryWithLimit<T> {
    private final org.greenrobot.greendao.query.Query.QueryData<T> queryData;
    private volatile org.greenrobot.greendao.rx.RxQuery rxTxIo;
    private volatile org.greenrobot.greendao.rx.RxQuery rxTxPlain;

    public static final class QueryData<T2> extends org.greenrobot.greendao.query.AbstractQueryData<T2, org.greenrobot.greendao.query.Query<T2>> {
        private final int limitPosition;
        private final int offsetPosition;

        public QueryData(org.greenrobot.greendao.AbstractDao<T2, ?> abstractDao, java.lang.String str, java.lang.String[] strArr, int i, int i2) {
            super(abstractDao, str, strArr);
            this.limitPosition = i;
            this.offsetPosition = i2;
        }

        @Override // org.greenrobot.greendao.query.AbstractQueryData
        public org.greenrobot.greendao.query.Query<T2> createQuery() {
            return new org.greenrobot.greendao.query.Query<>(this, this.dao, this.sql, (java.lang.String[]) this.initialValues.clone(), this.limitPosition, this.offsetPosition);
        }
    }

    public static <T2> org.greenrobot.greendao.query.Query<T2> create(org.greenrobot.greendao.AbstractDao<T2, ?> abstractDao, java.lang.String str, java.lang.Object[] objArr, int i, int i2) {
        return new org.greenrobot.greendao.query.Query.QueryData(abstractDao, str, org.greenrobot.greendao.query.AbstractQuery.toStringArray(objArr), i, i2).forCurrentThread();
    }

    public static <T2> org.greenrobot.greendao.query.Query<T2> internalCreate(org.greenrobot.greendao.AbstractDao<T2, ?> abstractDao, java.lang.String str, java.lang.Object[] objArr) {
        return create(abstractDao, str, objArr, -1, -1);
    }

    @org.greenrobot.greendao.annotation.apihint.Internal
    public org.greenrobot.greendao.rx.RxQuery __InternalRx() {
        if (this.rxTxIo == null) {
            this.rxTxIo = new org.greenrobot.greendao.rx.RxQuery(this, rx.schedulers.Schedulers.io());
        }
        return this.rxTxIo;
    }

    @org.greenrobot.greendao.annotation.apihint.Internal
    public org.greenrobot.greendao.rx.RxQuery __internalRxPlain() {
        if (this.rxTxPlain == null) {
            this.rxTxPlain = new org.greenrobot.greendao.rx.RxQuery(this);
        }
        return this.rxTxPlain;
    }

    public org.greenrobot.greendao.query.Query<T> forCurrentThread() {
        return (org.greenrobot.greendao.query.Query) this.queryData.forCurrentThread(this);
    }

    public java.util.List<T> list() {
        checkThread();
        return this.daoAccess.loadAllAndCloseCursor(this.dao.getDatabase().rawQuery(this.sql, this.parameters));
    }

    public org.greenrobot.greendao.query.CloseableListIterator<T> listIterator() {
        return listLazyUncached().listIteratorAutoClose();
    }

    public org.greenrobot.greendao.query.LazyList<T> listLazy() {
        checkThread();
        return new org.greenrobot.greendao.query.LazyList<>(this.daoAccess, this.dao.getDatabase().rawQuery(this.sql, this.parameters), true);
    }

    public org.greenrobot.greendao.query.LazyList<T> listLazyUncached() {
        checkThread();
        return new org.greenrobot.greendao.query.LazyList<>(this.daoAccess, this.dao.getDatabase().rawQuery(this.sql, this.parameters), false);
    }

    @Override // org.greenrobot.greendao.query.AbstractQueryWithLimit
    public /* bridge */ /* synthetic */ void setLimit(int i) {
        super.setLimit(i);
    }

    @Override // org.greenrobot.greendao.query.AbstractQueryWithLimit
    public /* bridge */ /* synthetic */ void setOffset(int i) {
        super.setOffset(i);
    }

    public T unique() {
        checkThread();
        return this.daoAccess.loadUniqueAndCloseCursor(this.dao.getDatabase().rawQuery(this.sql, this.parameters));
    }

    public T uniqueOrThrow() {
        T tUnique = unique();
        if (tUnique != null) {
            return tUnique;
        }
        throw new org.greenrobot.greendao.DaoException("No entity found for query");
    }

    private Query(org.greenrobot.greendao.query.Query.QueryData<T> queryData, org.greenrobot.greendao.AbstractDao<T, ?> abstractDao, java.lang.String str, java.lang.String[] strArr, int i, int i2) {
        super(abstractDao, str, strArr, i, i2);
        this.queryData = queryData;
    }

    @Override // org.greenrobot.greendao.query.AbstractQueryWithLimit, org.greenrobot.greendao.query.AbstractQuery
    public org.greenrobot.greendao.query.Query<T> setParameter(int i, java.lang.Object obj) {
        return (org.greenrobot.greendao.query.Query) super.setParameter(i, obj);
    }

    @Override // org.greenrobot.greendao.query.AbstractQuery
    public org.greenrobot.greendao.query.Query<T> setParameter(int i, java.util.Date date) {
        return (org.greenrobot.greendao.query.Query) super.setParameter(i, date);
    }

    @Override // org.greenrobot.greendao.query.AbstractQuery
    public org.greenrobot.greendao.query.Query<T> setParameter(int i, java.lang.Boolean bool) {
        return (org.greenrobot.greendao.query.Query) super.setParameter(i, bool);
    }
}
