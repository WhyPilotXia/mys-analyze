package com.mihoyo.platform.account.sdk.utils;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class ReflectionUtils {
    public static java.lang.Class<?> getClass(java.lang.String str) throws java.lang.ClassNotFoundException {
        return java.lang.Class.forName(str);
    }

    public static java.lang.reflect.Field getDeclaredField(java.lang.Object obj, java.lang.String str) {
        for (java.lang.Class<?> superclass = obj.getClass(); superclass != java.lang.Object.class; superclass = superclass.getSuperclass()) {
            try {
                return superclass.getDeclaredField(str);
            } catch (java.lang.NoSuchFieldException unused) {
            }
        }
        return null;
    }

    public static java.lang.reflect.Method getDeclaredMethod(java.lang.Object obj, java.lang.String str, java.lang.Class<?>[] clsArr) {
        for (java.lang.Class<?> superclass = obj.getClass(); superclass != java.lang.Object.class; superclass = superclass.getSuperclass()) {
            try {
                return superclass.getDeclaredMethod(str, clsArr);
            } catch (java.lang.NoSuchMethodException unused) {
            }
        }
        return null;
    }

    public static java.lang.Object getFieldValue(java.lang.Object obj, java.lang.String str) throws java.lang.SecurityException {
        java.lang.reflect.Field declaredField = getDeclaredField(obj, str);
        if (declaredField != null) {
            makeAccessible(declaredField);
            try {
                return declaredField.get(obj);
            } catch (java.lang.IllegalAccessException e) {
                e.printStackTrace();
                return null;
            }
        }
        throw new java.lang.IllegalArgumentException("Could not find field [" + str + "] on target [" + obj + "]");
    }

    public static java.lang.Object getStaticFieldValue(java.lang.String str, java.lang.String str2) throws java.lang.IllegalAccessException, java.lang.NoSuchFieldException, java.lang.SecurityException, java.lang.ClassNotFoundException {
        java.lang.reflect.Field declaredField = java.lang.Class.forName(str).getDeclaredField(str2);
        declaredField.setAccessible(true);
        return declaredField.get(null);
    }

    public static java.lang.Class getSuperClassGenricType(java.lang.Class cls, int i) {
        java.lang.reflect.Type genericSuperclass = cls.getGenericSuperclass();
        if (!(genericSuperclass instanceof java.lang.reflect.ParameterizedType)) {
            return java.lang.Object.class;
        }
        java.lang.reflect.Type[] actualTypeArguments = ((java.lang.reflect.ParameterizedType) genericSuperclass).getActualTypeArguments();
        if (i >= actualTypeArguments.length || i < 0) {
            return java.lang.Object.class;
        }
        java.lang.reflect.Type type = actualTypeArguments[i];
        return !(type instanceof java.lang.Class) ? java.lang.Object.class : (java.lang.Class) type;
    }

    public static <T> java.lang.Class<T> getSuperGenericType(java.lang.Class cls) {
        return getSuperClassGenricType(cls, 0);
    }

    public static java.lang.Object invokeMethod(java.lang.Object obj, java.lang.String str, java.lang.Class<?>[] clsArr, java.lang.Object[] objArr) throws java.lang.SecurityException, java.lang.reflect.InvocationTargetException {
        java.lang.reflect.Method declaredMethod = getDeclaredMethod(obj, str, clsArr);
        if (declaredMethod != null) {
            declaredMethod.setAccessible(true);
            try {
                return declaredMethod.invoke(obj, objArr);
            } catch (java.lang.IllegalAccessException e) {
                e.printStackTrace();
                return null;
            }
        }
        throw new java.lang.IllegalArgumentException("Could not find method [" + str + "] on target [" + obj + "]");
    }

    public static void makeAccessible(java.lang.reflect.Field field) throws java.lang.SecurityException {
        if (java.lang.reflect.Modifier.isPublic(field.getModifiers())) {
            return;
        }
        field.setAccessible(true);
    }

    public static java.lang.Object newInstance(java.lang.String str) throws java.lang.IllegalAccessException, java.lang.InstantiationException, java.lang.ClassNotFoundException {
        return java.lang.Class.forName(str).newInstance();
    }

    public static java.lang.Object newInstanceInterface(java.lang.ClassLoader classLoader, java.lang.String str, java.lang.reflect.InvocationHandler invocationHandler) throws java.lang.IllegalAccessException, java.lang.InstantiationException, java.lang.ClassNotFoundException {
        return java.lang.reflect.Proxy.newProxyInstance(classLoader, new java.lang.Class[]{java.lang.Class.forName(str)}, invocationHandler);
    }

    public static void setFieldValue(java.lang.Object obj, java.lang.String str, java.lang.Object obj2) throws java.lang.IllegalAccessException, java.lang.SecurityException, java.lang.IllegalArgumentException {
        java.lang.reflect.Field declaredField = getDeclaredField(obj, str);
        if (declaredField != null) {
            makeAccessible(declaredField);
            try {
                declaredField.set(obj, obj2);
                return;
            } catch (java.lang.IllegalAccessException e) {
                e.printStackTrace();
                return;
            }
        }
        throw new java.lang.IllegalArgumentException("Could not find field [" + str + "] on target [" + obj + "]");
    }

    public static java.lang.Object newInstance(java.lang.String str, java.lang.Class<?>[] clsArr, java.lang.Object[] objArr) throws java.lang.IllegalAccessException, java.lang.NoSuchMethodException, java.lang.InstantiationException, java.lang.ClassNotFoundException, java.lang.reflect.InvocationTargetException {
        return java.lang.Class.forName(str).getConstructor(clsArr).newInstance(objArr);
    }
}
