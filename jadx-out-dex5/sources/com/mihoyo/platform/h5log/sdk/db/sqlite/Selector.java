package com.mihoyo.platform.h5log.sdk.db.sqlite;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class Selector {
    protected java.lang.Class<?> entityType;
    protected int limit = 0;
    protected int offset = 0;
    protected java.util.List<com.mihoyo.platform.h5log.sdk.db.sqlite.Selector.OrderBy> orderByList;
    protected java.lang.String tableName;
    protected com.mihoyo.platform.h5log.sdk.db.sqlite.WhereBuilder whereBuilder;

    private Selector(java.lang.Class<?> cls) {
        this.entityType = cls;
        this.tableName = com.mihoyo.platform.h5log.sdk.db.table.TableUtils.getTableName(cls);
    }

    public static com.mihoyo.platform.h5log.sdk.db.sqlite.Selector from(java.lang.Class<?> cls) {
        return new com.mihoyo.platform.h5log.sdk.db.sqlite.Selector(cls);
    }

    public com.mihoyo.platform.h5log.sdk.db.sqlite.Selector and(java.lang.String str, java.lang.String str2, java.lang.Object obj) {
        this.whereBuilder.and(str, str2, obj);
        return this;
    }

    public com.mihoyo.platform.h5log.sdk.db.sqlite.Selector expr(java.lang.String str) {
        if (this.whereBuilder == null) {
            this.whereBuilder = com.mihoyo.platform.h5log.sdk.db.sqlite.WhereBuilder.b();
        }
        this.whereBuilder.expr(str);
        return this;
    }

    public java.lang.Class<?> getEntityType() {
        return this.entityType;
    }

    public com.mihoyo.platform.h5log.sdk.db.sqlite.DbModelSelector groupBy(java.lang.String str) {
        return new com.mihoyo.platform.h5log.sdk.db.sqlite.DbModelSelector(this, str);
    }

    public com.mihoyo.platform.h5log.sdk.db.sqlite.Selector limit(int i) {
        this.limit = i;
        return this;
    }

    public com.mihoyo.platform.h5log.sdk.db.sqlite.Selector offset(int i) {
        this.offset = i;
        return this;
    }

    public com.mihoyo.platform.h5log.sdk.db.sqlite.Selector or(java.lang.String str, java.lang.String str2, java.lang.Object obj) {
        this.whereBuilder.or(str, str2, obj);
        return this;
    }

    public com.mihoyo.platform.h5log.sdk.db.sqlite.Selector orderBy(java.lang.String str) {
        if (this.orderByList == null) {
            this.orderByList = new java.util.ArrayList(2);
        }
        this.orderByList.add(new com.mihoyo.platform.h5log.sdk.db.sqlite.Selector.OrderBy(str));
        return this;
    }

    public com.mihoyo.platform.h5log.sdk.db.sqlite.DbModelSelector select(java.lang.String... strArr) {
        return new com.mihoyo.platform.h5log.sdk.db.sqlite.DbModelSelector(this, strArr);
    }

    public java.lang.String toString() {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append("SELECT ");
        sb.append(R60.h.X1);
        sb.append(" FROM ");
        sb.append(this.tableName);
        com.mihoyo.platform.h5log.sdk.db.sqlite.WhereBuilder whereBuilder = this.whereBuilder;
        if (whereBuilder != null && whereBuilder.getWhereItemSize() > 0) {
            sb.append(" WHERE ");
            sb.append(this.whereBuilder.toString());
        }
        if (this.orderByList != null) {
            for (int i = 0; i < this.orderByList.size(); i++) {
                sb.append(" ORDER BY ");
                sb.append(this.orderByList.get(i).toString());
            }
        }
        if (this.limit > 0) {
            sb.append(" LIMIT ");
            sb.append(this.limit);
            sb.append(" OFFSET ");
            sb.append(this.offset);
        }
        return sb.toString();
    }

    public com.mihoyo.platform.h5log.sdk.db.sqlite.Selector where(com.mihoyo.platform.h5log.sdk.db.sqlite.WhereBuilder whereBuilder) {
        this.whereBuilder = whereBuilder;
        return this;
    }

    public class OrderBy {
        private java.lang.String columnName;
        private boolean desc;

        public OrderBy(java.lang.String str) {
            this.columnName = str;
        }

        public java.lang.String toString() {
            java.lang.StringBuilder sb = new java.lang.StringBuilder();
            sb.append(this.columnName);
            sb.append(this.desc ? " DESC" : " ASC");
            return sb.toString();
        }

        public OrderBy(java.lang.String str, boolean z) {
            this.columnName = str;
            this.desc = z;
        }
    }

    public com.mihoyo.platform.h5log.sdk.db.sqlite.Selector and(com.mihoyo.platform.h5log.sdk.db.sqlite.WhereBuilder whereBuilder) {
        this.whereBuilder.expr("AND (" + whereBuilder.toString() + ")");
        return this;
    }

    public com.mihoyo.platform.h5log.sdk.db.sqlite.Selector or(com.mihoyo.platform.h5log.sdk.db.sqlite.WhereBuilder whereBuilder) {
        this.whereBuilder.expr("OR (" + whereBuilder.toString() + ")");
        return this;
    }

    public com.mihoyo.platform.h5log.sdk.db.sqlite.Selector where(java.lang.String str, java.lang.String str2, java.lang.Object obj) {
        this.whereBuilder = com.mihoyo.platform.h5log.sdk.db.sqlite.WhereBuilder.b(str, str2, obj);
        return this;
    }

    public com.mihoyo.platform.h5log.sdk.db.sqlite.Selector expr(java.lang.String str, java.lang.String str2, java.lang.Object obj) {
        if (this.whereBuilder == null) {
            this.whereBuilder = com.mihoyo.platform.h5log.sdk.db.sqlite.WhereBuilder.b();
        }
        this.whereBuilder.expr(str, str2, obj);
        return this;
    }

    public com.mihoyo.platform.h5log.sdk.db.sqlite.Selector orderBy(java.lang.String str, boolean z) {
        if (this.orderByList == null) {
            this.orderByList = new java.util.ArrayList(2);
        }
        this.orderByList.add(new com.mihoyo.platform.h5log.sdk.db.sqlite.Selector.OrderBy(str, z));
        return this;
    }
}
