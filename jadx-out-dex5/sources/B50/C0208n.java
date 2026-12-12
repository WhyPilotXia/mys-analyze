package B50;

/* renamed from: B50.n, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0208n extends B50.C<m60.F> {
    public static volatile /* synthetic */ int[] v;
    public e60.X c;
    public e60.X d;
    public java.lang.String e;
    public boolean f;
    public java.util.List<java.lang.String> g;
    public boolean[] h;
    public boolean i;
    public boolean j;
    public java.util.List<e60.M> k;
    public java.lang.String l;
    public boolean m;
    public boolean n;
    public java.util.HashMap<java.lang.String, java.io.PrintStream> o;
    public java.util.HashMap<java.lang.String, java.io.PrintStream> p;
    public java.lang.Boolean q;
    public java.lang.Boolean r;
    public java.lang.String s;
    public e60.AbstractC0777E t;
    public org.eclipse.jgit.transport.AbstractC1369t u;

    public C0208n(e60.n0 n0Var) {
        super(n0Var);
        this.g = new java.util.ArrayList();
        this.k = new java.util.LinkedList();
        this.m = true;
        this.o = new java.util.HashMap<>(3);
        this.p = new java.util.HashMap<>(3);
        this.u = org.eclipse.jgit.transport.AbstractC1369t.c();
    }

    public static /* synthetic */ int[] e() {
        int[] iArr = v;
        if (iArr != null) {
            return iArr;
        }
        int[] iArr2 = new int[e60.i0.c.valuesCustom().length];
        try {
            iArr2[e60.i0.c.FAST_FORWARD.ordinal()] = 6;
        } catch (java.lang.NoSuchFieldError unused) {
        }
        try {
            iArr2[e60.i0.c.FORCED.ordinal()] = 5;
        } catch (java.lang.NoSuchFieldError unused2) {
        }
        try {
            iArr2[e60.i0.c.IO_FAILURE.ordinal()] = 9;
        } catch (java.lang.NoSuchFieldError unused3) {
        }
        try {
            iArr2[e60.i0.c.LOCK_FAILURE.ordinal()] = 2;
        } catch (java.lang.NoSuchFieldError unused4) {
        }
        try {
            iArr2[e60.i0.c.NEW.ordinal()] = 4;
        } catch (java.lang.NoSuchFieldError unused5) {
        }
        try {
            iArr2[e60.i0.c.NOT_ATTEMPTED.ordinal()] = 1;
        } catch (java.lang.NoSuchFieldError unused6) {
        }
        try {
            iArr2[e60.i0.c.NO_CHANGE.ordinal()] = 3;
        } catch (java.lang.NoSuchFieldError unused7) {
        }
        try {
            iArr2[e60.i0.c.REJECTED.ordinal()] = 7;
        } catch (java.lang.NoSuchFieldError unused8) {
        }
        try {
            iArr2[e60.i0.c.REJECTED_CURRENT_BRANCH.ordinal()] = 8;
        } catch (java.lang.NoSuchFieldError unused9) {
        }
        try {
            iArr2[e60.i0.c.REJECTED_MISSING_OBJECT.ordinal()] = 11;
        } catch (java.lang.NoSuchFieldError unused10) {
        }
        try {
            iArr2[e60.i0.c.REJECTED_OTHER_REASON.ordinal()] = 12;
        } catch (java.lang.NoSuchFieldError unused11) {
        }
        try {
            iArr2[e60.i0.c.RENAMED.ordinal()] = 10;
        } catch (java.lang.NoSuchFieldError unused12) {
        }
        v = iArr2;
        return iArr2;
    }

    public B50.C0208n A(boolean z) {
        a();
        this.j = z;
        return this;
    }

    public B50.C0208n B(java.lang.String str) {
        a();
        this.e = str;
        return this;
    }

    public B50.C0208n C(boolean z) {
        this.n = z;
        return this;
    }

    public B50.C0208n D(java.lang.String str) {
        a();
        if (this.f) {
            throw new C50.p(java.text.MessageFormat.format(P50.a.d().e5, "--only", "--all"));
        }
        if (str.endsWith(K50.c.r)) {
            str = str.substring(0, str.length() - 1);
        }
        if (!this.g.contains(str)) {
            this.g.add(str);
        }
        return this;
    }

    public B50.C0208n E(java.lang.String str) {
        this.l = str;
        this.m = false;
        return this;
    }

    public B50.C0208n F(java.lang.Boolean bool) {
        a();
        this.r = bool;
        return this;
    }

    public B50.C0208n G(java.lang.String str) {
        a();
        this.s = str;
        return this;
    }

    /* JADX WARN: Finally extract failed */
    @Override // B50.C, java.util.concurrent.Callable
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public m60.F call() throws C50.AbstractC0228i {
        a();
        java.util.Collections.sort(this.g);
        java.lang.Throwable th = null;
        try {
            m60.O o = new m60.O(this.a);
            try {
                e60.t0 t0VarW0 = this.a.w0();
                if (!t0VarW0.canCommit()) {
                    throw new C50.H(java.text.MessageFormat.format(P50.a.d().f0, t0VarW0.name()));
                }
                if (!this.n) {
                    M50.c.f(this.a, this.o.get(M50.e.d), this.p.get(M50.e.d)).call();
                }
                n(t0VarW0, o);
                if (this.f && !this.a.W0()) {
                    try {
                        B50.B b = new B50.B(this.a);
                        try {
                            b.a().e(".").h(true).call();
                            b.close();
                        } catch (java.lang.Throwable th2) {
                            b.close();
                            throw th2;
                        }
                    } catch (java.lang.Throwable th3) {
                        if (0 == 0) {
                            throw th3;
                        }
                        if (null != th3) {
                            try {
                                th.addSuppressed(th3);
                            } catch (C50.r e) {
                                throw new C50.p(e.getMessage(), e);
                            }
                        }
                        throw null;
                    }
                }
                if (this.a.g("HEAD") == null) {
                    throw new C50.s(P50.a.d().w1);
                }
                e60.M mA2 = this.a.A2("HEAD^{commit}");
                if (mA2 == null && this.i) {
                    throw new C50.H(P50.a.d().x1);
                }
                if (mA2 != null) {
                    if (this.i) {
                        m60.F fD2 = o.D2(mA2);
                        for (m60.F f : fD2.v1()) {
                            this.k.add(f.U0());
                        }
                        if (this.c == null) {
                            this.c = fD2.k1();
                        }
                    } else {
                        this.k.add(0, mA2);
                    }
                }
                if (!this.n) {
                    this.e = M50.c.b(this.a, this.o.get(M50.a.e), this.p.get(M50.a.e)).m(this.e).call();
                }
                G50.d dVarG1 = this.a.g1();
                try {
                    e60.T tK1 = this.a.k1();
                    try {
                        if (!this.g.isEmpty()) {
                            dVarG1 = g(mA2, dVarG1, o);
                        }
                        e60.M mS = dVarG1.S(tK1);
                        if (this.j) {
                            k(mS);
                        }
                        if (mA2 != null && !this.q.booleanValue()) {
                            m60.F fD22 = o.D2(mA2);
                            fD22.z1();
                            if (mS.w(fD22.z1())) {
                                throw new C50.C0226g(P50.a.d().D3);
                            }
                        }
                        e60.C0801q c0801q = new e60.C0801q();
                        c0801q.k(this.d);
                        c0801q.j(this.c);
                        c0801q.o(this.e);
                        c0801q.r(this.k);
                        c0801q.t(mS);
                        if (this.r.booleanValue()) {
                            e60.AbstractC0777E abstractC0777E = this.t;
                            if (abstractC0777E == null) {
                                throw new C50.A(P50.a.d().Va);
                            }
                            abstractC0777E.e(c0801q, this.s, this.d, this.u);
                        }
                        e60.AbstractC0782b abstractC0782bR = tK1.r(c0801q);
                        tK1.flush();
                        m60.F fD23 = o.D2(abstractC0782bR);
                        e60.i0 i0VarM2 = this.a.M2("HEAD");
                        i0VarM2.F(abstractC0782bR);
                        if (this.m) {
                            i0VarM2.J((this.i ? "commit (amend): " : this.k.isEmpty() ? "commit (initial): " : "commit: ") + fD23.y1(), false);
                        } else {
                            i0VarM2.J(this.l, false);
                        }
                        if (mA2 != null) {
                            i0VarM2.C(mA2);
                        } else {
                            i0VarM2.C(e60.M.P0());
                        }
                        e60.i0.c cVarG = i0VarM2.g();
                        int i = e()[cVarG.ordinal()];
                        if (i != 2) {
                            if (i == 4 || i == 5 || i == 6) {
                                c(false);
                                if (t0VarW0 == e60.t0.MERGING_RESOLVED || l(t0VarW0)) {
                                    this.a.S2(null);
                                    this.a.T2(null);
                                } else if (t0VarW0 == e60.t0.CHERRY_PICKING_RESOLVED) {
                                    this.a.S2(null);
                                    this.a.O2(null);
                                } else if (t0VarW0 == e60.t0.REVERTING_RESOLVED) {
                                    this.a.S2(null);
                                    this.a.W2(null);
                                }
                                M50.c.d(this.a, this.o.get(M50.d.d), this.p.get(M50.d.d)).call();
                                tK1.close();
                                dVarG1.O();
                                o.close();
                                return fD23;
                            }
                            if (i != 7) {
                                throw new C50.p(java.text.MessageFormat.format(P50.a.d().xd, "HEAD", abstractC0782bR.toString(), cVarG));
                            }
                        }
                        throw new C50.C0224e(P50.a.d().L2, i0VarM2.m(), cVarG);
                    } catch (java.lang.Throwable th4) {
                        if (tK1 == null) {
                            throw th4;
                        }
                        tK1.close();
                        throw th4;
                    }
                } finally {
                }
            } catch (java.lang.Throwable th5) {
                o.close();
                throw th5;
            }
        } catch (java.lang.Throwable th6) {
            if (0 == 0) {
                throw th6;
            }
            if (null != th6) {
                try {
                    th.addSuppressed(th6);
                } catch (H50.U e2) {
                    throw new C50.F(e2);
                } catch (java.io.IOException e3) {
                    throw new C50.p(P50.a.d().Y3, e3);
                }
            }
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:86:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0183  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final G50.d g(e60.M m, G50.d dVar, m60.O o) throws java.lang.Throwable {
        java.lang.Throwable th;
        int i;
        boolean z;
        boolean z2;
        boolean z3;
        java.lang.Throwable th2;
        G50.f fVarC = dVar.c();
        G50.d dVarB = G50.d.B();
        G50.f fVarC2 = dVarB.c();
        this.h = new boolean[this.g.size()];
        try {
            t60.C1601g c1601g = new t60.C1601g(this.a);
            try {
                c1601g.Y1(t60.C1601g.a.CHECKIN_OP);
                int iB = c1601g.b(new G50.e(fVarC));
                t60.C1598d c1598d = new t60.C1598d(this.a);
                int i2 = 0;
                c1598d.I0(c1601g, 0);
                int iB2 = c1601g.b(c1598d);
                int i3 = -1;
                int iA = m != null ? c1601g.a(o.H2(m)) : -1;
                boolean z4 = true;
                c1601g.f2(true);
                boolean z5 = true;
                java.lang.Object obj = null;
                e60.T tK1 = null;
                while (c1601g.k1()) {
                    java.lang.String strM0 = c1601g.m0();
                    int iM = m(strM0);
                    t60.C1596b c1596b = iA != i3 ? (t60.C1596b) c1601g.v0(iA, t60.C1596b.class) : null;
                    G50.k kVar = (G50.k) c1601g.v0(iB, G50.k.class);
                    if (iM >= 0) {
                        t60.C1598d c1598d2 = (t60.C1598d) c1601g.v0(iB2, t60.C1598d.class);
                        if ((kVar != null || c1596b != null) && !strM0.equals(obj)) {
                            if (c1598d2 != null) {
                                G50.j jVar = new G50.j(strM0);
                                z3 = z5;
                                jVar.M(c1598d2.d0());
                                jVar.K(c1598d2.c0());
                                jVar.I(c1598d2.h0(kVar));
                                if ((kVar != null && c1598d2.y(kVar)) || (c1596b != null && c1598d2.y(c1596b))) {
                                    jVar.N(c1598d2.l());
                                } else if (e60.AbstractC0773A.n.equals(jVar.j())) {
                                    jVar.N(c1598d2.l());
                                } else {
                                    if (tK1 == null) {
                                        tK1 = this.a.k1();
                                    }
                                    long jA0 = c1598d2.a0();
                                    try {
                                        java.io.InputStream inputStreamB0 = c1598d2.B0();
                                        i = iA;
                                        try {
                                            jVar.N(tK1.g(3, jA0, inputStreamB0));
                                            if (inputStreamB0 != null) {
                                                inputStreamB0.close();
                                            }
                                            fVarC.k(jVar);
                                            fVarC2.k(jVar);
                                            z5 = (z3 || (c1596b != null && c1596b.y(c1598d2) && c1596b.r() == c1598d2.r())) ? z3 : false;
                                        } catch (java.lang.Throwable th3) {
                                            th2 = th3;
                                            if (inputStreamB0 == null) {
                                                throw th2;
                                            }
                                            try {
                                                inputStreamB0.close();
                                                throw th2;
                                            } catch (java.lang.Throwable th4) {
                                                th = th4;
                                                if (th2 != null) {
                                                }
                                            }
                                            th = th4;
                                            if (th2 != null) {
                                                throw th;
                                            }
                                            if (th2 == th) {
                                                throw th2;
                                            }
                                            th2.addSuppressed(th);
                                            throw th2;
                                        }
                                    } catch (java.lang.Throwable th5) {
                                        th = th5;
                                        th2 = null;
                                    }
                                }
                                i = iA;
                                fVarC.k(jVar);
                                fVarC2.k(jVar);
                                if (z3) {
                                }
                            } else {
                                i = iA;
                                z3 = z5;
                                if (z3 && c1596b != null) {
                                }
                            }
                            this.h[iM] = true;
                            z4 = true;
                            obj = strM0;
                            iA = i;
                            i2 = 0;
                            i3 = -1;
                        }
                        i = iA;
                        z = z4;
                        z2 = z5;
                    } else {
                        i = iA;
                        z = z4;
                        z2 = z5;
                        if (c1596b != null) {
                            G50.j jVar2 = new G50.j(strM0);
                            jVar2.N(c1596b.l());
                            jVar2.I(c1596b.k());
                            fVarC2.k(jVar2);
                        }
                        if (kVar != null) {
                            fVarC.k(kVar.L());
                        }
                    }
                    z5 = z2;
                    z4 = z;
                    iA = i;
                    i2 = 0;
                    i3 = -1;
                }
                c1601g.close();
                while (true) {
                    boolean[] zArr = this.h;
                    if (i2 >= zArr.length) {
                        if (z5 && !this.q.booleanValue()) {
                            throw new C50.p(P50.a.d().D3);
                        }
                        fVarC.b();
                        fVarC2.e();
                        return dVarB;
                    }
                    if (!zArr[i2]) {
                        throw new C50.p(java.text.MessageFormat.format(P50.a.d().J3, this.g.get(i2)));
                    }
                    i2++;
                }
            } catch (java.lang.Throwable th6) {
                th = th6;
                try {
                    c1601g.close();
                    throw th;
                } catch (java.lang.Throwable th7) {
                    th = th7;
                    if (th == null) {
                        throw th;
                    }
                    if (th == th) {
                        throw th;
                    }
                    th.addSuppressed(th);
                    throw th;
                }
            }
        } catch (java.lang.Throwable th8) {
            th = th8;
            th = null;
        }
    }

    public e60.X h() {
        return this.c;
    }

    public e60.X i() {
        return this.d;
    }

    public java.lang.String j() {
        return this.e;
    }

    public final void k(e60.M m) {
        e60.M mB = v60.C1743d.b(m, !this.k.isEmpty() ? this.k.get(0) : null, this.c, this.d, this.e);
        java.lang.String strE = v60.C1743d.e(this.e, mB);
        this.e = strE;
        if (mB != null) {
            this.e = strE.replaceAll("\nChange-Id: I" + e60.M.P0().getName() + b60.C0535b.h, "\nChange-Id: I" + mB.getName() + b60.C0535b.h);
        }
    }

    public final boolean l(e60.t0 t0Var) {
        if (t0Var != e60.t0.REBASING_INTERACTIVE && t0Var != e60.t0.REBASING_MERGE) {
            return false;
        }
        try {
            return this.a.u2() != null;
        } catch (java.io.IOException e) {
            throw new C50.p(java.text.MessageFormat.format(P50.a.d().k4, e60.C0805v.D0, e), e);
        }
    }

    public final int m(java.lang.String str) {
        while (true) {
            int iBinarySearch = java.util.Collections.binarySearch(this.g, str);
            if (iBinarySearch >= 0) {
                return iBinarySearch;
            }
            int iLastIndexOf = str.lastIndexOf(47);
            if (iLastIndexOf < 1) {
                return -1;
            }
            str = str.substring(0, iLastIndexOf);
        }
    }

    public final void n(e60.t0 t0Var, m60.O o) throws H50.A, C50.t, C50.G {
        if (this.d == null) {
            this.d = new e60.X(this.a);
        }
        if (this.c == null && !this.i) {
            this.c = this.d;
        }
        if (this.q == null) {
            this.q = this.g.isEmpty() ? java.lang.Boolean.TRUE : java.lang.Boolean.FALSE;
        }
        if (t0Var == e60.t0.MERGING_RESOLVED || l(t0Var)) {
            try {
                java.util.List<e60.M> listU2 = this.a.u2();
                this.k = listU2;
                if (listU2 != null) {
                    for (int i = 0; i < this.k.size(); i++) {
                        m60.J jB2 = o.B2(this.k.get(i));
                        if (jB2 instanceof m60.M) {
                            this.k.set(i, o.I2(jB2));
                        }
                    }
                }
                if (this.e == null) {
                    try {
                        this.e = this.a.k2();
                    } catch (java.io.IOException e) {
                        throw new C50.p(java.text.MessageFormat.format(P50.a.d().k4, e60.C0805v.C0, e), e);
                    }
                }
            } catch (java.io.IOException e2) {
                throw new C50.p(java.text.MessageFormat.format(P50.a.d().k4, e60.C0805v.D0, e2), e2);
            }
        } else if (t0Var == e60.t0.SAFE && this.e == null) {
            try {
                java.lang.String strY2 = this.a.y2();
                this.e = strY2;
                if (strY2 != null) {
                    this.a.X2(null);
                }
            } catch (java.io.IOException e3) {
                throw new C50.p(java.text.MessageFormat.format(P50.a.d().k4, e60.C0805v.C0, e3), e3);
            }
        }
        if (this.e == null) {
            throw new C50.t(P50.a.d().v1);
        }
        e60.C0775C c0775c = new e60.C0775C(this.a.z());
        if (this.r == null) {
            this.r = c0775c.c() ? java.lang.Boolean.TRUE : java.lang.Boolean.FALSE;
        }
        if (this.s == null) {
            this.s = c0775c.b();
        }
        if (this.t == null) {
            if (c0775c.a() != e60.C0775C.a.OPENPGP) {
                throw new C50.G(P50.a.d().u8);
            }
            this.t = e60.AbstractC0777E.b();
        }
    }

    public B50.C0208n o(boolean z) {
        a();
        if (z && !this.g.isEmpty()) {
            throw new C50.p(java.text.MessageFormat.format(P50.a.d().e5, "--all", "--only"));
        }
        this.f = z;
        return this;
    }

    public B50.C0208n p(boolean z) {
        this.q = java.lang.Boolean.valueOf(z);
        return this;
    }

    public B50.C0208n q(boolean z) {
        a();
        this.i = z;
        return this;
    }

    public B50.C0208n r(e60.X x) {
        a();
        this.c = x;
        return this;
    }

    public B50.C0208n s(java.lang.String str, java.lang.String str2) {
        a();
        return r(new e60.X(str, str2));
    }

    public B50.C0208n t(e60.X x) {
        a();
        this.d = x;
        return this;
    }

    public B50.C0208n u(java.lang.String str, java.lang.String str2) {
        a();
        return t(new e60.X(str, str2));
    }

    public void v(org.eclipse.jgit.transport.AbstractC1369t abstractC1369t) {
        this.u = abstractC1369t;
    }

    public B50.C0208n w(java.io.PrintStream printStream) {
        x(M50.e.d, printStream);
        x(M50.a.e, printStream);
        x(M50.d.d, printStream);
        return this;
    }

    public B50.C0208n x(java.lang.String str, java.io.PrintStream printStream) {
        if (!M50.e.d.equals(str) && !M50.a.e.equals(str) && !M50.d.d.equals(str)) {
            throw new java.lang.IllegalArgumentException(java.text.MessageFormat.format(P50.a.d().f5, str));
        }
        this.p.put(str, printStream);
        return this;
    }

    public B50.C0208n y(java.io.PrintStream printStream) {
        z(M50.e.d, printStream);
        z(M50.a.e, printStream);
        z(M50.d.d, printStream);
        return this;
    }

    public B50.C0208n z(java.lang.String str, java.io.PrintStream printStream) {
        if (!M50.e.d.equals(str) && !M50.a.e.equals(str) && !M50.d.d.equals(str)) {
            throw new java.lang.IllegalArgumentException(java.text.MessageFormat.format(P50.a.d().f5, str));
        }
        this.o.put(str, printStream);
        return this;
    }
}
