package T50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class W extends T50.P {
    public static volatile /* synthetic */ int[] i;
    public final X50.s f;
    public T50.M g;
    public T50.X h;

    public class a extends X50.s {
        public a() {
        }

        @Override // X50.s
        public X50.f j() throws java.io.IOException {
            T50.W.this.U().lock();
            try {
                return new X50.f(T50.W.this.W().c());
            } finally {
                T50.W.this.U().unlock();
            }
        }
    }

    public W(T50.Y y) {
        super(y);
        this.f = new T50.W.a();
        this.h = null;
    }

    public static /* synthetic */ int[] S() {
        int[] iArr = i;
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
        i = iArr2;
        return iArr2;
    }

    @Override // T50.P, e60.g0
    public e60.InterfaceC0783b0 C(e60.InterfaceC0783b0 interfaceC0783b0) throws java.io.IOException {
        e60.InterfaceC0783b0 interfaceC0783b0G = interfaceC0783b0.g();
        return (interfaceC0783b0G.e() || interfaceC0783b0G.a() == null) ? interfaceC0783b0 : T50.P.N(interfaceC0783b0, J(interfaceC0783b0G), u());
    }

    @Override // e60.g0
    public boolean D() {
        return true;
    }

    @Override // T50.P
    public void F(e60.InterfaceC0783b0 interfaceC0783b0, e60.InterfaceC0783b0 interfaceC0783b02) {
    }

    @Override // T50.P
    public void G() {
        U().lock();
        try {
            T50.M m = this.g;
            if (m != null) {
                m.close();
                this.g = null;
            }
            this.f.a();
            T50.X x = this.h;
            if (x != null) {
                x.close();
                this.h = null;
            }
            U().unlock();
        } catch (java.lang.Throwable th) {
            U().unlock();
            throw th;
        }
    }

    @Override // T50.P
    public boolean H(e60.InterfaceC0783b0 interfaceC0783b0, @A50.b e60.InterfaceC0783b0 interfaceC0783b02) throws java.io.IOException {
        org.eclipse.jgit.transport.M0 m0L = X50.s.l(interfaceC0783b0, interfaceC0783b02);
        try {
            m60.O o = new m60.O(L());
            try {
                o.Q2(false);
                z().D(true).c(m0L).i(o, e60.J.b);
                o.close();
                int i2 = S()[m0L.p().ordinal()];
                if (i2 != 7) {
                    return i2 == 9;
                }
                throw new java.io.IOException(m0L.h());
            } catch (java.lang.Throwable th) {
                o.close();
                throw th;
            }
        } finally {
        }
    }

    @Override // T50.P
    public boolean I(e60.InterfaceC0783b0 interfaceC0783b0) throws java.io.IOException {
        return H(interfaceC0783b0, null);
    }

    @Override // T50.P
    public boolean K() throws java.io.IOException {
        return L().l0().u().length > 0;
    }

    @Override // T50.P
    public void O(java.lang.String str) {
    }

    @Override // T50.P
    public T50.P.a Q() throws java.io.IOException {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // T50.P
    public void R(e60.InterfaceC0783b0 interfaceC0783b0) {
    }

    public boolean T() {
        return true;
    }

    public java.util.concurrent.locks.ReentrantLock U() {
        return this.f.c();
    }

    public X50.q V() {
        return new X50.q(L());
    }

    public T50.X W() throws java.io.IOException {
        if (!U().isLocked()) {
            throw new java.lang.IllegalStateException("most hold lock to access stack");
        }
        T50.AbstractC0348p abstractC0348pL0 = L().l0();
        if (this.g == null) {
            this.g = abstractC0348pL0.g();
        }
        if (this.h == null) {
            this.h = T50.X.b(this.g, java.util.Arrays.asList(abstractC0348pL0.u()));
        }
        return this.h;
    }

    @Override // T50.P, e60.g0
    public e60.InterfaceC0783b0 f(java.lang.String str) throws java.io.IOException {
        return this.f.b(str);
    }

    @Override // T50.P, e60.g0
    public java.util.Map<java.lang.String, e60.InterfaceC0783b0> o(java.lang.String str) throws java.io.IOException {
        java.util.List<e60.InterfaceC0783b0> listE = this.f.e(str);
        v60.V.b bVar = new v60.V.b(listE.size());
        java.util.Iterator<e60.InterfaceC0783b0> it = listE.iterator();
        while (it.hasNext()) {
            bVar.a(it.next());
        }
        return new v60.X(str, bVar.j(), v60.V.m(), v60.V.m());
    }

    @Override // e60.g0
    public java.util.List<e60.InterfaceC0783b0> p(java.lang.String str) throws java.io.IOException {
        return this.f.e(str);
    }

    @Override // e60.g0
    public java.util.Set<e60.InterfaceC0783b0> r(e60.M m) throws java.io.IOException {
        return !V().g() ? super.r(m) : this.f.f(m);
    }

    @Override // e60.g0
    public boolean s() throws java.io.IOException {
        return this.f.g();
    }

    @Override // e60.g0
    public boolean u() {
        return true;
    }

    @Override // T50.P, e60.g0
    public boolean v(java.lang.String str) throws java.io.IOException {
        return this.f.h(str, new java.util.TreeSet<>(), new java.util.HashSet());
    }

    @Override // e60.g0
    public e60.C0792h z() {
        return new T50.V(this, L().l0());
    }
}
