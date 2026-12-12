package B50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class O extends B50.t0<B50.O, B50.P> {
    public static final java.lang.String n = ".";
    public e60.Y f;
    public e60.C0798n.a g;
    public java.lang.String h;
    public java.lang.String i;
    public h60.AbstractC0997i j;
    public org.eclipse.jgit.transport.EnumC1348l1 k;
    public B50.L.a l;
    public e60.v0.a m;

    public O(e60.n0 n0Var) {
        super(n0Var);
        this.f = e60.J.b;
        this.g = null;
        this.j = h60.AbstractC0997i.e;
        this.m = null;
    }

    public static e60.C0798n.a m(java.lang.String str, e60.r rVar) {
        e60.C0798n.a aVar = (e60.C0798n.a) rVar.r(e60.C0798n.a.valuesCustom(), e60.C0802s.b, str, "rebase", null);
        return aVar == null ? (e60.C0798n.a) rVar.r(e60.C0798n.a.valuesCustom(), e60.C0802s.o, null, "rebase", e60.C0798n.a.NONE) : aVar;
    }

    @Override // B50.C, java.util.concurrent.Callable
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public B50.P call() throws java.lang.Throwable {
        java.lang.String strG;
        org.eclipse.jgit.transport.F fL;
        e60.M mA2;
        B50.P p;
        e60.InterfaceC0783b0 interfaceC0783b0C;
        a();
        this.f.b(P50.a.d().j9, 2);
        e60.u0 u0VarZ = this.a.z();
        try {
            java.lang.String strQ = this.a.Q();
            java.lang.String strSubstring = (strQ == null || !strQ.startsWith(e60.C0805v.B)) ? null : strQ.substring(11);
            if (this.i == null && strSubstring != null) {
                this.i = u0VarZ.G(e60.C0802s.b, strSubstring, "merge");
            }
            if (this.i == null) {
                this.i = strSubstring;
            }
            if (this.i == null) {
                throw new C50.s(P50.a.d().a0);
            }
            if (!this.a.w0().equals(e60.t0.SAFE)) {
                throw new C50.H(java.text.MessageFormat.format(P50.a.d().L0, this.a.w0().name()));
            }
            if (this.h == null && strSubstring != null) {
                this.h = u0VarZ.G(e60.C0802s.b, strSubstring, "remote");
            }
            if (this.h == null) {
                this.h = e60.C0805v.j0;
            }
            if (this.g == null && strSubstring != null) {
                this.g = m(strSubstring, u0VarZ);
            }
            boolean zEquals = this.h.equals(".");
            if (zEquals) {
                strG = P50.a.d().R6;
                fL = null;
            } else {
                strG = u0VarZ.G("remote", this.h, "url");
                if (strG == null) {
                    throw new C50.j(java.text.MessageFormat.format(P50.a.d().o7, "remote." + this.h + ".url"));
                }
                if (this.f.isCancelled()) {
                    throw new C50.C0221b(java.text.MessageFormat.format(P50.a.d().x8, P50.a.d().j9));
                }
                B50.C0219z c0219zC = new B50.C0219z(this.a).G(this.h).B(this.f).I(this.k).C(this.m);
                e(c0219zC);
                fL = c0219zC.call();
            }
            this.f.update(1);
            if (this.f.isCancelled()) {
                throw new C50.C0221b(java.text.MessageFormat.format(P50.a.d().x8, P50.a.d().j9));
            }
            if (zEquals) {
                try {
                    mA2 = this.a.A2(this.i);
                    if (mA2 == null) {
                        throw new C50.z(java.text.MessageFormat.format(P50.a.d().O9, this.i));
                    }
                } catch (java.io.IOException e) {
                    throw new C50.p(P50.a.d().c4, e);
                }
            } else {
                if (fL != null) {
                    interfaceC0783b0C = fL.c(this.i);
                    if (interfaceC0783b0C == null) {
                        interfaceC0783b0C = fL.c(e60.C0805v.B + this.i);
                    }
                } else {
                    interfaceC0783b0C = null;
                }
                if (interfaceC0783b0C == null) {
                    throw new C50.y(java.text.MessageFormat.format(P50.a.d().J2, this.h, this.i));
                }
                mA2 = interfaceC0783b0C.a();
            }
            java.lang.String str = java.text.MessageFormat.format(P50.a.d().yd, e60.n0.I2(this.i), strG);
            if (this.g != e60.C0798n.a.NONE) {
                try {
                    e60.InterfaceC0783b0 interfaceC0783b0G = this.a.g("HEAD");
                    if (interfaceC0783b0G == null) {
                        throw new C50.s(P50.a.d().w1);
                    }
                    if (interfaceC0783b0G.a() == null) {
                        try {
                            m60.O o = new m60.O(this.a);
                            try {
                                m60.F fD2 = o.D2(mA2);
                                e60.n0 n0Var = this.a;
                                G50.g gVar = new G50.g(n0Var, n0Var.g1(), fD2.z1());
                                gVar.F(true);
                                gVar.H(this.f);
                                gVar.d();
                                e60.i0 i0VarM2 = this.a.M2(interfaceC0783b0G.getTarget().getName());
                                i0VarM2.F(mA2);
                                i0VarM2.C(null);
                                i0VarM2.J("initial pull", false);
                                if (i0VarM2.M() != e60.i0.c.NEW) {
                                    throw new C50.s(P50.a.d().w1);
                                }
                                this.f.c();
                                B50.P p2 = new B50.P(fL, this.h, B50.T.h(B50.T.a.FAST_FORWARD, fD2));
                                o.close();
                                return p2;
                            } catch (java.lang.Throwable th) {
                                o.close();
                                throw th;
                            }
                        } finally {
                        }
                    } else {
                        p = new B50.P(fL, this.h, new B50.S(this.a).U(mA2).X(str).S(this.f).Q(B50.S.b.BEGIN).T(this.j).R(this.g == e60.C0798n.a.PRESERVE).call());
                    }
                } catch (C50.s e2) {
                    throw e2;
                } catch (java.io.IOException e3) {
                    throw new C50.p(P50.a.d().c4, e3);
                }
            } else {
                B50.M mCall = new B50.L(this.a).k(str, mA2).r(this.j).p(this.f).m(l()).call();
                this.f.update(1);
                p = new B50.P(fL, this.h, mCall);
            }
            this.f.c();
            return p;
        } catch (java.io.IOException e4) {
            throw new C50.p(P50.a.d().c4, e4);
        }
    }

    public final B50.L.a l() {
        B50.L.a aVar = this.l;
        if (aVar != null) {
            return aVar;
        }
        B50.L.a.EnumC0004a enumC0004a = (B50.L.a.EnumC0004a) this.a.z().r(B50.L.a.EnumC0004a.valuesCustom(), e60.C0802s.o, null, e60.C0802s.C0, null);
        if (enumC0004a != null) {
            return B50.L.a.valueOf(enumC0004a);
        }
        return null;
    }

    public java.lang.String n() {
        return this.h;
    }

    public java.lang.String o() {
        return this.i;
    }

    public B50.O p(@A50.b B50.L.a aVar) {
        a();
        this.l = aVar;
        return this;
    }

    public B50.O q(e60.Y y) {
        if (y == null) {
            y = e60.J.b;
        }
        this.f = y;
        return this;
    }

    public B50.O r(e60.C0798n.a aVar) {
        a();
        this.g = aVar;
        return this;
    }

    public B50.O s(boolean z) {
        a();
        this.g = z ? e60.C0798n.a.REBASE : e60.C0798n.a.NONE;
        return this;
    }

    public B50.O t(@A50.b e60.v0.a aVar) {
        this.m = aVar;
        return this;
    }

    public B50.O u(java.lang.String str) {
        a();
        this.h = str;
        return this;
    }

    public B50.O v(java.lang.String str) {
        a();
        this.i = str;
        return this;
    }

    public B50.O w(h60.AbstractC0997i abstractC0997i) {
        this.j = abstractC0997i;
        return this;
    }

    public B50.O x(org.eclipse.jgit.transport.EnumC1348l1 enumC1348l1) {
        a();
        this.k = enumC1348l1;
        return this;
    }
}
