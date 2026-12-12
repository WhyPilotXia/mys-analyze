package org.greenrobot.greendao.query;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class CursorQuery<T> extends org.greenrobot.greendao.query.AbstractQueryWithLimit<T> {
    private final org.greenrobot.greendao.query.CursorQuery.QueryData<T> queryData;

    public static final class QueryData<T2> extends org.greenrobot.greendao.query.AbstractQueryData<T2, org.greenrobot.greendao.query.CursorQuery<T2>> {
        private final int limitPosition;
        private final int offsetPosition;

        public QueryData(org.greenrobot.greendao.AbstractDao abstractDao, java.lang.String str, java.lang.String[] strArr, int i, int i2) {
            super(abstractDao, str, strArr);
            this.limitPosition = i;
            this.offsetPosition = i2;
        }

        @Override // org.greenrobot.greendao.query.AbstractQueryData
        public org.greenrobot.greendao.query.CursorQuery<T2> createQuery() {
            return new org.greenrobot.greendao.query.CursorQuery<>(this, this.dao, this.sql, (java.lang.String[]) this.initialValues.clone(), this.limitPosition, this.offsetPosition);
        }
    }

    public static <T2> org.greenrobot.greendao.query.CursorQuery<T2> create(org.greenrobot.greendao.AbstractDao<T2, ?> abstractDao, java.lang.String str, java.lang.Object[] objArr, int i, int i2) {
        return new org.greenrobot.greendao.query.CursorQuery.QueryData(abstractDao, str, org.greenrobot.greendao.query.AbstractQuery.toStringArray(objArr), i, i2).forCurrentThread();
    }

    public static <T2> org.greenrobot.greendao.query.CursorQuery<T2> internalCreate(org.greenrobot.greendao.AbstractDao<T2, ?> abstractDao, java.lang.String str, java.lang.Object[] objArr) {
        return create(abstractDao, str, objArr, -1, -1);
    }

    public org.greenrobot.greendao.query.CursorQuery forCurrentThread() {
        return this.queryData.forCurrentThread(this);
    }

    public android.database.Cursor query() {
        checkThread();
        return this.dao.getDatabase().rawQuery(this.sql, this.parameters);
    }

    @Override // org.greenrobot.greendao.query.AbstractQueryWithLimit
    public /* bridge */ /* synthetic */ void setLimit(int i) {
        super.setLimit(i);
    }

    @Override // org.greenrobot.greendao.query.AbstractQueryWithLimit
    public /* bridge */ /* synthetic */ void setOffset(int i) {
        super.setOffset(i);
    }

    private CursorQuery(org.greenrobot.greendao.query.CursorQuery.QueryData<T> queryData, org.greenrobot.greendao.AbstractDao<T, ?> abstractDao, java.lang.String str, java.lang.String[] strArr, int i, int i2) {
        super(abstractDao, str, strArr, i, i2);
        this.queryData = queryData;
    }

    @Override // org.greenrobot.greendao.query.AbstractQueryWithLimit, org.greenrobot.greendao.query.AbstractQuery
    public org.greenrobot.greendao.query.CursorQuery<T> setParameter(int i, java.lang.Object obj) {
        return (org.greenrobot.greendao.query.CursorQuery) super.setParameter(i, obj);
    }

    @Override // org.greenrobot.greendao.query.AbstractQuery
    public org.greenrobot.greendao.query.CursorQuery<T> setParameter(int i, java.util.Date date) {
        return (org.greenrobot.greendao.query.CursorQuery) super.setParameter(i, date);
    }

    @Override // org.greenrobot.greendao.query.AbstractQuery
    public org.greenrobot.greendao.query.CursorQuery<T> setParameter(int i, java.lang.Boolean bool) {
        return (org.greenrobot.greendao.query.CursorQuery) super.setParameter(i, bool);
    }
}
