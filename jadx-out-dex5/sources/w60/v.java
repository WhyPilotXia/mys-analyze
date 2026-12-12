package w60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class v extends java.io.Writer {
    public final java.io.Writer a;
    public final java.lang.String b = (java.lang.String) java.security.AccessController.doPrivileged(new java.security.PrivilegedAction() { // from class: w60.u
        @Override // java.security.PrivilegedAction
        public final java.lang.Object run() {
            return w60.v.c();
        }
    });

    public v(java.io.Writer writer) {
        this.a = writer;
    }

    public static /* synthetic */ java.lang.String c() {
        return v60.g0.i().m("line.separator");
    }

    public void b(java.lang.String str, java.lang.Object... objArr) throws java.io.IOException {
        g(java.lang.String.format(str, objArr));
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws java.io.IOException {
        this.a.close();
    }

    public void d(char c) throws java.io.IOException {
        g(java.lang.String.valueOf(c));
    }

    public void e(int i) throws java.io.IOException {
        g(java.lang.String.valueOf(i));
    }

    public void f(long j) throws java.io.IOException {
        g(java.lang.String.valueOf(j));
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() throws java.io.IOException {
        this.a.flush();
    }

    public void g(java.lang.Object obj) throws java.io.IOException {
        this.a.write(java.lang.String.valueOf(obj));
    }

    public void j(short s) throws java.io.IOException {
        g(java.lang.String.valueOf((int) s));
    }

    public void o() throws java.io.IOException {
        g(this.b);
    }

    public void r(java.lang.String str) throws java.io.IOException {
        g(java.lang.String.valueOf(str) + this.b);
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i, int i2) throws java.io.IOException {
        this.a.write(cArr, i, i2);
    }
}
