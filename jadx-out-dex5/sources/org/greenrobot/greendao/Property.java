package org.greenrobot.greendao;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class Property {
    public final java.lang.String columnName;
    public final java.lang.String name;
    public final int ordinal;
    public final boolean primaryKey;
    public final java.lang.Class<?> type;

    public Property(int i, java.lang.Class<?> cls, java.lang.String str, boolean z, java.lang.String str2) {
        this.ordinal = i;
        this.type = cls;
        this.name = str;
        this.primaryKey = z;
        this.columnName = str2;
    }

    public org.greenrobot.greendao.query.WhereCondition between(java.lang.Object obj, java.lang.Object obj2) {
        return new org.greenrobot.greendao.query.WhereCondition.PropertyCondition(this, " BETWEEN ? AND ?", new java.lang.Object[]{obj, obj2});
    }

    public org.greenrobot.greendao.query.WhereCondition eq(java.lang.Object obj) {
        return new org.greenrobot.greendao.query.WhereCondition.PropertyCondition(this, r20.d.c, obj);
    }

    public org.greenrobot.greendao.query.WhereCondition ge(java.lang.Object obj) {
        return new org.greenrobot.greendao.query.WhereCondition.PropertyCondition(this, ">=?", obj);
    }

    public org.greenrobot.greendao.query.WhereCondition gt(java.lang.Object obj) {
        return new org.greenrobot.greendao.query.WhereCondition.PropertyCondition(this, ">?", obj);
    }

    public org.greenrobot.greendao.query.WhereCondition in(java.lang.Object... objArr) {
        java.lang.StringBuilder sb = new java.lang.StringBuilder(" IN (");
        org.greenrobot.greendao.internal.SqlUtils.appendPlaceholders(sb, objArr.length).append(')');
        return new org.greenrobot.greendao.query.WhereCondition.PropertyCondition(this, sb.toString(), objArr);
    }

    public org.greenrobot.greendao.query.WhereCondition isNotNull() {
        return new org.greenrobot.greendao.query.WhereCondition.PropertyCondition(this, " IS NOT NULL");
    }

    public org.greenrobot.greendao.query.WhereCondition isNull() {
        return new org.greenrobot.greendao.query.WhereCondition.PropertyCondition(this, " IS NULL");
    }

    public org.greenrobot.greendao.query.WhereCondition le(java.lang.Object obj) {
        return new org.greenrobot.greendao.query.WhereCondition.PropertyCondition(this, "<=?", obj);
    }

    public org.greenrobot.greendao.query.WhereCondition like(java.lang.String str) {
        return new org.greenrobot.greendao.query.WhereCondition.PropertyCondition(this, " LIKE ?", str);
    }

    public org.greenrobot.greendao.query.WhereCondition lt(java.lang.Object obj) {
        return new org.greenrobot.greendao.query.WhereCondition.PropertyCondition(this, "<?", obj);
    }

    public org.greenrobot.greendao.query.WhereCondition notEq(java.lang.Object obj) {
        return new org.greenrobot.greendao.query.WhereCondition.PropertyCondition(this, "<>?", obj);
    }

    public org.greenrobot.greendao.query.WhereCondition notIn(java.lang.Object... objArr) {
        java.lang.StringBuilder sb = new java.lang.StringBuilder(" NOT IN (");
        org.greenrobot.greendao.internal.SqlUtils.appendPlaceholders(sb, objArr.length).append(')');
        return new org.greenrobot.greendao.query.WhereCondition.PropertyCondition(this, sb.toString(), objArr);
    }

    public org.greenrobot.greendao.query.WhereCondition in(java.util.Collection<?> collection) {
        return in(collection.toArray());
    }

    public org.greenrobot.greendao.query.WhereCondition notIn(java.util.Collection<?> collection) {
        return notIn(collection.toArray());
    }
}
