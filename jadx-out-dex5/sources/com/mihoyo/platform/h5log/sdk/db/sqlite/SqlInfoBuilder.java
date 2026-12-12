package com.mihoyo.platform.h5log.sdk.db.sqlite;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class SqlInfoBuilder {
    private SqlInfoBuilder() {
    }

    public static com.mihoyo.platform.h5log.sdk.db.sqlite.SqlInfo buildCreateTableSqlInfo(com.mihoyo.platform.h5log.sdk.db.DbUtils dbUtils, java.lang.Class<?> cls) throws com.mihoyo.platform.h5log.sdk.db.DbException {
        com.mihoyo.platform.h5log.sdk.db.table.Table table = com.mihoyo.platform.h5log.sdk.db.table.Table.get(dbUtils, cls);
        com.mihoyo.platform.h5log.sdk.db.table.Id id = table.id;
        java.lang.StringBuffer stringBuffer = new java.lang.StringBuffer();
        stringBuffer.append("CREATE TABLE IF NOT EXISTS ");
        stringBuffer.append(table.tableName);
        stringBuffer.append(" ( ");
        if (id.isAutoIncrement()) {
            stringBuffer.append(q20.g.g);
            stringBuffer.append(id.getColumnName());
            stringBuffer.append("\"  ");
            stringBuffer.append("INTEGER PRIMARY KEY AUTOINCREMENT,");
        } else {
            stringBuffer.append(q20.g.g);
            stringBuffer.append(id.getColumnName());
            stringBuffer.append("\"  ");
            stringBuffer.append(id.getColumnDbType());
            stringBuffer.append(" PRIMARY KEY,");
        }
        for (com.mihoyo.platform.h5log.sdk.db.table.Column column : table.columnMap.values()) {
            if (!(column instanceof com.mihoyo.platform.h5log.sdk.db.table.Finder)) {
                stringBuffer.append(q20.g.g);
                stringBuffer.append(column.getColumnName());
                stringBuffer.append("\"  ");
                stringBuffer.append(column.getColumnDbType());
                if (com.mihoyo.platform.h5log.sdk.db.table.ColumnUtils.isUnique(column.getColumnField())) {
                    stringBuffer.append(" UNIQUE");
                }
                if (com.mihoyo.platform.h5log.sdk.db.table.ColumnUtils.isNotNull(column.getColumnField())) {
                    stringBuffer.append(" NOT NULL");
                }
                java.lang.String check = com.mihoyo.platform.h5log.sdk.db.table.ColumnUtils.getCheck(column.getColumnField());
                if (check != null) {
                    stringBuffer.append(" CHECK(");
                    stringBuffer.append(check);
                    stringBuffer.append(")");
                }
                stringBuffer.append(",");
            }
        }
        stringBuffer.deleteCharAt(stringBuffer.length() - 1);
        stringBuffer.append(" )");
        return new com.mihoyo.platform.h5log.sdk.db.sqlite.SqlInfo(stringBuffer.toString());
    }

    private static java.lang.String buildDeleteSqlByTableName(java.lang.String str) {
        return "DELETE FROM " + str;
    }

    public static com.mihoyo.platform.h5log.sdk.db.sqlite.SqlInfo buildDeleteSqlInfo(com.mihoyo.platform.h5log.sdk.db.DbUtils dbUtils, java.lang.Object obj) throws com.mihoyo.platform.h5log.sdk.db.DbException {
        com.mihoyo.platform.h5log.sdk.db.sqlite.SqlInfo sqlInfo = new com.mihoyo.platform.h5log.sdk.db.sqlite.SqlInfo();
        com.mihoyo.platform.h5log.sdk.db.table.Table table = com.mihoyo.platform.h5log.sdk.db.table.Table.get(dbUtils, obj.getClass());
        com.mihoyo.platform.h5log.sdk.db.table.Id id = table.id;
        java.lang.Object columnValue = id.getColumnValue(obj);
        if (columnValue != null) {
            sqlInfo.setSql(buildDeleteSqlByTableName(table.tableName) + " WHERE " + com.mihoyo.platform.h5log.sdk.db.sqlite.WhereBuilder.b(id.getColumnName(), "=", columnValue));
            return sqlInfo;
        }
        throw new com.mihoyo.platform.h5log.sdk.db.DbException("this entity[" + obj.getClass() + "]'s id value is null");
    }

    public static com.mihoyo.platform.h5log.sdk.db.sqlite.SqlInfo buildInsertSqlInfo(com.mihoyo.platform.h5log.sdk.db.DbUtils dbUtils, java.lang.Object obj) throws com.mihoyo.platform.h5log.sdk.db.DbException {
        java.util.List<com.mihoyo.platform.h5log.sdk.db.table.KeyValue> listEntity2KeyValueList = entity2KeyValueList(dbUtils, obj);
        if (listEntity2KeyValueList.size() == 0) {
            return null;
        }
        com.mihoyo.platform.h5log.sdk.db.sqlite.SqlInfo sqlInfo = new com.mihoyo.platform.h5log.sdk.db.sqlite.SqlInfo();
        java.lang.StringBuffer stringBuffer = new java.lang.StringBuffer();
        stringBuffer.append("INSERT INTO ");
        stringBuffer.append(com.mihoyo.platform.h5log.sdk.db.table.TableUtils.getTableName(obj.getClass()));
        stringBuffer.append(" (");
        for (com.mihoyo.platform.h5log.sdk.db.table.KeyValue keyValue : listEntity2KeyValueList) {
            stringBuffer.append(keyValue.key);
            stringBuffer.append(",");
            sqlInfo.addBindArgWithoutConverter(keyValue.value);
        }
        stringBuffer.deleteCharAt(stringBuffer.length() - 1);
        stringBuffer.append(") VALUES (");
        int size = listEntity2KeyValueList.size();
        for (int i = 0; i < size; i++) {
            stringBuffer.append("?,");
        }
        stringBuffer.deleteCharAt(stringBuffer.length() - 1);
        stringBuffer.append(")");
        sqlInfo.setSql(stringBuffer.toString());
        return sqlInfo;
    }

    public static com.mihoyo.platform.h5log.sdk.db.sqlite.SqlInfo buildReplaceSqlInfo(com.mihoyo.platform.h5log.sdk.db.DbUtils dbUtils, java.lang.Object obj) throws com.mihoyo.platform.h5log.sdk.db.DbException {
        java.util.List<com.mihoyo.platform.h5log.sdk.db.table.KeyValue> listEntity2KeyValueList = entity2KeyValueList(dbUtils, obj);
        if (listEntity2KeyValueList.size() == 0) {
            return null;
        }
        com.mihoyo.platform.h5log.sdk.db.sqlite.SqlInfo sqlInfo = new com.mihoyo.platform.h5log.sdk.db.sqlite.SqlInfo();
        java.lang.StringBuffer stringBuffer = new java.lang.StringBuffer();
        stringBuffer.append("REPLACE INTO ");
        stringBuffer.append(com.mihoyo.platform.h5log.sdk.db.table.TableUtils.getTableName(obj.getClass()));
        stringBuffer.append(" (");
        for (com.mihoyo.platform.h5log.sdk.db.table.KeyValue keyValue : listEntity2KeyValueList) {
            stringBuffer.append(keyValue.key);
            stringBuffer.append(",");
            sqlInfo.addBindArgWithoutConverter(keyValue.value);
        }
        stringBuffer.deleteCharAt(stringBuffer.length() - 1);
        stringBuffer.append(") VALUES (");
        int size = listEntity2KeyValueList.size();
        for (int i = 0; i < size; i++) {
            stringBuffer.append("?,");
        }
        stringBuffer.deleteCharAt(stringBuffer.length() - 1);
        stringBuffer.append(")");
        sqlInfo.setSql(stringBuffer.toString());
        return sqlInfo;
    }

    public static com.mihoyo.platform.h5log.sdk.db.sqlite.SqlInfo buildUpdateSqlInfo(com.mihoyo.platform.h5log.sdk.db.DbUtils dbUtils, java.lang.Object obj, java.lang.String... strArr) throws com.mihoyo.platform.h5log.sdk.db.DbException {
        java.util.List<com.mihoyo.platform.h5log.sdk.db.table.KeyValue> listEntity2KeyValueList = entity2KeyValueList(dbUtils, obj);
        java.util.HashSet hashSet = null;
        if (listEntity2KeyValueList.size() == 0) {
            return null;
        }
        if (strArr != null && strArr.length > 0) {
            hashSet = new java.util.HashSet(strArr.length);
            java.util.Collections.addAll(hashSet, strArr);
        }
        com.mihoyo.platform.h5log.sdk.db.table.Table table = com.mihoyo.platform.h5log.sdk.db.table.Table.get(dbUtils, obj.getClass());
        com.mihoyo.platform.h5log.sdk.db.table.Id id = table.id;
        java.lang.Object columnValue = id.getColumnValue(obj);
        if (columnValue == null) {
            throw new com.mihoyo.platform.h5log.sdk.db.DbException("this entity[" + obj.getClass() + "]'s id value is null");
        }
        com.mihoyo.platform.h5log.sdk.db.sqlite.SqlInfo sqlInfo = new com.mihoyo.platform.h5log.sdk.db.sqlite.SqlInfo();
        java.lang.StringBuffer stringBuffer = new java.lang.StringBuffer("UPDATE ");
        stringBuffer.append(table.tableName);
        stringBuffer.append(" SET ");
        for (com.mihoyo.platform.h5log.sdk.db.table.KeyValue keyValue : listEntity2KeyValueList) {
            if (hashSet == null || hashSet.contains(keyValue.key)) {
                stringBuffer.append(keyValue.key);
                stringBuffer.append("=?,");
                sqlInfo.addBindArgWithoutConverter(keyValue.value);
            }
        }
        stringBuffer.deleteCharAt(stringBuffer.length() - 1);
        stringBuffer.append(" WHERE ");
        stringBuffer.append(com.mihoyo.platform.h5log.sdk.db.sqlite.WhereBuilder.b(id.getColumnName(), "=", columnValue));
        sqlInfo.setSql(stringBuffer.toString());
        return sqlInfo;
    }

    private static com.mihoyo.platform.h5log.sdk.db.table.KeyValue column2KeyValue(java.lang.Object obj, com.mihoyo.platform.h5log.sdk.db.table.Column column) {
        java.lang.String columnName = column.getColumnName();
        if (columnName == null) {
            return null;
        }
        java.lang.Object columnValue = column.getColumnValue(obj);
        if (columnValue == null) {
            columnValue = column.getDefaultValue();
        }
        return new com.mihoyo.platform.h5log.sdk.db.table.KeyValue(columnName, columnValue);
    }

    public static java.util.List<com.mihoyo.platform.h5log.sdk.db.table.KeyValue> entity2KeyValueList(com.mihoyo.platform.h5log.sdk.db.DbUtils dbUtils, java.lang.Object obj) {
        com.mihoyo.platform.h5log.sdk.db.table.KeyValue keyValueColumn2KeyValue;
        java.util.ArrayList arrayList = new java.util.ArrayList();
        com.mihoyo.platform.h5log.sdk.db.table.Table table = com.mihoyo.platform.h5log.sdk.db.table.Table.get(dbUtils, obj.getClass());
        com.mihoyo.platform.h5log.sdk.db.table.Id id = table.id;
        if (!id.isAutoIncrement()) {
            arrayList.add(new com.mihoyo.platform.h5log.sdk.db.table.KeyValue(id.getColumnName(), id.getColumnValue(obj)));
        }
        for (com.mihoyo.platform.h5log.sdk.db.table.Column column : table.columnMap.values()) {
            if (!(column instanceof com.mihoyo.platform.h5log.sdk.db.table.Finder) && (keyValueColumn2KeyValue = column2KeyValue(obj, column)) != null) {
                arrayList.add(keyValueColumn2KeyValue);
            }
        }
        return arrayList;
    }

    public static com.mihoyo.platform.h5log.sdk.db.sqlite.SqlInfo buildDeleteSqlInfo(com.mihoyo.platform.h5log.sdk.db.DbUtils dbUtils, java.lang.Class<?> cls, java.lang.Object obj) throws com.mihoyo.platform.h5log.sdk.db.DbException {
        com.mihoyo.platform.h5log.sdk.db.sqlite.SqlInfo sqlInfo = new com.mihoyo.platform.h5log.sdk.db.sqlite.SqlInfo();
        com.mihoyo.platform.h5log.sdk.db.table.Table table = com.mihoyo.platform.h5log.sdk.db.table.Table.get(dbUtils, cls);
        com.mihoyo.platform.h5log.sdk.db.table.Id id = table.id;
        if (obj != null) {
            sqlInfo.setSql(buildDeleteSqlByTableName(table.tableName) + " WHERE " + com.mihoyo.platform.h5log.sdk.db.sqlite.WhereBuilder.b(id.getColumnName(), "=", obj));
            return sqlInfo;
        }
        throw new com.mihoyo.platform.h5log.sdk.db.DbException("this entity[" + cls + "]'s id value is null");
    }

    public static com.mihoyo.platform.h5log.sdk.db.sqlite.SqlInfo buildDeleteSqlInfo(com.mihoyo.platform.h5log.sdk.db.DbUtils dbUtils, java.lang.Class<?> cls, com.mihoyo.platform.h5log.sdk.db.sqlite.WhereBuilder whereBuilder) throws com.mihoyo.platform.h5log.sdk.db.DbException {
        java.lang.StringBuilder sb = new java.lang.StringBuilder(buildDeleteSqlByTableName(com.mihoyo.platform.h5log.sdk.db.table.Table.get(dbUtils, cls).tableName));
        if (whereBuilder != null && whereBuilder.getWhereItemSize() > 0) {
            sb.append(" WHERE ");
            sb.append(whereBuilder.toString());
        }
        return new com.mihoyo.platform.h5log.sdk.db.sqlite.SqlInfo(sb.toString());
    }

    public static com.mihoyo.platform.h5log.sdk.db.sqlite.SqlInfo buildUpdateSqlInfo(com.mihoyo.platform.h5log.sdk.db.DbUtils dbUtils, java.lang.Object obj, com.mihoyo.platform.h5log.sdk.db.sqlite.WhereBuilder whereBuilder, java.lang.String... strArr) throws com.mihoyo.platform.h5log.sdk.db.DbException {
        java.util.List<com.mihoyo.platform.h5log.sdk.db.table.KeyValue> listEntity2KeyValueList = entity2KeyValueList(dbUtils, obj);
        java.util.HashSet hashSet = null;
        if (listEntity2KeyValueList.size() == 0) {
            return null;
        }
        if (strArr != null && strArr.length > 0) {
            hashSet = new java.util.HashSet(strArr.length);
            java.util.Collections.addAll(hashSet, strArr);
        }
        java.lang.String tableName = com.mihoyo.platform.h5log.sdk.db.table.TableUtils.getTableName(obj.getClass());
        com.mihoyo.platform.h5log.sdk.db.sqlite.SqlInfo sqlInfo = new com.mihoyo.platform.h5log.sdk.db.sqlite.SqlInfo();
        java.lang.StringBuffer stringBuffer = new java.lang.StringBuffer("UPDATE ");
        stringBuffer.append(tableName);
        stringBuffer.append(" SET ");
        for (com.mihoyo.platform.h5log.sdk.db.table.KeyValue keyValue : listEntity2KeyValueList) {
            if (hashSet == null || hashSet.contains(keyValue.key)) {
                stringBuffer.append(keyValue.key);
                stringBuffer.append("=?,");
                sqlInfo.addBindArgWithoutConverter(keyValue.value);
            }
        }
        stringBuffer.deleteCharAt(stringBuffer.length() - 1);
        if (whereBuilder != null && whereBuilder.getWhereItemSize() > 0) {
            stringBuffer.append(" WHERE ");
            stringBuffer.append(whereBuilder.toString());
        }
        sqlInfo.setSql(stringBuffer.toString());
        return sqlInfo;
    }
}
