package D20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class b {
    public static volatile D20.b.a a = D20.b.a.DONT_CACHE;

    public enum a {
        DONT_CACHE,
        CACHED_AVAILABLE,
        CACHED_UNAVAILABLE
    }

    static {
        d(!Y20.w.b());
    }

    public static D20.b.a a() {
        return a;
    }

    public static boolean b() throws java.lang.ClassNotFoundException {
        try {
            java.lang.Class.forName("A40.b");
            return true;
        } catch (java.lang.Exception | java.lang.NoClassDefFoundError unused) {
            return false;
        }
    }

    public static boolean c() {
        D20.b.a aVar = a;
        return aVar != D20.b.a.DONT_CACHE ? aVar == D20.b.a.CACHED_AVAILABLE : b();
    }

    public static void d(boolean z) {
        if (!z) {
            a = D20.b.a.DONT_CACHE;
        } else if (a == D20.b.a.DONT_CACHE) {
            a = b() ? D20.b.a.CACHED_AVAILABLE : D20.b.a.CACHED_UNAVAILABLE;
        }
    }
}
