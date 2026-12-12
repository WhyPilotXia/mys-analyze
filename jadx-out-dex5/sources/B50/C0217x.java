package B50;

/* renamed from: B50.x, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0217x extends B50.C<java.util.List<F50.e>> {
    public t60.AbstractC1595a c;
    public t60.AbstractC1595a d;
    public boolean e;
    public u60.l f;
    public boolean g;
    public java.io.OutputStream h;
    public int i;
    public java.lang.String j;
    public java.lang.String k;
    public e60.Y l;

    public C0217x(e60.n0 n0Var) {
        super(n0Var);
        this.f = u60.l.a;
        this.i = -1;
        this.l = e60.J.b;
    }

    @Override // B50.C, java.util.concurrent.Callable
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public java.util.List<F50.e> call() throws C50.AbstractC0228i {
        java.lang.Throwable th = null;
        try {
            F50.f fVarF = f();
            try {
                fVarF.i2(this.a);
                fVarF.Q1(this.l);
                if (this.e) {
                    if (this.c == null) {
                        e60.M mA2 = this.a.A2("HEAD^{tree}");
                        if (mA2 == null) {
                            throw new C50.s(P50.a.d().V0);
                        }
                        t60.C1596b c1596b = new t60.C1596b();
                        try {
                            e60.V vM1 = this.a.m1();
                            try {
                                c1596b.V(vM1, mA2);
                                this.c = c1596b;
                            } finally {
                                if (vM1 != null) {
                                    vM1.close();
                                }
                            }
                        } catch (java.lang.Throwable th2) {
                            if (0 == 0) {
                                throw th2;
                            }
                            if (null == th2) {
                                throw null;
                            }
                            th.addSuppressed(th2);
                            throw null;
                        }
                    }
                    this.d = new G50.k(this.a.f2());
                } else {
                    if (this.c == null) {
                        this.c = new G50.k(this.a.f2());
                    }
                    if (this.d == null) {
                        this.d = new t60.C1598d(this.a);
                    }
                }
                fVarF.O1(this.f);
                java.util.List<F50.e> listG1 = fVarF.g1(this.c, this.d);
                if (this.g) {
                    fVarF.close();
                    return listG1;
                }
                int i = this.i;
                if (i >= 0) {
                    fVarF.u1(i);
                }
                java.lang.String str = this.k;
                if (str != null) {
                    fVarF.F1(str);
                }
                java.lang.String str2 = this.j;
                if (str2 != null) {
                    fVarF.H1(str2);
                }
                fVarF.B(listG1);
                fVarF.flush();
                fVarF.close();
                return listG1;
            } catch (java.lang.Throwable th3) {
                if (fVarF != null) {
                    fVarF.close();
                }
                throw th3;
            }
        } catch (java.lang.Throwable th4) {
            if (0 == 0) {
                throw th4;
            }
            if (null == th4) {
                throw null;
            }
            try {
                th.addSuppressed(th4);
                throw null;
            } catch (java.io.IOException e) {
                throw new C50.p(e.getMessage(), e);
            }
            throw new C50.p(e.getMessage(), e);
        }
    }

    public final F50.f f() {
        return (this.h == null || this.g) ? new F50.f(w60.p.a) : new F50.f(new java.io.BufferedOutputStream(this.h));
    }

    public B50.C0217x g(boolean z) {
        this.e = z;
        return this;
    }

    public B50.C0217x h(int i) {
        this.i = i;
        return this;
    }

    public B50.C0217x i(java.lang.String str) {
        this.k = str;
        return this;
    }

    public B50.C0217x j(t60.AbstractC1595a abstractC1595a) {
        this.d = abstractC1595a;
        return this;
    }

    public B50.C0217x k(t60.AbstractC1595a abstractC1595a) {
        this.c = abstractC1595a;
        return this;
    }

    public B50.C0217x l(java.io.OutputStream outputStream) {
        this.h = outputStream;
        return this;
    }

    public B50.C0217x m(u60.l lVar) {
        this.f = lVar;
        return this;
    }

    public B50.C0217x n(e60.Y y) {
        if (y == null) {
            y = e60.J.b;
        }
        this.l = y;
        return this;
    }

    public B50.C0217x o(boolean z) {
        this.g = z;
        return this;
    }

    public B50.C0217x p(java.lang.String str) {
        this.j = str;
        return this;
    }
}
