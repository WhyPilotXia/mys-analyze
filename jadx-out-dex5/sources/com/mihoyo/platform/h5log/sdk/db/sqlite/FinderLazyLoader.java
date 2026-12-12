package com.mihoyo.platform.h5log.sdk.db.sqlite;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class FinderLazyLoader<T> {
    private final com.mihoyo.platform.h5log.sdk.db.table.Finder finderColumn;
    private final java.lang.Object finderValue;

    public FinderLazyLoader(com.mihoyo.platform.h5log.sdk.db.table.Finder finder, java.lang.Object obj) {
        this.finderColumn = finder;
        this.finderValue = com.mihoyo.platform.h5log.sdk.db.table.ColumnUtils.convert2DbColumnValueIfNeeded(obj);
    }

    public java.util.List<T> getAllFromDb() throws com.mihoyo.platform.h5log.sdk.db.DbException {
        com.mihoyo.platform.h5log.sdk.db.table.Table table = this.finderColumn.getTable();
        if (table != null) {
            return table.db.findAll(com.mihoyo.platform.h5log.sdk.db.sqlite.Selector.from(this.finderColumn.getTargetEntityType()).where(this.finderColumn.getTargetColumnName(), "=", this.finderValue));
        }
        return null;
    }

    public T getFirstFromDb() throws com.mihoyo.platform.h5log.sdk.db.DbException {
        com.mihoyo.platform.h5log.sdk.db.table.Table table = this.finderColumn.getTable();
        if (table != null) {
            return (T) table.db.findFirst(com.mihoyo.platform.h5log.sdk.db.sqlite.Selector.from(this.finderColumn.getTargetEntityType()).where(this.finderColumn.getTargetColumnName(), "=", this.finderValue));
        }
        return null;
    }
}
