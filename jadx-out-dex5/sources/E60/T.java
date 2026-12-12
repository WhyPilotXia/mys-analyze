package e60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class T implements java.lang.AutoCloseable {
    public final x60.a a = x60.a.i();
    public byte[] b;

    public static abstract class a extends e60.T {

        /* renamed from: e60.T$a$a, reason: collision with other inner class name */
        public class C0125a extends e60.V.c {
            public final /* synthetic */ e60.V d;

            public C0125a(e60.V v) {
                this.d = v;
            }

            @Override // e60.V.c
            public e60.V m0() {
                return this.d;
            }

            @Override // e60.V.c, e60.V
            public e60.T r() {
                return e60.T.a.this;
            }
        }

        public abstract e60.T B();

        @Override // e60.T
        public byte[] a() {
            return B().a();
        }

        @Override // e60.T
        public e60.M c(int i, long j, java.io.InputStream inputStream) throws java.io.IOException {
            return B().c(i, j, inputStream);
        }

        @Override // e60.T, java.lang.AutoCloseable
        public void close() {
            B().close();
        }

        @Override // e60.T
        public e60.M d(int i, byte[] bArr) {
            return B().d(i, bArr);
        }

        @Override // e60.T
        public e60.M e(int i, byte[] bArr, int i2, int i3) {
            return B().e(i, bArr, i2, i3);
        }

        @Override // e60.T
        public e60.M f(e60.A0 a0) {
            return B().f(a0);
        }

        @Override // e60.T
        public void flush() throws java.io.IOException {
            B().flush();
        }

        @Override // e60.T
        public e60.M g(int i, long j, java.io.InputStream inputStream) throws java.io.IOException {
            return B().g(i, j, inputStream);
        }

        @Override // e60.T
        public e60.M j(int i, byte[] bArr) throws java.io.IOException {
            return B().j(i, bArr);
        }

        @Override // e60.T
        public e60.M o(int i, byte[] bArr, int i2, int i3) throws java.io.IOException {
            return B().o(i, bArr, i2, i3);
        }

        @Override // e60.T
        public org.eclipse.jgit.transport.AbstractC1314a0 x(java.io.InputStream inputStream) throws java.io.IOException {
            return B().x(inputStream);
        }

        @Override // e60.T
        public e60.V z() {
            return new e60.T.a.C0125a(B().z());
        }
    }

    public static class b extends e60.T {
        @Override // e60.T, java.lang.AutoCloseable
        public void close() {
        }

        @Override // e60.T
        public void flush() throws java.io.IOException {
        }

        @Override // e60.T
        public e60.M g(int i, long j, java.io.InputStream inputStream) throws java.io.IOException {
            throw new java.lang.UnsupportedOperationException();
        }

        @Override // e60.T
        public org.eclipse.jgit.transport.AbstractC1314a0 x(java.io.InputStream inputStream) throws java.io.IOException {
            throw new java.lang.UnsupportedOperationException();
        }

        @Override // e60.T
        public e60.V z() {
            throw new java.lang.UnsupportedOperationException();
        }
    }

    public byte[] a() {
        byte[] bArr = this.b;
        if (bArr != null) {
            return bArr;
        }
        byte[] bArr2 = new byte[8192];
        this.b = bArr2;
        return bArr2;
    }

    public x60.a b() {
        return this.a.k();
    }

    public e60.M c(int i, long j, java.io.InputStream inputStream) throws java.io.IOException {
        x60.a aVarI = x60.a.i();
        aVarI.s(e60.C0805v.e(i));
        aVarI.r((byte) 32);
        aVarI.s(e60.C0805v.c(j));
        aVarI.r((byte) 0);
        byte[] bArrA = a();
        while (j > 0) {
            int i2 = inputStream.read(bArrA, 0, (int) java.lang.Math.min(j, bArrA.length));
            if (i2 < 0) {
                throw new java.io.EOFException(P50.a.d().Gc);
            }
            aVarI.t(bArrA, 0, i2);
            j -= i2;
        }
        return aVarI.q();
    }

    @Override // java.lang.AutoCloseable
    public abstract void close();

    public e60.M d(int i, byte[] bArr) {
        return e(i, bArr, 0, bArr.length);
    }

    public e60.M e(int i, byte[] bArr, int i2, int i3) {
        x60.a aVarI = x60.a.i();
        aVarI.s(e60.C0805v.e(i));
        aVarI.r((byte) 32);
        aVarI.s(e60.C0805v.c(i3));
        aVarI.r((byte) 0);
        aVarI.t(bArr, i2, i3);
        return aVarI.q();
    }

    public e60.M f(e60.A0 a0) {
        return a0.i(this);
    }

    public abstract void flush() throws java.io.IOException;

    public abstract e60.M g(int i, long j, java.io.InputStream inputStream) throws java.io.IOException;

    public e60.M j(int i, byte[] bArr) throws java.io.IOException {
        return o(i, bArr, 0, bArr.length);
    }

    public e60.M o(int i, byte[] bArr, int i2, int i3) throws java.io.IOException {
        return g(i, i3, new java.io.ByteArrayInputStream(bArr, i2, i3));
    }

    public final e60.M r(e60.C0801q c0801q) throws java.io.IOException {
        return j(1, c0801q.b());
    }

    public final e60.M s(e60.x0 x0Var) throws java.io.IOException {
        return j(4, x0Var.a());
    }

    public final e60.M w(e60.A0 a0) throws java.io.IOException {
        return a0.m(this);
    }

    public abstract org.eclipse.jgit.transport.AbstractC1314a0 x(java.io.InputStream inputStream) throws java.io.IOException;

    public abstract e60.V z();
}
