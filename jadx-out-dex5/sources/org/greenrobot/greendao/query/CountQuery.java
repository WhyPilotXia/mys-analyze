package org.greenrobot.greendao.query;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class CountQuery<T> extends org.greenrobot.greendao.query.AbstractQuery<T> {
    private final org.greenrobot.greendao.query.CountQuery.QueryData<T> queryData;

    public static final class QueryData<T2> extends org.greenrobot.greendao.query.AbstractQueryData<T2, org.greenrobot.greendao.query.CountQuery<T2>> {
        private QueryData(org.greenrobot.greendao.AbstractDao<T2, ?> abstractDao, java.lang.String str, java.lang.String[] strArr) {
            super(abstractDao, str, strArr);
        }

        @Override // org.greenrobot.greendao.query.AbstractQueryData
        public org.greenrobot.greendao.query.CountQuery<T2> createQuery() {
            return new org.greenrobot.greendao.query.CountQuery<>(this, this.dao, this.sql, (java.lang.String[]) this.initialValues.clone());
        }
    }

    public static <T2> org.greenrobot.greendao.query.CountQuery<T2> create(org.greenrobot.greendao.AbstractDao<T2, ?> abstractDao, java.lang.String str, java.lang.Object[] objArr) {
        return new org.greenrobot.greendao.query.CountQuery.QueryData(abstractDao, str, org.greenrobot.greendao.query.AbstractQuery.toStringArray(objArr)).forCurrentThread();
    }

    public long count() {
        checkThread();
        android.database.Cursor cursorRawQuery = this.dao.getDatabase().rawQuery(this.sql, this.parameters);
        try {
            if (!cursorRawQuery.moveToNext()) {
                throw new org.greenrobot.greendao.DaoException("No result for count");
            }
            if (!cursorRawQuery.isLast()) {
                throw new org.greenrobot.greendao.DaoException("Unexpected row count: " + cursorRawQuery.getCount());
            }
            if (cursorRawQuery.getColumnCount() == 1) {
                return cursorRawQuery.getLong(0);
            }
            throw new org.greenrobot.greendao.DaoException("Unexpected column count: " + cursorRawQuery.getColumnCount());
        } finally {
            cursorRawQuery.close();
        }
    }

    public org.greenrobot.greendao.query.CountQuery<T> forCurrentThread() {
        return (org.greenrobot.greendao.query.CountQuery) this.queryData.forCurrentThread(this);
    }

    private CountQuery(org.greenrobot.greendao.query.CountQuery.QueryData<T> queryData, org.greenrobot.greendao.AbstractDao<T, ?> abstractDao, java.lang.String str, java.lang.String[] strArr) {
        super(abstractDao, str, strArr);
        this.queryData = queryData;
    }

    @Override // org.greenrobot.greendao.query.AbstractQuery
    public org.greenrobot.greendao.query.CountQuery<T> setParameter(int i, java.lang.Object obj) {
        return (org.greenrobot.greendao.query.CountQuery) super.setParameter(i, obj);
    }

    @Override // org.greenrobot.greendao.query.AbstractQuery
    public org.greenrobot.greendao.query.CountQuery<T> setParameter(int i, java.util.Date date) {
        return (org.greenrobot.greendao.query.CountQuery) super.setParameter(i, date);
    }

    @Override // org.greenrobot.greendao.query.AbstractQuery
    public org.greenrobot.greendao.query.CountQuery<T> setParameter(int i, java.lang.Boolean bool) {
        return (org.greenrobot.greendao.query.CountQuery) super.setParameter(i, bool);
    }
}
