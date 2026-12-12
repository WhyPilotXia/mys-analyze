package z40;

@java.lang.Deprecated
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class e {
    public static final java.lang.reflect.Method a = a();

    public static java.lang.reflect.Method a() {
        try {
            return java.lang.Throwable.class.getMethod("initCause", java.lang.Throwable.class);
        } catch (java.lang.NoSuchMethodException unused) {
            return null;
        }
    }

    public static void b(java.lang.Throwable th, java.lang.Throwable th2) throws java.lang.IllegalAccessException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        java.lang.reflect.Method method = a;
        if (method != null) {
            try {
                method.invoke(th, th2);
            } catch (java.lang.Exception unused) {
            }
        }
    }
}
