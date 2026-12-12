package com.mihoyo.platform.h5log.sdk.db.converter;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class CharColumnConverter implements com.mihoyo.platform.h5log.sdk.db.converter.ColumnConverter<java.lang.Character> {
    @Override // com.mihoyo.platform.h5log.sdk.db.converter.ColumnConverter
    public com.mihoyo.platform.h5log.sdk.db.sqlite.ColumnDbType getColumnDbType() {
        return com.mihoyo.platform.h5log.sdk.db.sqlite.ColumnDbType.INTEGER;
    }

    @Override // com.mihoyo.platform.h5log.sdk.db.converter.ColumnConverter
    public java.lang.Object fieldValue2ColumnValue(java.lang.Character ch) {
        if (ch == null) {
            return null;
        }
        return java.lang.Integer.valueOf(ch.charValue());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.mihoyo.platform.h5log.sdk.db.converter.ColumnConverter
    public java.lang.Character getFieldValue(android.database.Cursor cursor, int i) {
        if (cursor.isNull(i)) {
            return null;
        }
        return java.lang.Character.valueOf((char) cursor.getInt(i));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.mihoyo.platform.h5log.sdk.db.converter.ColumnConverter
    public java.lang.Character getFieldValue(java.lang.String str) {
        if (android.text.TextUtils.isEmpty(str)) {
            return null;
        }
        return java.lang.Character.valueOf(str.charAt(0));
    }
}
