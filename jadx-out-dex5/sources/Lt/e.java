package Lt;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class e {
    public static java.lang.String a = "MiHoYoPaY";
    public static boolean b = true;
    public static boolean c = true;
    public static boolean d = true;
    public static boolean e = true;
    public static boolean f = true;

    public static void a(java.lang.String str) {
        if (b) {
            android.util.Log.d(a, str);
        }
    }

    public static void b(java.lang.String str) {
        if (e) {
            android.util.Log.e(a, str);
        }
    }

    public static void c(java.lang.String str) {
        if (c) {
            android.util.Log.i(a, str);
        }
    }

    public static void d(java.lang.String str) {
        if (f) {
            android.util.Log.v(a, str);
        }
    }

    public static void e(java.lang.String str) {
        if (d) {
            android.util.Log.w(a, str);
        }
    }
}
