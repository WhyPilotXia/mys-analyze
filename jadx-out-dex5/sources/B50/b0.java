package B50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class b0 extends B50.C<e60.InterfaceC0783b0> {
    public static volatile /* synthetic */ int[] h;
    public java.lang.String c;
    public B50.b0.a d;
    public java.util.Collection<java.lang.String> e;
    public boolean f;
    public e60.Y g;

    public enum a {
        SOFT,
        MIXED,
        HARD,
        MERGE,
        KEEP;

        /* renamed from: values, reason: to resolve conflict with enum method */
        public static B50.b0.a[] valuesCustom() {
            B50.b0.a[] aVarArrValuesCustom = values();
            int length = aVarArrValuesCustom.length;
            B50.b0.a[] aVarArr = new B50.b0.a[length];
            java.lang.System.arraycopy(aVarArrValuesCustom, 0, aVarArr, 0, length);
            return aVarArr;
        }
    }

    public b0(e60.n0 n0Var) {
        super(n0Var);
        this.c = null;
        this.e = new java.util.LinkedList();
        this.g = e60.J.b;
    }

    public static /* synthetic */ int[] e() {
        int[] iArr = h;
        if (iArr != null) {
            return iArr;
        }
        int[] iArr2 = new int[B50.b0.a.valuesCustom().length];
        try {
            iArr2[B50.b0.a.HARD.ordinal()] = 3;
        } catch (java.lang.NoSuchFieldError unused) {
        }
        try {
            iArr2[B50.b0.a.KEEP.ordinal()] = 5;
        } catch (java.lang.NoSuchFieldError unused2) {
        }
        try {
            iArr2[B50.b0.a.MERGE.ordinal()] = 4;
        } catch (java.lang.NoSuchFieldError unused3) {
        }
        try {
            iArr2[B50.b0.a.MIXED.ordinal()] = 2;
        } catch (java.lang.NoSuchFieldError unused4) {
        }
        try {
            iArr2[B50.b0.a.SOFT.ordinal()] = 1;
        } catch (java.lang.NoSuchFieldError unused5) {
        }
        h = iArr2;
        return iArr2;
    }

    public B50.b0 f(java.lang.String str) {
        if (this.d != null) {
            throw new C50.p(java.text.MessageFormat.format(P50.a.d().e5, "<paths>...", "[--mixed | --soft | --hard]"));
        }
        this.e.add(str);
        return this;
    }

    @Override // B50.C, java.util.concurrent.Callable
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public e60.InterfaceC0783b0 call() throws java.lang.Throwable {
        a();
        try {
            e60.t0 t0VarW0 = this.a.w0();
            boolean z = true;
            boolean z2 = t0VarW0.equals(e60.t0.MERGING) || t0VarW0.equals(e60.t0.MERGING_RESOLVED);
            boolean z3 = t0VarW0.equals(e60.t0.CHERRY_PICKING) || t0VarW0.equals(e60.t0.CHERRY_PICKING_RESOLVED);
            if (!t0VarW0.equals(e60.t0.REVERTING) && !t0VarW0.equals(e60.t0.REVERTING_RESOLVED)) {
                z = false;
            }
            e60.M mR = r();
            if (this.c != null && mR == null) {
                throw new C50.p(java.text.MessageFormat.format(P50.a.d().l6, this.c));
            }
            m60.N nZ1 = mR != null ? l(mR).z1() : null;
            if (!this.e.isEmpty()) {
                o(nZ1);
                c(false);
                return this.a.g("HEAD");
            }
            if (mR != null) {
                e60.i0 i0VarM2 = this.a.M2("HEAD");
                i0VarM2.F(mR);
                java.lang.String strI2 = e60.n0.I2(j());
                if (this.f) {
                    i0VarM2.c();
                } else {
                    i0VarM2.J(java.lang.String.valueOf(strI2) + ": updating HEAD", false);
                }
                if (i0VarM2.g() == e60.i0.c.LOCK_FAILURE) {
                    throw new C50.p(java.text.MessageFormat.format(P50.a.d().C0, i0VarM2.i()));
                }
                e60.M mK = i0VarM2.k();
                if (mK != null) {
                    this.a.U2(mK);
                }
            }
            e60.InterfaceC0783b0 interfaceC0783b0G = this.a.g("HEAD");
            if (this.d == null) {
                this.d = B50.b0.a.MIXED;
            }
            int i = e()[this.d.ordinal()];
            if (i == 2) {
                n(nZ1);
            } else if (i == 3) {
                h(nZ1);
            } else if (i == 4 || i == 5) {
                throw new java.lang.UnsupportedOperationException();
            }
            if (this.d != B50.b0.a.SOFT) {
                if (z2) {
                    p();
                } else if (z3) {
                    m();
                } else if (z) {
                    q();
                } else if (this.a.y2() != null) {
                    this.a.X2(null);
                }
            }
            c(false);
            return interfaceC0783b0G;
        } catch (java.io.IOException e) {
            throw new C50.p(java.text.MessageFormat.format(P50.a.d().e4, e.getMessage()), e);
        }
    }

    public final void h(e60.M m) throws C50.AbstractC0228i, H50.A, java.io.IOException {
        G50.d dVarG1 = this.a.g1();
        try {
            G50.g gVar = new G50.g(this.a, dVarG1, m);
            gVar.F(false);
            gVar.H(this.g);
            try {
                gVar.d();
            } catch (H50.C0243d e) {
                throw new C50.C0223d(gVar.m(), e);
            }
        } finally {
            dVarG1.O();
        }
    }

    public B50.b0 i(boolean z) {
        this.f = z;
        return this;
    }

    public final java.lang.String j() {
        java.lang.String str = this.c;
        return str != null ? str : "HEAD";
    }

    public boolean k() {
        return this.f;
    }

    public final m60.F l(e60.M m) {
        java.lang.Throwable th = null;
        try {
            m60.O o = new m60.O(this.a);
            try {
                return o.D2(m);
            } finally {
                o.close();
            }
        } catch (java.lang.Throwable th2) {
            if (0 == 0) {
                throw th2;
            }
            if (null == th2) {
                throw null;
            }
            try {
                th.addSuppressed(th2);
                throw null;
            } catch (java.io.IOException e) {
                throw new C50.p(java.text.MessageFormat.format(P50.a.d().P0, m.toString()), e);
            }
            throw new C50.p(java.text.MessageFormat.format(P50.a.d().P0, m.toString()), e);
        }
    }

    public final void m() throws java.io.IOException {
        this.a.O2(null);
        this.a.S2(null);
    }

    public final void n(e60.M m) throws H50.A, java.io.IOException {
        G50.d dVarG1 = this.a.g1();
        java.lang.Throwable th = null;
        try {
            t60.C1601g c1601g = new t60.C1601g(this.a);
            try {
                G50.f fVarC = dVarG1.c();
                if (m != null) {
                    c1601g.a(m);
                } else {
                    c1601g.b(new t60.C1597c());
                }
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

    /* JADX WARN: Removed duplicated region for block: B:31:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:58:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void o(e60.M m) throws java.lang.Throwable {
        java.lang.Throwable th = null;
        G50.d dVar = null;
        try {
            try {
                t60.C1601g c1601g = new t60.C1601g(this.a);
                try {
                    G50.d dVarG1 = this.a.g1();
                    try {
                        G50.f fVarC = dVarG1.c();
                        c1601g.b(new G50.e(fVarC));
                        if (m != null) {
                            c1601g.a(m);
                        } else {
                            c1601g.b(new t60.C1597c());
                        }
                        c1601g.Q1(u60.i.c(this.e));
                        c1601g.f2(true);
                        while (c1601g.k1()) {
                            t60.C1596b c1596b = (t60.C1596b) c1601g.v0(1, t60.C1596b.class);
                            if (c1596b != null) {
                                G50.j jVar = new G50.j(c1601g.p0());
                                jVar.I(c1596b.k());
                                jVar.N(c1596b.l());
                                fVarC.k(jVar);
                            }
                        }
                        fVarC.b();
                        c1601g.close();
                        dVarG1.O();
                    } catch (java.lang.Throwable th2) {
                        th = th2;
                        java.lang.Throwable th3 = th;
                        c1601g.close();
                        throw th3;
                    }
                } catch (java.lang.Throwable th4) {
                    th = th4;
                }
            } catch (java.lang.Throwable th5) {
                th = th5;
                try {
                    if (0 != 0) {
                        throw th;
                    }
                    if (null != th) {
                        try {
                            th.addSuppressed(th);
                        } catch (java.io.IOException e) {
                            throw new java.lang.RuntimeException(e);
                        }
                    }
                    throw null;
                } catch (java.lang.Throwable th6) {
                    if (0 != 0) {
                        dVar.O();
                    }
                    throw th6;
                }
            }
        } catch (java.lang.Throwable th7) {
            th = th7;
            if (0 != 0) {
            }
        }
    }

    public final void p() throws java.io.IOException {
        this.a.T2(null);
        this.a.S2(null);
    }

    public final void q() throws java.io.IOException {
        this.a.W2(null);
        this.a.S2(null);
    }

    public final e60.M r() {
        try {
            return this.a.A2(java.lang.String.valueOf(j()) + "^{commit}");
        } catch (java.io.IOException e) {
            throw new C50.p(java.text.MessageFormat.format(P50.a.d().M0, j()), e);
        }
    }

    public B50.b0 s(B50.b0.a aVar) {
        if (!this.e.isEmpty()) {
            throw new C50.p(java.text.MessageFormat.format(P50.a.d().e5, "[--mixed | --soft | --hard]", "<paths>..."));
        }
        this.d = aVar;
        return this;
    }

    public B50.b0 t(e60.Y y) {
        if (y == null) {
            y = e60.J.b;
        }
        this.g = y;
        return this;
    }

    public java.lang.String toString() {
        return "ResetCommand [repo=" + this.a + ", ref=" + this.c + ", mode=" + this.d + ", isReflogDisabled=" + this.f + ", filepaths=" + this.e + "]";
    }

    public B50.b0 u(java.lang.String str) {
        this.c = str;
        return this;
    }
}
