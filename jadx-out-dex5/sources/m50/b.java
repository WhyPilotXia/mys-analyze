package M50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class b<T> implements java.util.concurrent.Callable<T> {
    public final e60.n0 a;
    public final java.io.PrintStream b;
    public final java.io.PrintStream c;

    public b(e60.n0 n0Var, java.io.PrintStream printStream) {
        this(n0Var, printStream, null);
    }

    public void a() throws C50.C0220a {
        java.io.PrintStream printStream;
        java.io.ByteArrayOutputStream byteArrayOutputStream = new java.io.ByteArrayOutputStream();
        try {
            printStream = new java.io.PrintStream((java.io.OutputStream) new w60.t(byteArrayOutputStream, b()), false, java.nio.charset.StandardCharsets.UTF_8.name());
        } catch (java.io.UnsupportedEncodingException unused) {
            printStream = null;
        }
        java.io.PrintStream printStream2 = printStream;
        e60.n0 n0VarG = g();
        v60.AbstractC1745f abstractC1745fP = n0VarG.P();
        if (abstractC1745fP == null) {
            abstractC1745fP = v60.AbstractC1745f.f;
        }
        v60.K kT = abstractC1745fP.T(n0VarG, c(), f(), e(), printStream2, h());
        if (kT.c()) {
            throw new C50.C0220a(new java.lang.String(byteArrayOutputStream.toByteArray(), java.nio.charset.StandardCharsets.UTF_8), c(), kT.a());
        }
    }

    public java.io.PrintStream b() {
        java.io.PrintStream printStream = this.c;
        return printStream == null ? java.lang.System.err : printStream;
    }

    public abstract java.lang.String c();

    @Override // java.util.concurrent.Callable
    public abstract T call() throws C50.C0220a, java.io.IOException;

    public java.io.PrintStream e() {
        java.io.PrintStream printStream = this.b;
        return printStream == null ? java.lang.System.out : printStream;
    }

    public java.lang.String[] f() {
        return new java.lang.String[0];
    }

    public e60.n0 g() {
        return this.a;
    }

    public java.lang.String h() {
        return null;
    }

    public boolean i() {
        v60.AbstractC1745f abstractC1745fP = g().P();
        if (abstractC1745fP == null) {
            abstractC1745fP = v60.AbstractC1745f.f;
        }
        return abstractC1745fP.q(g(), c()) != null;
    }

    public b(e60.n0 n0Var, java.io.PrintStream printStream, java.io.PrintStream printStream2) {
        this.a = n0Var;
        this.b = printStream;
        this.c = printStream2;
    }
}
