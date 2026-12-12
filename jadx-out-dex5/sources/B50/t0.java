package B50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class t0<C extends B50.C, T> extends B50.C<T> {
    public org.eclipse.jgit.transport.AbstractC1369t c;
    public int d;
    public B50.u0 e;

    public t0(e60.n0 n0Var) {
        super(n0Var);
        h(org.eclipse.jgit.transport.AbstractC1369t.c());
    }

    public C e(B50.t0 t0Var) {
        t0Var.h(this.c);
        t0Var.i(this.d);
        t0Var.j(this.e);
        return (C) g();
    }

    public C f(org.eclipse.jgit.transport.AbstractC1365r1 abstractC1365r1) {
        org.eclipse.jgit.transport.AbstractC1369t abstractC1369t = this.c;
        if (abstractC1369t != null) {
            abstractC1365r1.f2(abstractC1369t);
        }
        abstractC1365r1.F2(this.d);
        B50.u0 u0Var = this.e;
        if (u0Var != null) {
            u0Var.a(abstractC1365r1);
        }
        return (C) g();
    }

    public final C g() {
        return this;
    }

    public C h(org.eclipse.jgit.transport.AbstractC1369t abstractC1369t) {
        this.c = abstractC1369t;
        return (C) g();
    }

    public C i(int i) {
        this.d = i;
        return (C) g();
    }

    public C j(B50.u0 u0Var) {
        this.e = u0Var;
        return (C) g();
    }
}
