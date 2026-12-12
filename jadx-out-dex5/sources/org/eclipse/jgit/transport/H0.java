package org.eclipse.jgit.transport;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class H0 implements java.lang.AutoCloseable {
    public static final java.lang.String e = "refs/meta/push-certs";
    public static volatile /* synthetic */ int[] f;
    public final e60.n0 a;
    public final java.util.List<org.eclipse.jgit.transport.H0.c> b = new java.util.ArrayList();
    public e60.V c;
    public m60.F d;

    public class a implements java.util.Iterator<org.eclipse.jgit.transport.C0> {
        public final java.lang.String a;
        public org.eclipse.jgit.transport.C0 b;
        public m60.O c;

        public a(java.lang.String str) {
            java.lang.String strZ = org.eclipse.jgit.transport.H0.z(str);
            this.a = strZ;
            try {
                if (org.eclipse.jgit.transport.H0.this.c == null) {
                    org.eclipse.jgit.transport.H0.this.s();
                }
                if (org.eclipse.jgit.transport.H0.this.d == null) {
                    this.c = null;
                    return;
                }
                m60.O o = new m60.O(org.eclipse.jgit.transport.H0.this.c);
                this.c = o;
                o.T2(u60.AbstractC1636a.g(u60.i.a(java.util.Collections.singleton(u60.h.g(strZ))), u60.l.b));
                this.c.S2(false);
                m60.O o2 = this.c;
                o2.v2(o2.D2(org.eclipse.jgit.transport.H0.this.d));
            } catch (java.io.IOException e) {
                throw new java.lang.RuntimeException(e);
            }
        }

        @Override // java.util.Iterator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public org.eclipse.jgit.transport.C0 next() throws java.lang.Throwable {
            hasNext();
            org.eclipse.jgit.transport.C0 c0 = this.b;
            if (c0 == null) {
                throw new java.util.NoSuchElementException();
            }
            this.b = null;
            return c0;
        }

        @Override // java.util.Iterator
        public boolean hasNext() throws java.lang.Throwable {
            m60.O o;
            m60.O o2;
            java.lang.Throwable th;
            try {
                org.eclipse.jgit.transport.C0 c0 = this.b;
                if (c0 == null) {
                    m60.O o3 = this.c;
                    if (o3 == null) {
                        if (c0 == null && o3 != null) {
                            o3.close();
                            this.c = null;
                        }
                        return false;
                    }
                    try {
                        m60.F fY2 = o3.y2();
                        if (fY2 != null) {
                            try {
                                t60.C1601g c1601gE = t60.C1601g.e(this.c.c1(), this.a, fY2.z1());
                                try {
                                    this.b = org.eclipse.jgit.transport.H0.Q(c1601gE);
                                    if (c1601gE != null) {
                                        c1601gE.close();
                                    }
                                } catch (java.lang.Throwable th2) {
                                    if (c1601gE != null) {
                                        try {
                                            c1601gE.close();
                                        } catch (java.lang.Throwable th3) {
                                            th = th2;
                                            th = th3;
                                            if (th == null) {
                                                throw th;
                                            }
                                            if (th != th) {
                                                th.addSuppressed(th);
                                            }
                                            throw th;
                                        }
                                    }
                                    throw th2;
                                }
                            } catch (java.lang.Throwable th4) {
                                th = th4;
                                th = null;
                            }
                        } else {
                            this.b = null;
                        }
                    } catch (java.io.IOException e) {
                        throw new java.lang.RuntimeException(e);
                    }
                }
                org.eclipse.jgit.transport.C0 c02 = this.b;
                boolean z = c02 != null;
                if (c02 == null && (o2 = this.c) != null) {
                    o2.close();
                    this.c = null;
                }
                return z;
            } catch (java.lang.Throwable th5) {
                if (this.b == null && (o = this.c) != null) {
                    o.close();
                    this.c = null;
                }
                throw th5;
            }
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new java.lang.UnsupportedOperationException();
        }
    }

    public class b extends G50.i.c {
        public final /* synthetic */ e60.M d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(java.lang.String str, e60.M m) {
            super(str);
            this.d = m;
        }

        @Override // G50.i.c
        public void a(G50.j jVar) {
            jVar.I(e60.AbstractC0773A.l);
            jVar.N(this.d);
        }
    }

    public static class c {
        public org.eclipse.jgit.transport.C0 a;
        public e60.X b;
        public java.util.Collection<org.eclipse.jgit.transport.M0> c;

        public c(org.eclipse.jgit.transport.C0 c0, e60.X x, java.util.Collection<org.eclipse.jgit.transport.M0> collection) {
            this.a = c0;
            this.b = x;
            this.c = collection;
        }
    }

    public H0(e60.n0 n0Var) {
        this.a = n0Var;
    }

    public static org.eclipse.jgit.transport.C0 Q(t60.C1601g c1601g) throws java.io.IOException {
        java.lang.Throwable th = null;
        if (c1601g == null || (c1601g.o0(0) & 32768) != 32768) {
            return null;
        }
        try {
            e60.W wJ = c1601g.a0().X(c1601g.V(0), 3).j();
            try {
                java.io.BufferedReader bufferedReader = new java.io.BufferedReader(new java.io.InputStreamReader(wJ, java.nio.charset.StandardCharsets.UTF_8));
                try {
                    org.eclipse.jgit.transport.C0 c0E = org.eclipse.jgit.transport.E0.e(bufferedReader);
                    if (wJ != null) {
                        wJ.close();
                    }
                    return c0E;
                } finally {
                    bufferedReader.close();
                }
            } finally {
            }
        } finally {
        }
    }

    public static /* synthetic */ int[] a() {
        int[] iArr = f;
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
        f = iArr2;
        return iArr2;
    }

    public static void a0(java.util.List<org.eclipse.jgit.transport.H0.c> list) {
        java.util.Collections.sort(list, new java.util.Comparator() { // from class: org.eclipse.jgit.transport.F0
            @Override // java.util.Comparator
            public final int compare(java.lang.Object obj, java.lang.Object obj2) {
                return org.eclipse.jgit.transport.H0.r((org.eclipse.jgit.transport.H0.c) obj, (org.eclipse.jgit.transport.H0.c) obj2);
            }
        });
    }

    public static java.lang.String d(org.eclipse.jgit.transport.C0 c0) {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        if (c0.b().size() == 1) {
            sb.append(java.text.MessageFormat.format(P50.a.d().Eb, c0.b().get(0).o()));
        } else {
            sb.append(java.text.MessageFormat.format(P50.a.d().Db, java.lang.Integer.valueOf(c0.b().size())));
        }
        sb.append('\n');
        return sb.toString();
    }

    public static boolean f(org.eclipse.jgit.transport.M0 m0, org.eclipse.jgit.transport.M0 m02) {
        return (m0 == null || m02 == null) ? m0 == m02 : m0.o().equals(m02.o()) && m0.k().w(m02.k()) && m0.i().w(m02.i());
    }

    public static /* synthetic */ int r(org.eclipse.jgit.transport.H0.c cVar, org.eclipse.jgit.transport.H0.c cVar2) {
        return java.lang.Long.signum(cVar.b.g().getTime() - cVar2.b.g().getTime());
    }

    public static java.lang.String z(java.lang.String str) {
        return java.lang.String.valueOf(str) + "@{cert}";
    }

    public void B(org.eclipse.jgit.transport.C0 c0, e60.X x) {
        P(c0, x, null);
    }

    public void P(org.eclipse.jgit.transport.C0 c0, e60.X x, java.util.Collection<org.eclipse.jgit.transport.M0> collection) {
        this.b.add(new org.eclipse.jgit.transport.H0.c(c0, x, collection));
    }

    public e60.i0.c R() throws java.io.IOException {
        e60.M mL0 = l0();
        if (mL0 == null) {
            return e60.i0.c.NO_CHANGE;
        }
        java.lang.Throwable th = null;
        try {
            e60.T tK1 = this.a.k1();
            try {
                e60.i0.c cVarK0 = k0(mL0);
                int i = a()[cVarK0.ordinal()];
                if (i == 3 || i == 4 || i == 6) {
                    this.b.clear();
                }
                if (tK1 != null) {
                    tK1.close();
                }
                close();
                return cVarK0;
            } finally {
            }
        } catch (java.lang.Throwable th2) {
            if (0 == 0) {
                throw th2;
            }
            if (null != th2) {
                try {
                    th.addSuppressed(th2);
                } catch (java.lang.Throwable th3) {
                    close();
                    throw th3;
                }
            }
            throw null;
        }
    }

    public boolean V(e60.C0792h c0792h) throws java.io.IOException {
        e60.M mL0 = l0();
        if (mL0 == null || mL0.w(this.d)) {
            return false;
        }
        e60.M mP0 = this.d;
        if (mP0 == null) {
            mP0 = e60.M.P0();
        }
        c0792h.c(new org.eclipse.jgit.transport.M0(mP0, mL0, e));
        return true;
    }

    public final e60.M X(e60.T t, G50.d dVar, org.eclipse.jgit.transport.H0.c cVar, e60.M m) throws java.io.IOException {
        java.util.HashMap map;
        if (cVar.c != null) {
            map = new java.util.HashMap();
            for (org.eclipse.jgit.transport.M0 m0 : cVar.c) {
                if (map.put(m0.o(), m0) != null) {
                    throw new java.lang.IllegalStateException();
                }
            }
        } else {
            map = null;
        }
        G50.i iVarI = dVar.i();
        e60.M mJ = t.j(3, (java.lang.String.valueOf(cVar.a.k()) + cVar.a.h()).getBytes(java.nio.charset.StandardCharsets.UTF_8));
        boolean z = false;
        for (org.eclipse.jgit.transport.M0 m02 : cVar.a.b()) {
            if (map == null || f(m02, (org.eclipse.jgit.transport.M0) map.get(m02.o()))) {
                iVarI.l(new org.eclipse.jgit.transport.H0.b(z(m02.o()), mJ));
                z = true;
            }
        }
        if (!z) {
            return m;
        }
        iVarI.e();
        e60.C0801q c0801q = new e60.C0801q();
        c0801q.j(cVar.b);
        c0801q.k(cVar.b);
        c0801q.t(dVar.S(t));
        if (m != null) {
            c0801q.p(m);
        } else {
            c0801q.r(java.util.Collections.emptyList());
        }
        c0801q.o(d(cVar.a));
        return t.j(1, c0801q.b());
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        e60.V v = this.c;
        if (v != null) {
            v.close();
            this.c = null;
            this.d = null;
        }
    }

    public void e() {
        this.b.clear();
    }

    /* JADX WARN: Finally extract failed */
    public org.eclipse.jgit.transport.C0 g(java.lang.String str) throws java.io.IOException {
        if (this.c == null) {
            s();
        }
        try {
            t60.C1601g c1601gX = x(str);
            try {
                org.eclipse.jgit.transport.C0 c0Q = Q(c1601gX);
                if (c1601gX != null) {
                    c1601gX.close();
                }
                return c0Q;
            } catch (java.lang.Throwable th) {
                if (c1601gX != null) {
                    c1601gX.close();
                }
                throw th;
            }
        } finally {
        }
    }

    public java.lang.Iterable<org.eclipse.jgit.transport.C0> j(final java.lang.String str) {
        return new java.lang.Iterable() { // from class: org.eclipse.jgit.transport.G0
            @Override // java.lang.Iterable
            public final java.util.Iterator iterator() {
                return this.a.o(str);
            }
        };
    }

    public final e60.i0.c k0(e60.M m) throws java.io.IOException {
        e60.i0 i0VarM2 = this.a.M2(e);
        e60.AbstractC0782b abstractC0782bP0 = this.d;
        if (abstractC0782bP0 == null) {
            abstractC0782bP0 = e60.M.P0();
        }
        i0VarM2.C(abstractC0782bP0);
        i0VarM2.F(m);
        i0VarM2.I(this.b.get(r4.size() - 1).b);
        i0VarM2.J(P50.a.d().Fb, false);
        java.lang.Throwable th = null;
        try {
            m60.O o = new m60.O(this.c);
            try {
                return i0VarM2.N(o);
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
            th.addSuppressed(th2);
            throw null;
        }
    }

    public final e60.M l0() throws java.io.IOException {
        if (this.b.isEmpty()) {
            return null;
        }
        if (this.c == null) {
            s();
        }
        a0(this.b);
        e60.M mX = this.d;
        G50.d dVarW = w();
        try {
            e60.T tK1 = this.a.k1();
            try {
                java.util.Iterator<org.eclipse.jgit.transport.H0.c> it = this.b.iterator();
                while (it.hasNext()) {
                    mX = X(tK1, dVarW, it.next(), mX);
                }
                tK1.flush();
                tK1.close();
                return mX;
            } finally {
            }
        } finally {
        }
    }

    public final /* synthetic */ java.util.Iterator o(java.lang.String str) {
        return new org.eclipse.jgit.transport.H0.a(str);
    }

    public void s() throws java.io.IOException {
        close();
        this.c = this.a.m1();
        e60.InterfaceC0783b0 interfaceC0783b0F = this.a.m0().f(e);
        if (interfaceC0783b0F == null) {
            return;
        }
        try {
            m60.O o = new m60.O(this.c);
            try {
                this.d = o.D2(interfaceC0783b0F.a());
            } finally {
                o.close();
            }
        } finally {
        }
    }

    public final G50.d w() throws java.io.IOException {
        m60.F f2 = this.d;
        return f2 != null ? G50.d.E(this.c, f2.z1()) : G50.d.B();
    }

    public final t60.C1601g x(java.lang.String str) throws java.io.IOException {
        if (this.d == null) {
            return null;
        }
        return t60.C1601g.e(this.c, z(str), this.d.z1());
    }
}
