package com.mihoyo.platform.utilities;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class ClassFieldAESUtils {
    public static <T> T decrypt(android.content.Context context, T t) throws java.lang.Exception {
        if (t == null) {
            return null;
        }
        for (java.lang.reflect.Field field : t.getClass().getDeclaredFields()) {
            if (field.isAnnotationPresent(com.mihoyo.platform.utilities.AESFiled.class)) {
                field.setAccessible(true);
                java.lang.Object obj = field.get(t);
                if (obj instanceof java.lang.String) {
                    field.set(t, com.mihoyo.platform.utilities.AESUtils.decrypt(context, (java.lang.String) obj));
                }
            }
        }
        return t;
    }

    public static <T> T encrypt(android.content.Context context, T t) throws java.lang.Exception {
        if (t == null) {
            return null;
        }
        for (java.lang.reflect.Field field : t.getClass().getDeclaredFields()) {
            if (field.isAnnotationPresent(com.mihoyo.platform.utilities.AESFiled.class)) {
                field.setAccessible(true);
                java.lang.Object obj = field.get(t);
                if (obj instanceof java.lang.String) {
                    field.set(t, com.mihoyo.platform.utilities.AESUtils.encrypt(context, (java.lang.String) obj));
                }
            }
        }
        return t;
    }
}
