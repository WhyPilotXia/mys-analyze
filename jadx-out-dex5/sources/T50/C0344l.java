package T50;

/* renamed from: T50.l, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0344l {
    public final T50.Y a;
    public final T50.AbstractC0348p b;
    public e60.K c = new e60.K();
    public boolean d;

    public C0344l(T50.Y y) {
        this.a = y;
        this.b = y.l0();
    }

    public Q50.a a(e60.Y y) throws java.io.IOException {
        if (y == null) {
            y = e60.J.b;
        }
        Q50.a aVar = new Q50.a();
        if (!this.d) {
            this.c.J();
            d(y, aVar);
        }
        b(y, aVar);
        return aVar;
    }

    public final void b(e60.Y y, Q50.a aVar) throws java.io.IOException {
        y.b(P50.a.d().S2, 0);
        try {
            m60.y yVar = new m60.y(this.a);
            try {
                for (e60.InterfaceC0783b0 interfaceC0783b0 : this.a.m0().n()) {
                    e60.M mA = interfaceC0783b0.a();
                    if (mA != null) {
                        try {
                            m60.J jB2 = yVar.B2(mA);
                            if (interfaceC0783b0.g().getName().startsWith(e60.C0805v.B) && jB2.V0() != 1) {
                                aVar.d().add(interfaceC0783b0.g().getName());
                            }
                            yVar.i3(jB2);
                        } catch (H50.C0260v e) {
                            aVar.c().add(e.a());
                        }
                    }
                }
                try {
                    yVar.Y2();
                } catch (H50.C0260v e2) {
                    aVar.c().add(e2.a());
                }
                yVar.close();
                y.c();
            } catch (java.lang.Throwable th) {
                yVar.close();
                throw th;
            }
        } finally {
        }
    }

    public final void c(e60.Y y, Q50.a aVar) throws java.io.IOException {
        y.b(P50.a.d().Ed, this.c.s().size());
        java.util.Iterator<e60.C0774B> it = this.c.s().iterator();
        while (it.hasNext()) {
            e60.AbstractC0782b abstractC0782bA = it.next().a();
            try {
                Z50.a.a(new java.lang.String(this.b.i(abstractC0782bA, 3).c(), java.nio.charset.StandardCharsets.UTF_8));
            } catch (Z50.a.C0082a e) {
                aVar.b().add(new Q50.a.b(abstractC0782bA.a0(), 3, e.a()));
            }
            y.update(1);
        }
        y.c();
    }

    public final void d(e60.Y y, Q50.a aVar) throws java.io.IOException {
        java.lang.Throwable th;
        java.lang.Throwable th2 = null;
        try {
            T50.M mG = this.b.g();
            try {
                for (T50.G g : this.b.s()) {
                    T50.B bC = g.C();
                    if (bC.q() != T50.AbstractC0348p.d.UNREACHABLE_GARBAGE) {
                        try {
                            T50.g0 g0VarB = this.b.B(bC, W50.q.d);
                            try {
                                g(y, aVar, mG, g, g0VarB);
                                if (g0VarB != null) {
                                    g0VarB.close();
                                }
                            } catch (java.lang.Throwable th3) {
                                th = th3;
                                if (g0VarB != null) {
                                    try {
                                        g0VarB.close();
                                    } catch (java.lang.Throwable th4) {
                                        th = th4;
                                        if (th == null) {
                                            th = th;
                                        } else if (th != th) {
                                            try {
                                                th.addSuppressed(th);
                                            } catch (H50.C0248i e) {
                                                aVar.a().add(new Q50.a.C0058a(g.C().j(W50.q.e), e.a()));
                                            } catch (H50.C0260v e2) {
                                                aVar.c().add(e2.a());
                                            }
                                        }
                                        throw th;
                                    }
                                }
                                throw th;
                            }
                        } catch (java.lang.Throwable th5) {
                            th = th5;
                            th = null;
                        }
                    }
                }
                if (mG != null) {
                    mG.close();
                }
                c(y, aVar);
            } finally {
            }
        } catch (java.lang.Throwable th6) {
            if (0 == 0) {
                throw th6;
            }
            if (null == th6) {
                throw null;
            }
            th2.addSuppressed(th6);
        }
    }

    public void e(boolean z) {
        this.d = z;
    }

    public void f(e60.K k) {
        this.c = k;
    }

    public final void g(e60.Y y, Q50.a aVar, T50.M m, T50.G g, T50.g0 g0Var) throws H50.C0248i, java.io.IOException {
        Q50.b bVar = new Q50.b(this.b, g0Var);
        bVar.s0(this.c);
        bVar.A0(g.C().p());
        bVar.T(y);
        aVar.b().addAll(bVar.z0());
        bVar.D0(g.D(m));
    }
}
