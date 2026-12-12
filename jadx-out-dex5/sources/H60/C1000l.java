package h60;

/* renamed from: h60.l, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1000l extends h60.AbstractC1007s {
    public static final int D = 0;
    public static final int E = 1;
    public static final int F = 2;
    public static final int G = 3;
    public static final int H = 4;
    public static final D50.b I = new D50.b(new D50.a[0]);
    public t60.k A;
    public int B;
    public java.util.Map<java.lang.String, G50.g.a> C;
    public t60.C1600f k;
    public java.lang.String[] l;
    public G50.f m;
    public e60.M n;
    public java.util.List<java.lang.String> o;
    public java.util.List<java.lang.String> p;
    public java.util.Map<java.lang.String, G50.j> q;
    public java.util.List<java.lang.String> r;
    public java.util.Map<java.lang.String, h60.C0996h<? extends F50.t>> s;
    public java.util.Map<java.lang.String, h60.C1000l.a> t;
    public boolean u;
    public boolean v;
    public boolean w;
    public G50.d x;
    public t60.AbstractC1603i y;
    public h60.C0990b z;

    /* renamed from: h60.l$a */
    public enum a {
        DIRTY_INDEX,
        DIRTY_WORKTREE,
        COULD_NOT_DELETE;

        /* renamed from: values, reason: to resolve conflict with enum method */
        public static h60.C1000l.a[] valuesCustom() {
            h60.C1000l.a[] aVarArrValuesCustom = values();
            int length = aVarArrValuesCustom.length;
            h60.C1000l.a[] aVarArr = new h60.C1000l.a[length];
            java.lang.System.arraycopy(aVarArrValuesCustom, 0, aVarArr, 0, length);
            return aVarArr;
        }
    }

    public C1000l(e60.n0 n0Var, boolean z) {
        super(n0Var);
        this.o = new java.util.ArrayList();
        this.p = new java.util.LinkedList();
        this.q = new java.util.HashMap();
        this.r = new java.util.ArrayList();
        this.s = new java.util.HashMap();
        this.t = new java.util.HashMap();
        e60.u0 u0VarZ = n0Var.z();
        this.z = C(u0VarZ);
        this.B = B(u0VarZ);
        this.l = w();
        this.v = z;
        if (z) {
            this.w = false;
            this.x = G50.d.B();
        } else {
            this.w = true;
            this.A = (t60.k) n0Var.z().l(t60.k.h);
        }
    }

    public static int B(e60.r rVar) {
        return rVar.s("merge", e60.C0802s.L0, 10485760);
    }

    public static h60.C0990b C(e60.r rVar) {
        return new h60.C0990b(F50.b.f((F50.b.a) rVar.q("diff", null, e60.C0802s.z, F50.b.a.HISTOGRAM)));
    }

    public static boolean J(int i) {
        return e60.AbstractC0773A.n.d(i);
    }

    public static boolean Q(int i) {
        return (i == 0 || e60.AbstractC0773A.j.d(i)) ? false : true;
    }

    public static h60.C0996h<q60.C1459a> v(t60.C1596b c1596b, t60.C1596b c1596b2, t60.C1596b c1596b3) {
        return new h60.C0996h<>(java.util.Arrays.asList(new q60.C1459a(c1596b == null ? null : c1596b.l()), new q60.C1459a(c1596b2 == null ? null : c1596b2.l()), new q60.C1459a(c1596b3 != null ? c1596b3.l() : null)));
    }

    public static java.lang.String[] w() {
        return new java.lang.String[]{"BASE", "OURS", "THEIRS"};
    }

    public java.util.Map<java.lang.String, h60.C1000l.a> A() {
        if (this.t.isEmpty()) {
            return null;
        }
        return this.t;
    }

    public java.util.Map<java.lang.String, h60.C0996h<? extends F50.t>> D() {
        return this.s;
    }

    public java.util.List<java.lang.String> E() {
        return this.p;
    }

    public final F50.q F(e60.M m, D50.b bVar) throws H50.C0241b, java.io.IOException {
        return m.w(e60.M.P0()) ? new F50.q(new byte[0]) : F50.q.p(v60.D.f().b(d(), this.b.X(m, 3), bVar.c("merge")), 52428800);
    }

    public java.util.Map<java.lang.String, G50.j> G() {
        return this.q;
    }

    public java.util.List<java.lang.String> H() {
        return this.o;
    }

    public final e60.M I(v60.h0 h0Var, D50.b bVar) throws java.io.IOException {
        try {
            v60.D.a aVarA = v60.D.f().a(d(), h0Var.g(), h0Var.f(), bVar.c("merge"));
            try {
                e60.M mG = c().g(3, aVarA.a(), aVarA);
                aVarA.close();
                return mG;
            } finally {
            }
        } finally {
        }
    }

    public final boolean K() {
        boolean z = false;
        if (this.v) {
            return false;
        }
        int iO0 = this.k.o0(3);
        int iO02 = this.k.o0(1);
        if (Q(iO0) && (iO02 != iO0 || !this.k.I0(3, 1))) {
            z = true;
        }
        if (z) {
            this.t.put(this.k.m0(), h60.C1000l.a.DIRTY_INDEX);
        }
        return z;
    }

    public final boolean L(t60.AbstractC1603i abstractC1603i, G50.j jVar) throws java.io.IOException {
        boolean zY0;
        if (abstractC1603i == null) {
            return false;
        }
        int iO0 = this.k.o0(4);
        int iO02 = this.k.o0(1);
        if (jVar != null) {
            zY0 = abstractC1603i.z0(jVar, true, this.b);
        } else {
            zY0 = abstractC1603i.y0(iO02);
            if (!zY0 && Q(iO0)) {
                zY0 = !this.k.I0(4, 1);
            }
        }
        boolean z = (zY0 && iO0 == 16384 && iO02 == 0) ? false : zY0;
        if (z) {
            this.t.put(this.k.m0(), h60.C1000l.a.DIRTY_WORKTREE);
        }
        return z;
    }

    public final G50.j M(G50.j jVar) {
        G50.j jVar2 = new G50.j(jVar.r(), jVar.s());
        jVar2.I(jVar.j());
        jVar2.N(jVar.o());
        jVar2.K(jVar.l());
        jVar2.L(jVar.m());
        this.m.k(jVar2);
        return jVar2;
    }

    public final int N(int i, int i2, int i3) {
        return i2 == i3 ? i2 : i == i2 ? i3 == e60.AbstractC0773A.o.f() ? i2 : i3 : i == i3 ? i2 == e60.AbstractC0773A.o.f() ? i3 : i2 : e60.AbstractC0773A.o.f();
    }

    public boolean O(t60.C1601g c1601g, boolean z) throws H50.A, java.io.IOException {
        boolean z2 = this.k.F0() > 4;
        boolean z3 = c1601g.r() != null;
        while (c1601g.k1()) {
            if (!R((t60.C1596b) c1601g.v0(0, t60.C1596b.class), (t60.C1596b) c1601g.v0(1, t60.C1596b.class), (t60.C1596b) c1601g.v0(2, t60.C1596b.class), (G50.e) c1601g.v0(3, G50.e.class), z2 ? (t60.AbstractC1603i) c1601g.v0(4, t60.AbstractC1603i.class) : null, z, z3 ? c1601g.o() : I)) {
                t();
                return false;
            }
            if (c1601g.e1() && this.u) {
                c1601g.c();
            }
        }
        return true;
    }

    public boolean P(t60.AbstractC1595a abstractC1595a, m60.N n, m60.N n2, boolean z) throws H50.A, java.io.IOException {
        this.m = this.x.c();
        G50.e eVar = new G50.e(this.m);
        t60.C1600f c1600f = new t60.C1600f(this.a, this.b);
        this.k = c1600f;
        c1600f.b(abstractC1595a);
        this.k.a(n);
        this.k.a(n2);
        int iB = this.k.b(eVar);
        t60.AbstractC1603i abstractC1603i = this.y;
        if (abstractC1603i != null) {
            this.k.b(abstractC1603i);
            this.y.I0(this.k, iB);
        } else {
            this.k.Q1(u60.l.b);
        }
        if (!O(this.k, z)) {
            return false;
        }
        if (this.v) {
            this.m.e();
            this.m = null;
        } else {
            s();
            if (!this.m.b()) {
                t();
                throw new H50.C0255p();
            }
            this.m = null;
        }
        if (!H().isEmpty() || y()) {
            this.n = null;
            return false;
        }
        this.n = this.x.S(c());
        return true;
    }

    public boolean R(t60.C1596b c1596b, t60.C1596b c1596b2, t60.C1596b c1596b3, G50.e eVar, t60.AbstractC1603i abstractC1603i, boolean z, D50.b bVar) throws java.lang.Throwable {
        G50.j jVar;
        boolean z2;
        boolean z3;
        this.u = true;
        int iO0 = this.k.o0(1);
        int iO02 = this.k.o0(2);
        int iO03 = this.k.o0(0);
        boolean z4 = J(iO0) || J(iO02) || J(iO03);
        if (iO0 == 0 && iO02 == 0 && iO03 == 0) {
            return true;
        }
        if (K()) {
            return false;
        }
        if (eVar != null && eVar.L() != null) {
            jVar = eVar.L();
        } else if (Q(iO0)) {
            jVar = new G50.j(this.k.p0());
            jVar.N(this.k.V(1));
            jVar.I(this.k.z(1));
        } else {
            jVar = null;
        }
        G50.j jVar2 = jVar;
        if (Q(iO0) && Q(iO02) && this.k.I0(1, 2)) {
            if (iO0 == iO02) {
                M(jVar2);
                return true;
            }
            int iN = N(iO03, iO0, iO02);
            if (iN != e60.AbstractC0773A.o.f()) {
                if (iN == iO0) {
                    M(jVar2);
                } else {
                    if (L(abstractC1603i, jVar2)) {
                        return false;
                    }
                    r(this.k.m0(), o(this.k.p0(), c1596b3, 0, java.time.Instant.EPOCH, 0L), bVar);
                }
                return true;
            }
            byte[] bArrP0 = this.k.p0();
            java.time.Instant instant = java.time.Instant.EPOCH;
            o(bArrP0, c1596b, 1, instant, 0L);
            o(this.k.p0(), c1596b2, 2, instant, 0L);
            o(this.k.p0(), c1596b3, 3, instant, 0L);
            this.o.add(this.k.m0());
            this.s.put(this.k.m0(), new h60.C0996h<>(java.util.Collections.emptyList()));
            return true;
        }
        if (iO03 == iO02 && this.k.I0(0, 2)) {
            if (jVar2 != null) {
                M(jVar2);
            }
            return true;
        }
        if (iO03 == iO0 && this.k.I0(0, 1)) {
            if (L(abstractC1603i, jVar2)) {
                return false;
            }
            if (Q(iO02)) {
                G50.j jVarO = o(this.k.p0(), c1596b3, 0, java.time.Instant.EPOCH, 0L);
                if (jVarO != null) {
                    r(this.k.m0(), jVarO, bVar);
                }
                return true;
            }
            if (this.k.F0() > 4 && this.k.o0(4) == 0) {
                return true;
            }
            if (iO02 != 0 && iO02 == iO03) {
                return true;
            }
            q(this.k.m0(), Q(iO0), bVar);
            return true;
        }
        if (this.k.e1()) {
            if (Q(iO0) && !Q(iO02)) {
                if (Q(iO03)) {
                    z3 = false;
                    o(this.k.p0(), c1596b, 1, java.time.Instant.EPOCH, 0L);
                } else {
                    z3 = false;
                }
                o(this.k.p0(), c1596b2, 2, java.time.Instant.EPOCH, 0L);
                this.o.add(this.k.m0());
                this.u = z3;
                return true;
            }
            if (Q(iO02) && !Q(iO0)) {
                if (Q(iO03)) {
                    z2 = false;
                    o(this.k.p0(), c1596b, 1, java.time.Instant.EPOCH, 0L);
                } else {
                    z2 = false;
                }
                o(this.k.p0(), c1596b3, 3, java.time.Instant.EPOCH, 0L);
                this.o.add(this.k.m0());
                this.u = z2;
                return true;
            }
            if (!Q(iO0)) {
                return true;
            }
        }
        if (Q(iO0) && Q(iO02)) {
            boolean zL = L(abstractC1603i, jVar2);
            if (!bVar.a() && zL) {
                return false;
            }
            if (z4 && z) {
                o(this.k.p0(), c1596b2, 0, java.time.Instant.EPOCH, 0L);
                return true;
            }
            if (z4) {
                byte[] bArrP02 = this.k.p0();
                java.time.Instant instant2 = java.time.Instant.EPOCH;
                o(bArrP02, c1596b, 1, instant2, 0L);
                o(this.k.p0(), c1596b2, 2, instant2, 0L);
                o(this.k.p0(), c1596b3, 3, instant2, 0L);
                h60.C0996h<q60.C1459a> c0996hV = v(c1596b, c1596b2, c1596b3);
                c0996hV.h(true);
                this.s.put(this.k.m0(), c0996hV);
                this.o.add(this.k.m0());
                return true;
            }
            if (!bVar.a()) {
                byte[] bArrP03 = this.k.p0();
                java.time.Instant instant3 = java.time.Instant.EPOCH;
                o(bArrP03, c1596b, 1, instant3, 0L);
                o(this.k.p0(), c1596b2, 2, instant3, 0L);
                o(this.k.p0(), c1596b3, 3, instant3, 0L);
                this.o.add(this.k.m0());
                return true;
            }
            if (zL) {
                return false;
            }
            h60.C0996h<F50.q> c0996hU = u(c1596b, c1596b2, c1596b3, bVar);
            if (z) {
                c0996hU.h(false);
            }
            V(c1596b, c1596b2, c1596b3, c0996hU, bVar);
            java.lang.String strM0 = this.k.m0();
            if (c0996hU.d() && !z) {
                this.o.add(strM0);
            }
            this.p.add(strM0);
            p(strM0, bVar);
        } else if (iO0 != iO02 && ((iO0 != 0 && !this.k.I0(0, 1)) || (iO02 != 0 && !this.k.I0(0, 2)))) {
            if (z4 && z) {
                o(this.k.p0(), c1596b2, 0, java.time.Instant.EPOCH, 0L);
            } else if (z4) {
                byte[] bArrP04 = this.k.p0();
                java.time.Instant instant4 = java.time.Instant.EPOCH;
                o(bArrP04, c1596b, 1, instant4, 0L);
                o(this.k.p0(), c1596b2, 2, instant4, 0L);
                o(this.k.p0(), c1596b3, 3, instant4, 0L);
                h60.C0996h<q60.C1459a> c0996hV2 = v(c1596b, c1596b2, c1596b3);
                c0996hV2.h(true);
                this.s.put(this.k.m0(), c0996hV2);
                this.o.add(this.k.m0());
            } else {
                h60.C0996h<F50.q> c0996hU2 = u(c1596b, c1596b2, c1596b3, bVar);
                if (!z) {
                    byte[] bArrP05 = this.k.p0();
                    java.time.Instant instant5 = java.time.Instant.EPOCH;
                    o(bArrP05, c1596b, 1, instant5, 0L);
                    o(this.k.p0(), c1596b2, 2, instant5, 0L);
                    G50.j jVarO2 = o(this.k.p0(), c1596b3, 3, instant5, 0L);
                    if (iO0 == 0) {
                        if (L(abstractC1603i, jVar2)) {
                            return false;
                        }
                        if (Q(iO02) && jVarO2 != null) {
                            r(this.k.m0(), jVarO2, bVar);
                        }
                    }
                    this.o.add(this.k.m0());
                    this.s.put(this.k.m0(), c0996hU2);
                    return true;
                }
                c0996hU2.h(false);
                V(c1596b, c1596b2, c1596b3, c0996hU2, bVar);
            }
        }
        return true;
    }

    public void S(java.lang.String[] strArr) {
        this.l = strArr;
    }

    public void T(G50.d dVar) {
        this.x = dVar;
        this.w = false;
    }

    public void U(t60.AbstractC1603i abstractC1603i) {
        this.y = abstractC1603i;
    }

    public final void V(t60.C1596b c1596b, t60.C1596b c1596b2, t60.C1596b c1596b3, h60.C0996h<F50.q> c0996h, D50.b bVar) throws java.lang.Throwable {
        v60.h0 h0Var = null;
        java.io.File fileW = null;
        try {
            v60.h0 h0VarX = x(c0996h);
            try {
                if (!this.v) {
                    fileW = W(h0VarX, bVar);
                }
                if (c0996h.d()) {
                    byte[] bArrP0 = this.k.p0();
                    java.time.Instant instant = java.time.Instant.EPOCH;
                    o(bArrP0, c1596b, 1, instant, 0L);
                    o(this.k.p0(), c1596b2, 2, instant, 0L);
                    o(this.k.p0(), c1596b3, 3, instant, 0L);
                    this.s.put(this.k.m0(), c0996h);
                    if (h0VarX != null) {
                        h0VarX.b();
                        return;
                    }
                    return;
                }
                G50.j jVar = new G50.j(this.k.m0());
                int iN = N(this.k.o0(0), this.k.o0(1), this.k.o0(2));
                jVar.I(iN == e60.AbstractC0773A.o.f() ? e60.AbstractC0773A.l : e60.AbstractC0773A.e(iN));
                if (fileW != null) {
                    jVar.K(i().P().E(fileW));
                    jVar.L((int) fileW.length());
                }
                jVar.N(I(h0VarX, bVar));
                this.m.k(jVar);
                if (h0VarX != null) {
                    h0VarX.b();
                }
            } catch (java.lang.Throwable th) {
                th = th;
                h0Var = h0VarX;
                if (h0Var != null) {
                    h0Var.b();
                }
                throw th;
            }
        } catch (java.lang.Throwable th2) {
            th = th2;
        }
    }

    /* JADX WARN: Finally extract failed */
    public final java.io.File W(v60.h0 h0Var, D50.b bVar) throws H50.A, java.io.IOException {
        java.io.File fileI0 = i().I0();
        v60.AbstractC1745f abstractC1745fP = i().P();
        java.io.File file = new java.io.File(fileI0, this.k.m0());
        java.io.File parentFile = file.getParentFile();
        if (!abstractC1745fP.o(parentFile)) {
            parentFile.mkdirs();
        }
        try {
            java.io.OutputStream outputStreamK = w60.g.k(new java.io.BufferedOutputStream(new java.io.FileOutputStream(file)), w60.g.g(t60.C1601g.a.CHECKOUT_OP, this.A, bVar));
            try {
                h0Var.B(outputStreamK, null);
                if (outputStreamK != null) {
                    outputStreamK.close();
                }
                return file;
            } catch (java.lang.Throwable th) {
                if (outputStreamK != null) {
                    outputStreamK.close();
                }
                throw th;
            }
        } finally {
        }
    }

    @Override // h60.AbstractC0998j
    public e60.M e() {
        e60.M m = this.n;
        if (m == null) {
            return null;
        }
        return m.a0();
    }

    @Override // h60.AbstractC0998j
    public boolean h() throws java.io.IOException {
        if (this.w) {
            this.x = i().g1();
        }
        if (!this.v) {
            this.C = new java.util.HashMap();
        }
        try {
            t60.AbstractC1595a abstractC1595aM = m();
            m60.N[] nArr = this.g;
            return P(abstractC1595aM, nArr[0], nArr[1], false);
        } finally {
            this.C = null;
            if (this.w) {
                this.x.O();
            }
        }
    }

    public final G50.j o(byte[] bArr, t60.C1596b c1596b, int i, java.time.Instant instant, long j) {
        if (c1596b == null || c1596b.k().equals(e60.AbstractC0773A.j)) {
            return null;
        }
        G50.j jVar = new G50.j(bArr, i);
        jVar.I(c1596b.k());
        jVar.N(c1596b.l());
        jVar.K(instant);
        jVar.M(j);
        this.m.k(jVar);
        return jVar;
    }

    public void p(java.lang.String str, D50.b bVar) throws java.io.IOException {
        if (this.C != null) {
            this.C.put(str, new G50.g.a(w60.g.g(t60.C1601g.a.CHECKOUT_OP, this.A, bVar), this.k.P(e60.C0805v.r0)));
        }
    }

    public void q(java.lang.String str, boolean z, D50.b bVar) throws java.io.IOException {
        this.r.add(str);
        if (z) {
            p(str, bVar);
        }
    }

    public void r(java.lang.String str, G50.j jVar, D50.b bVar) throws java.io.IOException {
        this.q.put(str, jVar);
        p(str, bVar);
    }

    public final void s() throws H50.A, java.io.IOException {
        for (int size = this.r.size() - 1; size >= 0; size--) {
            java.lang.String str = this.r.get(size);
            java.io.File file = new java.io.File(i().I0(), str);
            if (!file.delete() && !file.isDirectory()) {
                this.t.put(str, h60.C1000l.a.COULD_NOT_DELETE);
            }
            this.p.add(str);
        }
        for (java.util.Map.Entry<java.lang.String, G50.j> entry : this.q.entrySet()) {
            G50.j value = entry.getValue();
            if (value.j() == e60.AbstractC0773A.n) {
                new java.io.File(i().I0(), entry.getKey()).mkdirs();
            } else {
                G50.g.f(this.a, value, this.b, false, this.C.get(entry.getKey()));
                this.p.add(entry.getKey());
            }
        }
    }

    public void t() throws H50.A, java.io.IOException {
        if (this.v) {
            this.p.clear();
            return;
        }
        G50.d dVarF2 = i().f2();
        java.util.Iterator<java.lang.String> it = this.p.iterator();
        while (it.hasNext()) {
            java.lang.String next = it.next();
            G50.j jVarQ = dVarF2.q(next);
            if (jVarQ != null) {
                G50.g.f(this.a, jVarQ, this.b, false, this.C.get(next));
            }
            it.remove();
        }
    }

    public final h60.C0996h<F50.q> u(t60.C1596b c1596b, t60.C1596b c1596b2, t60.C1596b c1596b3, D50.b bVar) throws java.io.IOException {
        try {
            return this.z.b(F50.r.a, c1596b == null ? F50.q.c : F(c1596b.l(), bVar), c1596b2 == null ? F50.q.c : F(c1596b2.l(), bVar), c1596b3 == null ? F50.q.c : F(c1596b3.l(), bVar));
        } catch (H50.C0241b unused) {
            h60.C0996h<F50.q> c0996h = new h60.C0996h<>(java.util.Collections.emptyList());
            c0996h.h(true);
            return c0996h;
        }
    }

    public final v60.h0 x(h60.C0996h<F50.q> c0996h) throws java.io.IOException {
        v60.h0.e eVar = new v60.h0.e(this.a != null ? i().B() : null, this.B);
        try {
            new h60.C0993e().d(eVar, c0996h, java.util.Arrays.asList(this.l), java.nio.charset.StandardCharsets.UTF_8);
            eVar.close();
            return eVar;
        } catch (java.lang.Throwable th) {
            eVar.b();
            throw th;
        }
    }

    public boolean y() {
        return !this.t.isEmpty();
    }

    public java.lang.String[] z() {
        return this.l;
    }

    public C1000l(e60.n0 n0Var) {
        this(n0Var, false);
    }

    public C1000l(e60.T t, e60.r rVar) {
        super(t);
        this.o = new java.util.ArrayList();
        this.p = new java.util.LinkedList();
        this.q = new java.util.HashMap();
        this.r = new java.util.ArrayList();
        this.s = new java.util.HashMap();
        this.t = new java.util.HashMap();
        this.z = C(rVar);
        this.l = w();
        this.v = true;
        this.w = false;
        this.x = G50.d.B();
    }
}
