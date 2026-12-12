package O20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class c {
    public static final C20.h a;
    public static final byte[] b = {-3, 55, 122, A20.i.e1, 90, 0};
    public static volatile O20.c.a c;

    public enum a {
        DONT_CACHE,
        CACHED_AVAILABLE,
        CACHED_UNAVAILABLE
    }

    static {
        java.util.HashMap map = new java.util.HashMap();
        map.put(".txz", ".tar");
        map.put(".xz", "");
        map.put("-xz", "");
        a = new C20.h(map, ".xz");
        c = O20.c.a.DONT_CACHE;
        h(!Y20.w.b());
    }

    public static O20.c.a a() {
        return c;
    }

    public static java.lang.String b(java.lang.String str) {
        return a.a(str);
    }

    public static java.lang.String c(java.lang.String str) {
        return a.b(str);
    }

    public static boolean d() {
        try {
            O20.a.g(null, 0);
            return true;
        } catch (java.lang.NoClassDefFoundError unused) {
            return false;
        }
    }

    public static boolean e(java.lang.String str) {
        return a.c(str);
    }

    public static boolean f() {
        O20.c.a aVar = c;
        return aVar != O20.c.a.DONT_CACHE ? aVar == O20.c.a.CACHED_AVAILABLE : d();
    }

    public static boolean g(byte[] bArr, int i) {
        if (i < b.length) {
            return false;
        }
        int i2 = 0;
        while (true) {
            byte[] bArr2 = b;
            if (i2 >= bArr2.length) {
                return true;
            }
            if (bArr[i2] != bArr2[i2]) {
                return false;
            }
            i2++;
        }
    }

    public static void h(boolean z) {
        if (!z) {
            c = O20.c.a.DONT_CACHE;
        } else if (c == O20.c.a.DONT_CACHE) {
            c = d() ? O20.c.a.CACHED_AVAILABLE : O20.c.a.CACHED_UNAVAILABLE;
        }
    }
}
