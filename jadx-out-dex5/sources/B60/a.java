package B60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class a {
    public static final java.lang.String a = "a";
    public static android.content.Context b;

    public static android.content.Context a() {
        return b;
    }

    public static boolean b(android.content.Context context, java.lang.String str) {
        if (context == null || android.text.TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            java.lang.System.load((context.getApplicationInfo().dataDir + "/lib") + java.io.File.separator + "lib" + str + ".so");
            return true;
        } catch (java.lang.Throwable th) {
            android.util.Log.i(a, "load  fail! Error: " + th.getMessage());
            return false;
        }
    }

    public static boolean c(java.lang.String str) {
        if (android.text.TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            java.lang.System.loadLibrary(str);
            return true;
        } catch (java.lang.Throwable th) {
            android.util.Log.i(a, "loadLibrary " + str + " fail! Error: " + th.getMessage());
            return false;
        }
    }

    public static void d(android.content.Context context, java.lang.String str) {
        if (c(str) || b(context, str)) {
            return;
        }
        f(context, str);
    }

    public static void e(java.lang.String str) {
        try {
            b = ((android.app.Application) java.lang.Class.forName("android.app.ActivityThread").getMethod("currentApplication", null).invoke(null, null)).getApplicationContext();
        } catch (java.lang.Exception unused) {
        }
        d(b, str);
    }

    public static boolean f(android.content.Context context, java.lang.String str) {
        if (context != null && !android.text.TextUtils.isEmpty(str)) {
            try {
                z60.c.a(context, str);
                return true;
            } catch (java.lang.Throwable unused) {
            }
        }
        return false;
    }
}
