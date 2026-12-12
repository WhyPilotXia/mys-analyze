package U50;

/* renamed from: U50.n0, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0404n0 {
    public final java.security.DigestOutputStream a;
    public final java.io.DataOutput b;

    public C0404n0(java.io.OutputStream outputStream) {
        java.security.DigestOutputStream digestOutputStream = new java.security.DigestOutputStream(outputStream instanceof java.io.BufferedOutputStream ? outputStream : new java.io.BufferedOutputStream(outputStream), e60.C0805v.f());
        this.a = digestOutputStream;
        this.b = new U50.O0(digestOutputStream);
    }

    public void a(U50.C0398k0 c0398k0, byte[] bArr) throws java.io.IOException {
        if (c0398k0 == null || bArr.length != 20) {
            throw new java.lang.IllegalStateException();
        }
        g(c0398k0.z(), c0398k0.g(), bArr);
        e(c0398k0);
        f();
        this.a.flush();
    }

    public final void b(ee.m mVar) throws java.io.IOException {
        mVar.u0(this.b);
    }

    public final void c(U50.C0398k0.c cVar) throws java.io.IOException {
        this.b.writeInt((int) cVar.c());
        this.a.write(cVar.d());
        this.a.write(cVar.b());
        b(cVar.a());
    }

    public final void d(U50.C0398k0 c0398k0) throws java.io.IOException {
        java.util.Iterator<U50.C0398k0.c> it = c0398k0.w().iterator();
        int i = 0;
        while (it.hasNext()) {
            c(it.next());
            i++;
        }
        int iG = c0398k0.g();
        if (iG != i) {
            throw new java.io.IOException(java.text.MessageFormat.format(P50.a.d().t4, java.lang.String.valueOf(iG), java.lang.String.valueOf(i)));
        }
    }

    public final void e(U50.C0398k0 c0398k0) throws java.io.IOException {
        b(c0398k0.v());
        b(c0398k0.B());
        b(c0398k0.u());
        b(c0398k0.A());
        d(c0398k0);
    }

    public final void f() throws java.io.IOException {
        this.a.on(false);
        java.security.DigestOutputStream digestOutputStream = this.a;
        digestOutputStream.write(digestOutputStream.getMessageDigest().digest());
    }

    public final void g(int i, int i2, byte[] bArr) throws java.io.IOException {
        this.a.write(U50.C0402m0.k);
        this.b.writeShort(1);
        this.b.writeShort(i);
        this.b.writeInt(i2);
        this.a.write(bArr);
    }
}
