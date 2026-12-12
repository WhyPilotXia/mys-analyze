package com.mihoyo.platform.h5log.sdk.db.sqlite;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class ForeignLazyLoader<T> {
    private java.lang.Object columnValue;
    private final com.mihoyo.platform.h5log.sdk.db.table.Foreign foreignColumn;

    public ForeignLazyLoader(com.mihoyo.platform.h5log.sdk.db.table.Foreign foreign, java.lang.Object obj) {
        this.foreignColumn = foreign;
        this.columnValue = com.mihoyo.platform.h5log.sdk.db.table.ColumnUtils.convert2DbColumnValueIfNeeded(obj);
    }

    public java.util.List<T> getAllFromDb() throws com.mihoyo.platform.h5log.sdk.db.DbException {
        com.mihoyo.platform.h5log.sdk.db.table.Table table = this.foreignColumn.getTable();
        if (table != null) {
            return table.db.findAll(com.mihoyo.platform.h5log.sdk.db.sqlite.Selector.from(this.foreignColumn.getForeignEntityType()).where(this.foreignColumn.getForeignColumnName(), "=", this.columnValue));
        }
        return null;
    }

    public java.lang.Object getColumnValue() {
        return this.columnValue;
    }

    public T getFirstFromDb() throws com.mihoyo.platform.h5log.sdk.db.DbException {
        com.mihoyo.platform.h5log.sdk.db.table.Table table = this.foreignColumn.getTable();
        if (table != null) {
            return (T) table.db.findFirst(com.mihoyo.platform.h5log.sdk.db.sqlite.Selector.from(this.foreignColumn.getForeignEntityType()).where(this.foreignColumn.getForeignColumnName(), "=", this.columnValue));
        }
        return null;
    }

    public void setColumnValue(java.lang.Object obj) {
        this.columnValue = com.mihoyo.platform.h5log.sdk.db.table.ColumnUtils.convert2DbColumnValueIfNeeded(obj);
    }
}
