package com.mihoyo.platform.h5log.sdk.db.table;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class Id extends com.mihoyo.platform.h5log.sdk.db.table.Column {
    private static final java.util.HashSet<java.lang.String> AUTO_INCREMENT_TYPES;
    private static final java.util.HashSet<java.lang.String> INTEGER_TYPES;
    private java.lang.String columnFieldClassName;
    private boolean isAutoIncrement;
    private boolean isAutoIncrementChecked;

    static {
        java.util.HashSet<java.lang.String> hashSet = new java.util.HashSet<>(2);
        INTEGER_TYPES = hashSet;
        java.util.HashSet<java.lang.String> hashSet2 = new java.util.HashSet<>(4);
        AUTO_INCREMENT_TYPES = hashSet2;
        hashSet.add(java.lang.Integer.TYPE.getName());
        hashSet.add(java.lang.Integer.class.getName());
        hashSet2.addAll(hashSet);
        hashSet2.add(java.lang.Long.TYPE.getName());
        hashSet2.add(java.lang.Long.class.getName());
    }

    public Id(java.lang.Class<?> cls, java.lang.reflect.Field field) {
        super(cls, field);
        this.isAutoIncrementChecked = false;
        this.isAutoIncrement = false;
        this.columnFieldClassName = this.columnField.getType().getName();
    }

    @Override // com.mihoyo.platform.h5log.sdk.db.table.Column
    public java.lang.Object getColumnValue(java.lang.Object obj) {
        java.lang.Object columnValue = super.getColumnValue(obj);
        if (columnValue != null) {
            if (!isAutoIncrement()) {
                return columnValue;
            }
            if (!columnValue.equals(0) && !columnValue.equals(0L)) {
                return columnValue;
            }
        }
        return null;
    }

    public boolean isAutoIncrement() {
        if (!this.isAutoIncrementChecked) {
            this.isAutoIncrementChecked = true;
            this.isAutoIncrement = this.columnField.getAnnotation(com.mihoyo.platform.h5log.sdk.db.annotation.NoAutoIncrement.class) == null && AUTO_INCREMENT_TYPES.contains(this.columnFieldClassName);
        }
        return this.isAutoIncrement;
    }

    public void setAutoIncrementId(java.lang.Object obj, long j) {
        java.lang.Object objValueOf = java.lang.Long.valueOf(j);
        if (INTEGER_TYPES.contains(this.columnFieldClassName)) {
            objValueOf = java.lang.Integer.valueOf((int) j);
        }
        java.lang.reflect.Method method = this.setMethod;
        if (method != null) {
            try {
                method.invoke(obj, objValueOf);
                return;
            } catch (java.lang.Throwable th) {
                th.printStackTrace();
                return;
            }
        }
        try {
            this.columnField.setAccessible(true);
            this.columnField.set(obj, objValueOf);
        } catch (java.lang.Throwable th2) {
            th2.printStackTrace();
        }
    }
}
