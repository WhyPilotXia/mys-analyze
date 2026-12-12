package org.eclipse.jgit.transport;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class P0 {
    public static volatile /* synthetic */ int[] e0;
    public org.eclipse.jgit.transport.AbstractC1314a0 B;
    public java.util.Map<java.lang.String, e60.InterfaceC0783b0> C;
    public java.util.Set<e60.M> D;
    public java.util.Set<java.lang.String> E;
    public java.lang.String F;
    public java.util.Set<e60.M> G;
    public java.util.List<org.eclipse.jgit.transport.M0> H;
    public long I;
    public long J;
    public java.lang.StringBuilder K;
    public boolean L;
    public boolean M;
    public U50.C0427z0 N;
    public boolean O;
    public long P;
    public java.lang.Long R;
    public org.eclipse.jgit.transport.E0 S;
    public org.eclipse.jgit.transport.C1330f1 T;
    public org.eclipse.jgit.transport.C0 U;
    public org.eclipse.jgit.transport.Q0 V;
    public org.eclipse.jgit.transport.InterfaceC1353n0 X;
    public final e60.n0 a;
    public org.eclipse.jgit.transport.InterfaceC1332g0 a0;
    public final m60.O b;
    public boolean b0;
    public boolean c0;
    public boolean d;
    public java.util.List<java.lang.String> d0;
    public e60.K e;
    public boolean f;
    public boolean g;
    public boolean h;
    public boolean i;
    public boolean j;
    public boolean k;
    public boolean l;
    public e60.X n;
    public org.eclipse.jgit.transport.InterfaceC1316b o;
    public org.eclipse.jgit.transport.T0 p;
    public int q;
    public w60.h r;
    public w60.w s;
    public java.io.OutputStream t;
    public java.io.InputStream u;
    public java.io.OutputStream v;
    public java.io.OutputStream w;
    public org.eclipse.jgit.transport.C1321c1 x;
    public org.eclipse.jgit.transport.C1323d0 y;
    public org.eclipse.jgit.transport.C1326e0 z;
    public boolean c = true;
    public boolean m = true;
    public final org.eclipse.jgit.transport.P0.f A = new org.eclipse.jgit.transport.P0.f();
    public long Q = -1;
    public org.eclipse.jgit.transport.r W = new a60.C0510a();
    public org.eclipse.jgit.transport.N0 Y = new org.eclipse.jgit.transport.P0.a();
    public org.eclipse.jgit.transport.H1 Z = new org.eclipse.jgit.transport.P0.d(this, null);

    public class a implements org.eclipse.jgit.transport.N0 {
        public a() {
        }
    }

    public class b extends w60.n {
        public b(java.io.InputStream inputStream, long j) {
            super(inputStream, j);
        }

        @Override // w60.n
        public void a() throws H50.O {
            throw new H50.O(this.b);
        }
    }

    public class c extends org.eclipse.jgit.transport.P0.i {
        public c() {
        }

        @Override // org.eclipse.jgit.transport.P0.i
        public void a(java.lang.String str) throws java.io.IOException {
            if (org.eclipse.jgit.transport.P0.this.b0) {
                org.eclipse.jgit.transport.P0.this.z.k(java.lang.String.valueOf(str) + b60.C0535b.h);
                return;
            }
            if (org.eclipse.jgit.transport.P0.this.w != null) {
                org.eclipse.jgit.transport.P0.this.w.write(e60.C0805v.b(java.lang.String.valueOf(str) + b60.C0535b.h));
            }
        }
    }

    public class d implements org.eclipse.jgit.transport.H1 {
        public d() {
        }

        @Override // org.eclipse.jgit.transport.H1
        public void a(java.lang.Throwable th) throws java.io.IOException {
            org.eclipse.jgit.transport.P0.this.v0(th);
        }

        public /* synthetic */ d(org.eclipse.jgit.transport.P0 p0, org.eclipse.jgit.transport.P0.d dVar) {
            this();
        }
    }

    @java.lang.Deprecated
    public static class e {
        public final c60.C0572a a;

        public e(java.lang.String str) {
            this.a = c60.C0572a.a(str);
        }

        public java.util.Set<java.lang.String> a() {
            return this.a.b();
        }

        public java.lang.String b() {
            return this.a.c();
        }
    }

    public class g implements java.lang.AutoCloseable {
        public g() {
        }

        @Override // java.lang.AutoCloseable
        public void close() {
            org.eclipse.jgit.transport.InterfaceC1332g0 interfaceC1332g0 = org.eclipse.jgit.transport.P0.this.a0;
            org.eclipse.jgit.transport.P0 p0 = org.eclipse.jgit.transport.P0.this;
            interfaceC1332g0.b(p0, p0.s(org.eclipse.jgit.transport.M0.a.OK));
        }

        public /* synthetic */ g(org.eclipse.jgit.transport.P0 p0, org.eclipse.jgit.transport.P0.g gVar) {
            this();
        }
    }

    public static class h {
        public final boolean a = true;
        public final boolean b;
        public final boolean c;
        public final boolean d;
        public final boolean e;
        public final long f;
        public final long g;
        public final org.eclipse.jgit.transport.C1330f1 h;

        public h(e60.r rVar) {
            this.b = !rVar.p(e60.C0802s.f, "denydeletes", false);
            this.c = !rVar.p(e60.C0802s.f, "denynonfastforwards", false);
            this.d = rVar.p("repack", "usedeltabaseoffset", true);
            this.e = rVar.p(e60.C0802s.f, "pushoptions", false);
            this.f = rVar.u(e60.C0802s.f, "maxCommandBytes", 3145728L);
            this.g = rVar.u(e60.C0802s.f, "maxCommandDiscardBytes", -1L);
            this.h = org.eclipse.jgit.transport.C1330f1.d.a(rVar);
        }
    }

    public static abstract class i {
        public abstract void a(java.lang.String str) throws java.io.IOException;
    }

    public P0(e60.n0 n0Var) {
        this.a = n0Var;
        m60.O o = new m60.O(n0Var);
        this.b = o;
        o.Q2(false);
        this.e = ((org.eclipse.jgit.transport.C1363q1) n0Var.z().l(org.eclipse.jgit.transport.C1363q1.q)).l();
        org.eclipse.jgit.transport.P0.h hVar = (org.eclipse.jgit.transport.P0.h) n0Var.z().l(new e60.r.b() { // from class: org.eclipse.jgit.transport.O0
            @Override // e60.r.b
            public final java.lang.Object a(e60.r rVar) {
                return new org.eclipse.jgit.transport.P0.h(rVar);
            }
        });
        this.f = hVar.a;
        this.g = true;
        this.h = hVar.b;
        this.i = hVar.c;
        this.l = hVar.d;
        this.j = hVar.e;
        this.I = hVar.f;
        this.J = hVar.g;
        this.o = org.eclipse.jgit.transport.InterfaceC1316b.a;
        this.p = org.eclipse.jgit.transport.T0.a;
        this.D = new java.util.HashSet();
        this.G = new java.util.HashSet();
        this.T = hVar.h;
        this.X = org.eclipse.jgit.transport.InterfaceC1353n0.a;
        this.a0 = org.eclipse.jgit.transport.InterfaceC1332g0.a;
    }

    public static /* synthetic */ int[] a() {
        int[] iArr = e0;
        if (iArr != null) {
            return iArr;
        }
        int[] iArr2 = new int[org.eclipse.jgit.transport.M0.a.valuesCustom().length];
        try {
            iArr2[org.eclipse.jgit.transport.M0.a.LOCK_FAILURE.ordinal()] = 8;
        } catch (java.lang.NoSuchFieldError unused) {
        }
        try {
            iArr2[org.eclipse.jgit.transport.M0.a.NOT_ATTEMPTED.ordinal()] = 1;
        } catch (java.lang.NoSuchFieldError unused2) {
        }
        try {
            iArr2[org.eclipse.jgit.transport.M0.a.OK.ordinal()] = 9;
        } catch (java.lang.NoSuchFieldError unused3) {
        }
        try {
            iArr2[org.eclipse.jgit.transport.M0.a.REJECTED_CURRENT_BRANCH.ordinal()] = 5;
        } catch (java.lang.NoSuchFieldError unused4) {
        }
        try {
            iArr2[org.eclipse.jgit.transport.M0.a.REJECTED_MISSING_OBJECT.ordinal()] = 6;
        } catch (java.lang.NoSuchFieldError unused5) {
        }
        try {
            iArr2[org.eclipse.jgit.transport.M0.a.REJECTED_NOCREATE.ordinal()] = 2;
        } catch (java.lang.NoSuchFieldError unused6) {
        }
        try {
            iArr2[org.eclipse.jgit.transport.M0.a.REJECTED_NODELETE.ordinal()] = 3;
        } catch (java.lang.NoSuchFieldError unused7) {
        }
        try {
            iArr2[org.eclipse.jgit.transport.M0.a.REJECTED_NONFASTFORWARD.ordinal()] = 4;
        } catch (java.lang.NoSuchFieldError unused8) {
        }
        try {
            iArr2[org.eclipse.jgit.transport.M0.a.REJECTED_OTHER_REASON.ordinal()] = 7;
        } catch (java.lang.NoSuchFieldError unused9) {
        }
        e0 = iArr2;
        return iArr2;
    }

    public static org.eclipse.jgit.transport.M0 j0(java.lang.String str) throws H50.F {
        if (str == null || str.length() < 83) {
            throw new H50.F(P50.a.d().P3);
        }
        java.lang.String strSubstring = str.substring(0, 40);
        java.lang.String strSubstring2 = str.substring(41, 81);
        try {
            e60.M mJ0 = e60.M.J0(strSubstring);
            e60.M mJ02 = e60.M.J0(strSubstring2);
            java.lang.String strSubstring3 = str.substring(82);
            if (e60.n0.c1(strSubstring3)) {
                return new org.eclipse.jgit.transport.M0(mJ0, mJ02, strSubstring3);
            }
            throw new H50.F(P50.a.d().P3);
        } catch (H50.C0256q e2) {
            throw new H50.F(P50.a.d().P3, e2);
        }
    }

    public long A() {
        java.lang.Long l = this.R;
        if (l != null) {
            return l.longValue();
        }
        throw new java.lang.IllegalStateException(P50.a.d().Q8);
    }

    public void A0(boolean z) {
        this.f = z;
    }

    public java.lang.String B() {
        return org.eclipse.jgit.transport.h2.e(this.E, this.F);
    }

    public void B0(boolean z) {
        this.g = z;
    }

    public org.eclipse.jgit.transport.InterfaceC1332g0 C() {
        return this.a0;
    }

    public void C0(boolean z) {
        this.i = z;
    }

    public org.eclipse.jgit.transport.InterfaceC1353n0 D() {
        return this.X;
    }

    public void D0(boolean z) {
        this.j = z;
    }

    public org.eclipse.jgit.transport.C0 E() {
        return this.U;
    }

    public void E0(boolean z) {
        this.m = z;
    }

    public final org.eclipse.jgit.transport.E0 F() {
        if (this.S == null) {
            this.S = new org.eclipse.jgit.transport.E0(this.a, this.T);
        }
        return this.S;
    }

    public void F0(boolean z) {
        this.k = z;
    }

    @A50.b
    public java.util.List<java.lang.String> G() {
        if (W() && this.c0) {
            return java.util.Collections.unmodifiableList(this.d0);
        }
        return null;
    }

    public void G0(boolean z) {
        this.c = z;
    }

    @A50.b
    public org.eclipse.jgit.transport.Q0 H() {
        return this.V;
    }

    public void H0(boolean z) {
        if (z && this.e == null) {
            P0(new e60.K());
        } else {
            if (z || this.e == null) {
                return;
            }
            P0(null);
        }
    }

    public org.eclipse.jgit.transport.T0 I() {
        return this.p;
    }

    public void I0(boolean z) {
        this.O = z;
    }

    public e60.X J() {
        return this.n;
    }

    @java.lang.Deprecated
    public void J0(boolean z) {
    }

    public e60.n0 K() {
        return this.a;
    }

    public void K0(boolean z) {
        this.d = z;
    }

    public m60.O L() {
        return this.b;
    }

    public void L0(long j) {
        this.I = j;
    }

    public int M() {
        return this.q;
    }

    public void M0(long j) {
        this.J = j;
    }

    public org.eclipse.jgit.transport.H1 N() {
        return this.Z;
    }

    public void N0(long j) {
        this.P = j;
    }

    public final boolean O() {
        return !this.H.isEmpty();
    }

    public void O0(long j) {
        if (j < 0) {
            throw new java.lang.IllegalArgumentException(java.text.MessageFormat.format(P50.a.d().D9, java.lang.Long.valueOf(j)));
        }
        this.Q = j;
    }

    public final boolean P() {
        return this.K != null;
    }

    public void P0(e60.K k) {
        this.e = k;
    }

    public boolean Q() {
        return this.R != null;
    }

    public void Q0(org.eclipse.jgit.transport.InterfaceC1332g0 interfaceC1332g0) {
        if (interfaceC1332g0 == null) {
            interfaceC1332g0 = org.eclipse.jgit.transport.InterfaceC1332g0.a;
        }
        this.a0 = interfaceC1332g0;
    }

    public void R(java.io.InputStream inputStream, java.io.OutputStream outputStream, java.io.OutputStream outputStream2) {
        this.t = outputStream;
        this.u = inputStream;
        this.v = outputStream;
        this.w = outputStream2;
        if (this.q > 0) {
            this.r = new w60.h(java.lang.String.valueOf(java.lang.Thread.currentThread().getName()) + "-Timer");
            this.s = new w60.w(this.u, this.r);
            w60.x xVar = new w60.x(this.v, this.r);
            this.s.e(this.q * 1000);
            xVar.d(this.q * 1000);
            this.u = this.s;
            this.v = xVar;
        }
        this.y = new org.eclipse.jgit.transport.C1323d0(this.u);
        org.eclipse.jgit.transport.C1326e0 c1326e0 = new org.eclipse.jgit.transport.C1326e0(this.v);
        this.z = c1326e0;
        c1326e0.f(false);
        this.E = new java.util.HashSet();
        this.H = new java.util.ArrayList();
    }

    public void R0(org.eclipse.jgit.transport.InterfaceC1353n0 interfaceC1353n0) {
        if (interfaceC1353n0 == null) {
            interfaceC1353n0 = org.eclipse.jgit.transport.InterfaceC1353n0.a;
        }
        this.X = interfaceC1353n0;
    }

    public boolean S() {
        return this.h;
    }

    public void S0(org.eclipse.jgit.transport.C0 c0) {
        this.U = c0;
    }

    public boolean T() {
        return this.f;
    }

    public void T0(@A50.b java.util.List<java.lang.String> list) {
        this.c0 = list != null;
        this.d0 = list;
    }

    public boolean U() {
        return this.g;
    }

    public void U0(org.eclipse.jgit.transport.N0 n0) {
        this.Y = n0;
    }

    public boolean V() {
        return this.i;
    }

    public void V0(org.eclipse.jgit.transport.T0 t0) {
        if (t0 == null) {
            t0 = org.eclipse.jgit.transport.T0.a;
        }
        this.p = t0;
    }

    public boolean W() {
        return this.j;
    }

    public void W0(e60.X x) {
        this.n = x;
    }

    public boolean X() {
        return this.m;
    }

    public void X0(org.eclipse.jgit.transport.C1330f1 c1330f1) {
        this.T = c1330f1;
    }

    public boolean Y() {
        return this.k;
    }

    public void Y0(int i2) {
        this.q = i2;
    }

    public boolean Z() {
        return this.c;
    }

    public void Z0(org.eclipse.jgit.transport.H1 h1) {
        this.Z = h1;
    }

    public final boolean a0(java.lang.String str) {
        return this.E.contains(str);
    }

    public final void a1() throws java.io.IOException {
        U50.C0427z0 c0427z0 = this.N;
        if (c0427z0 != null) {
            c0427z0.b();
            this.N = null;
        }
    }

    public boolean b0() {
        return this.e != null;
    }

    public final void b1() {
        for (org.eclipse.jgit.transport.M0 m0 : this.H) {
            e60.InterfaceC0783b0 interfaceC0783b0M = m0.m();
            if (m0.p() == org.eclipse.jgit.transport.M0.a.NOT_ATTEMPTED) {
                org.eclipse.jgit.transport.M0.b bVarQ = m0.q();
                org.eclipse.jgit.transport.M0.b bVar = org.eclipse.jgit.transport.M0.b.DELETE;
                if (bVarQ == bVar) {
                    if (!U()) {
                        m0.D(org.eclipse.jgit.transport.M0.a.REJECTED_NODELETE);
                    } else if (!S() && interfaceC0783b0M.getName().startsWith(e60.C0805v.B)) {
                        m0.D(org.eclipse.jgit.transport.M0.a.REJECTED_NODELETE);
                    }
                }
                if (m0.q() == org.eclipse.jgit.transport.M0.b.CREATE) {
                    if (!T()) {
                        m0.D(org.eclipse.jgit.transport.M0.a.REJECTED_NOCREATE);
                    } else if (interfaceC0783b0M != null && !V()) {
                        m0.D(org.eclipse.jgit.transport.M0.a.REJECTED_NONFASTFORWARD);
                    } else if (interfaceC0783b0M != null) {
                        m0.E(org.eclipse.jgit.transport.M0.a.REJECTED_OTHER_REASON, P50.a.d().L9);
                    }
                }
                if (m0.q() == bVar && interfaceC0783b0M != null) {
                    e60.M mA = interfaceC0783b0M.a();
                    if (mA == null) {
                        mA = e60.M.P0();
                    }
                    if (!e60.M.P0().w(m0.k()) && !mA.w(m0.k())) {
                        m0.E(org.eclipse.jgit.transport.M0.a.REJECTED_OTHER_REASON, P50.a.d().e6);
                    }
                }
                if (m0.q() == org.eclipse.jgit.transport.M0.b.UPDATE) {
                    if (interfaceC0783b0M == null) {
                        m0.E(org.eclipse.jgit.transport.M0.a.REJECTED_OTHER_REASON, P50.a.d().T7);
                    } else {
                        e60.M mA2 = interfaceC0783b0M.a();
                        if (mA2 == null) {
                            m0.E(org.eclipse.jgit.transport.M0.a.REJECTED_OTHER_REASON, P50.a.d().b1);
                        } else if (mA2.w(m0.k())) {
                            try {
                                m60.J jB2 = this.b.B2(m0.k());
                                try {
                                    m60.J jB22 = this.b.B2(m0.i());
                                    if ((jB2 instanceof m60.F) && (jB22 instanceof m60.F)) {
                                        try {
                                            if (this.b.F1((m60.F) jB2, (m60.F) jB22)) {
                                                m0.G();
                                            } else {
                                                m0.F(org.eclipse.jgit.transport.M0.b.UPDATE_NONFASTFORWARD);
                                            }
                                        } catch (java.io.IOException e2) {
                                            this.Y.b(m0, e2);
                                        }
                                    } else {
                                        m0.F(org.eclipse.jgit.transport.M0.b.UPDATE_NONFASTFORWARD);
                                    }
                                    if (m0.q() == org.eclipse.jgit.transport.M0.b.UPDATE_NONFASTFORWARD && !V()) {
                                        m0.D(org.eclipse.jgit.transport.M0.a.REJECTED_NONFASTFORWARD);
                                    }
                                } catch (java.io.IOException e3) {
                                    this.Y.c(m0, e3);
                                }
                            } catch (java.io.IOException e4) {
                                this.Y.d(m0, e4);
                            }
                        } else {
                            m0.E(org.eclipse.jgit.transport.M0.a.REJECTED_OTHER_REASON, P50.a.d().e6);
                        }
                    }
                }
                if (!m0.o().startsWith(e60.C0805v.G) || !e60.n0.c1(m0.o())) {
                    m0.E(org.eclipse.jgit.transport.M0.a.REJECTED_OTHER_REASON, P50.a.d().S4);
                }
            }
        }
    }

    public boolean c0() {
        return this.O;
    }

    public boolean d0() {
        return this.d;
    }

    public boolean e0() throws org.eclipse.jgit.transport.Z0 {
        j();
        return this.M;
    }

    public boolean f0() throws org.eclipse.jgit.transport.Z0 {
        j();
        return this.E.contains("side-band-64k");
    }

    public final boolean g() {
        for (org.eclipse.jgit.transport.M0 m0 : this.H) {
            if (m0.p() != org.eclipse.jgit.transport.M0.a.NOT_ATTEMPTED && m0.p() != org.eclipse.jgit.transport.M0.a.OK) {
                return true;
            }
        }
        return false;
    }

    public final boolean g0() {
        return b0() || c0() || !y().isEmpty();
    }

    public final void h() {
        e60.n0 n0VarK = K();
        if (n0VarK.z().p(e60.C0802s.f, e60.C0802s.C, true)) {
            n0VarK.b(e60.J.b);
        }
    }

    public final boolean h0() {
        java.util.Iterator<org.eclipse.jgit.transport.M0> it = this.H.iterator();
        while (it.hasNext()) {
            if (it.next().q() != org.eclipse.jgit.transport.M0.b.DELETE) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [e60.i, org.eclipse.jgit.transport.d1] */
    public final void i() throws java.io.IOException {
        e60.J j = e60.J.b;
        e60.J j2 = j;
        if (this.L) {
            j2 = j;
            if (!this.M) {
                ?? c1324d1 = new org.eclipse.jgit.transport.C1324d1(this.w);
                c1324d1.h(750L, java.util.concurrent.TimeUnit.MILLISECONDS);
                j2 = c1324d1;
            }
        }
        this.W.a(m(), this.D, j2);
    }

    public final java.io.InputStream i0() {
        java.io.InputStream inputStream = this.u;
        return this.Q >= 0 ? new org.eclipse.jgit.transport.P0.b(inputStream, this.Q) : inputStream;
    }

    public final void j() {
        if (this.E == null) {
            throw new org.eclipse.jgit.transport.Z0();
        }
    }

    public final void k() throws H50.C0257s, Z50.a.C0082a, java.io.IOException {
        e60.L lL0 = this.a.l0();
        e60.K k = this.e;
        if (k == null) {
            return;
        }
        java.util.Iterator<e60.C0774B> it = k.s().iterator();
        while (it.hasNext()) {
            Z50.a.a(new java.lang.String(lL0.i(it.next().a(), 3).c(), java.nio.charset.StandardCharsets.UTF_8));
        }
    }

    public final void k0(java.lang.String str) throws H50.F {
        try {
            this.G.add(e60.M.J0(str));
        } catch (H50.C0256q e2) {
            throw new H50.F(e2.getMessage(), e2);
        }
    }

    public final void l() throws java.io.IOException {
        java.io.OutputStream outputStream;
        if (this.L) {
            ((org.eclipse.jgit.transport.C1321c1) this.w).a();
            ((org.eclipse.jgit.transport.C1321c1) this.v).a();
            org.eclipse.jgit.transport.C1326e0 c1326e0 = new org.eclipse.jgit.transport.C1326e0(this.t);
            c1326e0.f(false);
            c1326e0.a();
        }
        if (this.c) {
            if (!this.L && (outputStream = this.w) != null) {
                outputStream.flush();
            }
            this.v.flush();
        }
    }

    public void l0(org.eclipse.jgit.transport.C1323d0 c1323d0) throws java.io.IOException {
        if (!this.c0) {
            return;
        }
        this.d0 = new java.util.ArrayList(4);
        while (true) {
            java.lang.String strJ = c1323d0.j();
            if (org.eclipse.jgit.transport.C1323d0.g(strJ)) {
                return;
            } else {
                this.d0.add(strJ);
            }
        }
    }

    public final org.eclipse.jgit.transport.r.a m() {
        org.eclipse.jgit.transport.r.a aVar = new org.eclipse.jgit.transport.r.a();
        aVar.f(this.O);
        aVar.g(x());
        aVar.i(this.a);
        aVar.h(this.B);
        aVar.j(this.b);
        return aVar;
    }

    public void m0(java.io.InputStream inputStream, java.io.OutputStream outputStream, java.io.OutputStream outputStream2) throws java.io.IOException {
        R(inputStream, outputStream, outputStream2);
        try {
            try {
                try {
                    w0();
                    try {
                        l();
                    } finally {
                    }
                } catch (java.lang.Throwable th) {
                    try {
                        l();
                        throw th;
                    } finally {
                    }
                }
            } catch (org.eclipse.jgit.transport.C1323d0.b e2) {
                java.lang.String str = P50.a.d().Wb;
                r(str);
                throw new H50.F(str, e2);
            }
        } catch (H50.F e3) {
            r(e3.getMessage());
            throw e3;
        }
    }

    public final void n() {
        if (this.L) {
            long jMax = this.J;
            if (jMax < 0) {
                jMax = java.lang.Math.max(this.I * 3, 3145728L);
            }
            try {
                new org.eclipse.jgit.transport.C1323d0(this.u, jMax).b();
            } catch (java.io.IOException unused) {
            }
        }
    }

    public final void n0() throws java.io.IOException {
        w60.w wVar = this.s;
        if (wVar != null) {
            wVar.e(this.q * 10000);
        }
        e60.J j = e60.J.b;
        e60.Y c1324d1 = (!this.L || this.M) ? j : new org.eclipse.jgit.transport.C1324d1(this.w);
        try {
            e60.T tK1 = this.a.k1();
            try {
                java.lang.String str = "jgit receive-pack";
                if (J() != null) {
                    str = "jgit receive-pack from " + J().h();
                }
                org.eclipse.jgit.transport.AbstractC1314a0 abstractC1314a0X = tK1.x(i0());
                this.B = abstractC1314a0X;
                boolean z = true;
                abstractC1314a0X.j0(true);
                this.B.r0(this.O);
                this.B.q0(this.O);
                org.eclipse.jgit.transport.AbstractC1314a0 abstractC1314a0 = this.B;
                if (this.c || d0()) {
                    z = false;
                }
                abstractC1314a0.k0(z);
                this.B.m0(d0());
                this.B.s0(this.e);
                this.B.o0(str);
                this.B.p0(this.P);
                this.N = this.B.U(j, c1324d1);
                this.R = java.lang.Long.valueOf(this.B.q());
                this.V = this.B.r();
                tK1.flush();
                tK1.close();
                w60.w wVar2 = this.s;
                if (wVar2 != null) {
                    wVar2.e(this.q * 1000);
                }
            } finally {
            }
        } finally {
        }
    }

    public final void o() {
        this.b0 = a0("report-status");
        this.c0 = a0("push-options");
        this.L = a0("side-band-64k");
        this.M = this.m && a0("quiet");
        if (this.L) {
            java.io.OutputStream outputStream = this.v;
            this.v = new org.eclipse.jgit.transport.C1321c1(1, org.eclipse.jgit.transport.C1321c1.h, outputStream);
            this.w = new org.eclipse.jgit.transport.C1321c1(2, org.eclipse.jgit.transport.C1321c1.h, outputStream);
            this.x = new org.eclipse.jgit.transport.C1321c1(3, org.eclipse.jgit.transport.C1321c1.h, outputStream);
            org.eclipse.jgit.transport.C1326e0 c1326e0 = new org.eclipse.jgit.transport.C1326e0(this.v);
            this.z = c1326e0;
            c1326e0.f(false);
        }
    }

    public void o0() throws H50.C0257s, Z50.a.C0082a, java.io.IOException {
        n0();
        if (g0()) {
            k();
            i();
        }
        this.B = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [e60.i, org.eclipse.jgit.transport.d1] */
    public void p() {
        java.util.List<org.eclipse.jgit.transport.M0> listS = s(org.eclipse.jgit.transport.M0.a.NOT_ATTEMPTED);
        if (listS.isEmpty()) {
            return;
        }
        e60.J j = e60.J.b;
        if (this.L) {
            ?? c1324d1 = new org.eclipse.jgit.transport.C1324d1(this.w);
            c1324d1.h(250L, java.util.concurrent.TimeUnit.MILLISECONDS);
            j = c1324d1;
        }
        e60.C0792h c0792hZ = this.a.m0().z();
        c0792hZ.D(V());
        c0792hZ.E(Y());
        c0792hZ.I(J());
        c0792hZ.J(org.eclipse.jgit.transport.W0.p, true);
        c0792hZ.b(listS);
        try {
            c0792hZ.G(E());
            c0792hZ.i(this.b, j);
        } catch (java.io.IOException e2) {
            this.Y.a(listS, e2);
        }
    }

    public void p0(java.io.InputStream inputStream, java.io.OutputStream outputStream, java.io.OutputStream outputStream2) throws java.io.IOException {
        R(inputStream, outputStream, outputStream2);
        try {
            w0();
            try {
                l();
            } finally {
            }
        } catch (java.lang.Throwable th) {
            try {
                l();
                throw th;
            } finally {
            }
        }
    }

    public final void q() {
        org.eclipse.jgit.transport.M0.c(this.H);
    }

    public final void q0() throws java.io.IOException {
        org.eclipse.jgit.transport.C1323d0 c1323d0 = this.I > 0 ? new org.eclipse.jgit.transport.C1323d0(this.u, this.I) : this.y;
        org.eclipse.jgit.transport.E0 e0F = F();
        boolean z = true;
        while (true) {
            try {
                try {
                    java.lang.String strJ = c1323d0.j();
                    if (org.eclipse.jgit.transport.C1323d0.g(strJ)) {
                        break;
                    }
                    if (strJ.length() < 48 || !strJ.startsWith("shallow ")) {
                        if (z) {
                            c60.C0572a c0572aA = c60.C0572a.a(strJ);
                            this.E = c0572aA.b();
                            strJ = c0572aA.c();
                            o();
                            if (strJ.equals("push-cert")) {
                                e0F.k(c1323d0, !Z());
                                z = false;
                            } else {
                                z = false;
                            }
                        }
                        if (strJ.equals(org.eclipse.jgit.transport.E0.n)) {
                            e0F.m(c1323d0);
                        } else {
                            org.eclipse.jgit.transport.M0 m0J0 = j0(strJ);
                            if (m0J0.o().equals("HEAD")) {
                                m0J0.D(org.eclipse.jgit.transport.M0.a.REJECTED_CURRENT_BRANCH);
                            } else {
                                m0J0.A(this.C.get(m0J0.o()));
                            }
                            this.H.add(m0J0);
                            if (e0F.d()) {
                                e0F.b(m0J0);
                            }
                        }
                    } else {
                        k0(strJ.substring(8, 48));
                    }
                } catch (java.io.EOFException e2) {
                    if (!this.H.isEmpty()) {
                        throw e2;
                    }
                    return;
                }
            } catch (java.lang.Throwable th) {
                n();
                throw th;
            }
        }
        this.U = e0F.c();
        if (O()) {
            l0(c1323d0);
        }
    }

    public final void r(java.lang.String str) throws java.io.IOException {
        org.eclipse.jgit.transport.C1321c1 c1321c1 = this.x;
        if (c1321c1 == null) {
            t0(str);
            return;
        }
        try {
            c1321c1.write(e60.C0805v.b(str));
            this.x.flush();
        } catch (java.io.IOException unused) {
        }
    }

    public final void r0() throws java.io.IOException {
        this.b.close();
        a1();
        this.s = null;
        this.u = null;
        this.v = null;
        this.w = null;
        this.y = null;
        this.z = null;
        this.C = null;
        this.H = null;
        w60.h hVar = this.r;
        if (hVar != null) {
            try {
                hVar.c();
            } finally {
                this.r = null;
            }
        }
    }

    public java.util.List<org.eclipse.jgit.transport.M0> s(org.eclipse.jgit.transport.M0.a aVar) {
        return org.eclipse.jgit.transport.M0.g(this.H, aVar);
    }

    public void s0(org.eclipse.jgit.transport.R0 r0) throws java.io.IOException {
        if (this.K != null) {
            r0.o("ERR " + ((java.lang.Object) this.K));
            return;
        }
        try {
            this.o.b(this);
            r0.i(this.a);
            r0.d("side-band-64k");
            r0.d("delete-refs");
            r0.d("report-status");
            if (this.m) {
                r0.d("quiet");
            }
            java.lang.String strG = F().g();
            if (strG != null) {
                r0.d(strG);
            }
            if (this.a.m0().D()) {
                r0.d(org.eclipse.jgit.transport.K.s);
            }
            if (this.l) {
                r0.d("ofs-delta");
            }
            if (this.j) {
                r0.d("push-options");
            }
            r0.e(org.eclipse.jgit.transport.K.z, org.eclipse.jgit.transport.h2.d());
            r0.k(v().values());
            java.util.Iterator<e60.M> it = this.D.iterator();
            while (it.hasNext()) {
                r0.f(it.next());
            }
            if (r0.j()) {
                r0.g(e60.M.P0(), "capabilities^{}");
            }
            r0.h();
        } catch (org.eclipse.jgit.transport.C1315a1 e2) {
            if (e2.getMessage() != null) {
                r0.o("ERR " + e2.getMessage());
                e2.c();
            }
            throw e2;
        }
    }

    public org.eclipse.jgit.transport.InterfaceC1316b t() {
        return this.o;
    }

    public void t0(java.lang.String str) throws java.io.IOException {
        if (this.C == null) {
            if (this.K == null) {
                this.K = new java.lang.StringBuilder();
            }
            java.lang.StringBuilder sb = this.K;
            sb.append(str);
            sb.append('\n');
            return;
        }
        this.A.write(e60.C0805v.b("error: " + str + b60.C0535b.h));
    }

    public final java.util.Set<e60.M> u() {
        return this.D;
    }

    public void u0(java.lang.String str) throws java.io.IOException {
        this.A.write(e60.C0805v.b(java.lang.String.valueOf(str) + b60.C0535b.h));
    }

    public final java.util.Map<java.lang.String, e60.InterfaceC0783b0> v() {
        if (this.C == null) {
            y0(null, null);
        }
        return this.C;
    }

    public final void v0(java.lang.Throwable th) throws java.io.IOException {
        boolean z;
        org.eclipse.jgit.transport.P0.c cVar = new org.eclipse.jgit.transport.P0.c();
        try {
            if (th != null) {
                cVar.a("unpack error " + th.getMessage());
                if (this.b0) {
                    java.util.Iterator<org.eclipse.jgit.transport.M0> it = this.H.iterator();
                    while (it.hasNext()) {
                        cVar.a("ng " + it.next().o() + " n/a (unpacker error)");
                    }
                }
                if (z) {
                    return;
                } else {
                    return;
                }
            }
            if (this.b0) {
                cVar.a("unpack ok");
            }
            for (org.eclipse.jgit.transport.M0 m0 : this.H) {
                if (m0.p() != org.eclipse.jgit.transport.M0.a.OK) {
                    java.lang.StringBuilder sb = new java.lang.StringBuilder();
                    if (this.b0) {
                        sb.append("ng ");
                        sb.append(m0.o());
                        sb.append(org.eclipse.jgit.transport.M.c);
                    } else {
                        sb.append(" ! [rejected] ");
                        sb.append(m0.o());
                        sb.append(" (");
                    }
                    if (m0.p() != org.eclipse.jgit.transport.M0.a.REJECTED_MISSING_OBJECT) {
                        if (m0.h() == null) {
                            switch (a()[m0.p().ordinal()]) {
                                case 1:
                                    sb.append("server bug; ref not processed");
                                    break;
                                case 2:
                                    sb.append("creation prohibited");
                                    break;
                                case 3:
                                    sb.append("deletion prohibited");
                                    break;
                                case 4:
                                    sb.append("non-fast forward");
                                    break;
                                case 5:
                                    sb.append("branch is currently checked out");
                                    break;
                                case 6:
                                case 9:
                                    throw new java.lang.AssertionError();
                                case 7:
                                    sb.append("unspecified reason");
                                    break;
                                case 8:
                                    sb.append("failed to lock");
                                    break;
                            }
                        } else {
                            sb.append(m0.h());
                        }
                    } else if (m0.h() == null) {
                        sb.append("missing object(s)");
                    } else if (m0.h().length() == 40) {
                        sb.append("object ");
                        sb.append(m0.h());
                        sb.append(" missing");
                    } else {
                        sb.append(m0.h());
                    }
                    if (!this.b0) {
                        sb.append(")");
                    }
                    cVar.a(sb.toString());
                } else if (this.b0) {
                    cVar.a("ok " + m0.o());
                }
            }
            if (this.b0) {
                this.z.a();
            }
        } finally {
            if (this.b0) {
                this.z.a();
            }
        }
    }

    public java.util.Map<java.lang.String, e60.InterfaceC0783b0> w() {
        return this.C;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void w0() throws java.io.IOException {
        if (Z()) {
            s0(new org.eclipse.jgit.transport.R0.a(this.z));
            this.z.b();
        } else {
            v();
        }
        if (P()) {
            return;
        }
        q0();
        if (O()) {
            java.lang.Throwable th = null;
            try {
                org.eclipse.jgit.transport.P0.g gVar = new org.eclipse.jgit.transport.P0.g(this, 0 == true ? 1 : 0);
                try {
                    if (h0()) {
                        try {
                            o0();
                        } catch (Z50.a.C0082a | java.io.IOException | java.lang.Error | java.lang.RuntimeException e2) {
                            a1();
                            this.Z.a(e2);
                            throw new H50.V(e2);
                        }
                    }
                    try {
                        F0(a0(org.eclipse.jgit.transport.K.s));
                        b1();
                        if (this.k && g()) {
                            q();
                        }
                        this.X.c(this, s(org.eclipse.jgit.transport.M0.a.NOT_ATTEMPTED));
                        if (this.k && g()) {
                            q();
                        }
                        p();
                        a1();
                        v0(null);
                        h();
                    } catch (java.lang.Throwable th2) {
                        a1();
                        throw th2;
                    }
                } finally {
                    gVar.close();
                }
            } catch (java.lang.Throwable th3) {
                if (0 == 0) {
                    throw th3;
                }
                if (null == th3) {
                    throw null;
                }
                th.addSuppressed(th3);
            }
        }
    }

    public java.util.List<org.eclipse.jgit.transport.M0> x() {
        return java.util.Collections.unmodifiableList(this.H);
    }

    public void x0(org.eclipse.jgit.transport.InterfaceC1316b interfaceC1316b) {
        if (interfaceC1316b != null) {
            this.o = interfaceC1316b;
        } else {
            this.o = org.eclipse.jgit.transport.InterfaceC1316b.a;
        }
    }

    public final java.util.Set<e60.M> y() {
        return this.G;
    }

    public void y0(java.util.Map<java.lang.String, e60.InterfaceC0783b0> map, java.util.Set<e60.M> set) {
        if (map == null) {
            map = this.a.s();
        }
        this.C = map;
        this.C = this.p.a(map);
        this.D.clear();
        e60.InterfaceC0783b0 interfaceC0783b0 = this.C.get("HEAD");
        if (interfaceC0783b0 != null && interfaceC0783b0.i()) {
            this.C.remove("HEAD");
        }
        for (e60.InterfaceC0783b0 interfaceC0783b02 : this.C.values()) {
            if (interfaceC0783b02.a() != null) {
                this.D.add(interfaceC0783b02.a());
            }
        }
        if (set != null) {
            this.D.addAll(set);
        } else {
            this.D.addAll(this.a.r());
        }
    }

    public java.io.OutputStream z() {
        return this.A;
    }

    public void z0(boolean z) {
        this.h = z;
    }

    public class f extends java.io.OutputStream {
        public f() {
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public void flush() throws java.io.IOException {
            if (org.eclipse.jgit.transport.P0.this.w != null) {
                try {
                    org.eclipse.jgit.transport.P0.this.w.flush();
                } catch (java.io.IOException unused) {
                }
            }
        }

        @Override // java.io.OutputStream
        public void write(int i) throws java.io.IOException {
            if (org.eclipse.jgit.transport.P0.this.w != null) {
                try {
                    org.eclipse.jgit.transport.P0.this.w.write(i);
                } catch (java.io.IOException unused) {
                }
            }
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr, int i, int i2) throws java.io.IOException {
            if (org.eclipse.jgit.transport.P0.this.w != null) {
                try {
                    org.eclipse.jgit.transport.P0.this.w.write(bArr, i, i2);
                } catch (java.io.IOException unused) {
                }
            }
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr) throws java.io.IOException {
            write(bArr, 0, bArr.length);
        }
    }
}
