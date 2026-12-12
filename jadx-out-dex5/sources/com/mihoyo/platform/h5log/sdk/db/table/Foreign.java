package com.mihoyo.platform.h5log.sdk.db.table;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class Foreign extends com.mihoyo.platform.h5log.sdk.db.table.Column {
    private final com.mihoyo.platform.h5log.sdk.db.converter.ColumnConverter foreignColumnConverter;
    private final java.lang.String foreignColumnName;

    public Foreign(java.lang.Class<?> cls, java.lang.reflect.Field field) {
        super(cls, field);
        java.lang.String foreignColumnNameByField = com.mihoyo.platform.h5log.sdk.db.table.ColumnUtils.getForeignColumnNameByField(field);
        this.foreignColumnName = foreignColumnNameByField;
        this.foreignColumnConverter = com.mihoyo.platform.h5log.sdk.db.converter.ColumnConverterFactory.getColumnConverter(com.mihoyo.platform.h5log.sdk.db.table.TableUtils.getColumnOrId(getForeignEntityType(), foreignColumnNameByField).columnField.getType());
    }

    @Override // com.mihoyo.platform.h5log.sdk.db.table.Column
    public com.mihoyo.platform.h5log.sdk.db.sqlite.ColumnDbType getColumnDbType() {
        return this.foreignColumnConverter.getColumnDbType();
    }

    @Override // com.mihoyo.platform.h5log.sdk.db.table.Column
    public java.lang.Object getColumnValue(java.lang.Object obj) {
        java.lang.Object fieldValue = getFieldValue(obj);
        if (fieldValue == null) {
            return null;
        }
        java.lang.Class<?> type = this.columnField.getType();
        if (type.equals(com.mihoyo.platform.h5log.sdk.db.sqlite.ForeignLazyLoader.class)) {
            return ((com.mihoyo.platform.h5log.sdk.db.sqlite.ForeignLazyLoader) fieldValue).getColumnValue();
        }
        if (!type.equals(java.util.List.class)) {
            try {
                com.mihoyo.platform.h5log.sdk.db.table.Column columnOrId = com.mihoyo.platform.h5log.sdk.db.table.TableUtils.getColumnOrId(type, this.foreignColumnName);
                java.lang.Object columnValue = columnOrId.getColumnValue(fieldValue);
                com.mihoyo.platform.h5log.sdk.db.table.Table table = getTable();
                if (table != null && columnValue == null && (columnOrId instanceof com.mihoyo.platform.h5log.sdk.db.table.Id)) {
                    table.db.saveOrUpdate(fieldValue);
                }
                return columnOrId.getColumnValue(fieldValue);
            } catch (java.lang.Throwable th) {
                th.printStackTrace();
                return null;
            }
        }
        try {
            java.util.List list = (java.util.List) fieldValue;
            if (list.size() <= 0) {
                return null;
            }
            com.mihoyo.platform.h5log.sdk.db.table.Column columnOrId2 = com.mihoyo.platform.h5log.sdk.db.table.TableUtils.getColumnOrId(com.mihoyo.platform.h5log.sdk.db.table.ColumnUtils.getForeignEntityType(this), this.foreignColumnName);
            columnOrId2.getColumnValue(list.get(0));
            com.mihoyo.platform.h5log.sdk.db.table.Table table2 = getTable();
            if (table2 != null && (columnOrId2 instanceof com.mihoyo.platform.h5log.sdk.db.table.Id)) {
                for (java.lang.Object obj2 : list) {
                    if (columnOrId2.getColumnValue(obj2) == null) {
                        table2.db.saveOrUpdate(obj2);
                    }
                }
            }
            return columnOrId2.getColumnValue(list.get(0));
        } catch (java.lang.Throwable th2) {
            th2.printStackTrace();
            return null;
        }
    }

    @Override // com.mihoyo.platform.h5log.sdk.db.table.Column
    public java.lang.Object getDefaultValue() {
        return null;
    }

    public java.lang.String getForeignColumnName() {
        return this.foreignColumnName;
    }

    public java.lang.Class<?> getForeignEntityType() {
        return com.mihoyo.platform.h5log.sdk.db.table.ColumnUtils.getForeignEntityType(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0046 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0053 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.mihoyo.platform.h5log.sdk.db.table.Column
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void setValue2Entity(java.lang.Object obj, android.database.Cursor cursor, int i) {
        java.lang.Object allFromDb;
        java.lang.reflect.Method method;
        java.lang.Object fieldValue = this.foreignColumnConverter.getFieldValue(cursor, i);
        if (fieldValue != null) {
            java.lang.Class<?> type = this.columnField.getType();
            if (type.equals(com.mihoyo.platform.h5log.sdk.db.sqlite.ForeignLazyLoader.class)) {
                allFromDb = new com.mihoyo.platform.h5log.sdk.db.sqlite.ForeignLazyLoader(this, fieldValue);
            } else if (type.equals(java.util.List.class)) {
                try {
                    allFromDb = new com.mihoyo.platform.h5log.sdk.db.sqlite.ForeignLazyLoader(this, fieldValue).getAllFromDb();
                } catch (com.mihoyo.platform.h5log.sdk.db.DbException e) {
                    e.printStackTrace();
                    allFromDb = null;
                    method = this.setMethod;
                    if (method != null) {
                    }
                }
            } else {
                try {
                    allFromDb = new com.mihoyo.platform.h5log.sdk.db.sqlite.ForeignLazyLoader(this, fieldValue).getFirstFromDb();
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
}
