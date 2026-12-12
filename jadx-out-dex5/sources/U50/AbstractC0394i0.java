package U50;

/* renamed from: U50.i0, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class AbstractC0394i0 {
    public static final int b = 1;
    public byte[] a;

    public static U50.AbstractC0394i0 l(java.io.File file, U50.AbstractC0411r0 abstractC0411r0, U50.A0 a0) throws java.io.IOException {
        try {
            w60.q qVar = new w60.q(file);
            try {
                try {
                    U50.AbstractC0394i0 abstractC0394i0M = m(qVar, abstractC0411r0, a0);
                    qVar.close();
                    return abstractC0394i0M;
                } catch (java.io.IOException e) {
                    throw new java.io.IOException(java.text.MessageFormat.format(P50.a.d().fd, file.getAbsolutePath()), e);
                }
            } catch (java.lang.Throwable th) {
                qVar.close();
                throw th;
            }
        } finally {
        }
    }

    public static U50.AbstractC0394i0 m(java.io.InputStream inputStream, U50.AbstractC0411r0 abstractC0411r0, U50.A0 a0) throws java.io.IOException {
        return new U50.C0402m0(inputStream, abstractC0411r0, a0);
    }

    public abstract int c(e60.AbstractC0782b abstractC0782b);

    public abstract ee.m d(e60.AbstractC0782b abstractC0782b);

    public abstract int g();

    public abstract e60.M h(int i) throws java.lang.IllegalArgumentException;

    public abstract int i();

    public abstract ee.m k(ee.m mVar, int i);
}
