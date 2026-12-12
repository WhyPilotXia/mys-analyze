package U50;

/* renamed from: U50.r0, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class AbstractC0411r0 implements java.lang.Iterable<U50.AbstractC0411r0.b>, e60.Q {
    public byte[] a;

    /* renamed from: U50.r0$a */
    public abstract class a implements java.util.Iterator<U50.AbstractC0411r0.b> {
        public final U50.AbstractC0411r0.b a = a();
        public long b = 0;

        public a() {
        }

        public abstract U50.AbstractC0411r0.b a();

        @Override // java.util.Iterator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public abstract U50.AbstractC0411r0.b next();

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.b < U50.AbstractC0411r0.this.h();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new java.lang.UnsupportedOperationException();
        }
    }

    /* renamed from: U50.r0$b */
    public static class b {
        public final e60.I a = new e60.I();
        public long b;

        public U50.AbstractC0411r0.b a() {
            U50.AbstractC0411r0.b bVar = new U50.AbstractC0411r0.b();
            b();
            bVar.a.v0(this.a);
            bVar.b = this.b;
            return bVar;
        }

        public void b() {
        }

        public long c() {
            return this.b;
        }

        public java.lang.String d() {
            b();
            return this.a.Q();
        }

        public e60.M e() {
            b();
            return this.a.a0();
        }
    }

    public static boolean q(byte[] bArr) {
        byte[] bArr2 = U50.AbstractC0417u0.e;
        for (int i = 0; i < bArr2.length; i++) {
            if (bArr[i] != bArr2[i]) {
                return false;
            }
        }
        return true;
    }

    public static U50.AbstractC0411r0 r(java.io.File file) throws java.io.IOException {
        java.lang.Throwable th = null;
        try {
            w60.q qVar = new w60.q(file);
            try {
                return t(qVar);
            } finally {
                qVar.close();
            }
        } catch (java.lang.Throwable th2) {
            if (0 == 0) {
                throw th2;
            }
            if (null == th2) {
                throw null;
            }
            try {
                th.addSuppressed(th2);
                throw null;
            } catch (java.io.IOException e) {
                throw new java.io.IOException(java.text.MessageFormat.format(P50.a.d().fd, file.getAbsolutePath()), e);
            }
            throw new java.io.IOException(java.text.MessageFormat.format(P50.a.d().fd, file.getAbsolutePath()), e);
        }
    }

    public static U50.AbstractC0411r0 t(java.io.InputStream inputStream) throws java.io.IOException {
        byte[] bArr = new byte[8];
        v60.A.c(inputStream, bArr, 0, 8);
        if (!q(bArr)) {
            return new U50.C0413s0(inputStream, bArr);
        }
        int iC = v60.I.c(bArr, 4);
        if (iC == 2) {
            return new U50.C0415t0(inputStream);
        }
        throw new H50.X(iC);
    }

    public abstract long c(e60.AbstractC0782b abstractC0782b) throws java.lang.UnsupportedOperationException, H50.C0260v;

    public abstract long d(e60.AbstractC0782b abstractC0782b);

    public byte[] g() {
        return this.a;
    }

    public abstract long h();

    public final e60.M i(int i) {
        if (i >= 0) {
            return k(i);
        }
        return k(((i >>> 1) << 1) | (i & 1));
    }

    @Override // java.lang.Iterable
    public abstract java.util.Iterator<U50.AbstractC0411r0.b> iterator();

    public abstract e60.M k(long j);

    public abstract long l(long j);

    public abstract long m();

    public abstract boolean n();

    @Override // e60.Q
    public boolean o(e60.AbstractC0782b abstractC0782b) {
        return d(abstractC0782b) != -1;
    }

    public boolean p(e60.AbstractC0782b abstractC0782b) {
        return d(abstractC0782b) != -1;
    }

    public abstract void u(java.util.Set<e60.M> set, e60.C0780a c0780a, int i) throws java.io.IOException;
}
