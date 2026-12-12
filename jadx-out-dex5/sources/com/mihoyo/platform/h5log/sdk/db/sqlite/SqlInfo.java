package com.mihoyo.platform.h5log.sdk.db.sqlite;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class SqlInfo {
    private java.util.LinkedList<java.lang.Object> bindArgs;
    private java.lang.String sql;

    public SqlInfo() {
    }

    public void addBindArg(java.lang.Object obj) {
        if (this.bindArgs == null) {
            this.bindArgs = new java.util.LinkedList<>();
        }
        this.bindArgs.add(com.mihoyo.platform.h5log.sdk.db.table.ColumnUtils.convert2DbColumnValueIfNeeded(obj));
    }

    public void addBindArgWithoutConverter(java.lang.Object obj) {
        if (this.bindArgs == null) {
            this.bindArgs = new java.util.LinkedList<>();
        }
        this.bindArgs.add(obj);
    }

    public void addBindArgs(java.lang.Object... objArr) {
        if (objArr != null) {
            for (java.lang.Object obj : objArr) {
                addBindArg(obj);
            }
        }
    }

    public java.util.LinkedList<java.lang.Object> getBindArgs() {
        return this.bindArgs;
    }

    public java.lang.Object[] getBindArgsAsArray() {
        java.util.LinkedList<java.lang.Object> linkedList = this.bindArgs;
        if (linkedList != null) {
            return linkedList.toArray();
        }
        return null;
    }

    public java.lang.String[] getBindArgsAsStrArray() {
        java.util.LinkedList<java.lang.Object> linkedList = this.bindArgs;
        if (linkedList == null) {
            return null;
        }
        java.lang.String[] strArr = new java.lang.String[linkedList.size()];
        for (int i = 0; i < this.bindArgs.size(); i++) {
            java.lang.Object obj = this.bindArgs.get(i);
            strArr[i] = obj == null ? null : obj.toString();
        }
        return strArr;
    }

    public java.lang.String getSql() {
        return this.sql;
    }

    public void setSql(java.lang.String str) {
        this.sql = str;
    }

    public SqlInfo(java.lang.String str) {
        this.sql = str;
    }

    public SqlInfo(java.lang.String str, java.lang.Object... objArr) {
        this.sql = str;
        addBindArgs(objArr);
    }
}
