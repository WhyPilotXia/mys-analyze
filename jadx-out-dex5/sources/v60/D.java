package v60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class D {
    public static v60.D a = new v60.D();

    public static final class a extends java.io.InputStream {
        public java.io.InputStream a;
        public long b;

        public a(java.io.InputStream inputStream, long j) {
            this.a = inputStream;
            this.b = j;
        }

        public long a() {
            return this.b;
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws java.io.IOException {
            this.a.close();
        }

        @Override // java.io.InputStream
        public int read() throws java.io.IOException {
            return this.a.read();
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i, int i2) throws java.io.IOException {
            return this.a.read(bArr, i, i2);
        }

        public a(v60.h0 h0Var) throws java.io.IOException {
            this.a = h0Var.j();
            this.b = h0Var.f();
        }
    }

    public interface b extends java.util.concurrent.Callable<java.lang.Void> {
        v60.D.b d(e60.n0 n0Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v5 */
    public static D50.b c(e60.n0 n0Var, java.lang.String str) throws java.io.IOException {
        D50.b bVarO;
        ?? r0 = 0;
        r0 = 0;
        try {
            t60.C1601g c1601g = new t60.C1601g(n0Var);
            try {
                c1601g.b(new t60.C1598d(n0Var));
                u60.h hVarG = u60.h.g(str);
                c1601g.Q1(hVarG);
                c1601g.f2(false);
                while (true) {
                    if (!c1601g.k1()) {
                        bVarO = null;
                        break;
                    }
                    if (hVarG.i(c1601g)) {
                        bVarO = c1601g.o();
                        break;
                    }
                    if (c1601g.e1()) {
                        c1601g.c();
                    }
                }
                if (bVarO != null) {
                    c1601g.close();
                    return bVarO;
                }
                r0 = P50.a.d().S7;
                throw new java.io.IOException(java.text.MessageFormat.format(r0, str));
            } catch (java.lang.Throwable th) {
                c1601g.close();
                throw th;
            }
        } finally {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v5 */
    public static D50.b d(e60.n0 n0Var, java.lang.String str, m60.F f) throws java.io.IOException {
        D50.b bVarO;
        if (f == null) {
            return c(n0Var, str);
        }
        ?? r0 = 0;
        r0 = 0;
        try {
            t60.C1601g c1601gG = t60.C1601g.g(n0Var, str, f.z1());
            if (c1601gG == null) {
                bVarO = null;
            } else {
                try {
                    bVarO = c1601gG.o();
                } finally {
                }
            }
            if (bVarO == null) {
                r0 = P50.a.d().S7;
                throw new java.io.IOException(java.text.MessageFormat.format(r0, str));
            }
            if (c1601gG != null) {
                c1601gG.close();
            }
            return bVarO;
        } finally {
        }
    }

    public static v60.D f() {
        return a;
    }

    public static void k(v60.D d) {
        a = d;
    }

    public v60.D.a a(e60.n0 n0Var, java.io.InputStream inputStream, long j, D50.a aVar) throws java.io.IOException {
        return new v60.D.a(inputStream, j);
    }

    public e60.U b(e60.n0 n0Var, e60.U u, D50.a aVar) throws java.io.IOException {
        return u;
    }

    @A50.b
    public v60.D.b e() {
        return null;
    }

    @A50.b
    public M50.f g(e60.n0 n0Var, java.io.PrintStream printStream) {
        return null;
    }

    @A50.b
    public M50.f h(e60.n0 n0Var, java.io.PrintStream printStream, java.io.PrintStream printStream2) {
        return g(n0Var, printStream);
    }

    public boolean i() {
        return false;
    }

    public boolean j(e60.n0 n0Var) {
        return false;
    }
}
