package B50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class r0 extends B50.t0<B50.r0, java.util.Collection<java.lang.String>> {
    public e60.Y f;
    public final java.util.Collection<java.lang.String> g;
    public h60.AbstractC0997i h;
    public B50.C0207m.a i;
    public B50.C0219z.a j;
    public boolean k;

    public r0(e60.n0 n0Var) {
        super(n0Var);
        this.h = h60.AbstractC0997i.e;
        this.k = false;
        this.g = new java.util.ArrayList();
    }

    public B50.r0 k(java.lang.String str) {
        this.g.add(str);
        return this;
    }

    @Override // B50.C, java.util.concurrent.Callable
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public java.util.Collection<java.lang.String> call() throws java.lang.Throwable {
        java.lang.String strG;
        a();
        java.lang.Throwable th = null;
        try {
            q60.C1462d c1462dB = q60.C1462d.b(this.a);
            try {
                if (!this.g.isEmpty()) {
                    c1462dB.R0(u60.i.c(this.g));
                }
                java.util.ArrayList arrayList = new java.util.ArrayList();
                while (c1462dB.F0()) {
                    if (c1462dB.z() != null && (strG = c1462dB.g()) != null) {
                        try {
                            e60.n0 n0VarM = m(c1462dB, strG);
                            try {
                                m60.O o = new m60.O(n0VarM);
                                try {
                                    m60.F fD2 = o.D2(c1462dB.Q());
                                    java.lang.String strF = c1462dB.f();
                                    if ("merge".equals(strF)) {
                                        B50.L l = new B50.L(n0VarM);
                                        l.i(fD2);
                                        l.p(this.f);
                                        l.r(this.h);
                                        l.call();
                                    } else if ("rebase".equals(strF)) {
                                        B50.S s = new B50.S(n0VarM);
                                        s.W(fD2);
                                        s.S(this.f);
                                        s.T(this.h);
                                        s.call();
                                    } else {
                                        G50.g gVar = new G50.g(n0VarM, n0VarM.g1(), fD2.z1());
                                        gVar.F(true);
                                        gVar.H(this.f);
                                        gVar.d();
                                        e60.i0 i0VarN2 = n0VarM.N2("HEAD", true);
                                        i0VarN2.F(fD2);
                                        i0VarN2.g();
                                        B50.C0207m.a aVar = this.i;
                                        if (aVar != null) {
                                            aVar.b(fD2, c1462dB.getPath());
                                        }
                                    }
                                    o.close();
                                    if (n0VarM != null) {
                                        n0VarM.close();
                                    }
                                    arrayList.add(c1462dB.getPath());
                                } catch (java.lang.Throwable th2) {
                                    th = th2;
                                    o.close();
                                    throw th;
                                }
                            } catch (java.lang.Throwable th3) {
                                if (th == null) {
                                    th = th3;
                                } else if (th != th3) {
                                    th.addSuppressed(th3);
                                }
                                if (n0VarM == null) {
                                    throw th;
                                }
                                n0VarM.close();
                                throw th;
                            }
                        } catch (java.lang.Throwable th4) {
                            if (th == null) {
                                th = th4;
                                throw th;
                            }
                            if (th == th4) {
                                throw th;
                            }
                            th.addSuppressed(th4);
                            throw th;
                        }
                    }
                }
                c1462dB.close();
                return arrayList;
            } catch (java.lang.Throwable th5) {
                if (c1462dB != null) {
                    c1462dB.close();
                }
                throw th5;
            }
        } catch (java.lang.Throwable th6) {
            if (th == null) {
                throw th6;
            }
            if (th == th6) {
                throw th;
            }
            try {
                th.addSuppressed(th6);
                throw th;
            } catch (H50.C0246g e) {
                throw new C50.j(e.getMessage(), e);
            } catch (java.io.IOException e2) {
                throw new C50.p(e2.getMessage(), e2);
            }
        }
    }

    public final e60.n0 m(q60.C1462d c1462d, java.lang.String str) throws C50.AbstractC0228i, java.io.IOException {
        e60.n0 n0VarV = c1462d.V();
        if (n0VarV == null) {
            B50.C0207m.a aVar = this.i;
            if (aVar != null) {
                aVar.c(c1462d.getPath());
            }
            B50.C0207m c0207mW = B50.B.w();
            e(c0207mW);
            c0207mW.P(str);
            c0207mW.F(c1462d.j());
            c0207mW.I(new java.io.File(new java.io.File(this.a.B(), e60.C0805v.x0), c1462d.getPath()));
            e60.Y y = this.f;
            if (y != null) {
                c0207mW.M(y);
            }
            return c0207mW.call().R();
        }
        if (!this.k) {
            return n0VarV;
        }
        B50.C0219z.a aVar2 = this.j;
        if (aVar2 != null) {
            aVar2.a(c1462d.getPath());
        }
        B50.C0219z c0219zP = B50.B.w2(n0VarV).P();
        e60.Y y2 = this.f;
        if (y2 != null) {
            c0219zP.B(y2);
        }
        e(c0219zP);
        c0219zP.call();
        return n0VarV;
    }

    public B50.r0 n(B50.C0207m.a aVar) {
        this.i = aVar;
        return this;
    }

    public B50.r0 o(boolean z) {
        this.k = z;
        return this;
    }

    public B50.r0 p(B50.C0219z.a aVar) {
        this.j = aVar;
        return this;
    }

    public B50.r0 q(e60.Y y) {
        this.f = y;
        return this;
    }

    public B50.r0 r(h60.AbstractC0997i abstractC0997i) {
        this.h = abstractC0997i;
        return this;
    }
}
