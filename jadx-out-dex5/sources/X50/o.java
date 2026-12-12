package X50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class o extends e60.C0792h {
    public static volatile /* synthetic */ int[] q;
    public final java.util.concurrent.locks.Lock n;
    public final X50.s o;
    public final e60.n0 p;

    public o(e60.g0 g0Var, X50.s sVar, java.util.concurrent.locks.Lock lock, e60.n0 n0Var) {
        super(g0Var);
        this.o = sVar;
        this.n = lock;
        this.p = n0Var;
    }

    private boolean R(m60.O o, java.util.List<org.eclipse.jgit.transport.M0> list) throws java.io.IOException {
        if (t()) {
            return true;
        }
        for (org.eclipse.jgit.transport.M0 m0 : list) {
            m0.I(o);
            if (m0.q() == org.eclipse.jgit.transport.M0.b.UPDATE_NONFASTFORWARD) {
                m0.D(org.eclipse.jgit.transport.M0.a.REJECTED_NONFASTFORWARD);
                if (u()) {
                    org.eclipse.jgit.transport.M0.c(list);
                    return false;
                }
            }
        }
        return true;
    }

    private boolean S(m60.O o, java.util.List<org.eclipse.jgit.transport.M0> list) throws java.io.IOException {
        for (org.eclipse.jgit.transport.M0 m0 : list) {
            try {
                if (!m0.i().w(e60.M.P0())) {
                    o.B2(m0.i());
                }
            } catch (H50.C0260v unused) {
                m0.D(org.eclipse.jgit.transport.M0.a.REJECTED_MISSING_OBJECT);
                if (u()) {
                    org.eclipse.jgit.transport.M0.c(list);
                    return false;
                }
            }
        }
        return true;
    }

    public static /* synthetic */ boolean U(org.eclipse.jgit.transport.M0 m0) {
        return m0.q() == org.eclipse.jgit.transport.M0.b.DELETE;
    }

    public static /* synthetic */ boolean W(org.eclipse.jgit.transport.M0 m0) {
        return m0.p() == org.eclipse.jgit.transport.M0.a.NOT_ATTEMPTED;
    }

    public static /* synthetic */ void X(org.eclipse.jgit.transport.M0 m0) {
        m0.D(org.eclipse.jgit.transport.M0.a.LOCK_FAILURE);
    }

    public static boolean Y(org.eclipse.jgit.transport.M0 m0, @A50.b e60.InterfaceC0783b0 interfaceC0783b0) {
        if (interfaceC0783b0 == null) {
            return e60.AbstractC0782b.C(e60.M.P0(), m0.k()) && m0.l() == null;
        }
        if (interfaceC0783b0.i()) {
            return interfaceC0783b0.getTarget().getName().equals(m0.l());
        }
        e60.M mA = interfaceC0783b0.a();
        if (mA == null) {
            mA = e60.M.P0();
        }
        return m0.k().w(mA);
    }

    public static java.util.List<e60.InterfaceC0783b0> Z(m60.O o, java.util.List<org.eclipse.jgit.transport.M0> list) throws java.io.IOException {
        java.util.ArrayList arrayList = new java.util.ArrayList(list.size());
        for (org.eclipse.jgit.transport.M0 m0 : list) {
            if (m0.p() == org.eclipse.jgit.transport.M0.a.NOT_ATTEMPTED) {
                java.lang.String strO = m0.o();
                e60.M mI = m0.i();
                java.lang.String strJ = m0.j();
                if (e60.AbstractC0782b.C(e60.M.P0(), mI) && strJ == null) {
                    arrayList.add(new e60.O.c(e60.InterfaceC0783b0.a.NEW, strO, null));
                } else if (strJ != null) {
                    arrayList.add(new e60.w0(strO, new e60.O.c(e60.InterfaceC0783b0.a.NEW, strJ, null)));
                } else {
                    m60.J jB2 = o.B2(mI);
                    m60.J jI2 = jB2 instanceof m60.M ? o.I2(jB2) : null;
                    if (jI2 != null) {
                        arrayList.add(new e60.O.b(e60.InterfaceC0783b0.a.PACKED, strO, mI, jI2.e()));
                    } else {
                        arrayList.add(new e60.O.a(e60.InterfaceC0783b0.a.PACKED, strO, mI));
                    }
                }
            }
        }
        return arrayList;
    }

    public static /* synthetic */ int[] a() {
        int[] iArr = q;
        if (iArr != null) {
            return iArr;
        }
        int[] iArr2 = new int[org.eclipse.jgit.transport.M0.b.valuesCustom().length];
        try {
            iArr2[org.eclipse.jgit.transport.M0.b.CREATE.ordinal()] = 1;
        } catch (java.lang.NoSuchFieldError unused) {
        }
        try {
            iArr2[org.eclipse.jgit.transport.M0.b.DELETE.ordinal()] = 4;
        } catch (java.lang.NoSuchFieldError unused2) {
        }
        try {
            iArr2[org.eclipse.jgit.transport.M0.b.UPDATE.ordinal()] = 2;
        } catch (java.lang.NoSuchFieldError unused3) {
        }
        try {
            iArr2[org.eclipse.jgit.transport.M0.b.UPDATE_NONFASTFORWARD.ordinal()] = 3;
        } catch (java.lang.NoSuchFieldError unused4) {
        }
        q = iArr2;
        return iArr2;
    }

    private java.lang.String a0(org.eclipse.jgit.transport.M0 m0) {
        int i = a()[m0.q().ordinal()];
        if (i == 1) {
            return e60.k0.T3;
        }
        if (i == 2) {
            return t() ? e60.k0.V3 : e60.k0.U3;
        }
        if (i != 3) {
            return null;
        }
        return e60.k0.V3;
    }

    public abstract void O(java.util.List<e60.InterfaceC0783b0> list, java.util.List<org.eclipse.jgit.transport.M0> list2) throws java.io.IOException;

    public final boolean P(java.util.List<org.eclipse.jgit.transport.M0> list) throws java.io.IOException {
        java.util.TreeSet<java.lang.String> treeSet = new java.util.TreeSet<>();
        java.util.Set<java.lang.String> set = (java.util.Set) list.stream().filter(new java.util.function.Predicate() { // from class: X50.k
            @Override // java.util.function.Predicate
            public final boolean test(java.lang.Object obj) {
                return X50.o.U((org.eclipse.jgit.transport.M0) obj);
            }
        }).map(new java.util.function.Function() { // from class: X50.l
            @Override // java.util.function.Function
            public final java.lang.Object apply(java.lang.Object obj) {
                return ((org.eclipse.jgit.transport.M0) obj).o();
            }
        }).collect(java.util.stream.Collectors.toSet());
        boolean z = true;
        for (org.eclipse.jgit.transport.M0 m0 : list) {
            if (m0.q() != org.eclipse.jgit.transport.M0.b.DELETE) {
                java.lang.String strO = m0.o();
                if (this.o.h(strO, treeSet, set)) {
                    if (u()) {
                        m0.E(org.eclipse.jgit.transport.M0.a.REJECTED_OTHER_REASON, P50.a.d().Rb);
                    } else {
                        m0.D(org.eclipse.jgit.transport.M0.a.LOCK_FAILURE);
                    }
                    z = false;
                }
                treeSet.add(strO);
            }
        }
        if (u()) {
            if (!z) {
                list.stream().filter(new java.util.function.Predicate() { // from class: X50.m
                    @Override // java.util.function.Predicate
                    public final boolean test(java.lang.Object obj) {
                        return X50.o.W((org.eclipse.jgit.transport.M0) obj);
                    }
                }).forEach(new java.util.function.Consumer() { // from class: X50.n
                    @Override // java.util.function.Consumer
                    public final void accept(java.lang.Object obj) {
                        X50.o.X((org.eclipse.jgit.transport.M0) obj);
                    }
                });
            }
            return z;
        }
        java.util.Iterator<org.eclipse.jgit.transport.M0> it = list.iterator();
        while (it.hasNext()) {
            if (it.next().p() == org.eclipse.jgit.transport.M0.a.NOT_ATTEMPTED) {
                return true;
            }
        }
        return false;
    }

    public final boolean Q(java.util.List<org.eclipse.jgit.transport.M0> list) throws java.io.IOException {
        for (org.eclipse.jgit.transport.M0 m0 : list) {
            if (!Y(m0, this.o.b(m0.o()))) {
                m0.D(org.eclipse.jgit.transport.M0.a.LOCK_FAILURE);
                if (u()) {
                    org.eclipse.jgit.transport.M0.c(list);
                    return false;
                }
            }
        }
        return true;
    }

    public final java.util.List<org.eclipse.jgit.transport.M0> T() {
        return org.eclipse.jgit.transport.M0.g(k(), org.eclipse.jgit.transport.M0.a.NOT_ATTEMPTED);
    }

    public void b0(X50.y yVar, java.util.List<e60.InterfaceC0783b0> list, java.util.List<org.eclipse.jgit.transport.M0> list2) throws java.io.IOException {
        long jI = this.o.i();
        yVar.F(jI).E(jI).p().I(list);
        if (y()) {
            return;
        }
        c0(yVar, jI, list2);
    }

    public final void c0(X50.y yVar, long j, java.util.List<org.eclipse.jgit.transport.M0> list) throws java.io.IOException {
        java.lang.String str;
        java.lang.String strA0;
        java.util.HashMap map = new java.util.HashMap();
        java.util.ArrayList<java.lang.String> arrayList = new java.util.ArrayList(list.size());
        for (org.eclipse.jgit.transport.M0 m0 : list) {
            map.put(m0.o(), m0);
            arrayList.add(m0.o());
        }
        java.util.Collections.sort(arrayList);
        e60.X xP = p();
        if (xP == null) {
            xP = new e60.X(this.p);
        }
        e60.X x = xP;
        for (java.lang.String str2 : arrayList) {
            org.eclipse.jgit.transport.M0 m02 = (org.eclipse.jgit.transport.M0) map.get(str2);
            if (!z(m02)) {
                java.lang.String strR = r(m02);
                if (!B(m02) || (strA0 = a0(m02)) == null) {
                    str = strR;
                } else {
                    if (!strR.isEmpty()) {
                        strA0 = strR + ": " + strA0;
                    }
                    str = strA0;
                }
                yVar.N(str2, j, x, m02.k(), m02.i(), str);
            }
        }
    }

    @Override // e60.C0792h
    public void j(m60.O o, e60.Y y, java.util.List<java.lang.String> list) {
        java.util.List<org.eclipse.jgit.transport.M0> listT = T();
        if (listT.isEmpty()) {
            return;
        }
        if (list != null) {
            H(list);
        }
        try {
            if (S(o, listT) && R(o, T())) {
                listT = T();
                this.n.lock();
                try {
                    if (Q(listT)) {
                        if (P(T())) {
                            listT = T();
                            if (g(e60.C0792h.l)) {
                                O(Z(o, listT), listT);
                                for (org.eclipse.jgit.transport.M0 m0 : listT) {
                                    if (m0.p() == org.eclipse.jgit.transport.M0.a.NOT_ATTEMPTED) {
                                        m0.D(org.eclipse.jgit.transport.M0.a.OK);
                                    }
                                }
                            }
                        }
                    }
                } finally {
                    this.n.unlock();
                }
            }
        } catch (java.io.IOException unused) {
            listT.get(0).E(org.eclipse.jgit.transport.M0.a.LOCK_FAILURE, "io error");
            org.eclipse.jgit.transport.M0.c(listT);
        }
    }
}
