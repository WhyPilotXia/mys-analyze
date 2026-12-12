package B50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class c0 extends B50.C<m60.F> {
    public java.util.List<e60.InterfaceC0783b0> c;
    public java.lang.String d;
    public java.util.List<e60.InterfaceC0783b0> e;
    public B50.M f;
    public java.util.List<java.lang.String> g;
    public h60.AbstractC0997i h;
    public e60.Y i;

    public c0(e60.n0 n0Var) {
        super(n0Var);
        this.c = new java.util.LinkedList();
        this.d = null;
        this.e = new java.util.LinkedList();
        this.h = h60.AbstractC0997i.e;
        this.i = e60.J.b;
    }

    private java.lang.String e(e60.InterfaceC0783b0 interfaceC0783b0) {
        java.lang.String str = this.d;
        return str != null ? str : e60.n0.I2(interfaceC0783b0.getTarget().getName());
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x024f  */
    @Override // B50.C, java.util.concurrent.Callable
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public m60.F call() throws java.lang.Throwable {
        java.lang.Throwable th;
        java.lang.Throwable th2;
        a();
        try {
            m60.O o = new m60.O(this.a);
            try {
                e60.InterfaceC0783b0 interfaceC0783b0G = this.a.g("HEAD");
                if (interfaceC0783b0G == null) {
                    throw new C50.s(P50.a.d().w1);
                }
                m60.F fD2 = o.D2(interfaceC0783b0G.a());
                m60.F fCall = fD2;
                for (e60.InterfaceC0783b0 interfaceC0783b0 : this.c) {
                    e60.M mD = interfaceC0783b0.d();
                    if (mD == null) {
                        mD = interfaceC0783b0.a();
                    }
                    m60.F fD22 = o.D2(mD);
                    if (fD22.u1() != 1) {
                        throw new C50.q(java.text.MessageFormat.format(P50.a.d().e1, fD22.Q(), java.lang.Integer.valueOf(fD22.u1())));
                    }
                    m60.F fT1 = fD22.t1(0);
                    o.E2(fT1);
                    java.lang.String strE = e(interfaceC0783b0G);
                    java.lang.String str = java.lang.String.valueOf(fD22.U0().a(7).l()) + org.eclipse.jgit.transport.M.c + fD22.y1();
                    h60.C1000l c1000l = (h60.C1000l) this.h.e(this.a);
                    c1000l.U(new t60.C1598d(this.a));
                    c1000l.n(fD22.z1());
                    c1000l.S(new java.lang.String[]{"BASE", strE, str});
                    java.lang.String str2 = "Revert \"" + fD22.y1() + q20.g.g;
                    java.lang.String str3 = java.lang.String.valueOf(str2) + "\n\nThis reverts commit " + fD22.U0().getName() + ".\n";
                    if (!c1000l.g(fCall, fT1)) {
                        this.g = c1000l.H();
                        java.util.Map<java.lang.String, h60.C1000l.a> mapA = c1000l.A();
                        if (mapA != null) {
                            this.f = new B50.M(null, c1000l.b(), new e60.M[]{fCall.U0(), fT1.U0()}, B50.M.a.FAILED, this.h, c1000l.D(), mapA, null);
                        } else {
                            this.f = new B50.M(null, c1000l.b(), new e60.M[]{fCall.U0(), fT1.U0()}, B50.M.a.CONFLICTING, this.h, c1000l.D(), mapA, null);
                        }
                        if (!c1000l.y() && !this.g.isEmpty()) {
                            java.lang.String strC = new h60.C0995g().c(str3, c1000l.H());
                            this.a.W2(fD22.U0());
                            this.a.S2(strC);
                        }
                        o.close();
                        return null;
                    }
                    if (!c1000l.E().isEmpty()) {
                        this.a.o(new I50.k(c1000l.E(), null));
                    }
                    if (!e60.AbstractC0782b.C(fCall.z1().U0(), c1000l.e())) {
                        G50.g gVar = new G50.g(this.a, fCall.z1(), this.a.g1(), c1000l.e());
                        gVar.F(true);
                        gVar.H(this.i);
                        gVar.d();
                        try {
                            B50.B b = new B50.B(b());
                            try {
                                fCall = b.x().B(str3).E("revert: " + str2).call();
                                b.close();
                                this.e.add(interfaceC0783b0);
                                fD2 = fCall;
                            } catch (java.lang.Throwable th3) {
                                th2 = th3;
                                try {
                                    b.close();
                                    throw th2;
                                } catch (java.lang.Throwable th4) {
                                    th = th4;
                                    if (th2 == null) {
                                        throw th;
                                    }
                                    if (th2 == th) {
                                        throw th2;
                                    }
                                    th2.addSuppressed(th);
                                    throw th2;
                                }
                            }
                        } catch (java.lang.Throwable th5) {
                            th = th5;
                            th2 = null;
                        }
                    }
                }
                try {
                    o.close();
                    return fD2;
                } catch (java.lang.Throwable th6) {
                    th = th6;
                    th = null;
                    if (th != null) {
                        throw th;
                    }
                    if (th == th) {
                        throw th;
                    }
                    try {
                        th.addSuppressed(th);
                        throw th;
                    } catch (java.io.IOException e) {
                        throw new C50.p(java.text.MessageFormat.format(P50.a.d().f4, e), e);
                    }
                    throw new C50.p(java.text.MessageFormat.format(P50.a.d().f4, e), e);
                }
            } catch (java.lang.Throwable th7) {
                th = th7;
                try {
                    o.close();
                    throw th;
                } catch (java.lang.Throwable th8) {
                    th = th8;
                    if (th != null) {
                    }
                    throw new C50.p(java.text.MessageFormat.format(P50.a.d().f4, e), e);
                }
            }
        } catch (java.lang.Throwable th9) {
            th = th9;
            th = null;
        }
    }

    public B50.M g() {
        return this.f;
    }

    public java.util.List<e60.InterfaceC0783b0> h() {
        return this.e;
    }

    public java.util.List<java.lang.String> i() {
        return this.g;
    }

    public B50.c0 j(e60.AbstractC0782b abstractC0782b) {
        return l(abstractC0782b.getName(), abstractC0782b);
    }

    public B50.c0 k(e60.InterfaceC0783b0 interfaceC0783b0) {
        a();
        this.c.add(interfaceC0783b0);
        return this;
    }

    public B50.c0 l(java.lang.String str, e60.AbstractC0782b abstractC0782b) {
        return k(new e60.O.c(e60.InterfaceC0783b0.a.LOOSE, str, abstractC0782b.e()));
    }

    public B50.c0 m(java.lang.String str) {
        this.d = str;
        return this;
    }

    public B50.c0 n(e60.Y y) {
        if (y == null) {
            y = e60.J.b;
        }
        this.i = y;
        return this;
    }

    public B50.c0 o(h60.AbstractC0997i abstractC0997i) {
        this.h = abstractC0997i;
        return this;
    }
}
