package org.greenrobot.greendao.query;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
abstract class AbstractQueryWithLimit<T> extends org.greenrobot.greendao.query.AbstractQuery<T> {
    protected final int limitPosition;
    protected final int offsetPosition;

    public AbstractQueryWithLimit(org.greenrobot.greendao.AbstractDao<T, ?> abstractDao, java.lang.String str, java.lang.String[] strArr, int i, int i2) {
        super(abstractDao, str, strArr);
        this.limitPosition = i;
        this.offsetPosition = i2;
    }

    public void setLimit(int i) {
        checkThread();
        int i2 = this.limitPosition;
        if (i2 == -1) {
            throw new java.lang.IllegalStateException("Limit must be set with QueryBuilder before it can be used here");
        }
        this.parameters[i2] = java.lang.Integer.toString(i);
    }

    public void setOffset(int i) {
        checkThread();
        int i2 = this.offsetPosition;
        if (i2 == -1) {
            throw new java.lang.IllegalStateException("Offset must be set with QueryBuilder before it can be used here");
        }
        this.parameters[i2] = java.lang.Integer.toString(i);
    }

    @Override // org.greenrobot.greendao.query.AbstractQuery
    public org.greenrobot.greendao.query.AbstractQueryWithLimit<T> setParameter(int i, java.lang.Object obj) {
        if (i < 0 || !(i == this.limitPosition || i == this.offsetPosition)) {
            return (org.greenrobot.greendao.query.AbstractQueryWithLimit) super.setParameter(i, obj);
        }
        throw new java.lang.IllegalArgumentException("Illegal parameter index: " + i);
    }
}
