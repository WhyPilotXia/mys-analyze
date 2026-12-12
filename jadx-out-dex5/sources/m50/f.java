package M50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class f extends M50.b<java.lang.String> {
    public static final java.lang.String g = "pre-push";
    public java.lang.String d;
    public java.lang.String e;
    public java.lang.String f;

    public f(e60.n0 n0Var, java.io.PrintStream printStream) {
        super(n0Var, printStream);
    }

    private boolean k() {
        return true;
    }

    @Override // M50.b
    public java.lang.String c() {
        return g;
    }

    @Override // M50.b
    public java.lang.String[] f() {
        if (this.d == null) {
            this.d = this.e;
        }
        return new java.lang.String[]{this.d, this.e};
    }

    @Override // M50.b
    public java.lang.String h() {
        return this.f;
    }

    @Override // M50.b
    public /* bridge */ /* synthetic */ boolean i() {
        return super.i();
    }

    @Override // M50.b, java.util.concurrent.Callable
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public java.lang.String call() throws C50.C0220a, java.io.IOException {
        if (!k()) {
            return "";
        }
        a();
        return "";
    }

    public java.lang.String l() {
        return this.d;
    }

    public void m(java.util.Collection<org.eclipse.jgit.transport.X0> collection) {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        for (org.eclipse.jgit.transport.X0 x0 : collection) {
            sb.append(x0.e());
            sb.append(org.eclipse.jgit.transport.M.c);
            sb.append(x0.c().getName());
            sb.append(org.eclipse.jgit.transport.M.c);
            sb.append(x0.d());
            sb.append(org.eclipse.jgit.transport.M.c);
            e60.M mA = x0.a();
            sb.append(mA == null ? e60.M.P0().getName() : mA.getName());
            sb.append(b60.C0535b.h);
        }
        this.f = sb.toString();
    }

    public void n(java.lang.String str) {
        this.e = str;
    }

    public void o(java.lang.String str) {
        this.d = str;
    }

    public f(e60.n0 n0Var, java.io.PrintStream printStream, java.io.PrintStream printStream2) {
        super(n0Var, printStream, printStream2);
    }
}
