package com.mihoyo.platform.h5log.sdk.db.converter;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class FloatColumnConverter implements com.mihoyo.platform.h5log.sdk.db.converter.ColumnConverter<java.lang.Float> {
    @Override // com.mihoyo.platform.h5log.sdk.db.converter.ColumnConverter
    public java.lang.Object fieldValue2ColumnValue(java.lang.Float f) {
        return f;
    }

    @Override // com.mihoyo.platform.h5log.sdk.db.converter.ColumnConverter
    public com.mihoyo.platform.h5log.sdk.db.sqlite.ColumnDbType getColumnDbType() {
        return com.mihoyo.platform.h5log.sdk.db.sqlite.ColumnDbType.REAL;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.mihoyo.platform.h5log.sdk.db.converter.ColumnConverter
    public java.lang.Float getFieldValue(android.database.Cursor cursor, int i) {
        if (cursor.isNull(i)) {
            return null;
        }
        return java.lang.Float.valueOf(cursor.getFloat(i));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.mihoyo.platform.h5log.sdk.db.converter.ColumnConverter
    public java.lang.Float getFieldValue(java.lang.String str) {
        if (android.text.TextUtils.isEmpty(str)) {
            return null;
        }
        return java.lang.Float.valueOf(str);
    }
}
