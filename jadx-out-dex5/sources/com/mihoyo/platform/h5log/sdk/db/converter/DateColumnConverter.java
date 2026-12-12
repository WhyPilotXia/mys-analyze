package com.mihoyo.platform.h5log.sdk.db.converter;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class DateColumnConverter implements com.mihoyo.platform.h5log.sdk.db.converter.ColumnConverter<java.util.Date> {
    @Override // com.mihoyo.platform.h5log.sdk.db.converter.ColumnConverter
    public com.mihoyo.platform.h5log.sdk.db.sqlite.ColumnDbType getColumnDbType() {
        return com.mihoyo.platform.h5log.sdk.db.sqlite.ColumnDbType.INTEGER;
    }

    @Override // com.mihoyo.platform.h5log.sdk.db.converter.ColumnConverter
    public java.lang.Object fieldValue2ColumnValue(java.util.Date date) {
        if (date == null) {
            return null;
        }
        return java.lang.Long.valueOf(date.getTime());
    }

    @Override // com.mihoyo.platform.h5log.sdk.db.converter.ColumnConverter
    public java.util.Date getFieldValue(android.database.Cursor cursor, int i) {
        if (cursor.isNull(i)) {
            return null;
        }
        return new java.util.Date(cursor.getLong(i));
    }

    @Override // com.mihoyo.platform.h5log.sdk.db.converter.ColumnConverter
    public java.util.Date getFieldValue(java.lang.String str) {
        if (android.text.TextUtils.isEmpty(str)) {
            return null;
        }
        return new java.util.Date(java.lang.Long.valueOf(str).longValue());
    }
}
