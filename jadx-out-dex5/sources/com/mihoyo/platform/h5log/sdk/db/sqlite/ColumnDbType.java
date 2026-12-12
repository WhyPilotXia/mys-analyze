package com.mihoyo.platform.h5log.sdk.db.sqlite;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public enum ColumnDbType {
    INTEGER("INTEGER"),
    REAL("REAL"),
    TEXT("TEXT"),
    BLOB("BLOB");

    private java.lang.String value;

    ColumnDbType(java.lang.String str) {
        this.value = str;
    }

    @Override // java.lang.Enum
    public java.lang.String toString() {
        return this.value;
    }
}
