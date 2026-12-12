package B50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class k0 extends B50.C<B50.j0> {
    public t60.AbstractC1603i c;
    public java.util.List<java.lang.String> d;
    public e60.Y e;
    public q60.C1462d.a f;

    public k0(e60.n0 n0Var) {
        super(n0Var);
        this.d = null;
        this.e = null;
        this.f = null;
    }

    public B50.k0 e(java.lang.String str) {
        if (this.d == null) {
            this.d = new java.util.LinkedList();
        }
        this.d.add(str);
        return this;
    }

    @Override // B50.C, java.util.concurrent.Callable
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public B50.j0 call() throws C50.AbstractC0228i, H50.A {
        if (this.c == null) {
            this.c = new t60.C1598d(this.a);
        }
        try {
            e60.C0779G c0779g = new e60.C0779G(this.a, "HEAD", this.c);
            q60.C1462d.a aVar = this.f;
            if (aVar != null) {
                c0779g.w(aVar);
            }
            java.util.List<java.lang.String> list = this.d;
            if (list != null) {
                c0779g.v(u60.i.c(list));
            }
            e60.Y y = this.e;
            if (y == null) {
                c0779g.b();
            } else {
                c0779g.c(y, 0, 0, "");
            }
            return new B50.j0(c0779g);
        } catch (java.io.IOException e) {
            throw new C50.p(e.getMessage(), e);
        }
    }

    public java.util.List<java.lang.String> g() {
        return this.d;
    }

    public B50.k0 h(q60.C1462d.a aVar) {
        this.f = aVar;
        return this;
    }

    public B50.k0 i(e60.Y y) {
        this.e = y;
        return this;
    }

    public B50.k0 j(t60.AbstractC1603i abstractC1603i) {
        this.c = abstractC1603i;
        return this;
    }
}
