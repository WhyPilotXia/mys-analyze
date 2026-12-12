package z20;

/* renamed from: z20.i, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1916i extends z20.AbstractC1914g {
    public C1916i() {
        super(java.lang.Number.class);
    }

    @Override // z20.AbstractC1914g
    public java.io.InputStream b(java.lang.String str, java.io.InputStream inputStream, long j, z20.C1913f c1913f, byte[] bArr, int i) throws java.io.IOException {
        return new org.tukaani.xz.DeltaOptions(g(c1913f)).getInputStream(inputStream);
    }

    @Override // z20.AbstractC1914g
    public java.io.OutputStream c(java.io.OutputStream outputStream, java.lang.Object obj) throws java.io.IOException {
        try {
            return new org.tukaani.xz.DeltaOptions(z20.AbstractC1914g.f(obj, 1)).getOutputStream(new org.tukaani.xz.FinishableWrapperOutputStream(outputStream));
        } catch (org.tukaani.xz.UnsupportedOptionsException e) {
            throw new java.io.IOException(e.getMessage());
        }
    }

    @Override // z20.AbstractC1914g
    public byte[] d(java.lang.Object obj) {
        return new byte[]{(byte) (z20.AbstractC1914g.f(obj, 1) - 1)};
    }

    @Override // z20.AbstractC1914g
    public java.lang.Object e(z20.C1913f c1913f, java.io.InputStream inputStream) {
        return java.lang.Integer.valueOf(g(c1913f));
    }

    public final int g(z20.C1913f c1913f) {
        byte[] bArr = c1913f.d;
        if (bArr == null || bArr.length == 0) {
            return 1;
        }
        return (bArr[0] & v60.C1740a.b) + 1;
    }
}
