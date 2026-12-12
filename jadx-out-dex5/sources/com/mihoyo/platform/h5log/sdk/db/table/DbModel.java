package com.mihoyo.platform.h5log.sdk.db.table;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class DbModel {
    private java.util.HashMap<java.lang.String, java.lang.String> dataMap = new java.util.HashMap<>();

    public void add(java.lang.String str, java.lang.String str2) {
        this.dataMap.put(str, str2);
    }

    public boolean getBoolean(java.lang.String str) {
        java.lang.String str2 = this.dataMap.get(str);
        if (str2 != null) {
            return str2.length() == 1 ? "1".equals(str2) : java.lang.Boolean.valueOf(str2).booleanValue();
        }
        return false;
    }

    public java.util.HashMap<java.lang.String, java.lang.String> getDataMap() {
        return this.dataMap;
    }

    public java.util.Date getDate(java.lang.String str) {
        return new java.util.Date(java.lang.Long.valueOf(this.dataMap.get(str)).longValue());
    }

    public double getDouble(java.lang.String str) {
        return java.lang.Double.valueOf(this.dataMap.get(str)).doubleValue();
    }

    public float getFloat(java.lang.String str) {
        return java.lang.Float.valueOf(this.dataMap.get(str)).floatValue();
    }

    public int getInt(java.lang.String str) {
        return java.lang.Integer.valueOf(this.dataMap.get(str)).intValue();
    }

    public long getLong(java.lang.String str) {
        return java.lang.Long.valueOf(this.dataMap.get(str)).longValue();
    }

    public java.sql.Date getSqlDate(java.lang.String str) {
        return new java.sql.Date(java.lang.Long.valueOf(this.dataMap.get(str)).longValue());
    }

    public java.lang.String getString(java.lang.String str) {
        return this.dataMap.get(str);
    }

    public boolean isEmpty(java.lang.String str) {
        return android.text.TextUtils.isEmpty(this.dataMap.get(str));
    }
}
