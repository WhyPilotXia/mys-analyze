package com.mihoyo.platform.h5log.sdk.db.sqlite;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class CursorUtils {

    public static class EntityTempCache {
        private static final java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Object> cache = new java.util.concurrent.ConcurrentHashMap<>();
        private static long seq = 0;

        private EntityTempCache() {
        }

        public static <T> T get(java.lang.Class<T> cls, java.lang.Object obj) {
            return (T) cache.get(cls.getName() + "#" + obj);
        }

        public static <T> void put(java.lang.Class<T> cls, java.lang.Object obj, java.lang.Object obj2) {
            cache.put(cls.getName() + "#" + obj, obj2);
        }

        public static void setSeq(long j) {
            if (seq != j) {
                cache.clear();
                seq = j;
            }
        }
    }

    public static class FindCacheSequence {
        private static long seq;
        private static final java.lang.String FOREIGN_LAZY_LOADER_CLASS_NAME = com.mihoyo.platform.h5log.sdk.db.sqlite.ForeignLazyLoader.class.getName();
        private static final java.lang.String FINDER_LAZY_LOADER_CLASS_NAME = com.mihoyo.platform.h5log.sdk.db.sqlite.FinderLazyLoader.class.getName();

        private FindCacheSequence() {
        }

        public static long getSeq() {
            java.lang.String className = java.lang.Thread.currentThread().getStackTrace()[4].getClassName();
            if (!className.equals(FOREIGN_LAZY_LOADER_CLASS_NAME) && !className.equals(FINDER_LAZY_LOADER_CLASS_NAME)) {
                seq++;
            }
            return seq;
        }
    }

    public static com.mihoyo.platform.h5log.sdk.db.table.DbModel getDbModel(android.database.Cursor cursor) {
        if (cursor == null) {
            return null;
        }
        com.mihoyo.platform.h5log.sdk.db.table.DbModel dbModel = new com.mihoyo.platform.h5log.sdk.db.table.DbModel();
        int columnCount = cursor.getColumnCount();
        for (int i = 0; i < columnCount; i++) {
            dbModel.add(cursor.getColumnName(i), cursor.getString(i));
        }
        return dbModel;
    }

    public static <T> T getEntity(com.mihoyo.platform.h5log.sdk.db.DbUtils dbUtils, android.database.Cursor cursor, java.lang.Class<T> cls, long j) {
        if (dbUtils != null && cursor != null) {
            com.mihoyo.platform.h5log.sdk.db.sqlite.CursorUtils.EntityTempCache.setSeq(j);
            try {
                com.mihoyo.platform.h5log.sdk.db.table.Table table = com.mihoyo.platform.h5log.sdk.db.table.Table.get(dbUtils, cls);
                com.mihoyo.platform.h5log.sdk.db.table.Id id = table.id;
                java.lang.String columnName = id.getColumnName();
                int index = id.getIndex();
                if (index < 0) {
                    index = cursor.getColumnIndex(columnName);
                }
                java.lang.Object fieldValue = id.getColumnConverter().getFieldValue(cursor, index);
                T t = (T) com.mihoyo.platform.h5log.sdk.db.sqlite.CursorUtils.EntityTempCache.get(cls, fieldValue);
                if (t != null) {
                    return t;
                }
                T tNewInstance = cls.newInstance();
                id.setValue2Entity(tNewInstance, cursor, index);
                com.mihoyo.platform.h5log.sdk.db.sqlite.CursorUtils.EntityTempCache.put(cls, fieldValue, tNewInstance);
                int columnCount = cursor.getColumnCount();
                for (int i = 0; i < columnCount; i++) {
                    com.mihoyo.platform.h5log.sdk.db.table.Column column = table.columnMap.get(cursor.getColumnName(i));
                    if (column != null) {
                        column.setValue2Entity(tNewInstance, cursor, i);
                    }
                }
                java.util.Iterator<com.mihoyo.platform.h5log.sdk.db.table.Finder> it = table.finderMap.values().iterator();
                while (it.hasNext()) {
                    it.next().setValue2Entity(tNewInstance, null, 0);
                }
                return tNewInstance;
            } catch (java.lang.Throwable th) {
                th.printStackTrace();
            }
        }
        return null;
    }
}
