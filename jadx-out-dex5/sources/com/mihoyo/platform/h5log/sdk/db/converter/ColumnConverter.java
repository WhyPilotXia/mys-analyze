package com.mihoyo.platform.h5log.sdk.db.converter;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public interface ColumnConverter<T> {
    java.lang.Object fieldValue2ColumnValue(T t);

    com.mihoyo.platform.h5log.sdk.db.sqlite.ColumnDbType getColumnDbType();

    T getFieldValue(android.database.Cursor cursor, int i);

    T getFieldValue(java.lang.String str);
}
