package B50;

/* renamed from: B50.i, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0203i extends B50.C<B50.C0204j> {
    public java.lang.String c;
    public java.util.List<e60.InterfaceC0783b0> d;
    public java.lang.String e;
    public h60.AbstractC0997i f;
    public java.lang.Integer g;
    public boolean h;
    public e60.Y i;

    public C0203i(e60.n0 n0Var) {
        super(n0Var);
        this.c = "cherry-pick:";
        this.d = new java.util.LinkedList();
        this.e = null;
        this.f = h60.AbstractC0997i.e;
        this.h = false;
        this.i = e60.J.b;
    }

    public final java.lang.String e(e60.InterfaceC0783b0 interfaceC0783b0) {
        java.lang.String str = this.e;
        return str != null ? str : e60.n0.I2(interfaceC0783b0.getTarget().getName());
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01ce  */
    @Override // B50.C, java.util.concurrent.Callable
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public B50.C0204j call() throws java.lang.Throwable {
        java.lang.Throwable th;
        java.lang.Throwable th2;
        java.util.LinkedList linkedList = new java.util.LinkedList();
        a();
        try {
            try {
                m60.O o = new m60.O(this.a);
                try {
                    e60.InterfaceC0783b0 interfaceC0783b0G = this.a.g("HEAD");
                    if (interfaceC0783b0G == null) {
                        throw new C50.s(P50.a.d().w1);
                    }
                    m60.F fD2 = o.D2(interfaceC0783b0G.a());
                    for (e60.InterfaceC0783b0 interfaceC0783b0 : this.d) {
                        e60.M mD = interfaceC0783b0.d();
                        if (mD == null) {
                            mD = interfaceC0783b0.a();
                        }
                        m60.F fD22 = o.D2(mD);
                        m60.F fG = g(fD22, o);
                        java.lang.String strE = e(interfaceC0783b0G);
                        java.lang.String str = java.lang.String.valueOf(fD22.U0().a(7).l()) + org.eclipse.jgit.transport.M.c + fD22.y1();
                        h60.C1000l c1000l = (h60.C1000l) this.f.e(this.a);
                        c1000l.U(new t60.C1598d(this.a));
                        c1000l.n(fG.z1());
                        c1000l.S(new java.lang.String[]{"BASE", strE, str});
                        if (!c1000l.g(fD2, fD22)) {
                            if (c1000l.y()) {
                                B50.C0204j c0204j = new B50.C0204j(c1000l.A());
                                o.close();
                                return c0204j;
                            }
                            java.lang.String strC = new h60.C0995g().c(fD22.s1(), c1000l.H());
                            if (!this.h) {
                                this.a.O2(fD22.U0());
                            }
                            this.a.S2(strC);
                            this.a.o(new I50.k(c1000l.E(), null));
                            B50.C0204j c0204j2 = B50.C0204j.e;
                            o.close();
                            return c0204j2;
                        }
                        if (!c1000l.E().isEmpty()) {
                            this.a.o(new I50.k(c1000l.E(), null));
                        }
                        if (!e60.AbstractC0782b.C(fD2.z1().U0(), c1000l.e())) {
                            G50.g gVar = new G50.g(this.a, fD2.z1(), this.a.g1(), c1000l.e());
                            gVar.F(true);
                            gVar.H(this.i);
                            gVar.d();
                            if (!this.h) {
                                try {
                                    B50.B b = new B50.B(b());
                                    try {
                                        fD2 = b.x().B(fD22.s1()).E(java.lang.String.valueOf(this.c) + org.eclipse.jgit.transport.M.c + fD22.y1()).r(fD22.k1()).C(true).call();
                                        b.close();
                                    } catch (java.lang.Throwable th3) {
                                        try {
                                            b.close();
                                            throw th3;
                                        } catch (java.lang.Throwable th4) {
                                            th = th4;
                                            th2 = th3;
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
                            linkedList.add(interfaceC0783b0);
                        }
                    }
                    o.close();
                    return new B50.C0204j(fD2, linkedList);
                } catch (java.lang.Throwable th6) {
                    o.close();
                    throw th6;
                }
            } catch (java.lang.Throwable th7) {
                th = th7;
                if (0 != 0) {
                    throw th;
                }
                if (null == th) {
                    throw null;
                }
                try {
                    th.addSuppressed(th);
                    throw null;
                } catch (java.io.IOException e) {
                    throw new C50.p(java.text.MessageFormat.format(P50.a.d().W3, e), e);
                }
                throw new C50.p(java.text.MessageFormat.format(P50.a.d().W3, e), e);
            }
        } catch (java.lang.Throwable th8) {
            th = th8;
            th = null;
            if (0 != 0) {
            }
            throw new C50.p(java.text.MessageFormat.format(P50.a.d().W3, e), e);
        }
    }

    public final m60.F g(m60.F f, m60.O o) throws C50.q, java.io.IOException {
        m60.F fT1;
        java.lang.Integer num = this.g;
        if (num == null) {
            if (f.u1() != 1) {
                throw new C50.q(java.text.MessageFormat.format(P50.a.d().d1, f.Q(), java.lang.Integer.valueOf(f.u1())));
            }
            fT1 = f.t1(0);
        } else {
            if (num.intValue() > f.u1()) {
                throw new C50.p(java.text.MessageFormat.format(P50.a.d().f1, f, this.g));
            }
            fT1 = f.t1(this.g.intValue() - 1);
        }
        o.E2(fT1);
        return fT1;
    }

    public B50.C0203i h(e60.AbstractC0782b abstractC0782b) {
        return j(abstractC0782b.getName(), abstractC0782b);
    }

    public B50.C0203i i(e60.InterfaceC0783b0 interfaceC0783b0) {
        a();
        this.d.add(interfaceC0783b0);
        return this;
    }

    public B50.C0203i j(java.lang.String str, e60.AbstractC0782b abstractC0782b) {
        return i(new e60.O.c(e60.InterfaceC0783b0.a.LOOSE, str, abstractC0782b.e()));
    }

    public B50.C0203i k(int i) {
        this.g = java.lang.Integer.valueOf(i);
        return this;
    }

    public B50.C0203i l(boolean z) {
        this.h = z;
        return this;
    }

    public B50.C0203i m(java.lang.String str) {
        this.e = str;
        return this;
    }

    public B50.C0203i n(e60.Y y) {
        if (y == null) {
            y = e60.J.b;
        }
        this.i = y;
        return this;
    }

    public B50.C0203i o(java.lang.String str) {
        this.c = str;
        return this;
    }

    public B50.C0203i p(h60.AbstractC0997i abstractC0997i) {
        this.f = abstractC0997i;
        return this;
    }

    public java.lang.String toString() {
        return "CherryPickCommand [repo=" + this.a + ",\ncommits=" + this.d + ",\nmainlineParentNumber=" + this.g + ", noCommit=" + this.h + ", ourCommitName=" + this.e + ", reflogPrefix=" + this.c + ", strategy=" + this.f + "]";
    }
}
