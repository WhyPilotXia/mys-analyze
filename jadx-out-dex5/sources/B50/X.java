package B50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class X extends B50.C<org.eclipse.jgit.transport.W0> {
    public java.lang.String c;

    public X(e60.n0 n0Var) {
        super(n0Var);
    }

    @Override // B50.C, java.util.concurrent.Callable
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public org.eclipse.jgit.transport.W0 call() throws C50.AbstractC0228i {
        a();
        try {
            e60.u0 u0VarZ = this.a.z();
            org.eclipse.jgit.transport.W0 w0 = new org.eclipse.jgit.transport.W0(u0VarZ, this.c);
            u0VarZ.h0("remote", this.c);
            u0VarZ.j0();
            return w0;
        } catch (java.io.IOException | java.net.URISyntaxException e) {
            throw new C50.p(e.getMessage(), e);
        }
    }

    @java.lang.Deprecated
    public void f(java.lang.String str) {
        this.c = str;
    }

    public B50.X g(java.lang.String str) {
        this.c = str;
        return this;
    }
}
