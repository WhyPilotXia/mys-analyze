package K20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class c {
    public static final C20.h a;
    public static final byte[] b = {93, 0, 0};
    public static volatile K20.c.a c;

    public enum a {
        DONT_CACHE,
        CACHED_AVAILABLE,
        CACHED_UNAVAILABLE
    }

    static {
        java.util.HashMap map = new java.util.HashMap();
        map.put(".lzma", "");
        map.put("-lzma", "");
        a = new C20.h(map, ".lzma");
        c = K20.c.a.DONT_CACHE;
        h(!Y20.w.b());
    }

    public static K20.c.a a() {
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
            K20.a.g(null, 0);
            return true;
        } catch (java.lang.NoClassDefFoundError unused) {
            return false;
        }
    }

    public static boolean e(java.lang.String str) {
        return a.c(str);
    }

    public static boolean f() {
        K20.c.a aVar = c;
        return aVar != K20.c.a.DONT_CACHE ? aVar == K20.c.a.CACHED_AVAILABLE : d();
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
            c = K20.c.a.DONT_CACHE;
        } else if (c == K20.c.a.DONT_CACHE) {
            c = d() ? K20.c.a.CACHED_AVAILABLE : K20.c.a.CACHED_UNAVAILABLE;
        }
    }
}
