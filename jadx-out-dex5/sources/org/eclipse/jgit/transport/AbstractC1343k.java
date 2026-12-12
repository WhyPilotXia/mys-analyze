package org.eclipse.jgit.transport;

/* renamed from: org.eclipse.jgit.transport.k, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class AbstractC1343k extends org.eclipse.jgit.transport.AbstractC1337i implements org.eclipse.jgit.transport.B {
    public static volatile /* synthetic */ int[] K0 = null;
    public static final int M = 256;
    public static final int N = 2952;
    public static final java.lang.String O = "include-tag";
    public static final java.lang.String P = "multi_ack";
    public static final java.lang.String Q = "multi_ack_detailed";
    public static final java.lang.String R = "thin-pack";
    public static final java.lang.String S = "side-band";
    public static final java.lang.String T = "side-band-64k";
    public static final java.lang.String U = "ofs-delta";
    public static final java.lang.String V = "shallow";
    public static final java.lang.String W = "no-progress";
    public static final java.lang.String X = "no-done";
    public static final java.lang.String Y = "allow-tip-sha1-in-want";
    public static final java.lang.String Z = "allow-reachable-sha1-in-want";
    public static final java.lang.String k0 = "filter";
    public boolean A;
    public boolean B;
    public boolean C;
    public boolean D;
    public boolean E;
    public boolean F;
    public java.lang.String G;
    public U50.C0427z0 H;
    public int I;
    public v60.h0.d J;
    public org.eclipse.jgit.transport.C1326e0 K;
    public final org.eclipse.jgit.transport.I L;
    public final m60.O t;
    public m60.G<m60.F> u;
    public final m60.H v;
    public final m60.H w;
    public final m60.H x;
    public final m60.H y;
    public org.eclipse.jgit.transport.K.a z;

    /* renamed from: org.eclipse.jgit.transport.k$a */
    public class a extends n60.k {
        public a() {
        }

        @Override // n60.k
        /* renamed from: a */
        public n60.k clone() {
            return this;
        }

        @Override // n60.k
        public boolean b(m60.O o, m60.F f) {
            boolean zW0 = f.W0(org.eclipse.jgit.transport.AbstractC1343k.this.w);
            if (f.W0(org.eclipse.jgit.transport.AbstractC1343k.this.y)) {
                f.Q0(org.eclipse.jgit.transport.AbstractC1343k.this.w);
            }
            return !zW0;
        }

        @Override // n60.k
        public boolean d() {
            return false;
        }
    }

    /* renamed from: org.eclipse.jgit.transport.k$b */
    public static class b extends java.lang.Exception {
        public static final long a = 1;

        public b() {
        }

        public /* synthetic */ b(org.eclipse.jgit.transport.AbstractC1343k.b bVar) {
            this();
        }
    }

    public AbstractC1343k(org.eclipse.jgit.transport.InterfaceC1317b0 interfaceC1317b0) {
        super(interfaceC1317b0);
        this.z = org.eclipse.jgit.transport.K.a.OFF;
        if (this.e != null) {
            org.eclipse.jgit.transport.AbstractC1343k.c cVarA0 = a0();
            this.D = cVarA0.a;
            this.I = cVarA0.b;
        } else {
            this.D = true;
            this.I = Integer.MAX_VALUE;
        }
        this.C = this.g.X() != org.eclipse.jgit.transport.EnumC1348l1.NO_TAGS;
        this.A = this.g.v0();
        this.L = this.g.z();
        e60.n0 n0Var = this.e;
        if (n0Var == null) {
            this.t = null;
            this.v = null;
            this.w = null;
            this.x = null;
            this.y = null;
            return;
        }
        m60.O o = new m60.O(n0Var);
        this.t = o;
        o.Q2(false);
        this.u = new m60.G<>();
        m60.H hX2 = o.x2("REACHABLE");
        this.v = hX2;
        m60.H hX22 = o.x2("COMMON");
        this.w = hX22;
        this.x = o.x2("STATE");
        m60.H hX23 = o.x2("ADVERTISED");
        this.y = hX23;
        o.m0(hX22);
        o.m0(hX2);
        o.m0(hX23);
    }

    public static /* synthetic */ int[] R() {
        int[] iArr = K0;
        if (iArr != null) {
            return iArr;
        }
        int[] iArr2 = new int[org.eclipse.jgit.transport.C1323d0.a.valuesCustom().length];
        try {
            iArr2[org.eclipse.jgit.transport.C1323d0.a.ACK.ordinal()] = 2;
        } catch (java.lang.NoSuchFieldError unused) {
        }
        try {
            iArr2[org.eclipse.jgit.transport.C1323d0.a.ACK_COMMON.ordinal()] = 4;
        } catch (java.lang.NoSuchFieldError unused2) {
        }
        try {
            iArr2[org.eclipse.jgit.transport.C1323d0.a.ACK_CONTINUE.ordinal()] = 3;
        } catch (java.lang.NoSuchFieldError unused3) {
        }
        try {
            iArr2[org.eclipse.jgit.transport.C1323d0.a.ACK_READY.ordinal()] = 5;
        } catch (java.lang.NoSuchFieldError unused4) {
        }
        try {
            iArr2[org.eclipse.jgit.transport.C1323d0.a.NAK.ordinal()] = 1;
        } catch (java.lang.NoSuchFieldError unused5) {
        }
        K0 = iArr2;
        return iArr2;
    }

    @Override // org.eclipse.jgit.transport.B
    public final void A1(e60.Y y, java.util.Collection<e60.InterfaceC0783b0> collection, java.util.Set<e60.M> set, java.io.OutputStream outputStream) throws H50.T {
        c();
        V(y, collection, set, outputStream);
    }

    public void F0() {
    }

    public final void I0(e60.M m) {
        try {
            m60.F fD2 = this.t.D2(m);
            if (fD2.W0(this.v)) {
                return;
            }
            fD2.Q0(this.v);
            this.u.add(fD2);
        } catch (java.io.IOException unused) {
        }
    }

    @Override // org.eclipse.jgit.transport.B
    public boolean I1() {
        return false;
    }

    public final void M0(e60.Y y, java.io.OutputStream outputStream) throws java.io.IOException {
        F0();
        java.io.InputStream c1318b1 = this.k;
        if (this.B) {
            c1318b1 = new org.eclipse.jgit.transport.C1318b1(c1318b1, y, b(), outputStream);
        }
        try {
            e60.T tK1 = this.e.k1();
            try {
                org.eclipse.jgit.transport.AbstractC1314a0 abstractC1314a0X = tK1.x(c1318b1);
                abstractC1314a0X.j0(this.A);
                abstractC1314a0X.s0(this.g.B());
                abstractC1314a0X.o0(this.G);
                this.H = abstractC1314a0X.T(y);
                tK1.flush();
                tK1.close();
            } finally {
            }
        } finally {
        }
    }

    public final boolean R0(java.util.Collection<e60.InterfaceC0783b0> collection) throws java.io.IOException {
        org.eclipse.jgit.transport.C1326e0 c1326e0 = this.p ? this.K : this.n;
        java.util.Iterator<e60.InterfaceC0783b0> it = collection.iterator();
        boolean z = true;
        while (it.hasNext()) {
            e60.M mA = it.next().a();
            if (mA != null) {
                if (!this.t.B2(mA).W0(this.v)) {
                    java.lang.StringBuilder sb = new java.lang.StringBuilder(46);
                    sb.append("want ");
                    sb.append(mA.Q());
                    if (z) {
                        sb.append(X());
                        z = false;
                    }
                    sb.append('\n');
                    c1326e0.k(sb.toString());
                }
            }
        }
        if (z) {
            return false;
        }
        if (!this.L.f()) {
            c1326e0.k(this.L.b());
        }
        c1326e0.a();
        this.o = false;
        return true;
    }

    public void V(e60.Y y, java.util.Collection<e60.InterfaceC0783b0> collection, java.util.Set<e60.M> set, java.io.OutputStream outputStream) throws H50.T {
        try {
            this.F = y == e60.J.b;
            o0();
            m0(set, p0(collection));
            if (this.p) {
                this.J = new v60.h0.d(Integer.MAX_VALUE);
                this.K = new org.eclipse.jgit.transport.C1326e0(this.J);
            }
            if (R0(collection)) {
                v0(y);
                this.t.dispose();
                this.u = null;
                this.J = null;
                this.K = null;
                M0(y, outputStream);
            }
        } catch (java.io.IOException e) {
            e = e;
            close();
            throw new H50.T(e.getMessage(), e);
        } catch (java.lang.RuntimeException e2) {
            e = e2;
            close();
            throw new H50.T(e.getMessage(), e);
        } catch (org.eclipse.jgit.transport.AbstractC1343k.b unused) {
            close();
        }
    }

    @Override // org.eclipse.jgit.transport.B
    public boolean W1() {
        return false;
    }

    public final java.lang.String X() throws H50.T {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        if (this.F) {
            Q(sb, "no-progress");
        }
        if (this.C) {
            this.C = Q(sb, "include-tag");
        }
        if (this.D) {
            Q(sb, "ofs-delta");
        }
        if (Q(sb, "multi_ack_detailed")) {
            this.z = org.eclipse.jgit.transport.K.a.DETAILED;
            if (this.p) {
                this.E = Q(sb, "no-done");
            }
        } else if (Q(sb, "multi_ack")) {
            this.z = org.eclipse.jgit.transport.K.a.CONTINUE;
        } else {
            this.z = org.eclipse.jgit.transport.K.a.OFF;
        }
        if (this.A) {
            this.A = Q(sb, "thin-pack");
        }
        if (Q(sb, "side-band-64k") || Q(sb, "side-band")) {
            this.B = true;
        }
        if (this.p && this.z != org.eclipse.jgit.transport.K.a.DETAILED) {
            throw new H50.F(this.f, java.text.MessageFormat.format(P50.a.d().Cb, "multi_ack_detailed"));
        }
        if (!this.L.f() && !Q(sb, "filter")) {
            throw new H50.F(this.f, P50.a.d().N4);
        }
        f(sb);
        return sb.toString();
    }

    @Override // org.eclipse.jgit.transport.B
    public void X0(java.lang.String str) {
        this.G = str;
    }

    public org.eclipse.jgit.transport.AbstractC1343k.c a0() {
        return (org.eclipse.jgit.transport.AbstractC1343k.c) this.e.z().l(new e60.r.b() { // from class: org.eclipse.jgit.transport.j
            @Override // e60.r.b
            public final java.lang.Object a(e60.r rVar) {
                return new org.eclipse.jgit.transport.AbstractC1343k.c(rVar);
            }
        });
    }

    @Override // org.eclipse.jgit.transport.AbstractC1337i, org.eclipse.jgit.transport.AbstractC1331g, org.eclipse.jgit.transport.InterfaceC1361q, java.lang.AutoCloseable
    public void close() {
        m60.O o = this.t;
        if (o != null) {
            o.close();
        }
        super.close();
    }

    @Override // org.eclipse.jgit.transport.B
    public java.util.Collection<U50.C0427z0> d1() {
        U50.C0427z0 c0427z0 = this.H;
        return c0427z0 != null ? java.util.Collections.singleton(c0427z0) : java.util.Collections.emptyList();
    }

    public final void k0(e60.AbstractC0782b abstractC0782b) {
        try {
            this.t.B2(abstractC0782b).Q0(this.y);
        } catch (java.io.IOException unused) {
        }
    }

    public final void l0(m60.J j, org.eclipse.jgit.transport.C1323d0.a aVar) throws java.io.IOException {
        if (this.p && aVar == org.eclipse.jgit.transport.C1323d0.a.ACK_COMMON && !j.W0(this.x)) {
            java.lang.StringBuilder sb = new java.lang.StringBuilder(46);
            sb.append("have ");
            sb.append(j.Q());
            sb.append('\n');
            this.K.k(sb.toString());
            j.Q0(this.x);
        }
        j.Q0(this.w);
        if (j instanceof m60.F) {
            ((m60.F) j).d1(this.w);
        }
    }

    public final void m0(java.util.Set<e60.M> set, int i) throws java.io.IOException {
        for (e60.InterfaceC0783b0 interfaceC0783b0 : this.e.m0().n()) {
            e60.M mD = interfaceC0783b0.d();
            if (mD == null) {
                mD = interfaceC0783b0.a();
            }
            if (mD != null) {
                I0(mD);
            }
        }
        java.util.Iterator<e60.M> it = this.e.r().iterator();
        while (it.hasNext()) {
            I0(it.next());
        }
        java.util.Iterator<e60.M> it2 = set.iterator();
        while (it2.hasNext()) {
            I0(it2.next());
        }
        if (i <= 0) {
            return;
        }
        java.util.Date date = new java.util.Date(i * 1000);
        this.t.U2(m60.L.COMMIT_TIME_DESC);
        this.t.u2(this.u);
        this.t.R2(n60.c.f(date));
        while (true) {
            m60.F fY2 = this.t.y2();
            if (fY2 == null) {
                return;
            }
            if (fY2.W0(this.y) && !fY2.W0(this.w)) {
                fY2.Q0(this.w);
                fY2.d1(this.w);
                this.u.add(fY2);
            }
        }
    }

    public final void o0() {
        for (e60.InterfaceC0783b0 interfaceC0783b0 : b1()) {
            k0(interfaceC0783b0.a());
            if (interfaceC0783b0.d() != null) {
                k0(interfaceC0783b0.d());
            }
        }
    }

    public final int p0(java.util.Collection<e60.InterfaceC0783b0> collection) {
        int iL1;
        java.util.Iterator<e60.InterfaceC0783b0> it = collection.iterator();
        int i = 0;
        while (it.hasNext()) {
            try {
                m60.J jB2 = this.t.B2(it.next().a());
                if ((jB2 instanceof m60.F) && i < (iL1 = ((m60.F) jB2).l1())) {
                    i = iL1;
                }
            } catch (java.io.IOException unused) {
            }
        }
        return i;
    }

    @Override // org.eclipse.jgit.transport.B
    public final void r1(e60.Y y, java.util.Collection<e60.InterfaceC0783b0> collection, java.util.Set<e60.M> set) throws H50.T {
        A1(y, collection, set, null);
    }

    @Override // org.eclipse.jgit.transport.AbstractC1337i, org.eclipse.jgit.transport.AbstractC1331g, org.eclipse.jgit.transport.InterfaceC1361q
    public /* bridge */ /* synthetic */ java.lang.String u0() {
        return super.u0();
    }

    public final void v0(e60.Y y) throws org.eclipse.jgit.transport.AbstractC1343k.b, java.io.IOException {
        int i;
        e60.I i2 = new e60.I();
        if (this.p) {
            this.J.B(this.l, null);
        }
        w0();
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        while (true) {
            m60.F fY2 = this.t.y2();
            if (fY2 == null) {
                break;
            }
            e60.M mU0 = fY2.U0();
            this.n.k("have " + mU0.Q() + b60.C0535b.h);
            i3++;
            i4++;
            if ((i3 & 31) == 0) {
                if (y.isCancelled()) {
                    throw new org.eclipse.jgit.transport.AbstractC1343k.b(null);
                }
                this.n.a();
                int i6 = i5 + 1;
                if (i3 != 32 || this.p) {
                    do {
                        org.eclipse.jgit.transport.C1323d0.a aVarH = this.m.h(i2);
                        int i7 = R()[aVarH.ordinal()];
                        if (i7 == 1) {
                            if (!this.E || !z) {
                                if (this.p) {
                                    this.J.B(this.l, null);
                                }
                                if ((z2 && i4 > 256) || i3 >= this.I) {
                                    break;
                                }
                            } else {
                                break;
                            }
                        } else if (i7 == 2) {
                            this.z = org.eclipse.jgit.transport.K.a.OFF;
                            if (this.p) {
                                this.J.B(this.l, null);
                            }
                            z3 = true;
                            i = 0;
                        } else if (i7 == 3 || i7 == 4 || i7 == 5) {
                            l0(this.t.B2(i2), aVarH);
                            if (aVarH == org.eclipse.jgit.transport.C1323d0.a.ACK_READY) {
                                z = true;
                                z2 = true;
                            } else {
                                z2 = true;
                            }
                            z3 = z2;
                            i4 = 0;
                        }
                    } while (!y.isCancelled());
                    throw new org.eclipse.jgit.transport.AbstractC1343k.b(null);
                }
                i5 = i6;
            }
        }
        i = i5;
        if (y.isCancelled()) {
            throw new org.eclipse.jgit.transport.AbstractC1343k.b(null);
        }
        if (!z || !this.E) {
            this.n.k("done\n");
            this.n.b();
        }
        if (!z3) {
            this.z = org.eclipse.jgit.transport.K.a.OFF;
            i++;
        }
        do {
            if (i <= 0 && this.z == org.eclipse.jgit.transport.K.a.OFF) {
                return;
            }
            i--;
            int i8 = R()[this.m.h(i2).ordinal()];
            if (i8 == 2) {
                return;
            }
            if (i8 == 3 || i8 == 4 || i8 == 5) {
                this.z = org.eclipse.jgit.transport.K.a.CONTINUE;
            }
        } while (!y.isCancelled());
        throw new org.eclipse.jgit.transport.AbstractC1343k.b(null);
    }

    public final void w0() throws java.io.IOException {
        this.t.M2(this.v, this.y);
        this.t.u2(this.u);
        this.t.U2(m60.L.COMMIT_TIME_DESC);
        this.t.R2(new org.eclipse.jgit.transport.AbstractC1343k.a());
    }

    /* renamed from: org.eclipse.jgit.transport.k$c */
    public static class c {
        public final boolean a;
        public final int b;

        public c(e60.r rVar) {
            this.a = rVar.p("repack", "usedeltabaseoffset", true);
            this.b = rVar.s("fetch", "maxhaves", Integer.MAX_VALUE);
        }

        public c(boolean z, int i) {
            this.a = z;
            this.b = i;
        }
    }
}
