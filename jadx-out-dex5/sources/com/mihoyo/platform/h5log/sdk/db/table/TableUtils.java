package com.mihoyo.platform.h5log.sdk.db.table;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class TableUtils {
    private static java.util.concurrent.ConcurrentHashMap<java.lang.String, java.util.HashMap<java.lang.String, com.mihoyo.platform.h5log.sdk.db.table.Column>> entityColumnsMap = new java.util.concurrent.ConcurrentHashMap<>();
    private static java.util.concurrent.ConcurrentHashMap<java.lang.String, com.mihoyo.platform.h5log.sdk.db.table.Id> entityIdMap = new java.util.concurrent.ConcurrentHashMap<>();

    private TableUtils() {
    }

    private static void addColumns2Map(java.lang.Class<?> cls, java.lang.String str, java.util.HashMap<java.lang.String, com.mihoyo.platform.h5log.sdk.db.table.Column> map) {
        if (java.lang.Object.class.equals(cls)) {
            return;
        }
        try {
            for (java.lang.reflect.Field field : cls.getDeclaredFields()) {
                if (field.getAnnotation(com.mihoyo.platform.h5log.sdk.db.annotation.IgnoreField.class) == null && !com.mihoyo.platform.h5log.sdk.db.table.ColumnUtils.isTransient(field) && !java.lang.reflect.Modifier.isStatic(field.getModifiers())) {
                    if (com.mihoyo.platform.h5log.sdk.db.converter.ColumnConverterFactory.isSupportColumnConverter(field.getType())) {
                        if (!field.getName().equals(str)) {
                            com.mihoyo.platform.h5log.sdk.db.table.Column column = new com.mihoyo.platform.h5log.sdk.db.table.Column(cls, field);
                            if (!map.containsKey(column.getColumnName())) {
                                map.put(column.getColumnName(), column);
                            }
                        }
                    } else if (com.mihoyo.platform.h5log.sdk.db.table.ColumnUtils.isForeign(field)) {
                        com.mihoyo.platform.h5log.sdk.db.table.Foreign foreign = new com.mihoyo.platform.h5log.sdk.db.table.Foreign(cls, field);
                        if (!map.containsKey(foreign.getColumnName())) {
                            map.put(foreign.getColumnName(), foreign);
                        }
                    } else if (com.mihoyo.platform.h5log.sdk.db.table.ColumnUtils.isFinder(field)) {
                        com.mihoyo.platform.h5log.sdk.db.table.Finder finder = new com.mihoyo.platform.h5log.sdk.db.table.Finder(cls, field);
                        if (!map.containsKey(finder.getColumnName())) {
                            map.put(finder.getColumnName(), finder);
                        }
                    }
                }
            }
            if (java.lang.Object.class.equals(cls.getSuperclass())) {
                return;
            }
            addColumns2Map(cls.getSuperclass(), str, map);
        } catch (java.lang.Throwable th) {
            th.printStackTrace();
        }
    }

    public static synchronized java.util.HashMap<java.lang.String, com.mihoyo.platform.h5log.sdk.db.table.Column> getColumnMap(java.lang.Class<?> cls) {
        if (entityColumnsMap.containsKey(cls.getName())) {
            return entityColumnsMap.get(cls.getName());
        }
        java.util.HashMap<java.lang.String, com.mihoyo.platform.h5log.sdk.db.table.Column> map = new java.util.HashMap<>();
        addColumns2Map(cls, getPrimaryKeyFieldName(cls), map);
        entityColumnsMap.put(cls.getName(), map);
        return map;
    }

    public static com.mihoyo.platform.h5log.sdk.db.table.Column getColumnOrId(java.lang.Class<?> cls, java.lang.String str) {
        return getPrimaryKeyColumnName(cls).equals(str) ? getId(cls) : getColumnMap(cls).get(str);
    }

    public static java.lang.String getExecAfterTableCreated(java.lang.Class<?> cls) {
        com.mihoyo.platform.h5log.sdk.db.annotation.Table table = (com.mihoyo.platform.h5log.sdk.db.annotation.Table) cls.getAnnotation(com.mihoyo.platform.h5log.sdk.db.annotation.Table.class);
        if (table != null) {
            return table.execAfterTableCreated();
        }
        return null;
    }

    public static synchronized com.mihoyo.platform.h5log.sdk.db.table.Id getId(java.lang.Class<?> cls) {
        if (java.lang.Object.class.equals(cls)) {
            throw new java.lang.RuntimeException("field 'id' not found");
        }
        if (entityIdMap.containsKey(cls.getName())) {
            return entityIdMap.get(cls.getName());
        }
        java.lang.reflect.Field[] declaredFields = cls.getDeclaredFields();
        java.lang.reflect.Field field = null;
        if (declaredFields != null) {
            int length = declaredFields.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                java.lang.reflect.Field field2 = declaredFields[i];
                if (field2.getAnnotation(com.mihoyo.platform.h5log.sdk.db.annotation.Id.class) != null) {
                    field = field2;
                    break;
                }
                i++;
            }
            if (field == null) {
                for (java.lang.reflect.Field field3 : declaredFields) {
                    if (!"id".equals(field3.getName()) && !"_id".equals(field3.getName())) {
                    }
                    field = field3;
                    break;
                }
            }
        }
        if (field == null) {
            return getId(cls.getSuperclass());
        }
        com.mihoyo.platform.h5log.sdk.db.table.Id id = new com.mihoyo.platform.h5log.sdk.db.table.Id(cls, field);
        entityIdMap.put(cls.getName(), id);
        return id;
    }

    private static java.lang.String getPrimaryKeyColumnName(java.lang.Class<?> cls) {
        com.mihoyo.platform.h5log.sdk.db.table.Id id = getId(cls);
        if (id == null) {
            return null;
        }
        return id.getColumnName();
    }

    private static java.lang.String getPrimaryKeyFieldName(java.lang.Class<?> cls) {
        com.mihoyo.platform.h5log.sdk.db.table.Id id = getId(cls);
        if (id == null) {
            return null;
        }
        return id.getColumnField().getName();
    }

    public static java.lang.String getTableName(java.lang.Class<?> cls) {
        com.mihoyo.platform.h5log.sdk.db.annotation.Table table = (com.mihoyo.platform.h5log.sdk.db.annotation.Table) cls.getAnnotation(com.mihoyo.platform.h5log.sdk.db.annotation.Table.class);
        return (table == null || android.text.TextUtils.isEmpty(table.name())) ? cls.getName().replace('.', '_') : table.name();
    }
}
