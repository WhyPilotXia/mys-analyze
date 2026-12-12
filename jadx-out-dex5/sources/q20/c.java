package Q20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class c {
    public static final byte[] a = {40, -75, 47, -3};
    public static final byte[] b = {42, 77, 24};
    public static volatile Q20.c.a c = Q20.c.a.DONT_CACHE;

    public enum a {
        DONT_CACHE,
        CACHED_AVAILABLE,
        CACHED_UNAVAILABLE
    }

    static {
        e(!Y20.w.b());
    }

    public static Q20.c.a a() {
        return c;
    }

    public static boolean b() throws java.lang.ClassNotFoundException {
        try {
            java.lang.Class.forName("com.github.luben.zstd.ZstdInputStream");
            return true;
        } catch (java.lang.Exception | java.lang.NoClassDefFoundError unused) {
            return false;
        }
    }

    public static boolean c() {
        Q20.c.a aVar = c;
        return aVar != Q20.c.a.DONT_CACHE ? aVar == Q20.c.a.CACHED_AVAILABLE : b();
    }

    public static boolean d(byte[] bArr, int i) {
        if (i < a.length) {
            return false;
        }
        int i2 = 0;
        while (true) {
            byte[] bArr2 = a;
            if (i2 >= bArr2.length) {
                return true;
            }
            if (bArr[i2] == bArr2[i2]) {
                i2++;
            } else {
                if (80 != (bArr[0] & 240)) {
                    return false;
                }
                int i3 = 0;
                while (true) {
                    byte[] bArr3 = b;
                    if (i3 >= bArr3.length) {
                        return true;
                    }
                    int i4 = i3 + 1;
                    if (bArr[i4] != bArr3[i3]) {
                        return false;
                    }
                    i3 = i4;
                }
            }
        }
    }

    public static void e(boolean z) {
        if (!z) {
            c = Q20.c.a.DONT_CACHE;
        } else if (c == Q20.c.a.DONT_CACHE) {
            c = b() ? Q20.c.a.CACHED_AVAILABLE : Q20.c.a.CACHED_UNAVAILABLE;
        }
    }
}
