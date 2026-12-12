package com.mihoyo.platform.h5log.sdk.db.sqlite;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class DbModelSelector {
    private java.lang.String[] columnExpressions;
    private java.lang.String groupByColumnName;
    private com.mihoyo.platform.h5log.sdk.db.sqlite.WhereBuilder having;
    private com.mihoyo.platform.h5log.sdk.db.sqlite.Selector selector;

    private DbModelSelector(java.lang.Class<?> cls) {
        this.selector = com.mihoyo.platform.h5log.sdk.db.sqlite.Selector.from(cls);
    }

    public static com.mihoyo.platform.h5log.sdk.db.sqlite.DbModelSelector from(java.lang.Class<?> cls) {
        return new com.mihoyo.platform.h5log.sdk.db.sqlite.DbModelSelector(cls);
    }

    public com.mihoyo.platform.h5log.sdk.db.sqlite.DbModelSelector and(java.lang.String str, java.lang.String str2, java.lang.Object obj) {
        this.selector.and(str, str2, obj);
        return this;
    }

    public com.mihoyo.platform.h5log.sdk.db.sqlite.DbModelSelector expr(java.lang.String str) {
        this.selector.expr(str);
        return this;
    }

    public java.lang.Class<?> getEntityType() {
        return this.selector.getEntityType();
    }

    public com.mihoyo.platform.h5log.sdk.db.sqlite.DbModelSelector groupBy(java.lang.String str) {
        this.groupByColumnName = str;
        return this;
    }

    public com.mihoyo.platform.h5log.sdk.db.sqlite.DbModelSelector having(com.mihoyo.platform.h5log.sdk.db.sqlite.WhereBuilder whereBuilder) {
        this.having = whereBuilder;
        return this;
    }

    public com.mihoyo.platform.h5log.sdk.db.sqlite.DbModelSelector limit(int i) {
        this.selector.limit(i);
        return this;
    }

    public com.mihoyo.platform.h5log.sdk.db.sqlite.DbModelSelector offset(int i) {
        this.selector.offset(i);
        return this;
    }

    public com.mihoyo.platform.h5log.sdk.db.sqlite.DbModelSelector or(java.lang.String str, java.lang.String str2, java.lang.Object obj) {
        this.selector.or(str, str2, obj);
        return this;
    }

    public com.mihoyo.platform.h5log.sdk.db.sqlite.DbModelSelector orderBy(java.lang.String str) {
        this.selector.orderBy(str);
        return this;
    }

    public com.mihoyo.platform.h5log.sdk.db.sqlite.DbModelSelector select(java.lang.String... strArr) {
        this.columnExpressions = strArr;
        return this;
    }

    public java.lang.String toString() {
        java.lang.StringBuffer stringBuffer = new java.lang.StringBuffer();
        stringBuffer.append("SELECT ");
        java.lang.String[] strArr = this.columnExpressions;
        if (strArr != null && strArr.length > 0) {
            int i = 0;
            while (true) {
                java.lang.String[] strArr2 = this.columnExpressions;
                if (i >= strArr2.length) {
                    break;
                }
                stringBuffer.append(strArr2[i]);
                stringBuffer.append(",");
                i++;
            }
            stringBuffer.deleteCharAt(stringBuffer.length() - 1);
        } else if (android.text.TextUtils.isEmpty(this.groupByColumnName)) {
            stringBuffer.append(R60.h.X1);
        } else {
            stringBuffer.append(this.groupByColumnName);
        }
        stringBuffer.append(" FROM ");
        stringBuffer.append(this.selector.tableName);
        com.mihoyo.platform.h5log.sdk.db.sqlite.WhereBuilder whereBuilder = this.selector.whereBuilder;
        if (whereBuilder != null && whereBuilder.getWhereItemSize() > 0) {
            stringBuffer.append(" WHERE ");
            stringBuffer.append(this.selector.whereBuilder.toString());
        }
        if (!android.text.TextUtils.isEmpty(this.groupByColumnName)) {
            stringBuffer.append(" GROUP BY ");
            stringBuffer.append(this.groupByColumnName);
            com.mihoyo.platform.h5log.sdk.db.sqlite.WhereBuilder whereBuilder2 = this.having;
            if (whereBuilder2 != null && whereBuilder2.getWhereItemSize() > 0) {
                stringBuffer.append(" HAVING ");
                stringBuffer.append(this.having.toString());
            }
        }
        if (this.selector.orderByList != null) {
            for (int i2 = 0; i2 < this.selector.orderByList.size(); i2++) {
                stringBuffer.append(" ORDER BY ");
                stringBuffer.append(this.selector.orderByList.get(i2).toString());
            }
        }
        if (this.selector.limit > 0) {
            stringBuffer.append(" LIMIT ");
            stringBuffer.append(this.selector.limit);
            stringBuffer.append(" OFFSET ");
            stringBuffer.append(this.selector.offset);
        }
        return stringBuffer.toString();
    }

    public com.mihoyo.platform.h5log.sdk.db.sqlite.DbModelSelector where(com.mihoyo.platform.h5log.sdk.db.sqlite.WhereBuilder whereBuilder) {
        this.selector.where(whereBuilder);
        return this;
    }

    public com.mihoyo.platform.h5log.sdk.db.sqlite.DbModelSelector and(com.mihoyo.platform.h5log.sdk.db.sqlite.WhereBuilder whereBuilder) {
        this.selector.and(whereBuilder);
        return this;
    }

    public com.mihoyo.platform.h5log.sdk.db.sqlite.DbModelSelector expr(java.lang.String str, java.lang.String str2, java.lang.Object obj) {
        this.selector.expr(str, str2, obj);
        return this;
    }

    public com.mihoyo.platform.h5log.sdk.db.sqlite.DbModelSelector or(com.mihoyo.platform.h5log.sdk.db.sqlite.WhereBuilder whereBuilder) {
        this.selector.or(whereBuilder);
        return this;
    }

    public com.mihoyo.platform.h5log.sdk.db.sqlite.DbModelSelector orderBy(java.lang.String str, boolean z) {
        this.selector.orderBy(str, z);
        return this;
    }

    public com.mihoyo.platform.h5log.sdk.db.sqlite.DbModelSelector where(java.lang.String str, java.lang.String str2, java.lang.Object obj) {
        this.selector.where(str, str2, obj);
        return this;
    }

    public DbModelSelector(com.mihoyo.platform.h5log.sdk.db.sqlite.Selector selector, java.lang.String str) {
        this.selector = selector;
        this.groupByColumnName = str;
    }

    public DbModelSelector(com.mihoyo.platform.h5log.sdk.db.sqlite.Selector selector, java.lang.String[] strArr) {
        this.selector = selector;
        this.columnExpressions = strArr;
    }
}
