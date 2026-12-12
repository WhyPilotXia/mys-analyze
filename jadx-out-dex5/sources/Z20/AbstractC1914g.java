package z20;

/* renamed from: z20.g, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class AbstractC1914g {
    public final java.lang.Class<?>[] a;

    public AbstractC1914g(java.lang.Class<?>... clsArr) {
        this.a = clsArr;
    }

    public static int f(java.lang.Object obj, int i) {
        return obj instanceof java.lang.Number ? ((java.lang.Number) obj).intValue() : i;
    }

    public boolean a(java.lang.Object obj) {
        for (java.lang.Class<?> cls : this.a) {
            if (cls.isInstance(obj)) {
                return true;
            }
        }
        return false;
    }

    public abstract java.io.InputStream b(java.lang.String str, java.io.InputStream inputStream, long j, z20.C1913f c1913f, byte[] bArr, int i) throws java.io.IOException;

    public java.io.OutputStream c(java.io.OutputStream outputStream, java.lang.Object obj) throws java.io.IOException {
        throw new java.lang.UnsupportedOperationException("Method doesn't support writing");
    }

    public byte[] d(java.lang.Object obj) throws java.io.IOException {
        return Y20.f.a;
    }

    public java.lang.Object e(z20.C1913f c1913f, java.io.InputStream inputStream) throws java.io.IOException {
        return null;
    }
}
