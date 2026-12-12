package B50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class Q extends B50.t0<B50.Q, java.lang.Iterable<org.eclipse.jgit.transport.L0>> {
    public java.lang.String f;
    public final java.util.List<org.eclipse.jgit.transport.V0> g;
    public final java.util.Map<java.lang.String, org.eclipse.jgit.transport.U0> h;
    public e60.Y i;
    public java.lang.String j;
    public boolean k;
    public boolean l;
    public boolean m;
    public boolean n;
    public java.io.OutputStream o;
    public java.util.List<java.lang.String> p;

    public Q(e60.n0 n0Var) {
        super(n0Var);
        this.f = e60.C0805v.j0;
        this.i = e60.J.b;
        this.j = "git-receive-pack";
        this.n = false;
        this.g = new java.util.ArrayList(3);
        this.h = new java.util.HashMap();
    }

    public B50.Q A(boolean z) {
        a();
        this.m = z;
        return this;
    }

    public B50.Q B(java.io.OutputStream outputStream) {
        this.o = outputStream;
        return this;
    }

    public B50.Q C(e60.Y y) {
        a();
        if (y == null) {
            y = e60.J.b;
        }
        this.i = y;
        return this;
    }

    public B50.Q D() {
        this.g.add(org.eclipse.jgit.transport.AbstractC1365r1.y);
        return this;
    }

    public B50.Q E(java.util.List<java.lang.String> list) {
        this.p = list;
        return this;
    }

    public B50.Q F() {
        this.g.add(org.eclipse.jgit.transport.AbstractC1365r1.x);
        return this;
    }

    public B50.Q G(java.lang.String str) {
        a();
        this.j = str;
        return this;
    }

    public B50.Q H(java.util.List<org.eclipse.jgit.transport.U0> list) {
        a();
        this.h.clear();
        for (org.eclipse.jgit.transport.U0 u0 : list) {
            this.h.put(u0.b(), u0);
        }
        return this;
    }

    public B50.Q I(org.eclipse.jgit.transport.U0... u0Arr) {
        return H(java.util.Arrays.asList(u0Arr));
    }

    public B50.Q J(java.util.List<org.eclipse.jgit.transport.V0> list) {
        a();
        this.g.clear();
        this.g.addAll(list);
        return this;
    }

    public B50.Q K(org.eclipse.jgit.transport.V0... v0Arr) {
        a();
        this.g.clear();
        java.util.Collections.addAll(this.g, v0Arr);
        return this;
    }

    public B50.Q L(java.lang.String str) {
        a();
        this.f = str;
        return this;
    }

    public B50.Q M(boolean z) {
        a();
        this.n = z;
        return this;
    }

    public B50.Q k(e60.InterfaceC0783b0 interfaceC0783b0) {
        this.g.add(new org.eclipse.jgit.transport.V0(interfaceC0783b0.g().getName()));
        return this;
    }

    public B50.Q l(java.lang.String str) {
        if (str.indexOf(58) >= 0) {
            this.g.add(new org.eclipse.jgit.transport.V0(str));
        } else {
            try {
                e60.InterfaceC0783b0 interfaceC0783b0J = this.a.j(str);
                if (interfaceC0783b0J != null) {
                    k(interfaceC0783b0J);
                }
            } catch (java.io.IOException e) {
                throw new C50.p(P50.a.d().d4, e);
            }
        }
        return this;
    }

    @Override // B50.C, java.util.concurrent.Callable
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public java.lang.Iterable<org.eclipse.jgit.transport.L0> call() throws C50.AbstractC0228i {
        e60.InterfaceC0783b0 interfaceC0783b0G;
        a();
        java.util.ArrayList arrayList = new java.util.ArrayList(3);
        try {
            if (this.g.isEmpty()) {
                this.g.addAll(new org.eclipse.jgit.transport.W0(this.a.z(), s()).g());
            }
            if (this.g.isEmpty() && (interfaceC0783b0G = this.a.g("HEAD")) != null && interfaceC0783b0G.i()) {
                this.g.add(new org.eclipse.jgit.transport.V0(interfaceC0783b0G.g().getName()));
            }
            if (this.m) {
                for (int i = 0; i < this.g.size(); i++) {
                    java.util.List<org.eclipse.jgit.transport.V0> list = this.g;
                    list.set(i, list.get(i).v(true));
                }
            }
            java.util.Iterator<org.eclipse.jgit.transport.AbstractC1365r1> it = org.eclipse.jgit.transport.AbstractC1365r1.m1(this.a, this.f, org.eclipse.jgit.transport.AbstractC1365r1.a.PUSH).iterator();
            while (it.hasNext()) {
                org.eclipse.jgit.transport.AbstractC1365r1 next = it.next();
                next.C2(this.n);
                next.A2(this.l);
                java.lang.String str = this.j;
                if (str != null) {
                    next.x2(str);
                }
                next.i2(this.k);
                next.B2(this.p);
                f(next);
                try {
                    try {
                        try {
                            try {
                                arrayList.add(next.H1(this.i, next.r(this.g, this.h), this.o));
                            } catch (H50.T e) {
                                throw new C50.E(e.getMessage(), e);
                            }
                        } catch (H50.N e2) {
                            throw new C50.C(e2.getMessage(), e2);
                        }
                    } catch (H50.O e3) {
                        throw new C50.D(e3.getMessage(), e3);
                    }
                } finally {
                    next.close();
                }
            }
            return arrayList;
        } catch (H50.B e4) {
            throw new C50.p(P50.a.d().d4, e4);
        } catch (H50.T e5) {
            throw new C50.E(e5.getMessage(), e5);
        } catch (java.io.IOException e6) {
            throw new C50.p(P50.a.d().d4, e6);
        } catch (java.net.URISyntaxException e7) {
            throw new C50.n(java.text.MessageFormat.format(P50.a.d().p6, this.f), e7);
        }
    }

    public e60.Y n() {
        return this.i;
    }

    public java.util.List<java.lang.String> o() {
        return this.p;
    }

    public java.lang.String p() {
        return this.j;
    }

    public java.util.List<org.eclipse.jgit.transport.U0> q() {
        return new java.util.ArrayList(this.h.values());
    }

    public java.util.List<org.eclipse.jgit.transport.V0> r() {
        return this.g;
    }

    public java.lang.String s() {
        return this.f;
    }

    public int t() {
        return this.d;
    }

    public boolean u() {
        return this.l;
    }

    public boolean v() {
        return this.k;
    }

    public boolean w() {
        return this.m;
    }

    public boolean x() {
        return this.n;
    }

    public B50.Q y(boolean z) {
        a();
        this.l = z;
        return this;
    }

    public B50.Q z(boolean z) {
        a();
        this.k = z;
        return this;
    }
}
