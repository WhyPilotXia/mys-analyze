package M50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class a extends M50.b<java.lang.String> {
    public static final java.lang.String e = "commit-msg";
    public java.lang.String d;

    public a(e60.n0 n0Var, java.io.PrintStream printStream) {
        super(n0Var, printStream);
    }

    @Override // M50.b
    public java.lang.String c() {
        return e;
    }

    @Override // M50.b
    public java.lang.String[] f() {
        return new java.lang.String[]{l()};
    }

    @Override // M50.b
    public /* bridge */ /* synthetic */ boolean i() {
        return super.i();
    }

    @Override // M50.b, java.util.concurrent.Callable
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public java.lang.String call() throws C50.C0220a, java.io.IOException {
        if (this.d == null) {
            throw new java.lang.IllegalStateException();
        }
        if (k()) {
            g().P2(this.d);
            a();
            this.d = g().Y1();
        }
        return this.d;
    }

    public final boolean k() {
        return (l() == null || this.d == null) ? false : true;
    }

    public final java.lang.String l() {
        java.io.File fileB = g().B();
        if (fileB == null) {
            return null;
        }
        return e60.n0.L2(g().I0(), new java.io.File(fileB, e60.C0805v.I0));
    }

    public M50.a m(java.lang.String str) {
        this.d = str;
        return this;
    }

    public a(e60.n0 n0Var, java.io.PrintStream printStream, java.io.PrintStream printStream2) {
        super(n0Var, printStream, printStream2);
    }
}
