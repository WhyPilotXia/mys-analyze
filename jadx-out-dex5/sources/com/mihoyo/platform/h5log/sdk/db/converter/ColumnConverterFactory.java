package com.mihoyo.platform.h5log.sdk.db.converter;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class ColumnConverterFactory {
    private static final java.util.concurrent.ConcurrentHashMap<java.lang.String, com.mihoyo.platform.h5log.sdk.db.converter.ColumnConverter> columnType_columnConverter_map;

    static {
        java.util.concurrent.ConcurrentHashMap<java.lang.String, com.mihoyo.platform.h5log.sdk.db.converter.ColumnConverter> concurrentHashMap = new java.util.concurrent.ConcurrentHashMap<>();
        columnType_columnConverter_map = concurrentHashMap;
        com.mihoyo.platform.h5log.sdk.db.converter.BooleanColumnConverter booleanColumnConverter = new com.mihoyo.platform.h5log.sdk.db.converter.BooleanColumnConverter();
        concurrentHashMap.put(java.lang.Boolean.TYPE.getName(), booleanColumnConverter);
        concurrentHashMap.put(java.lang.Boolean.class.getName(), booleanColumnConverter);
        concurrentHashMap.put(byte[].class.getName(), new com.mihoyo.platform.h5log.sdk.db.converter.ByteArrayColumnConverter());
        com.mihoyo.platform.h5log.sdk.db.converter.ByteColumnConverter byteColumnConverter = new com.mihoyo.platform.h5log.sdk.db.converter.ByteColumnConverter();
        concurrentHashMap.put(java.lang.Byte.TYPE.getName(), byteColumnConverter);
        concurrentHashMap.put(java.lang.Byte.class.getName(), byteColumnConverter);
        com.mihoyo.platform.h5log.sdk.db.converter.CharColumnConverter charColumnConverter = new com.mihoyo.platform.h5log.sdk.db.converter.CharColumnConverter();
        concurrentHashMap.put(java.lang.Character.TYPE.getName(), charColumnConverter);
        concurrentHashMap.put(java.lang.Character.class.getName(), charColumnConverter);
        concurrentHashMap.put(java.util.Date.class.getName(), new com.mihoyo.platform.h5log.sdk.db.converter.DateColumnConverter());
        com.mihoyo.platform.h5log.sdk.db.converter.DoubleColumnConverter doubleColumnConverter = new com.mihoyo.platform.h5log.sdk.db.converter.DoubleColumnConverter();
        concurrentHashMap.put(java.lang.Double.TYPE.getName(), doubleColumnConverter);
        concurrentHashMap.put(java.lang.Double.class.getName(), doubleColumnConverter);
        com.mihoyo.platform.h5log.sdk.db.converter.FloatColumnConverter floatColumnConverter = new com.mihoyo.platform.h5log.sdk.db.converter.FloatColumnConverter();
        concurrentHashMap.put(java.lang.Float.TYPE.getName(), floatColumnConverter);
        concurrentHashMap.put(java.lang.Float.class.getName(), floatColumnConverter);
        com.mihoyo.platform.h5log.sdk.db.converter.IntegerColumnConverter integerColumnConverter = new com.mihoyo.platform.h5log.sdk.db.converter.IntegerColumnConverter();
        concurrentHashMap.put(java.lang.Integer.TYPE.getName(), integerColumnConverter);
        concurrentHashMap.put(java.lang.Integer.class.getName(), integerColumnConverter);
        com.mihoyo.platform.h5log.sdk.db.converter.LongColumnConverter longColumnConverter = new com.mihoyo.platform.h5log.sdk.db.converter.LongColumnConverter();
        concurrentHashMap.put(java.lang.Long.TYPE.getName(), longColumnConverter);
        concurrentHashMap.put(java.lang.Long.class.getName(), longColumnConverter);
        com.mihoyo.platform.h5log.sdk.db.converter.ShortColumnConverter shortColumnConverter = new com.mihoyo.platform.h5log.sdk.db.converter.ShortColumnConverter();
        concurrentHashMap.put(java.lang.Short.TYPE.getName(), shortColumnConverter);
        concurrentHashMap.put(java.lang.Short.class.getName(), shortColumnConverter);
        concurrentHashMap.put(java.sql.Date.class.getName(), new com.mihoyo.platform.h5log.sdk.db.converter.SqlDateColumnConverter());
        concurrentHashMap.put(java.lang.String.class.getName(), new com.mihoyo.platform.h5log.sdk.db.converter.StringColumnConverter());
    }

    private ColumnConverterFactory() {
    }

    public static com.mihoyo.platform.h5log.sdk.db.converter.ColumnConverter getColumnConverter(java.lang.Class cls) {
        java.util.concurrent.ConcurrentHashMap<java.lang.String, com.mihoyo.platform.h5log.sdk.db.converter.ColumnConverter> concurrentHashMap = columnType_columnConverter_map;
        if (concurrentHashMap.containsKey(cls.getName())) {
            return concurrentHashMap.get(cls.getName());
        }
        if (!com.mihoyo.platform.h5log.sdk.db.converter.ColumnConverter.class.isAssignableFrom(cls)) {
            return null;
        }
        try {
            com.mihoyo.platform.h5log.sdk.db.converter.ColumnConverter columnConverter = (com.mihoyo.platform.h5log.sdk.db.converter.ColumnConverter) cls.newInstance();
            if (columnConverter != null) {
                concurrentHashMap.put(cls.getName(), columnConverter);
            }
            return columnConverter;
        } catch (java.lang.Throwable unused) {
            return null;
        }
    }

    public static com.mihoyo.platform.h5log.sdk.db.sqlite.ColumnDbType getDbColumnType(java.lang.Class cls) {
        com.mihoyo.platform.h5log.sdk.db.converter.ColumnConverter columnConverter = getColumnConverter(cls);
        return columnConverter != null ? columnConverter.getColumnDbType() : com.mihoyo.platform.h5log.sdk.db.sqlite.ColumnDbType.TEXT;
    }

    public static boolean isSupportColumnConverter(java.lang.Class cls) {
        java.util.concurrent.ConcurrentHashMap<java.lang.String, com.mihoyo.platform.h5log.sdk.db.converter.ColumnConverter> concurrentHashMap = columnType_columnConverter_map;
        if (concurrentHashMap.containsKey(cls.getName())) {
            return true;
        }
        if (com.mihoyo.platform.h5log.sdk.db.converter.ColumnConverter.class.isAssignableFrom(cls)) {
            try {
                com.mihoyo.platform.h5log.sdk.db.converter.ColumnConverter columnConverter = (com.mihoyo.platform.h5log.sdk.db.converter.ColumnConverter) cls.newInstance();
                if (columnConverter != null) {
                    concurrentHashMap.put(cls.getName(), columnConverter);
                }
                if (columnConverter == null) {
                    return true;
                }
            } catch (java.lang.Throwable unused) {
            }
        }
        return false;
    }

    public static void registerColumnConverter(java.lang.Class cls, com.mihoyo.platform.h5log.sdk.db.converter.ColumnConverter columnConverter) {
        columnType_columnConverter_map.put(cls.getName(), columnConverter);
    }
}
