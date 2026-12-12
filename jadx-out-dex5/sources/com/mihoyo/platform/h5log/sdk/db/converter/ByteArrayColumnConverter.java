package com.mihoyo.platform.h5log.sdk.db.converter;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class ByteArrayColumnConverter implements com.mihoyo.platform.h5log.sdk.db.converter.ColumnConverter<byte[]> {
    @Override // com.mihoyo.platform.h5log.sdk.db.converter.ColumnConverter
    public java.lang.Object fieldValue2ColumnValue(byte[] bArr) {
        return bArr;
    }

    @Override // com.mihoyo.platform.h5log.sdk.db.converter.ColumnConverter
    public com.mihoyo.platform.h5log.sdk.db.sqlite.ColumnDbType getColumnDbType() {
        return com.mihoyo.platform.h5log.sdk.db.sqlite.ColumnDbType.BLOB;
    }

    @Override // com.mihoyo.platform.h5log.sdk.db.converter.ColumnConverter
    public byte[] getFieldValue(java.lang.String str) {
        return null;
    }

    @Override // com.mihoyo.platform.h5log.sdk.db.converter.ColumnConverter
    public byte[] getFieldValue(android.database.Cursor cursor, int i) {
        if (cursor.isNull(i)) {
            return null;
        }
        return cursor.getBlob(i);
    }
}
