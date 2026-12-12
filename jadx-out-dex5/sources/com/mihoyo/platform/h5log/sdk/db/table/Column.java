package com.mihoyo.platform.h5log.sdk.db.table;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class Column {
    protected final com.mihoyo.platform.h5log.sdk.db.converter.ColumnConverter columnConverter;
    protected final java.lang.reflect.Field columnField;
    protected final java.lang.String columnName;
    private final java.lang.Object defaultValue;
    protected final java.lang.reflect.Method getMethod;
    private int index = -1;
    protected final java.lang.reflect.Method setMethod;
    private com.mihoyo.platform.h5log.sdk.db.table.Table table;

    public Column(java.lang.Class<?> cls, java.lang.reflect.Field field) {
        this.columnField = field;
        com.mihoyo.platform.h5log.sdk.db.converter.ColumnConverter columnConverter = com.mihoyo.platform.h5log.sdk.db.converter.ColumnConverterFactory.getColumnConverter(field.getType());
        this.columnConverter = columnConverter;
        this.columnName = com.mihoyo.platform.h5log.sdk.db.table.ColumnUtils.getColumnNameByField(field);
        if (columnConverter != null) {
            this.defaultValue = columnConverter.getFieldValue(com.mihoyo.platform.h5log.sdk.db.table.ColumnUtils.getColumnDefaultValue(field));
        } else {
            this.defaultValue = null;
        }
        this.getMethod = com.mihoyo.platform.h5log.sdk.db.table.ColumnUtils.getColumnGetMethod(cls, field);
        this.setMethod = com.mihoyo.platform.h5log.sdk.db.table.ColumnUtils.getColumnSetMethod(cls, field);
    }

    public com.mihoyo.platform.h5log.sdk.db.converter.ColumnConverter getColumnConverter() {
        return this.columnConverter;
    }

    public com.mihoyo.platform.h5log.sdk.db.sqlite.ColumnDbType getColumnDbType() {
        return this.columnConverter.getColumnDbType();
    }

    public java.lang.reflect.Field getColumnField() {
        return this.columnField;
    }

    public java.lang.String getColumnName() {
        return this.columnName;
    }

    public java.lang.Object getColumnValue(java.lang.Object obj) {
        return this.columnConverter.fieldValue2ColumnValue(getFieldValue(obj));
    }

    public java.lang.Object getDefaultValue() {
        return this.defaultValue;
    }

    public java.lang.Object getFieldValue(java.lang.Object obj) {
        if (obj == null) {
            return null;
        }
        java.lang.reflect.Method method = this.getMethod;
        if (method != null) {
            try {
                return method.invoke(obj, null);
            } catch (java.lang.Throwable th) {
                th.printStackTrace();
                return null;
            }
        }
        try {
            this.columnField.setAccessible(true);
            return this.columnField.get(obj);
        } catch (java.lang.Throwable th2) {
            th2.printStackTrace();
            return null;
        }
    }

    public int getIndex() {
        return this.index;
    }

    public com.mihoyo.platform.h5log.sdk.db.table.Table getTable() {
        return this.table;
    }

    public void setTable(com.mihoyo.platform.h5log.sdk.db.table.Table table) {
        this.table = table;
    }

    public void setValue2Entity(java.lang.Object obj, android.database.Cursor cursor, int i) {
        this.index = i;
        java.lang.Object fieldValue = this.columnConverter.getFieldValue(cursor, i);
        if (fieldValue == null && this.defaultValue == null) {
            return;
        }
        java.lang.reflect.Method method = this.setMethod;
        if (method != null) {
            if (fieldValue == null) {
                try {
                    fieldValue = this.defaultValue;
                } catch (java.lang.Throwable th) {
                    th.printStackTrace();
                    return;
                }
            }
            method.invoke(obj, fieldValue);
            return;
        }
        try {
            this.columnField.setAccessible(true);
            java.lang.reflect.Field field = this.columnField;
            if (fieldValue == null) {
                fieldValue = this.defaultValue;
            }
            field.set(obj, fieldValue);
        } catch (java.lang.Throwable th2) {
            th2.printStackTrace();
        }
    }
}
