package U50;

/* renamed from: U50.o, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0405o extends e60.g0 {
    public final X50.s d;
    public final U50.F e;
    public final U50.C f;

    /* renamed from: U50.o$a */
    public class a extends X50.s {
        public a() {
        }

        @Override // X50.s
        public X50.f j() throws java.io.IOException {
            return U50.C0405o.this.f.B();
        }
    }

    /* renamed from: U50.o$b */
    public class b extends e60.h0 {
        public b(e60.i0 i0Var, e60.i0 i0Var2) {
            super(i0Var, i0Var2);
        }

        @Override // e60.h0
        public e60.i0.c b() throws java.io.IOException {
            e60.InterfaceC0783b0 interfaceC0783b0F = U50.C0405o.this.f(this.a.i());
            return (U50.C0405o.this.f(this.b.i()) == null && interfaceC0783b0F != null && this.a.k().w(interfaceC0783b0F.a())) ? interfaceC0783b0F.i() ? e60.i0.c.IO_FAILURE : !U50.C0405o.this.O(new U50.C.e() { // from class: U50.p
                @Override // U50.C.e
                public final void a(X50.y yVar) throws java.io.IOException {
                    this.a.l(yVar);
                }
            }) ? e60.i0.c.LOCK_FAILURE : e60.i0.c.RENAMED : e60.i0.c.LOCK_FAILURE;
        }

        public void l(X50.y yVar) throws java.io.IOException {
            long jI = U50.C0405o.this.d.i();
            yVar.F(jI).E(jI).p();
            java.util.ArrayList arrayList = new java.util.ArrayList(3);
            e60.InterfaceC0783b0 interfaceC0783b0M = this.b.m();
            e60.InterfaceC0783b0 interfaceC0783b0F = U50.C0405o.this.f("HEAD");
            if (interfaceC0783b0F != null && interfaceC0783b0F.i() && interfaceC0783b0F.g().getName().equals(this.a.i())) {
                arrayList.add(new e60.w0("HEAD", interfaceC0783b0M, jI));
            }
            e60.M mA = this.a.m().a();
            e60.InterfaceC0783b0.a aVar = e60.InterfaceC0783b0.a.NEW;
            arrayList.add(new e60.O.a(aVar, this.b.i(), mA));
            arrayList.add(new e60.O.c(aVar, this.a.i(), null));
            yVar.I(arrayList);
            e60.X xO = this.b.o();
            if (xO == null) {
                xO = new e60.X(U50.C0405o.this.e);
            }
            e60.X x = xO;
            if (this.b.p().isEmpty()) {
                return;
            }
            java.util.List<java.lang.String> list = (java.util.List) arrayList.stream().map(new java.util.function.Function() { // from class: U50.q
                @Override // java.util.function.Function
                public final java.lang.Object apply(java.lang.Object obj) {
                    return ((e60.InterfaceC0783b0) obj).getName();
                }
            }).collect(java.util.stream.Collectors.toList());
            java.util.Collections.sort(list);
            for (java.lang.String str : list) {
                yVar.N(str, jI, x, ("HEAD".equals(str) || str.equals(this.a.i())) ? mA : e60.M.P0(), ("HEAD".equals(str) || str.equals(this.b.i())) ? mA : e60.M.P0(), this.b.p());
            }
        }
    }

    /* renamed from: U50.o$c */
    public class c extends X50.o {
        public c(U50.C0405o c0405o, e60.n0 n0Var) {
            super(c0405o, c0405o.d, c0405o.S(), n0Var);
        }

        @Override // X50.o
        public void O(final java.util.List<e60.InterfaceC0783b0> list, final java.util.List<org.eclipse.jgit.transport.M0> list2) throws java.io.IOException {
            if (U50.C0405o.this.O(new U50.C.e() { // from class: U50.r
                @Override // U50.C.e
                public final void a(X50.y yVar) throws java.io.IOException {
                    this.a.e0(list, list2, yVar);
                }
            })) {
                return;
            }
            for (org.eclipse.jgit.transport.M0 m0 : list2) {
                if (m0.p() == org.eclipse.jgit.transport.M0.a.NOT_ATTEMPTED) {
                    m0.C(e60.i0.c.LOCK_FAILURE);
                }
            }
        }

        public final /* synthetic */ void e0(java.util.List list, java.util.List list2, X50.y yVar) throws java.io.IOException {
            b0(yVar, list, list2);
        }
    }

    /* renamed from: U50.o$d */
    public class d extends e60.i0 {
        public m60.O n;
        public e60.InterfaceC0783b0 o;

        public d(e60.InterfaceC0783b0 interfaceC0783b0) {
            super(interfaceC0783b0);
        }

        @Override // e60.i0
        public boolean K(boolean z) throws java.io.IOException {
            e60.InterfaceC0783b0 interfaceC0783b0M = m();
            this.o = interfaceC0783b0M;
            if (z) {
                this.o = interfaceC0783b0M.g();
            }
            e60.InterfaceC0783b0 interfaceC0783b0F = U50.C0405o.this.f(this.o.getName());
            if (interfaceC0783b0F == null) {
                return true;
            }
            G(interfaceC0783b0F.a());
            return true;
        }

        @Override // e60.i0
        public void L() {
        }

        @Override // e60.i0
        public e60.i0.c N(m60.O o) throws java.io.IOException {
            try {
                this.n = o;
                return super.N(o);
            } finally {
                this.n = null;
            }
        }

        public void P(X50.y yVar) throws java.io.IOException {
            e60.O.c cVar = new e60.O.c(e60.InterfaceC0783b0.a.NEW, this.o.getName(), null);
            long jI = U50.C0405o.this.d.i();
            yVar.F(jI).E(jI).p().P(cVar);
            e60.M mP0 = e60.M.P0();
            e60.InterfaceC0783b0 interfaceC0783b0F = U50.C0405o.this.f(this.o.getName());
            if (interfaceC0783b0F != null) {
                e60.InterfaceC0783b0 interfaceC0783b0G = interfaceC0783b0F.g();
                if (interfaceC0783b0G.a() != null) {
                    mP0 = interfaceC0783b0G.a();
                }
            }
            yVar.N(this.o.getName(), jI, o(), mP0, e60.M.P0(), p());
        }

        public void Q(X50.y yVar) throws java.io.IOException {
            long jI = U50.C0405o.this.d.i();
            yVar.F(jI).E(jI).p().P(this.o);
            e60.M mP0 = e60.M.P0();
            e60.InterfaceC0783b0 interfaceC0783b0F = U50.C0405o.this.f(this.o.getName());
            if (interfaceC0783b0F != null) {
                e60.InterfaceC0783b0 interfaceC0783b0G = interfaceC0783b0F.g();
                if (interfaceC0783b0G.a() != null) {
                    mP0 = interfaceC0783b0G.a();
                }
            }
            e60.M m = mP0;
            e60.InterfaceC0783b0 interfaceC0783b0G2 = this.o.g();
            yVar.N(this.o.getName(), jI, o(), m, interfaceC0783b0G2.a() != null ? interfaceC0783b0G2.a() : e60.M.P0(), p());
        }

        /* JADX WARN: Removed duplicated region for block: B:9:0x003c  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void R(X50.y yVar) throws java.io.IOException {
            e60.InterfaceC0783b0 aVar;
            if (this.n == null || e60.M.P0().w(j())) {
                aVar = null;
            } else {
                m60.J jB2 = this.n.B2(j());
                if (jB2 instanceof m60.M) {
                    aVar = new e60.O.b(e60.InterfaceC0783b0.a.PACKED, this.o.getName(), j(), this.n.I2(jB2).e());
                }
            }
            if (aVar == null) {
                aVar = new e60.O.a(e60.InterfaceC0783b0.a.PACKED, this.o.getName(), j());
            }
            long jI = U50.C0405o.this.d.i();
            yVar.F(jI).E(jI).p().P(aVar);
            e60.M mK = k();
            if (mK == null) {
                mK = e60.M.P0();
            }
            yVar.N(this.o.getName(), jI, o(), mK, j(), p());
        }

        @Override // e60.i0
        public e60.i0.c d(e60.i0.c cVar) throws java.io.IOException {
            if (v()) {
                J(java.lang.String.valueOf(p()) + ": " + cVar.toString(), false);
            }
            return !U50.C0405o.this.O(new U50.C.e() { // from class: U50.t
                @Override // U50.C.e
                public final void a(X50.y yVar) throws java.io.IOException {
                    this.a.P(yVar);
                }
            }) ? e60.i0.c.LOCK_FAILURE : cVar;
        }

        @Override // e60.i0
        public e60.i0.c e(java.lang.String str) throws java.io.IOException {
            if (v()) {
                J(java.lang.String.valueOf(p()) + ": " + e60.i0.c.FORCED.toString(), false);
            }
            boolean z = U50.C0405o.this.f(i()) != null;
            this.o = new e60.w0(i(), new e60.O.c(e60.InterfaceC0783b0.a.NEW, str, null), U50.C0405o.this.d.i());
            return !U50.C0405o.this.O(new U50.C.e() { // from class: U50.u
                @Override // U50.C.e
                public final void a(X50.y yVar) throws java.io.IOException {
                    this.a.Q(yVar);
                }
            }) ? e60.i0.c.LOCK_FAILURE : z ? e60.i0.c.FORCED : e60.i0.c.NEW;
        }

        @Override // e60.i0
        public e60.i0.c f(e60.i0.c cVar) throws java.io.IOException {
            if (v()) {
                J(java.lang.String.valueOf(p()) + ": " + cVar.toString(), false);
            }
            return !U50.C0405o.this.O(new U50.C.e() { // from class: U50.s
                @Override // U50.C.e
                public final void a(X50.y yVar) throws java.io.IOException {
                    this.a.R(yVar);
                }
            }) ? e60.i0.c.LOCK_FAILURE : cVar;
        }

        @Override // e60.i0
        public e60.g0 n() {
            return U50.C0405o.this;
        }

        @Override // e60.i0
        public e60.X o() {
            e60.X xO = super.o();
            return xO == null ? new e60.X(q()) : xO;
        }

        @Override // e60.i0
        public e60.n0 q() {
            return U50.C0405o.this.e;
        }
    }

    public C0405o(U50.F f) throws java.io.IOException {
        this(f, new java.io.File(new java.io.File(f.B(), "reftable"), e60.C0805v.L));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static U50.C0405o Q(final U50.F f, final boolean z) throws java.io.IOException {
        java.io.File file;
        java.io.File file2;
        java.io.File file3 = null;
        java.lang.Object[] objArr = 0;
        java.lang.Object[] objArr2 = 0;
        java.lang.Throwable th = null;
        java.lang.Object[] objArr3 = null;
        try {
            file = new java.io.File(f.B(), "reftable");
            file2 = new java.io.File(file, e60.C0805v.L);
        } catch (java.lang.Throwable th2) {
            th = th2;
        }
        try {
            if (!file.isDirectory()) {
                file.mkdir();
            }
            try {
                U50.C c2 = new U50.C(file2, file, null, new java.util.function.Supplier() { // from class: U50.k
                    @Override // java.util.function.Supplier
                    public final java.lang.Object get() {
                        return f.z();
                    }
                });
                try {
                    c2.j(new U50.C.e() { // from class: U50.l
                        @Override // U50.C.e
                        public final void a(X50.y yVar) throws java.io.IOException {
                            U50.C0405o.b0(f, yVar, z);
                        }
                    });
                    return null;
                } finally {
                    c2.close();
                }
            } finally {
            }
        } catch (java.lang.Throwable th3) {
            th = th3;
            file3 = file2;
            if (file3 != null) {
                file3.delete();
            }
            throw th;
        }
    }

    private e60.InterfaceC0783b0 R(e60.InterfaceC0783b0 interfaceC0783b0) throws java.io.IOException {
        try {
            m60.O o = new m60.O(this.e);
            try {
                m60.J jB2 = o.B2(interfaceC0783b0.a());
                if (jB2 instanceof m60.M) {
                    e60.O.b bVar = new e60.O.b(interfaceC0783b0.c(), interfaceC0783b0.getName(), interfaceC0783b0.a(), o.I2(jB2).e(), u() ? interfaceC0783b0.h() : -1L);
                    o.close();
                    return bVar;
                }
                e60.O.a aVar = new e60.O.a(interfaceC0783b0.c(), interfaceC0783b0.getName(), interfaceC0783b0.a(), u() ? interfaceC0783b0.h() : -1L);
                o.close();
                return aVar;
            } catch (java.lang.Throwable th) {
                o.close();
                throw th;
            }
        } finally {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public java.util.concurrent.locks.ReentrantLock S() {
        return this.d.c();
    }

    public static boolean U(java.io.File file) {
        return new java.io.File(file, "reftable").isDirectory();
    }

    private static e60.InterfaceC0783b0 Z(e60.InterfaceC0783b0 interfaceC0783b0, e60.InterfaceC0783b0 interfaceC0783b02, boolean z) {
        if (!interfaceC0783b0.i()) {
            return interfaceC0783b02;
        }
        return new e60.w0(interfaceC0783b0.getName(), Z(interfaceC0783b0.getTarget(), interfaceC0783b02, z), z ? interfaceC0783b0.h() : -1L);
    }

    public static e60.InterfaceC0783b0 a0(m60.O o, e60.InterfaceC0783b0 interfaceC0783b0) throws java.io.IOException {
        if (interfaceC0783b0.i()) {
            return new e60.w0(interfaceC0783b0.getName(), new e60.O.c(e60.InterfaceC0783b0.a.NEW, interfaceC0783b0.getTarget().getName(), null));
        }
        e60.M mA = interfaceC0783b0.a();
        m60.J jB2 = o.B2(mA);
        m60.J jI2 = jB2 instanceof m60.M ? o.I2(jB2) : null;
        return jI2 != null ? new e60.O.b(e60.InterfaceC0783b0.a.PACKED, interfaceC0783b0.getName(), mA, jI2.e()) : new e60.O.a(e60.InterfaceC0783b0.a.PACKED, interfaceC0783b0.getName(), mA);
    }

    public static void b0(e60.n0 n0Var, X50.y yVar, boolean z) throws java.io.IOException {
        java.util.List<e60.InterfaceC0783b0> listN = n0Var.m0().n();
        int iMax = 0;
        if (z) {
            java.util.Iterator<e60.InterfaceC0783b0> it = listN.iterator();
            while (it.hasNext()) {
                e60.l0 l0VarO0 = n0Var.o0(it.next().getName());
                if (l0VarO0 != null) {
                    iMax = java.lang.Math.max(l0VarO0.d().size(), iMax);
                }
            }
        }
        int i = iMax;
        yVar.F(1L).E(i + 1).p();
        java.lang.Throwable th = null;
        try {
            m60.O o = new m60.O(n0Var);
            try {
                java.util.ArrayList arrayList = new java.util.ArrayList(listN.size());
                java.util.Iterator<e60.InterfaceC0783b0> it2 = listN.iterator();
                while (it2.hasNext()) {
                    arrayList.add(a0(o, it2.next()));
                }
                yVar.I(arrayList);
                o.close();
                if (z) {
                    for (e60.InterfaceC0783b0 interfaceC0783b0 : listN) {
                        long j = i;
                        e60.l0 l0VarO02 = n0Var.o0(interfaceC0783b0.getName());
                        if (l0VarO02 != null) {
                            long j2 = j;
                            for (e60.k0 k0Var : l0VarO02.d()) {
                                yVar.N(interfaceC0783b0.getName(), j2, k0Var.f(), k0Var.e(), k0Var.d(), k0Var.c());
                                j2--;
                            }
                        }
                    }
                }
            } catch (java.lang.Throwable th2) {
                o.close();
                throw th2;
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

    @Override // e60.g0
    public e60.h0 A(java.lang.String str, java.lang.String str2) throws java.io.IOException {
        return new U50.C0405o.b(B(str, true), B(str2, true));
    }

    @Override // e60.g0
    public e60.i0 B(java.lang.String str, boolean z) throws java.io.IOException {
        e60.InterfaceC0783b0 interfaceC0783b0F = f(str);
        boolean z2 = false;
        if (interfaceC0783b0F == null) {
            interfaceC0783b0F = new e60.O.c(e60.InterfaceC0783b0.a.NEW, str, null);
        } else if (z && interfaceC0783b0F.i()) {
            z2 = true;
        }
        U50.C0405o.d dVar = new U50.C0405o.d(interfaceC0783b0F);
        if (z2) {
            dVar.B();
        }
        return dVar;
    }

    @Override // e60.g0
    public e60.InterfaceC0783b0 C(e60.InterfaceC0783b0 interfaceC0783b0) throws java.io.IOException {
        e60.InterfaceC0783b0 interfaceC0783b0G = interfaceC0783b0.g();
        return (interfaceC0783b0G.e() || interfaceC0783b0G.a() == null) ? interfaceC0783b0 : Z(interfaceC0783b0, R(interfaceC0783b0G), u());
    }

    @Override // e60.g0
    public boolean D() {
        return true;
    }

    public final boolean O(U50.C.e eVar) throws java.lang.InterruptedException, java.io.IOException {
        if (this.f.j(eVar)) {
            this.d.a();
            return true;
        }
        this.f.F0();
        this.d.a();
        return false;
    }

    public void P() throws java.io.IOException {
        this.d.c().lock();
        try {
            this.f.s();
            this.d.a();
        } finally {
            this.d.c().unlock();
        }
    }

    public e60.l0 T(java.lang.String str) throws java.io.IOException {
        return this.d.d(str);
    }

    public final /* synthetic */ void V() {
        this.e.o(new I50.g());
    }

    public final /* synthetic */ e60.r W() {
        return this.e.z();
    }

    @Override // e60.g0
    public void d() {
        this.f.close();
    }

    @Override // e60.g0
    public void e() throws java.io.IOException {
        v60.C1758t.x(new java.io.File(this.e.B(), "reftable"), true);
    }

    @Override // e60.g0
    public e60.InterfaceC0783b0 f(java.lang.String str) throws java.io.IOException {
        return this.d.b(str);
    }

    @Override // e60.g0
    public java.util.List<e60.InterfaceC0783b0> k() throws java.io.IOException {
        return java.util.Collections.emptyList();
    }

    @Override // e60.g0
    public java.util.List<e60.InterfaceC0783b0> n() throws java.io.IOException {
        return super.n();
    }

    @Override // e60.g0
    public java.util.Map<java.lang.String, e60.InterfaceC0783b0> o(java.lang.String str) throws java.io.IOException {
        java.util.List<e60.InterfaceC0783b0> listE = this.d.e(str);
        v60.V.b bVar = new v60.V.b(listE.size());
        java.util.Iterator<e60.InterfaceC0783b0> it = listE.iterator();
        while (it.hasNext()) {
            bVar.a(it.next());
        }
        return new v60.X(str, bVar.j(), v60.V.m(), v60.V.m());
    }

    @Override // e60.g0
    public boolean s() throws java.io.IOException {
        return this.d.g();
    }

    @Override // e60.g0
    public boolean v(java.lang.String str) throws java.io.IOException {
        return this.d.h(str, new java.util.TreeSet<>(), new java.util.HashSet());
    }

    @Override // e60.g0
    @A50.a
    public e60.C0792h z() {
        return new U50.C0405o.c(this, this.e);
    }

    public C0405o(U50.F f, java.io.File file) throws java.io.IOException {
        this.e = f;
        this.f = new U50.C(file, new java.io.File(f.B(), "reftable"), new java.lang.Runnable() { // from class: U50.m
            @Override // java.lang.Runnable
            public final void run() {
                this.a.V();
            }
        }, new java.util.function.Supplier() { // from class: U50.n
            @Override // java.util.function.Supplier
            public final java.lang.Object get() {
                return this.a.W();
            }
        });
        this.d = new U50.C0405o.a();
    }
}
