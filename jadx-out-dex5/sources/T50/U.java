package T50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class U extends T50.AbstractC0335c {

    public static final class a extends V50.a {
        public final T50.U a;
        public final T50.C0338f b;
        public final T50.M c;
        public T50.g0 d;
        public int e;

        public a(T50.U u, T50.C0338f c0338f, T50.M m) {
            this.a = u;
            this.b = c0338f;
            this.c = m;
        }

        @Override // V50.a
        public void a(long j, long j2) {
            int iD = this.c.c1().d();
            if (iD > 0) {
                this.e = (int) java.lang.Math.min(iD, j2 - j);
            }
        }

        @Override // V50.a, java.lang.AutoCloseable
        public void close() {
            T50.g0 g0Var = this.d;
            if (g0Var != null) {
                try {
                    g0Var.close();
                } catch (java.io.IOException unused) {
                } catch (java.lang.Throwable th) {
                    this.d = null;
                    throw th;
                }
                this.d = null;
            }
        }

        @Override // V50.a
        public java.nio.ByteBuffer e(long j, int i) throws java.io.IOException {
            if (this.d == null && this.e > 0 && j(j)) {
                g().G0(this.e);
            }
            T50.C0337e c0337eN = this.b.n(this.a, j, this.c, new T50.C0338f.b() { // from class: T50.T
                @Override // T50.C0338f.b
                public final T50.g0 get() {
                    return this.a.g();
                }
            });
            if (c0337eN.b == j && c0337eN.g() >= i) {
                return c0337eN.i(i);
            }
            byte[] bArr = new byte[i];
            java.nio.ByteBuffer byteBufferWrap = java.nio.ByteBuffer.wrap(bArr);
            byteBufferWrap.position(this.c.w0(this.a, j, bArr, 0, i));
            return byteBufferWrap;
        }

        public final boolean j(long j) {
            T50.C0338f c0338f = this.b;
            T50.U u = this.a;
            return c0338f.e(u.b, u.a(j)) == null;
        }

        /* renamed from: o, reason: merged with bridge method [inline-methods] */
        public final T50.g0 g() throws java.io.IOException {
            if (this.d == null) {
                T50.AbstractC0348p abstractC0348p = this.c.d;
                T50.U u = this.a;
                this.d = abstractC0348p.B(u.c, u.d);
            }
            return this.d;
        }

        @Override // V50.a
        public long size() throws java.io.IOException {
            long j = this.a.f;
            if (j >= 0) {
                return j;
            }
            long size = g().size();
            this.a.f = size;
            return size;
        }
    }

    public U(T50.B b) {
        this(T50.C0338f.l(), b);
    }

    public T50.B k() {
        return this.c;
    }

    public X50.u l(T50.M m) throws java.io.IOException {
        return new X50.u(new T50.U.a(this, this.a, m));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public U(T50.C0338f c0338f, T50.B b) {
        W50.q qVar = W50.q.h;
        super(c0338f, b, qVar);
        int iG = b.g(qVar);
        if (iG > 0) {
            i(iG);
        }
        long jK = b.k(qVar);
        this.f = jK <= 0 ? -1L : jK;
    }
}
