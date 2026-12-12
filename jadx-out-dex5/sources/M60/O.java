package m60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class O implements java.lang.Iterable<m60.F>, java.lang.AutoCloseable {
    public static final int A = 7;
    public static final int B = -128;
    public static final int s = 1048576;
    public static final int t = 1;
    public static final int u = 2;
    public static final int v = 4;
    public static final int w = 8;
    public static final int x = 16;
    public static final int y = 32;
    public static final int z = 64;
    public final e60.V a;
    public final boolean b;
    public final e60.I c;
    public e60.N<m60.J> d;
    public int e;
    public int f;
    public int g;
    public int h;
    public final java.util.ArrayList<m60.F> i;
    public m60.AbstractC1142a j;
    public m60.AbstractC1161u k;
    public final java.util.EnumSet<m60.L> l;
    public n60.k m;
    public u60.l n;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;

    public class a implements m60.InterfaceC1143b {
        public final /* synthetic */ java.util.Iterator b;

        public a(java.util.Iterator it) {
            this.b = it;
        }

        @Override // e60.InterfaceC0788e
        public boolean cancel(boolean z) {
            return true;
        }

        @Override // m60.InterfaceC1143b
        public m60.J next() {
            if (this.b.hasNext()) {
                return (m60.J) this.b.next();
            }
            return null;
        }

        @Override // e60.InterfaceC0788e
        public void release() {
        }
    }

    public class b implements m60.InterfaceC1143b {
        public final /* synthetic */ java.util.Iterator b;
        public final /* synthetic */ e60.InterfaceC0784c c;

        public b(java.util.Iterator it, e60.InterfaceC0784c interfaceC0784c) {
            this.b = it;
            this.c = interfaceC0784c;
        }

        @Override // e60.InterfaceC0788e
        public boolean cancel(boolean z) {
            return this.c.cancel(z);
        }

        @Override // m60.InterfaceC1143b
        public m60.J next() throws H50.C0257s, java.io.IOException {
            if (this.b.hasNext()) {
                return (m60.J) this.b.next();
            }
            if (!this.c.next()) {
                return null;
            }
            e60.M mA = this.c.a();
            e60.U uOpen = this.c.open();
            m60.J j = (m60.J) m60.O.this.d.i(mA);
            if (j == null) {
                return m60.O.this.F2(mA, uOpen);
            }
            if (j instanceof m60.F) {
                ((m60.F) j).E1(m60.O.this, uOpen.e());
                return j;
            }
            if (!(j instanceof m60.M)) {
                j.l |= 1;
                return j;
            }
            ((m60.M) j).m1(m60.O.this, uOpen.e());
            return j;
        }

        @Override // e60.InterfaceC0788e
        public void release() {
            this.c.release();
        }
    }

    public class c implements java.util.Iterator<m60.F> {
        public m60.F a;

        public c(m60.F f) {
            this.a = f;
        }

        @Override // java.util.Iterator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public m60.F next() {
            m60.F f = this.a;
            this.a = m60.O.this.z2();
            return f;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.a != null;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new java.lang.UnsupportedOperationException();
        }
    }

    public O(e60.n0 n0Var) {
        this(n0Var.m1(), true);
    }

    public <T extends e60.M> m60.InterfaceC1143b A2(java.lang.Iterable<T> iterable, boolean z2) {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        java.util.ArrayList arrayList2 = new java.util.ArrayList();
        for (T t2 : iterable) {
            m60.J j = (m60.J) this.d.i(t2);
            if (j == null || (j.l & 1) == 0) {
                arrayList.add(t2);
            } else {
                arrayList2.add(j);
            }
        }
        java.util.Iterator it = arrayList2.iterator();
        return arrayList.isEmpty() ? new m60.O.a(it) : new m60.O.b(it, this.a.R(arrayList, z2));
    }

    public void B1(m60.F f) throws java.io.IOException {
        if (this.r) {
            throw new java.lang.IllegalStateException(P50.a.d().Oa);
        }
        this.r = true;
        e60.V v2 = this.a;
        if (v2 == null) {
            return;
        }
        for (e60.M m : v2.x()) {
            if (m.w(f.U0())) {
                f.o = m60.F.t;
            } else {
                b2(m).o = m60.F.t;
            }
        }
    }

    @A50.a
    public m60.J B2(e60.AbstractC0782b abstractC0782b) throws java.io.IOException {
        m60.J j = (m60.J) this.d.i(abstractC0782b);
        if (j == null) {
            return F2(abstractC0782b, this.a.V(abstractC0782b));
        }
        E2(j);
        return j;
    }

    public void C2(m60.J j) throws java.io.IOException {
        j.Z0(this);
    }

    @A50.a
    public m60.F D2(e60.AbstractC0782b abstractC0782b) throws java.io.IOException {
        m60.J jI2 = I2(B2(abstractC0782b));
        if (jI2 instanceof m60.F) {
            return (m60.F) jI2;
        }
        throw new H50.C0253n(abstractC0782b.a0(), "commit");
    }

    public boolean E1() {
        return this.q;
    }

    public void E2(m60.J j) throws java.io.IOException {
        if ((j.l & 1) == 0) {
            j.a1(this);
        }
    }

    public void F0(m60.H h) {
        R0(h.c);
    }

    public boolean F1(m60.F f, m60.F f2) throws java.io.IOException {
        m60.F fY2;
        n60.k kVar = this.m;
        u60.l lVar = this.n;
        try {
            M0();
            K2((~this.e) & B);
            this.m = n60.k.e;
            this.n = u60.l.a;
            v2(f2);
            v2(f);
            do {
                fY2 = y2();
                if (fY2 == null) {
                    this.m = kVar;
                    this.n = lVar;
                    return false;
                }
            } while (!v60.Y.a(fY2, f));
            this.m = kVar;
            this.n = lVar;
            return true;
        } catch (java.lang.Throwable th) {
            this.m = kVar;
            this.n = lVar;
            throw th;
        }
    }

    public final m60.J F2(e60.AbstractC0782b abstractC0782b, e60.U u2) throws H50.C0257s, java.io.IOException {
        m60.J j;
        int iH = u2.h();
        if (iH == 1) {
            m60.F fP0 = p0(abstractC0782b);
            fP0.E1(this, W0(fP0, u2));
            j = fP0;
        } else if (iH == 2) {
            m60.J n = new m60.N(abstractC0782b);
            n.l |= 1;
            j = n;
        } else if (iH == 3) {
            m60.J e = new m60.E(abstractC0782b);
            e.l |= 1;
            j = e;
        } else {
            if (iH != 4) {
                throw new java.lang.IllegalArgumentException(java.text.MessageFormat.format(P50.a.d().F, java.lang.Integer.valueOf(iH)));
            }
            m60.M m = new m60.M(abstractC0782b);
            m.m1(this, W0(m, u2));
            j = m;
        }
        this.d.c(j);
        return j;
    }

    @A50.a
    public m60.M G2(e60.AbstractC0782b abstractC0782b) throws java.io.IOException {
        m60.J jB2 = B2(abstractC0782b);
        if (jB2 instanceof m60.M) {
            return (m60.M) jB2;
        }
        throw new H50.C0253n(abstractC0782b.a0(), e60.C0805v.i);
    }

    public final boolean H1() {
        return this.k instanceof m60.S;
    }

    @A50.a
    public m60.N H2(e60.AbstractC0782b abstractC0782b) throws java.io.IOException {
        m60.N nZ1;
        m60.J jI2 = I2(B2(abstractC0782b));
        if (jI2 instanceof m60.F) {
            nZ1 = ((m60.F) jI2).z1();
        } else {
            if (!(jI2 instanceof m60.N)) {
                throw new H50.C0253n(abstractC0782b.a0(), e60.C0805v.h);
            }
            nZ1 = (m60.N) jI2;
        }
        E2(nZ1);
        return nZ1;
    }

    public m60.J I2(m60.J j) throws java.io.IOException {
        while (j instanceof m60.M) {
            E2(j);
            j = ((m60.M) j).f1();
        }
        E2(j);
        return j;
    }

    public final void J2() {
        K2(0);
    }

    public void K2(int i) {
        M0();
        int i2 = i | this.g | 1;
        int i3 = ~i2;
        m60.C1157p c1157p = new m60.C1157p();
        java.util.Iterator<m60.F> it = this.i.iterator();
        while (it.hasNext()) {
            m60.F next = it.next();
            int i4 = next.l;
            if ((i4 & i3) != 0) {
                next.l = i4 & i2;
                next.F1();
                c1157p.d(next);
            }
        }
        while (true) {
            m60.F fA = c1157p.a();
            if (fA == null) {
                this.i.clear();
                this.j = new m60.C1152k(this.q);
                this.k = new m60.S(this);
                return;
            }
            m60.F[] fArr = fA.o;
            if (fArr != null) {
                for (m60.F f : fArr) {
                    int i5 = f.l;
                    if ((i5 & i3) != 0) {
                        f.l = i5 & i2;
                        f.F1();
                        c1157p.d(f);
                    }
                }
            }
        }
    }

    public final void L2(m60.I i) {
        K2(i.a);
    }

    public final void M0() {
        int i = this.f;
        if (i != 0) {
            this.e |= i;
            this.h = (~i) & this.h;
            this.f = 0;
        }
    }

    public final void M2(m60.H... hArr) {
        int i = 0;
        for (m60.H h : hArr) {
            i |= h.c;
        }
        K2(i);
    }

    public final void N2(java.util.Collection<m60.H> collection) {
        java.util.Iterator<m60.H> it = collection.iterator();
        while (it.hasNext()) {
            O2(it.next());
        }
    }

    public boolean O1() {
        return this.o;
    }

    public final void O2(m60.H h) {
        int i = this.e;
        int i2 = h.c;
        if ((i & i2) != 0) {
            throw new java.lang.IllegalArgumentException(java.text.MessageFormat.format(P50.a.d().P4, h.b));
        }
        if (h.a != this) {
            throw new java.lang.IllegalArgumentException(java.text.MessageFormat.format(P50.a.d().Q4, h.b));
        }
        this.g |= i2;
    }

    public int P() {
        int i = this.e;
        if (i == 0) {
            throw new java.lang.IllegalArgumentException(java.text.MessageFormat.format(P50.a.d().R4, 25));
        }
        int iLowestOneBit = java.lang.Integer.lowestOneBit(i);
        this.e &= ~iLowestOneBit;
        return iLowestOneBit;
    }

    public void P2(boolean z2) {
        V();
        R();
        this.q = z2;
        this.j = new m60.C1152k(this.q);
        this.k = new m60.S(this);
    }

    @A50.a
    public m60.J Q1(e60.AbstractC0782b abstractC0782b, int i) {
        m60.J n;
        m60.J jP0 = (m60.J) this.d.i(abstractC0782b);
        if (jP0 == null) {
            if (i != 1) {
                if (i == 2) {
                    n = new m60.N(abstractC0782b);
                } else if (i == 3) {
                    n = new m60.E(abstractC0782b);
                } else {
                    if (i != 4) {
                        throw new java.lang.IllegalArgumentException(java.text.MessageFormat.format(P50.a.d().K5, java.lang.Integer.valueOf(i)));
                    }
                    n = new m60.M(abstractC0782b);
                }
                jP0 = n;
            } else {
                jP0 = p0(abstractC0782b);
            }
            this.d.c(jP0);
        }
        return jP0;
    }

    public void Q2(boolean z2) {
        this.o = z2;
    }

    public void R() {
        if (!this.i.isEmpty()) {
            throw new java.lang.IllegalStateException(P50.a.d().y1);
        }
    }

    public void R0(int i) {
        int i2 = this.g;
        int i3 = ~i;
        this.g = i2 & i3;
        if (!H1()) {
            this.f = i | this.f;
        } else {
            this.e = i | this.e;
            this.h &= i3;
        }
    }

    public void R2(n60.k kVar) {
        V();
        if (kVar == null) {
            kVar = n60.k.a;
        }
        this.m = kVar;
    }

    public void S2(boolean z2) {
        this.p = z2;
    }

    public void T2(u60.l lVar) {
        V();
        if (lVar == null) {
            lVar = u60.l.a;
        }
        this.n = lVar;
    }

    public byte[] U0(m60.J j) throws H50.C0257s, java.io.IOException {
        return W0(j, this.a.X(j, j.V0()));
    }

    public void U2(m60.L l) {
        V();
        this.l.clear();
        this.l.add(l);
    }

    public void V() {
        if (!H1()) {
            throw new java.lang.IllegalStateException(P50.a.d().y8);
        }
    }

    public void V2(m60.L l, boolean z2) {
        V();
        if (z2) {
            this.l.add(l);
        } else {
            this.l.remove(l);
        }
        if (this.l.size() > 1) {
            this.l.remove(m60.L.NONE);
        } else if (this.l.isEmpty()) {
            this.l.add(m60.L.NONE);
        }
    }

    public byte[] W0(m60.J j, e60.U u2) throws H50.C0257s, java.io.IOException {
        try {
            return u2.f(5242880);
        } catch (H50.C0257s e) {
            e.c(j);
            throw e;
        }
    }

    public m60.y W2() {
        m60.y yVar = new m60.y(this.a);
        yVar.d = this.d;
        yVar.e = this.e;
        return yVar;
    }

    @A50.a
    public m60.E Y1(e60.AbstractC0782b abstractC0782b) {
        m60.E e = (m60.E) this.d.i(abstractC0782b);
        if (e != null) {
            return e;
        }
        m60.E e2 = new m60.E(abstractC0782b);
        this.d.c(e2);
        return e2;
    }

    public void a0(java.util.Collection<? extends e60.M> collection) {
        java.util.Iterator<? extends e60.M> it = collection.iterator();
        while (it.hasNext()) {
            b2(it.next()).o = m60.F.t;
        }
    }

    @A50.a
    public m60.F b2(e60.AbstractC0782b abstractC0782b) {
        m60.F f = (m60.F) this.d.i(abstractC0782b);
        if (f != null) {
            return f;
        }
        m60.F fP0 = p0(abstractC0782b);
        this.d.c(fP0);
        return fP0;
    }

    public e60.V c1() {
        return this.a;
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        if (this.b) {
            this.a.close();
        }
    }

    public void dispose() {
        this.a.close();
        this.e = B;
        this.f = 0;
        this.g = 0;
        this.h = 4;
        this.q = false;
        this.d.clear();
        this.i.clear();
        this.j = new m60.C1152k(this.q);
        this.k = new m60.S(this);
        this.r = false;
    }

    public m60.J f2(e60.AbstractC0782b abstractC0782b) {
        return (m60.J) this.d.i(abstractC0782b);
    }

    @A50.a
    public n60.k g1() {
        return this.m;
    }

    @A50.a
    public m60.M i2(e60.AbstractC0782b abstractC0782b) {
        m60.M m = (m60.M) this.d.i(abstractC0782b);
        if (m != null) {
            return m;
        }
        m60.M m2 = new m60.M(abstractC0782b);
        this.d.c(m2);
        return m2;
    }

    @Override // java.lang.Iterable
    public java.util.Iterator<m60.F> iterator() {
        return new m60.O.c(z2());
    }

    public java.util.EnumSet<m60.L> k1() {
        return this.l.clone();
    }

    @A50.a
    public m60.N k2(e60.AbstractC0782b abstractC0782b) {
        m60.N n = (m60.N) this.d.i(abstractC0782b);
        if (n != null) {
            return n;
        }
        m60.N n2 = new m60.N(abstractC0782b);
        this.d.c(n2);
        return n2;
    }

    public void l0(java.util.Collection<m60.H> collection) {
        java.util.Iterator<m60.H> it = collection.iterator();
        while (it.hasNext()) {
            m0(it.next());
        }
    }

    public void m0(m60.H h) {
        int i = this.e;
        int i2 = h.c;
        if ((i & i2) != 0) {
            throw new java.lang.IllegalArgumentException(java.text.MessageFormat.format(P50.a.d().P4, h.b));
        }
        if (h.a != this) {
            throw new java.lang.IllegalArgumentException(java.text.MessageFormat.format(P50.a.d().Q4, h.b));
        }
        this.h |= i2;
    }

    public boolean m1() {
        return this.p;
    }

    public void o0(m60.F f) {
        int i = f.l & this.h;
        if (i != 0) {
            m60.F.e1(f, i);
        }
    }

    public m60.F p0(e60.AbstractC0782b abstractC0782b) {
        return new m60.F(abstractC0782b);
    }

    @A50.a
    public u60.l u1() {
        return this.n;
    }

    public void u2(java.util.Collection<m60.F> collection) throws java.io.IOException {
        java.util.Iterator<m60.F> it = collection.iterator();
        while (it.hasNext()) {
            v2(it.next());
        }
    }

    public m60.InterfaceC1141C v0() throws java.io.IOException {
        return this.a.o() != null ? new m60.C1148g(this) : new m60.C1139A(true, this);
    }

    public void v2(m60.F f) throws java.io.IOException {
        int i = f.l;
        if ((i & 2) != 0) {
            return;
        }
        if ((i & 1) == 0) {
            f.a1(this);
        }
        f.l |= 2;
        this.i.add(f);
        this.j.d(f);
    }

    public boolean w1(m60.L l) {
        return this.l.contains(l);
    }

    public void w2(m60.F f) throws java.io.IOException {
        f.l |= 4;
        o0(f);
        v2(f);
    }

    public m60.H x2(java.lang.String str) {
        return new m60.H(this, str, P());
    }

    public m60.F y2() throws java.io.IOException {
        return this.k.a();
    }

    @A50.b
    public final m60.F z2() {
        try {
            return y2();
        } catch (java.io.IOException e) {
            throw new H50.I(e);
        }
    }

    public O(e60.V v2) {
        this(v2, false);
    }

    public O(e60.V v2, boolean z2) {
        this.e = B;
        this.h = 4;
        this.o = true;
        this.p = true;
        this.a = v2;
        this.c = new e60.I();
        this.d = new e60.N<>();
        this.i = new java.util.ArrayList<>();
        this.j = new m60.C1152k(false);
        this.k = new m60.S(this);
        this.l = java.util.EnumSet.of(m60.L.NONE);
        this.m = n60.k.a;
        this.n = u60.l.a;
        this.b = z2;
    }
}
