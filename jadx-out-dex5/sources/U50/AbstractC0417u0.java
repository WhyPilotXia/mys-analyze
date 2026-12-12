package U50;

/* renamed from: U50.u0, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class AbstractC0417u0 {
    public static final byte[] e = {-1, 116, 79, 99};
    public final java.security.DigestOutputStream a;
    public final byte[] b;
    public java.util.List<? extends org.eclipse.jgit.transport.C1320c0> c;
    public byte[] d;

    public AbstractC0417u0(java.io.OutputStream outputStream) {
        this.a = new java.security.DigestOutputStream(outputStream instanceof java.io.BufferedOutputStream ? outputStream : new java.io.BufferedOutputStream(outputStream), e60.C0805v.f());
        this.b = new byte[24];
    }

    public static U50.AbstractC0417u0 a(java.io.OutputStream outputStream, java.util.List<? extends org.eclipse.jgit.transport.C1320c0> list) {
        return b(outputStream, c(list));
    }

    public static U50.AbstractC0417u0 b(java.io.OutputStream outputStream, int i) {
        if (i == 1) {
            return new U50.C0419v0(outputStream);
        }
        if (i == 2) {
            return new U50.C0421w0(outputStream);
        }
        throw new java.lang.IllegalArgumentException(java.text.MessageFormat.format(P50.a.d().qd, java.lang.Integer.valueOf(i)));
    }

    public static int c(java.util.List<? extends org.eclipse.jgit.transport.C1320c0> list) {
        java.util.Iterator<? extends org.eclipse.jgit.transport.C1320c0> it = list.iterator();
        while (it.hasNext()) {
            if (!U50.C0419v0.i(it.next())) {
                return 2;
            }
        }
        return 1;
    }

    public void d(java.util.List<? extends org.eclipse.jgit.transport.C1320c0> list, byte[] bArr) throws java.io.IOException {
        this.c = list;
        this.d = bArr;
        g();
        this.a.flush();
    }

    public void e() throws java.io.IOException {
        this.a.write(this.d);
        this.a.on(false);
        java.security.DigestOutputStream digestOutputStream = this.a;
        digestOutputStream.write(digestOutputStream.getMessageDigest().digest());
    }

    public void f() throws java.io.IOException {
        int i;
        int[] iArr = new int[256];
        java.util.Iterator<? extends org.eclipse.jgit.transport.C1320c0> it = this.c.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            int iB = it.next().B() & 255;
            iArr[iB] = iArr[iB] + 1;
        }
        for (i = 1; i < 256; i++) {
            iArr[i] = iArr[i] + iArr[i - 1];
        }
        for (int i2 = 0; i2 < 256; i2++) {
            v60.I.k(this.b, 0, iArr[i2]);
            this.a.write(this.b, 0, 4);
        }
    }

    public abstract void g() throws java.io.IOException;

    public void h(int i) throws java.io.IOException {
        this.a.write(e);
        v60.I.k(this.b, 0, i);
        this.a.write(this.b, 0, 4);
    }
}
