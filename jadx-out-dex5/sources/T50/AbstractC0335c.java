package T50;

/* renamed from: T50.c, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class AbstractC0335c {
    public final T50.C0338f a;
    public final T50.b0 b;
    public final T50.B c;
    public final W50.q d;
    public volatile int e;
    public volatile long f;
    public volatile boolean g;
    public volatile java.lang.Exception h;

    /* renamed from: T50.c$a */
    public static class a implements java.lang.AutoCloseable, T50.C0338f.b {
        public final T50.M a;
        public final T50.B b;
        public final W50.q c;
        public T50.g0 d;

        public a(T50.M m, T50.B b, W50.q qVar) {
            this.a = m;
            this.b = b;
            this.c = qVar;
        }

        @Override // java.lang.AutoCloseable
        public void close() throws java.io.IOException {
            T50.g0 g0Var = this.d;
            if (g0Var != null) {
                g0Var.close();
            }
        }

        @Override // T50.C0338f.b
        public T50.g0 get() throws java.io.IOException {
            if (this.d == null) {
                this.d = this.a.d.B(this.b, this.c);
            }
            return this.d;
        }
    }

    public AbstractC0335c(T50.C0338f c0338f, T50.B b, W50.q qVar) {
        this.a = c0338f;
        this.b = b.u(qVar);
        this.c = b;
        this.d = qVar;
    }

    public static long c(long j) {
        return (java.lang.System.nanoTime() - j) / 1000;
    }

    public static int g(T50.g0 g0Var, java.nio.ByteBuffer byteBuffer) throws java.io.IOException {
        while (g0Var.read(byteBuffer) > 0 && byteBuffer.hasRemaining()) {
        }
        return byteBuffer.position();
    }

    public long a(long j) {
        int iF = this.e;
        if (iF == 0) {
            iF = this.a.f();
        }
        long j2 = iF;
        return (j / j2) * j2;
    }

    public int b(T50.g0 g0Var) {
        int iF = this.e;
        if (iF == 0) {
            int iV1 = g0Var.v1();
            if (iV1 <= 0) {
                iV1 = this.a.f();
            } else {
                if (iV1 < this.a.f()) {
                    iF = (this.a.f() / iV1) * iV1;
                }
                this.e = iF;
            }
            iF = iV1;
            this.e = iF;
        }
        return iF;
    }

    public java.lang.String d() {
        return this.c.j(this.d);
    }

    public T50.C0337e e(long j, T50.M m) throws java.io.IOException {
        try {
            T50.AbstractC0335c.a aVar = new T50.AbstractC0335c.a(m, this.c, this.d);
            try {
                return this.a.n(this, j, m, aVar);
            } finally {
                aVar.close();
            }
        } finally {
        }
    }

    public boolean f() {
        return this.g;
    }

    public T50.C0337e h(long j, T50.M m, T50.g0 g0Var) throws java.io.IOException {
        if (this.g) {
            throw new H50.D(d(), this.h);
        }
        m.e.g++;
        long jNanoTime = java.lang.System.nanoTime();
        try {
            int iB = b(g0Var);
            long j2 = iB;
            long j3 = (j / j2) * j2;
            long size = this.f;
            if (size < 0) {
                size = g0Var.size();
                if (0 <= size) {
                    this.f = size;
                }
            }
            if (0 <= size && size < j2 + j3) {
                iB = (int) (size - j3);
            }
            if (iB <= 0) {
                throw new java.io.EOFException(java.text.MessageFormat.format(T50.c0.d().d, java.lang.Long.valueOf(j3), d(), 0L, 0L));
            }
            byte[] bArr = new byte[iB];
            g0Var.position(j3);
            int iG = g(g0Var, java.nio.ByteBuffer.wrap(bArr, 0, iB));
            long j4 = size;
            m.e.h += iG;
            if (iG != iB) {
                if (0 <= size) {
                    throw new java.io.EOFException(java.text.MessageFormat.format(T50.c0.d().d, java.lang.Long.valueOf(j3), d(), java.lang.Integer.valueOf(iB), java.lang.Integer.valueOf(iG)));
                }
                byte[] bArr2 = new byte[iG];
                java.lang.System.arraycopy(bArr, 0, bArr2, 0, iG);
                bArr = bArr2;
            } else if (j4 < 0) {
                this.f = g0Var.size();
            }
            T50.C0337e c0337e = new T50.C0337e(this.b, j3, bArr);
            m.e.i += c(jNanoTime);
            return c0337e;
        } catch (java.lang.Throwable th) {
            m.e.i += c(jNanoTime);
            throw th;
        }
    }

    public void i(int i) {
        this.e = i;
    }

    public void j() {
        this.g = true;
    }
}
