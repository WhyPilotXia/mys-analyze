package B50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class f0 extends B50.C<e60.M> {
    public static final java.lang.String h = "stash@{0}";
    public java.lang.String c;
    public boolean d;
    public boolean e;
    public boolean f;
    public h60.AbstractC0997i g;

    public f0(e60.n0 n0Var) {
        super(n0Var);
        this.d = true;
        this.e = true;
        this.g = h60.AbstractC0997i.e;
    }

    private void f(G50.j jVar, e60.V v, G50.g.a aVar) {
        try {
            G50.g.f(this.a, jVar, v, true, aVar);
        } catch (java.io.IOException e) {
            throw new C50.p(java.text.MessageFormat.format(P50.a.d().k1, jVar.p()), e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:109:? A[Catch: all -> 0x01d4, SYNTHETIC, TRY_LEAVE, TryCatch #2 {all -> 0x01d4, blocks: (B:76:0x01d8, B:77:0x01db, B:72:0x01d0), top: B:94:0x01d0 }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01d8 A[Catch: all -> 0x01d4, TryCatch #2 {all -> 0x01d4, blocks: (B:76:0x01d8, B:77:0x01db, B:72:0x01d0), top: B:94:0x01d0 }] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01eb  */
    @Override // B50.C, java.util.concurrent.Callable
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public e60.M call() throws java.lang.Throwable {
        java.lang.Throwable th;
        java.lang.Throwable th2;
        e60.M m;
        a();
        if (!this.f && this.a.w0() != e60.t0.SAFE) {
            throw new C50.H(java.text.MessageFormat.format(P50.a.d().ub, this.a.w0()));
        }
        try {
            e60.V vM1 = this.a.m1();
            try {
                m60.O o = new m60.O(vM1);
                try {
                    e60.M mA2 = this.a.A2("HEAD");
                    if (mA2 == null) {
                        throw new C50.s(P50.a.d().tb);
                    }
                    e60.M mG = g();
                    m60.F fD2 = o.D2(mG);
                    if (fD2.u1() < 2 || fD2.u1() > 3) {
                        throw new C50.p(java.text.MessageFormat.format(P50.a.d().vb, mG.Q(), java.lang.Integer.valueOf(fD2.u1())));
                    }
                    e60.M mA22 = this.a.A2("HEAD^{tree}");
                    m60.F fD22 = o.D2(fD2.t1(1));
                    m60.F fT1 = fD2.t1(0);
                    m60.F fD23 = (this.e && fD2.u1() == 3) ? o.D2(fD2.t1(2)) : null;
                    h60.C1000l c1000l = (h60.C1000l) this.g.e(this.a);
                    c1000l.S(new java.lang.String[]{"stashed HEAD", "HEAD", e60.C0805v.A});
                    c1000l.n(fT1);
                    c1000l.U(new t60.C1598d(this.a));
                    boolean zG = c1000l.g(mA2, fD2);
                    java.util.List<java.lang.String> listE = c1000l.E();
                    if (listE.isEmpty()) {
                        m = mG;
                    } else {
                        m = mG;
                        this.a.o(new I50.k(listE, null));
                    }
                    if (!zG) {
                        throw new C50.B(P50.a.d().rb);
                    }
                    G50.g gVar = new G50.g(this.a, mA22, this.a.g1(), c1000l.e());
                    gVar.F(true);
                    gVar.d();
                    if (this.d) {
                        h60.C1000l c1000l2 = (h60.C1000l) this.g.f(this.a, true);
                        c1000l2.S(new java.lang.String[]{"stashed HEAD", "HEAD", "stashed index"});
                        c1000l2.n(fT1);
                        if (!c1000l2.g(mA2, fD22)) {
                            throw new C50.B(P50.a.d().rb);
                        }
                        i(o.H2(c1000l2.e()));
                    }
                    if (fD23 != null) {
                        h60.C1000l c1000l3 = (h60.C1000l) this.g.f(this.a, true);
                        c1000l3.S(new java.lang.String[]{"null", "HEAD", "untracked files"});
                        th = null;
                        c1000l3.n(null);
                        if (!c1000l3.g(mA2, fD23)) {
                            throw new C50.B(P50.a.d().rb);
                        }
                        try {
                            j(o.H2(fD23));
                        } catch (H50.C0243d e) {
                            throw new C50.B(P50.a.d().rb, e);
                        }
                    } else {
                        th = null;
                    }
                    try {
                        o.close();
                        if (vM1 != null) {
                            try {
                                vM1.close();
                            } catch (java.lang.Throwable th3) {
                                th = th3;
                                th2 = th;
                                if (th2 != null) {
                                    throw th;
                                }
                                if (th2 == th) {
                                    throw th2;
                                }
                                try {
                                    th2.addSuppressed(th);
                                    throw th2;
                                } catch (C50.p e2) {
                                    throw e2;
                                } catch (java.io.IOException e3) {
                                    throw new C50.p(P50.a.d().sb, e3);
                                }
                            }
                        }
                        return m;
                    } catch (java.lang.Throwable th4) {
                        th = th4;
                        th2 = th;
                        if (th2 != null) {
                            th2 = th;
                        } else if (th2 != th) {
                            try {
                                th2.addSuppressed(th);
                            } catch (java.lang.Throwable th5) {
                                th = th5;
                                if (th2 != null) {
                                }
                            }
                        }
                        if (vM1 != null) {
                            throw th2;
                        }
                        vM1.close();
                        throw th2;
                    }
                } catch (java.lang.Throwable th6) {
                    th2 = th6;
                    try {
                        o.close();
                        throw th2;
                    } catch (java.lang.Throwable th7) {
                        th = th7;
                        if (th2 != null) {
                        }
                        if (vM1 != null) {
                        }
                    }
                }
            } catch (java.lang.Throwable th8) {
                th = th8;
                th = null;
            }
        } catch (java.lang.Throwable th9) {
            th = th9;
            th = null;
        }
    }

    public final e60.M g() throws H50.J, C50.AbstractC0228i {
        java.lang.String str = this.c;
        if (str == null) {
            str = h;
        }
        try {
            e60.M mA2 = this.a.A2(str);
            if (mA2 != null) {
                return mA2;
            }
            throw new C50.m(java.text.MessageFormat.format(P50.a.d().Bb, str));
        } catch (java.io.IOException e) {
            throw new C50.m(java.text.MessageFormat.format(P50.a.d().Bb, str), e);
        }
    }

    public B50.f0 h(boolean z) {
        this.f = z;
        return this;
    }

    public final void i(m60.N n) throws H50.A, java.io.IOException {
        G50.d dVarG1 = this.a.g1();
        java.lang.Throwable th = null;
        try {
            t60.C1601g c1601g = new t60.C1601g(this.a);
            try {
                G50.f fVarC = dVarG1.c();
                c1601g.a(n);
                c1601g.b(new G50.k(dVarG1));
                c1601g.f2(true);
                while (c1601g.k1()) {
                    t60.AbstractC1595a abstractC1595aV0 = c1601g.v0(0, t60.AbstractC1595a.class);
                    if (abstractC1595aV0 != null) {
                        G50.j jVar = new G50.j(c1601g.p0());
                        jVar.I(abstractC1595aV0.k());
                        jVar.O(abstractC1595aV0.x(), abstractC1595aV0.z());
                        G50.k kVar = (G50.k) c1601g.v0(1, G50.k.class);
                        if (kVar != null && kVar.y(abstractC1595aV0)) {
                            G50.j jVarL = kVar.L();
                            jVar.K(jVarL.l());
                            jVar.L(jVarL.m());
                        }
                        fVarC.k(jVar);
                    }
                }
                fVarC.b();
                c1601g.close();
                dVarG1.O();
            } catch (java.lang.Throwable th2) {
                c1601g.close();
                throw th2;
            }
        } catch (java.lang.Throwable th3) {
            if (0 == 0) {
                throw th3;
            }
            if (null != th3) {
                try {
                    th.addSuppressed(th3);
                } catch (java.lang.Throwable th4) {
                    dVarG1.O();
                    throw th4;
                }
            }
            throw null;
        }
    }

    public final void j(m60.N n) throws java.lang.Throwable {
        java.lang.Throwable th;
        java.util.HashSet hashSet = new java.util.HashSet();
        try {
            t60.C1601g c1601g = new t60.C1601g(this.a);
            try {
                c1601g.a(n);
                c1601g.b(new t60.C1598d(this.a));
                c1601g.f2(true);
                e60.V vA0 = c1601g.a0();
                while (c1601g.k1()) {
                    t60.AbstractC1595a abstractC1595aV0 = c1601g.v0(0, t60.AbstractC1595a.class);
                    if (abstractC1595aV0 != null) {
                        e60.C0807x.d dVarW = c1601g.w(t60.C1601g.a.CHECKOUT_OP);
                        G50.j jVar = new G50.j(c1601g.p0());
                        jVar.I(abstractC1595aV0.k());
                        jVar.O(abstractC1595aV0.x(), abstractC1595aV0.z());
                        t60.C1598d c1598d = (t60.C1598d) c1601g.v0(1, t60.C1598d.class);
                        if (c1598d != null && c1598d.z0(jVar, true, vA0)) {
                            throw new H50.C0243d(jVar.p());
                        }
                        f(jVar, vA0, new G50.g.a(dVarW, null));
                        hashSet.add(jVar.p());
                    }
                }
                c1601g.close();
                if (hashSet.isEmpty()) {
                    return;
                }
                this.a.o(new I50.k(hashSet, null));
            } catch (java.lang.Throwable th2) {
                try {
                    c1601g.close();
                    throw th2;
                } catch (java.lang.Throwable th3) {
                    th = th2;
                    th = th3;
                    if (th == null) {
                        throw th;
                    }
                    if (th != th) {
                        try {
                            th.addSuppressed(th);
                        } catch (java.lang.Throwable th4) {
                            if (!hashSet.isEmpty()) {
                                this.a.o(new I50.k(hashSet, null));
                            }
                            throw th4;
                        }
                    }
                    throw th;
                }
            }
        } catch (java.lang.Throwable th5) {
            th = th5;
            th = null;
        }
    }

    @java.lang.Deprecated
    public void k(boolean z) {
        this.d = z;
    }

    @java.lang.Deprecated
    public void l(boolean z) {
        this.e = z;
    }

    public B50.f0 m(boolean z) {
        this.d = z;
        return this;
    }

    public B50.f0 n(boolean z) {
        this.e = z;
        return this;
    }

    public B50.f0 o(java.lang.String str) {
        this.c = str;
        return this;
    }

    public B50.f0 p(h60.AbstractC0997i abstractC0997i) {
        this.g = abstractC0997i;
        return this;
    }
}
