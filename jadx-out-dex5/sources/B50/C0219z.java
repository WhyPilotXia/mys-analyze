package B50;

/* renamed from: B50.z, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0219z extends B50.t0<B50.C0219z, org.eclipse.jgit.transport.F> {
    public java.lang.String f;
    public java.util.List<org.eclipse.jgit.transport.V0> g;
    public e60.Y h;
    public boolean i;
    public java.lang.Boolean j;
    public boolean k;
    public boolean l;
    public org.eclipse.jgit.transport.EnumC1348l1 m;
    public e60.v0.a n;
    public B50.C0219z.a o;
    public boolean p;

    /* renamed from: B50.z$a */
    public interface a {
        void a(java.lang.String str);
    }

    public C0219z(e60.n0 n0Var) {
        super(n0Var);
        this.f = e60.C0805v.j0;
        this.h = e60.J.b;
        this.l = true;
        this.n = null;
        this.g = new java.util.ArrayList(3);
    }

    public B50.C0219z A(boolean z) {
        this.p = z;
        return this;
    }

    public B50.C0219z B(e60.Y y) {
        a();
        if (y == null) {
            y = e60.J.b;
        }
        this.h = y;
        return this;
    }

    public B50.C0219z C(@A50.b e60.v0.a aVar) {
        a();
        this.n = aVar;
        return this;
    }

    public B50.C0219z D(java.util.List<org.eclipse.jgit.transport.V0> list) {
        a();
        this.g.clear();
        this.g.addAll(list);
        return this;
    }

    public B50.C0219z E(java.lang.String... strArr) {
        return D((java.util.List) java.util.Arrays.stream(strArr).map(new java.util.function.Function() { // from class: B50.y
            @Override // java.util.function.Function
            public final java.lang.Object apply(java.lang.Object obj) {
                return new org.eclipse.jgit.transport.V0((java.lang.String) obj);
            }
        }).collect(java.util.stream.Collectors.toList()));
    }

    public B50.C0219z F(org.eclipse.jgit.transport.V0... v0Arr) {
        return D(java.util.Arrays.asList(v0Arr));
    }

    public B50.C0219z G(java.lang.String str) {
        a();
        this.f = str;
        return this;
    }

    public B50.C0219z H(boolean z) {
        a();
        this.j = java.lang.Boolean.valueOf(z);
        return this;
    }

    public B50.C0219z I(org.eclipse.jgit.transport.EnumC1348l1 enumC1348l1) {
        a();
        this.m = enumC1348l1;
        return this;
    }

    public B50.C0219z J(boolean z) {
        a();
        this.l = z;
        return this;
    }

    public final java.util.List<org.eclipse.jgit.transport.V0> k(java.util.List<org.eclipse.jgit.transport.V0> list) {
        if (!u()) {
            return list;
        }
        java.util.ArrayList arrayList = new java.util.ArrayList(3);
        java.util.Iterator<org.eclipse.jgit.transport.V0> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().v(true));
        }
        return arrayList;
    }

    @Override // B50.C, java.util.concurrent.Callable
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public org.eclipse.jgit.transport.F call() throws C50.AbstractC0228i {
        a();
        java.lang.Throwable th = null;
        try {
            org.eclipse.jgit.transport.AbstractC1365r1 abstractC1365r1R0 = org.eclipse.jgit.transport.AbstractC1365r1.R0(this.a, this.f);
            try {
                abstractC1365r1R0.b2(this.i);
                abstractC1365r1R0.D2(v());
                abstractC1365r1R0.i2(this.k);
                org.eclipse.jgit.transport.EnumC1348l1 enumC1348l1 = this.m;
                if (enumC1348l1 != null) {
                    abstractC1365r1R0.E2(enumC1348l1);
                }
                abstractC1365r1R0.k2(this.l);
                f(abstractC1365r1R0);
                org.eclipse.jgit.transport.F f = abstractC1365r1R0.f(this.h, k(this.g));
                if (!this.a.W0()) {
                    m(f);
                }
                abstractC1365r1R0.close();
                return f;
            } catch (java.lang.Throwable th2) {
                if (abstractC1365r1R0 != null) {
                    abstractC1365r1R0.close();
                }
                throw th2;
            }
        } catch (java.lang.Throwable th3) {
            if (0 == 0) {
                throw th3;
            }
            if (null == th3) {
                throw null;
            }
            try {
                th.addSuppressed(th3);
                throw null;
            } catch (H50.B e) {
                throw new C50.p(P50.a.d().Z3, e);
            } catch (H50.C0264z e2) {
                throw new C50.n(java.text.MessageFormat.format(P50.a.d().p6, this.f), e2);
            } catch (H50.T e3) {
                throw new C50.E(e3.getMessage(), e3);
            } catch (java.net.URISyntaxException e4) {
                throw new C50.n(java.text.MessageFormat.format(P50.a.d().p6, this.f), e4);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0070 A[Catch: all -> 0x0069, TryCatch #6 {all -> 0x0069, blocks: (B:22:0x0040, B:24:0x0046, B:27:0x004e, B:29:0x005a, B:36:0x0070, B:38:0x00b0, B:39:0x00b7, B:34:0x006c), top: B:81:0x0040, outer: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00cd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m(org.eclipse.jgit.transport.F f) throws java.lang.Throwable {
        java.lang.Throwable th = null;
        try {
            q60.C1462d c1462d = new q60.C1462d(this.a);
            try {
                m60.O o = new m60.O(this.a);
                try {
                    e60.M mA2 = this.a.A2(e60.C0805v.e);
                    if (mA2 == null) {
                        o.close();
                        c1462d.close();
                        return;
                    }
                    c1462d.c1(o.H2(mA2));
                    while (c1462d.F0()) {
                        try {
                            e60.n0 n0VarV = c1462d.V();
                            if (n0VarV != null) {
                                try {
                                    if (c1462d.z() != null && c1462d.g() != null) {
                                        e60.v0.a aVarO = o(c1462d.getPath());
                                        if (aVarO != e60.v0.a.ON_DEMAND || n0VarV.l0().d(c1462d.Q())) {
                                            if (aVarO == e60.v0.a.YES) {
                                                B50.C0219z c0219zC = new B50.C0219z(n0VarV).B(this.h).I(this.m).y(this.i).H(v()).J(this.l).D(k(this.g)).z(this.k).C(aVarO);
                                                e(c0219zC);
                                                B50.C0219z.a aVar = this.o;
                                                if (aVar != null) {
                                                    aVar.a(c1462d.getPath());
                                                }
                                                f.l(c1462d.getPath(), c0219zC.call());
                                            }
                                        }
                                    } else if (n0VarV != null) {
                                    }
                                    n0VarV.close();
                                } catch (java.lang.Throwable th2) {
                                    th = th2;
                                    n0VarV.close();
                                    throw th;
                                }
                            }
                        } catch (java.lang.Throwable th3) {
                            if (th == null) {
                                throw th3;
                            }
                            if (th != th3) {
                                th.addSuppressed(th3);
                            }
                            throw th;
                        }
                    }
                    o.close();
                    c1462d.close();
                } catch (java.lang.Throwable th4) {
                    o.close();
                    throw th4;
                }
            } catch (java.lang.Throwable th5) {
                if (th == null) {
                    th = th5;
                } else if (th != th5) {
                    th.addSuppressed(th5);
                }
                c1462d.close();
                throw th;
            }
        } catch (java.lang.Throwable th6) {
            if (th == null) {
                throw th6;
            }
            if (th != th6) {
                try {
                    th.addSuppressed(th6);
                } catch (H50.C0246g e) {
                    throw new C50.j(e.getMessage(), e);
                } catch (java.io.IOException e2) {
                    throw new C50.p(e2.getMessage(), e2);
                }
            }
            throw th;
        }
    }

    public e60.Y n() {
        return this.h;
    }

    public final e60.v0.a o(java.lang.String str) {
        e60.v0.a aVar = this.n;
        if (aVar != null) {
            return aVar;
        }
        e60.v0.a aVar2 = (e60.v0.a) this.a.z().r(e60.v0.a.valuesCustom(), e60.C0802s.j, str, e60.C0802s.Q0, null);
        if (aVar2 != null) {
            return aVar2;
        }
        e60.v0.a aVar3 = (e60.v0.a) this.a.z().r(e60.v0.a.valuesCustom(), "fetch", null, e60.C0802s.R0, null);
        return aVar3 != null ? aVar3 : e60.v0.a.ON_DEMAND;
    }

    public java.util.List<org.eclipse.jgit.transport.V0> p() {
        return this.g;
    }

    public java.lang.String q() {
        return this.f;
    }

    public int r() {
        return this.d;
    }

    public boolean s() {
        return this.i;
    }

    public boolean t() {
        return this.k;
    }

    public boolean u() {
        return this.p;
    }

    public boolean v() {
        java.lang.Boolean bool = this.j;
        if (bool != null) {
            return bool.booleanValue();
        }
        e60.u0 u0VarZ = this.a.z();
        return u0VarZ.o("remote", this.f, e60.C0802s.M0, u0VarZ.o("fetch", null, e60.C0802s.M0, false));
    }

    public boolean w() {
        return this.l;
    }

    public B50.C0219z x(B50.C0219z.a aVar) {
        this.o = aVar;
        return this;
    }

    public B50.C0219z y(boolean z) {
        a();
        this.i = z;
        return this;
    }

    public B50.C0219z z(boolean z) {
        a();
        this.k = z;
        return this;
    }
}
