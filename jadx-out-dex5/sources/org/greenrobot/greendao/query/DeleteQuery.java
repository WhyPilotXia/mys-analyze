package org.greenrobot.greendao.query;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class DeleteQuery<T> extends org.greenrobot.greendao.query.AbstractQuery<T> {
    private final org.greenrobot.greendao.query.DeleteQuery.QueryData<T> queryData;

    public static final class QueryData<T2> extends org.greenrobot.greendao.query.AbstractQueryData<T2, org.greenrobot.greendao.query.DeleteQuery<T2>> {
        private QueryData(org.greenrobot.greendao.AbstractDao<T2, ?> abstractDao, java.lang.String str, java.lang.String[] strArr) {
            super(abstractDao, str, strArr);
        }

        @Override // org.greenrobot.greendao.query.AbstractQueryData
        public org.greenrobot.greendao.query.DeleteQuery<T2> createQuery() {
            return new org.greenrobot.greendao.query.DeleteQuery<>(this, this.dao, this.sql, (java.lang.String[]) this.initialValues.clone());
        }
    }

    public static <T2> org.greenrobot.greendao.query.DeleteQuery<T2> create(org.greenrobot.greendao.AbstractDao<T2, ?> abstractDao, java.lang.String str, java.lang.Object[] objArr) {
        return new org.greenrobot.greendao.query.DeleteQuery.QueryData(abstractDao, str, org.greenrobot.greendao.query.AbstractQuery.toStringArray(objArr)).forCurrentThread();
    }

    public void executeDeleteWithoutDetachingEntities() throws android.database.SQLException {
        checkThread();
        org.greenrobot.greendao.database.Database database = this.dao.getDatabase();
        if (database.isDbLockedByCurrentThread()) {
            this.dao.getDatabase().execSQL(this.sql, this.parameters);
            return;
        }
        database.beginTransaction();
        try {
            this.dao.getDatabase().execSQL(this.sql, this.parameters);
            database.setTransactionSuccessful();
        } finally {
            database.endTransaction();
        }
    }

    public org.greenrobot.greendao.query.DeleteQuery<T> forCurrentThread() {
        return (org.greenrobot.greendao.query.DeleteQuery) this.queryData.forCurrentThread(this);
    }

    private DeleteQuery(org.greenrobot.greendao.query.DeleteQuery.QueryData<T> queryData, org.greenrobot.greendao.AbstractDao<T, ?> abstractDao, java.lang.String str, java.lang.String[] strArr) {
        super(abstractDao, str, strArr);
        this.queryData = queryData;
    }

    @Override // org.greenrobot.greendao.query.AbstractQuery
    public org.greenrobot.greendao.query.DeleteQuery<T> setParameter(int i, java.lang.Object obj) {
        return (org.greenrobot.greendao.query.DeleteQuery) super.setParameter(i, obj);
    }

    @Override // org.greenrobot.greendao.query.AbstractQuery
    public org.greenrobot.greendao.query.DeleteQuery<T> setParameter(int i, java.util.Date date) {
        return (org.greenrobot.greendao.query.DeleteQuery) super.setParameter(i, date);
    }

    @Override // org.greenrobot.greendao.query.AbstractQuery
    public org.greenrobot.greendao.query.DeleteQuery<T> setParameter(int i, java.lang.Boolean bool) {
        return (org.greenrobot.greendao.query.DeleteQuery) super.setParameter(i, bool);
    }
}
