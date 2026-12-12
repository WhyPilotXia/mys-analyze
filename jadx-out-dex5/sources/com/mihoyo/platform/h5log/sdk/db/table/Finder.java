package com.mihoyo.platform.h5log.sdk.db.table;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class Finder extends com.mihoyo.platform.h5log.sdk.db.table.Column {
    private final java.lang.String targetColumnName;
    private final java.lang.String valueColumnName;

    public Finder(java.lang.Class<?> cls, java.lang.reflect.Field field) {
        super(cls, field);
        com.mihoyo.platform.h5log.sdk.db.annotation.Finder finder = (com.mihoyo.platform.h5log.sdk.db.annotation.Finder) field.getAnnotation(com.mihoyo.platform.h5log.sdk.db.annotation.Finder.class);
        this.valueColumnName = finder.valueColumn();
        this.targetColumnName = finder.targetColumn();
    }

    @Override // com.mihoyo.platform.h5log.sdk.db.table.Column
    public com.mihoyo.platform.h5log.sdk.db.sqlite.ColumnDbType getColumnDbType() {
        return com.mihoyo.platform.h5log.sdk.db.sqlite.ColumnDbType.TEXT;
    }

    @Override // com.mihoyo.platform.h5log.sdk.db.table.Column
    public java.lang.Object getColumnValue(java.lang.Object obj) {
        return null;
    }

    @Override // com.mihoyo.platform.h5log.sdk.db.table.Column
    public java.lang.Object getDefaultValue() {
        return null;
    }

    public java.lang.String getTargetColumnName() {
        return this.targetColumnName;
    }

    public java.lang.Class<?> getTargetEntityType() {
        return com.mihoyo.platform.h5log.sdk.db.table.ColumnUtils.getFinderTargetEntityType(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x004c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0059 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.mihoyo.platform.h5log.sdk.db.table.Column
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void setValue2Entity(java.lang.Object obj, android.database.Cursor cursor, int i) {
        java.lang.Object allFromDb;
        java.lang.reflect.Method method;
        java.lang.Class<?> type = this.columnField.getType();
        java.lang.Object columnValue = com.mihoyo.platform.h5log.sdk.db.table.TableUtils.getColumnOrId(obj.getClass(), this.valueColumnName).getColumnValue(obj);
        if (type.equals(com.mihoyo.platform.h5log.sdk.db.sqlite.FinderLazyLoader.class)) {
            allFromDb = new com.mihoyo.platform.h5log.sdk.db.sqlite.FinderLazyLoader(this, columnValue);
        } else if (type.equals(java.util.List.class)) {
            try {
                allFromDb = new com.mihoyo.platform.h5log.sdk.db.sqlite.FinderLazyLoader(this, columnValue).getAllFromDb();
            } catch (com.mihoyo.platform.h5log.sdk.db.DbException e) {
                e.printStackTrace();
                allFromDb = null;
                method = this.setMethod;
                if (method != null) {
                }
            }
        } else {
            try {
                allFromDb = new com.mihoyo.platform.h5log.sdk.db.sqlite.FinderLazyLoader(this, columnValue).getFirstFromDb();
            } catch (com.mihoyo.platform.h5log.sdk.db.DbException e2) {
                e2.printStackTrace();
                allFromDb = null;
                method = this.setMethod;
                if (method != null) {
                }
            }
        }
        method = this.setMethod;
        if (method != null) {
            try {
                method.invoke(obj, allFromDb);
                return;
            } catch (java.lang.Throwable th) {
                th.printStackTrace();
                return;
            }
        }
        try {
            this.columnField.setAccessible(true);
            this.columnField.set(obj, allFromDb);
        } catch (java.lang.Throwable th2) {
            th2.printStackTrace();
        }
    }
}
