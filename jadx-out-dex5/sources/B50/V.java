package B50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class V extends B50.C<org.eclipse.jgit.transport.W0> {
    public java.lang.String c;
    public org.eclipse.jgit.transport.G1 d;

    public V(e60.n0 n0Var) {
        super(n0Var);
    }

    @Override // B50.C, java.util.concurrent.Callable
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public org.eclipse.jgit.transport.W0 call() throws C50.AbstractC0228i {
        a();
        try {
            e60.u0 u0VarZ = this.a.z();
            org.eclipse.jgit.transport.W0 w0 = new org.eclipse.jgit.transport.W0(u0VarZ, this.c);
            w0.a(new org.eclipse.jgit.transport.V0().v(true).x("refs/heads/*", e60.C0805v.C + this.c + "/*"));
            w0.d(this.d);
            w0.D(u0VarZ);
            u0VarZ.j0();
            return w0;
        } catch (java.io.IOException | java.net.URISyntaxException e) {
            throw new C50.p(e.getMessage(), e);
        }
    }

    public B50.V f(java.lang.String str) {
        this.c = str;
        return this;
    }

    public B50.V g(org.eclipse.jgit.transport.G1 g1) {
        this.d = g1;
        return this;
    }
}
