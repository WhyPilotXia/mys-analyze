package com.mihoyo.platform.h5log.sdk.db.table;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class Table {
    private static final java.util.HashMap<java.lang.String, com.mihoyo.platform.h5log.sdk.db.table.Table> tableMap = new java.util.HashMap<>();
    private boolean checkedDatabase;
    public final java.util.HashMap<java.lang.String, com.mihoyo.platform.h5log.sdk.db.table.Column> columnMap;
    public final com.mihoyo.platform.h5log.sdk.db.DbUtils db;
    public final java.util.HashMap<java.lang.String, com.mihoyo.platform.h5log.sdk.db.table.Finder> finderMap;
    public final com.mihoyo.platform.h5log.sdk.db.table.Id id;
    public final java.lang.String tableName;

    private Table(com.mihoyo.platform.h5log.sdk.db.DbUtils dbUtils, java.lang.Class<?> cls) {
        this.db = dbUtils;
        this.tableName = com.mihoyo.platform.h5log.sdk.db.table.TableUtils.getTableName(cls);
        this.id = com.mihoyo.platform.h5log.sdk.db.table.TableUtils.getId(cls);
        java.util.HashMap<java.lang.String, com.mihoyo.platform.h5log.sdk.db.table.Column> columnMap = com.mihoyo.platform.h5log.sdk.db.table.TableUtils.getColumnMap(cls);
        this.columnMap = columnMap;
        this.finderMap = new java.util.HashMap<>();
        for (com.mihoyo.platform.h5log.sdk.db.table.Column column : columnMap.values()) {
            column.setTable(this);
            if (column instanceof com.mihoyo.platform.h5log.sdk.db.table.Finder) {
                this.finderMap.put(column.getColumnName(), (com.mihoyo.platform.h5log.sdk.db.table.Finder) column);
            }
        }
    }

    public static synchronized com.mihoyo.platform.h5log.sdk.db.table.Table get(com.mihoyo.platform.h5log.sdk.db.DbUtils dbUtils, java.lang.Class<?> cls) {
        com.mihoyo.platform.h5log.sdk.db.table.Table table;
        java.lang.String str = dbUtils.getDaoConfig().getDbName() + "#" + cls.getName();
        java.util.HashMap<java.lang.String, com.mihoyo.platform.h5log.sdk.db.table.Table> map = tableMap;
        table = map.get(str);
        if (table == null) {
            table = new com.mihoyo.platform.h5log.sdk.db.table.Table(dbUtils, cls);
            map.put(str, table);
        }
        return table;
    }

    public static synchronized void remove(com.mihoyo.platform.h5log.sdk.db.DbUtils dbUtils, java.lang.Class<?> cls) {
        tableMap.remove(dbUtils.getDaoConfig().getDbName() + "#" + cls.getName());
    }

    public boolean isCheckedDatabase() {
        return this.checkedDatabase;
    }

    public void setCheckedDatabase(boolean z) {
        this.checkedDatabase = z;
    }

    public static synchronized void remove(com.mihoyo.platform.h5log.sdk.db.DbUtils dbUtils, java.lang.String str) {
        try {
            java.util.HashMap<java.lang.String, com.mihoyo.platform.h5log.sdk.db.table.Table> map = tableMap;
            if (map.size() > 0) {
                java.lang.String key = null;
                for (java.util.Map.Entry<java.lang.String, com.mihoyo.platform.h5log.sdk.db.table.Table> entry : map.entrySet()) {
                    com.mihoyo.platform.h5log.sdk.db.table.Table value = entry.getValue();
                    if (value != null && value.tableName.equals(str)) {
                        key = entry.getKey();
                        if (key.startsWith(dbUtils.getDaoConfig().getDbName() + "#")) {
                            break;
                        }
                    }
                }
                if (android.text.TextUtils.isEmpty(key)) {
                    tableMap.remove(key);
                }
            }
        } catch (java.lang.Throwable th) {
            throw th;
        }
    }
}
