package com.mihoyo.platform.h5log.sdk.db.table;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class ColumnUtils {
    private static final java.util.HashSet<java.lang.String> DB_PRIMITIVE_TYPES;

    static {
        java.util.HashSet<java.lang.String> hashSet = new java.util.HashSet<>(14);
        DB_PRIMITIVE_TYPES = hashSet;
        hashSet.add(java.lang.Integer.TYPE.getName());
        hashSet.add(java.lang.Long.TYPE.getName());
        hashSet.add(java.lang.Short.TYPE.getName());
        hashSet.add(java.lang.Byte.TYPE.getName());
        hashSet.add(java.lang.Float.TYPE.getName());
        hashSet.add(java.lang.Double.TYPE.getName());
        hashSet.add(java.lang.Integer.class.getName());
        hashSet.add(java.lang.Long.class.getName());
        hashSet.add(java.lang.Short.class.getName());
        hashSet.add(java.lang.Byte.class.getName());
        hashSet.add(java.lang.Float.class.getName());
        hashSet.add(java.lang.Double.class.getName());
        hashSet.add(java.lang.String.class.getName());
        hashSet.add(byte[].class.getName());
    }

    private ColumnUtils() {
    }

    public static java.lang.Object convert2DbColumnValueIfNeeded(java.lang.Object obj) {
        com.mihoyo.platform.h5log.sdk.db.converter.ColumnConverter columnConverter;
        if (obj == null) {
            return obj;
        }
        java.lang.Class<?> cls = obj.getClass();
        return (isDbPrimitiveType(cls) || (columnConverter = com.mihoyo.platform.h5log.sdk.db.converter.ColumnConverterFactory.getColumnConverter(cls)) == null) ? obj : columnConverter.fieldValue2ColumnValue(obj);
    }

    private static java.lang.reflect.Method getBooleanColumnGetMethod(java.lang.Class<?> cls, java.lang.String str) {
        java.lang.String str2 = "is" + str.substring(0, 1).toUpperCase(java.util.Locale.ROOT) + str.substring(1);
        if (!isStartWithIs(str)) {
            str = str2;
        }
        try {
            return cls.getDeclaredMethod(str, null);
        } catch (java.lang.NoSuchMethodException e) {
            e.printStackTrace();
            return null;
        }
    }

    private static java.lang.reflect.Method getBooleanColumnSetMethod(java.lang.Class<?> cls, java.lang.reflect.Field field) {
        java.lang.String str;
        java.lang.String name = field.getName();
        if (isStartWithIs(field.getName())) {
            str = "set" + name.substring(2, 3).toUpperCase(java.util.Locale.ROOT) + name.substring(3);
        } else {
            str = "set" + name.substring(0, 1).toUpperCase(java.util.Locale.ROOT) + name.substring(1);
        }
        try {
            return cls.getDeclaredMethod(str, field.getType());
        } catch (java.lang.NoSuchMethodException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static java.lang.String getCheck(java.lang.reflect.Field field) {
        com.mihoyo.platform.h5log.sdk.db.annotation.Check check = (com.mihoyo.platform.h5log.sdk.db.annotation.Check) field.getAnnotation(com.mihoyo.platform.h5log.sdk.db.annotation.Check.class);
        if (check != null) {
            return check.value();
        }
        return null;
    }

    public static java.lang.String getColumnDefaultValue(java.lang.reflect.Field field) {
        com.mihoyo.platform.h5log.sdk.db.annotation.Column column = (com.mihoyo.platform.h5log.sdk.db.annotation.Column) field.getAnnotation(com.mihoyo.platform.h5log.sdk.db.annotation.Column.class);
        if (column == null || android.text.TextUtils.isEmpty(column.defaultValue())) {
            return null;
        }
        return column.defaultValue();
    }

    public static java.lang.reflect.Method getColumnGetMethod(java.lang.Class<?> cls, java.lang.reflect.Field field) throws java.lang.NoSuchMethodException, java.lang.SecurityException {
        java.lang.String name = field.getName();
        java.lang.reflect.Method booleanColumnGetMethod = field.getType() == java.lang.Boolean.TYPE ? getBooleanColumnGetMethod(cls, name) : null;
        if (booleanColumnGetMethod == null) {
            try {
                booleanColumnGetMethod = cls.getDeclaredMethod("get" + name.substring(0, 1).toUpperCase(java.util.Locale.ROOT) + name.substring(1), null);
            } catch (java.lang.NoSuchMethodException e) {
                e.printStackTrace();
            }
        }
        return (booleanColumnGetMethod != null || java.lang.Object.class.equals(cls.getSuperclass())) ? booleanColumnGetMethod : getColumnGetMethod(cls.getSuperclass(), field);
    }

    public static java.lang.String getColumnNameByField(java.lang.reflect.Field field) {
        com.mihoyo.platform.h5log.sdk.db.annotation.Column column = (com.mihoyo.platform.h5log.sdk.db.annotation.Column) field.getAnnotation(com.mihoyo.platform.h5log.sdk.db.annotation.Column.class);
        if (column != null && !android.text.TextUtils.isEmpty(column.column())) {
            return column.column();
        }
        com.mihoyo.platform.h5log.sdk.db.annotation.Id id = (com.mihoyo.platform.h5log.sdk.db.annotation.Id) field.getAnnotation(com.mihoyo.platform.h5log.sdk.db.annotation.Id.class);
        if (id != null && !android.text.TextUtils.isEmpty(id.column())) {
            return id.column();
        }
        com.mihoyo.platform.h5log.sdk.db.annotation.Foreign foreign = (com.mihoyo.platform.h5log.sdk.db.annotation.Foreign) field.getAnnotation(com.mihoyo.platform.h5log.sdk.db.annotation.Foreign.class);
        if (foreign != null && !android.text.TextUtils.isEmpty(foreign.column())) {
            return foreign.column();
        }
        if (((com.mihoyo.platform.h5log.sdk.db.annotation.Finder) field.getAnnotation(com.mihoyo.platform.h5log.sdk.db.annotation.Finder.class)) != null) {
            return field.getName();
        }
        return null;
    }

    public static java.lang.reflect.Method getColumnSetMethod(java.lang.Class<?> cls, java.lang.reflect.Field field) throws java.lang.NoSuchMethodException, java.lang.SecurityException {
        java.lang.String name = field.getName();
        java.lang.reflect.Method booleanColumnSetMethod = field.getType() == java.lang.Boolean.TYPE ? getBooleanColumnSetMethod(cls, field) : null;
        if (booleanColumnSetMethod == null) {
            try {
                booleanColumnSetMethod = cls.getDeclaredMethod("set" + name.substring(0, 1).toUpperCase(java.util.Locale.ROOT) + name.substring(1), field.getType());
            } catch (java.lang.NoSuchMethodException e) {
                e.printStackTrace();
            }
        }
        return (booleanColumnSetMethod != null || java.lang.Object.class.equals(cls.getSuperclass())) ? booleanColumnSetMethod : getColumnSetMethod(cls.getSuperclass(), field);
    }

    public static java.lang.Class<?> getFinderTargetEntityType(com.mihoyo.platform.h5log.sdk.db.table.Finder finder) {
        java.lang.Class<?> type = finder.getColumnField().getType();
        return (type.equals(com.mihoyo.platform.h5log.sdk.db.sqlite.FinderLazyLoader.class) || type.equals(java.util.List.class)) ? (java.lang.Class) ((java.lang.reflect.ParameterizedType) finder.getColumnField().getGenericType()).getActualTypeArguments()[0] : type;
    }

    public static java.lang.String getForeignColumnNameByField(java.lang.reflect.Field field) {
        com.mihoyo.platform.h5log.sdk.db.annotation.Foreign foreign = (com.mihoyo.platform.h5log.sdk.db.annotation.Foreign) field.getAnnotation(com.mihoyo.platform.h5log.sdk.db.annotation.Foreign.class);
        return foreign != null ? foreign.foreign() : field.getName();
    }

    public static java.lang.Class<?> getForeignEntityType(com.mihoyo.platform.h5log.sdk.db.table.Foreign foreign) {
        java.lang.Class<?> type = foreign.getColumnField().getType();
        return (type.equals(com.mihoyo.platform.h5log.sdk.db.sqlite.ForeignLazyLoader.class) || type.equals(java.util.List.class)) ? (java.lang.Class) ((java.lang.reflect.ParameterizedType) foreign.getColumnField().getGenericType()).getActualTypeArguments()[0] : type;
    }

    public static boolean isDbPrimitiveType(java.lang.Class<?> cls) {
        return DB_PRIMITIVE_TYPES.contains(cls.getName());
    }

    public static boolean isFinder(java.lang.reflect.Field field) {
        return field.getAnnotation(com.mihoyo.platform.h5log.sdk.db.annotation.Finder.class) != null;
    }

    public static boolean isForeign(java.lang.reflect.Field field) {
        return field.getAnnotation(com.mihoyo.platform.h5log.sdk.db.annotation.Foreign.class) != null;
    }

    public static boolean isNotNull(java.lang.reflect.Field field) {
        return field.getAnnotation(com.mihoyo.platform.h5log.sdk.db.annotation.NotNull.class) != null;
    }

    private static boolean isStartWithIs(java.lang.String str) {
        return str != null && str.startsWith("is");
    }

    public static boolean isTransient(java.lang.reflect.Field field) {
        return field.getAnnotation(com.mihoyo.platform.h5log.sdk.db.annotation.Transient.class) != null;
    }

    public static boolean isUnique(java.lang.reflect.Field field) {
        return field.getAnnotation(com.mihoyo.platform.h5log.sdk.db.annotation.Unique.class) != null;
    }
}
