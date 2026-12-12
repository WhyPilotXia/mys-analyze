package U50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class E0 extends e60.C0792h {
    public static volatile /* synthetic */ int[] o;
    public static final /* synthetic */ boolean p = false;
    public U50.H0 n;

    public E0(U50.H0 h0) {
        super(h0);
        this.n = h0;
    }

    public static v60.V<e60.InterfaceC0783b0> L(m60.O o2, v60.V<e60.InterfaceC0783b0> v, java.util.List<org.eclipse.jgit.transport.M0> list) throws java.io.IOException {
        java.util.Collections.sort(list, java.util.Comparator.comparing(new U50.B0()));
        java.util.Iterator<org.eclipse.jgit.transport.M0> it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            int i2 = a()[it.next().q().ordinal()];
            if (i2 == 1) {
                i++;
            } else if (i2 == 4) {
                i--;
            }
        }
        v60.V.b bVar = new v60.V.b(v.size() + i);
        int i3 = 0;
        int i4 = 0;
        while (true) {
            if (i3 >= v.size() && i4 >= list.size()) {
                return bVar.j();
            }
            e60.InterfaceC0783b0 interfaceC0783b0P = i3 < v.size() ? v.p(i3) : null;
            org.eclipse.jgit.transport.M0 m0 = i4 < list.size() ? list.get(i4) : null;
            int iCompareTo = (interfaceC0783b0P == null || m0 == null) ? interfaceC0783b0P == null ? 1 : m0 == null ? -1 : 0 : interfaceC0783b0P.getName().compareTo(m0.o());
            if (iCompareTo < 0) {
                bVar.a(interfaceC0783b0P);
            } else if (iCompareTo > 0) {
                if (m0.q() != org.eclipse.jgit.transport.M0.b.CREATE) {
                    R(m0, list);
                    return null;
                }
                bVar.a(T(o2, m0));
                i4++;
            } else {
                if (!m0.k().w(interfaceC0783b0P.a())) {
                    R(m0, list);
                    return null;
                }
                if (m0.q() != org.eclipse.jgit.transport.M0.b.DELETE) {
                    bVar.a(T(o2, m0));
                }
                i4++;
            }
            i3++;
        }
    }

    public static boolean P(java.util.List<org.eclipse.jgit.transport.M0> list) {
        for (org.eclipse.jgit.transport.M0 m0 : list) {
            if (m0.l() != null || m0.j() != null) {
                return true;
            }
        }
        return false;
    }

    public static /* synthetic */ void Q(org.eclipse.jgit.transport.M0 m0) {
        m0.D(org.eclipse.jgit.transport.M0.a.OK);
    }

    public static void R(org.eclipse.jgit.transport.M0 m0, java.util.List<org.eclipse.jgit.transport.M0> list) {
        V(m0, org.eclipse.jgit.transport.M0.a.LOCK_FAILURE, list);
    }

    public static e60.InterfaceC0783b0 T(m60.O o2, org.eclipse.jgit.transport.M0 m0) throws java.io.IOException {
        e60.M mE = m0.i().e();
        m60.J jB2 = o2.B2(mE);
        return jB2 instanceof m60.M ? new e60.O.b(e60.InterfaceC0783b0.a.PACKED, m0.o(), mE, o2.I2(jB2).e()) : new e60.O.a(e60.InterfaceC0783b0.a.PACKED, m0.o(), mE);
    }

    public static void U(org.eclipse.jgit.transport.M0 m0, org.eclipse.jgit.transport.M0.a aVar, java.lang.String str, java.util.List<org.eclipse.jgit.transport.M0> list) {
        m0.E(aVar, str);
        for (org.eclipse.jgit.transport.M0 m02 : list) {
            if (m02.p() == org.eclipse.jgit.transport.M0.a.OK) {
                m02.D(org.eclipse.jgit.transport.M0.a.NOT_ATTEMPTED);
            }
        }
        org.eclipse.jgit.transport.M0.c(list);
    }

    public static void V(org.eclipse.jgit.transport.M0 m0, org.eclipse.jgit.transport.M0.a aVar, java.util.List<org.eclipse.jgit.transport.M0> list) {
        U(m0, aVar, null, list);
    }

    public static void X(@A50.b java.util.Map<?, U50.C0386e0> map) {
        if (map != null) {
            map.values().forEach(new java.util.function.Consumer() { // from class: U50.D0
                @Override // java.util.function.Consumer
                public final void accept(java.lang.Object obj) {
                    ((U50.C0386e0) obj).s();
                }
            });
        }
    }

    public static /* synthetic */ int[] a() {
        int[] iArr = o;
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
        o = iArr2;
        return iArr2;
    }

    public final boolean M(java.util.List<org.eclipse.jgit.transport.M0> list) throws java.io.IOException {
        java.util.HashSet hashSet = new java.util.HashSet();
        java.util.HashSet hashSet2 = new java.util.HashSet();
        java.util.HashSet hashSet3 = new java.util.HashSet();
        for (org.eclipse.jgit.transport.M0 m0 : list) {
            if (m0.q() != org.eclipse.jgit.transport.M0.b.DELETE) {
                hashSet.add(m0.o());
                e60.C0792h.e(m0.o(), hashSet2);
            } else {
                hashSet3.add(m0.o());
            }
        }
        for (java.lang.String str : this.n.o("").keySet()) {
            if (!hashSet3.contains(str)) {
                hashSet.add(str);
                e60.C0792h.e(str, hashSet2);
            }
        }
        for (org.eclipse.jgit.transport.M0 m02 : list) {
            if (m02.q() != org.eclipse.jgit.transport.M0.b.DELETE && hashSet2.contains(m02.o())) {
                R(m02, list);
                return false;
            }
            java.util.Iterator<java.lang.String> it = e60.C0792h.l(m02.o()).iterator();
            while (it.hasNext()) {
                if (hashSet.contains(it.next())) {
                    R(m02, list);
                    return false;
                }
            }
        }
        return true;
    }

    public final boolean N(m60.O o2, java.util.List<org.eclipse.jgit.transport.M0> list) throws java.io.IOException {
        if (t()) {
            return true;
        }
        for (org.eclipse.jgit.transport.M0 m0 : list) {
            m0.I(o2);
            if (m0.q() == org.eclipse.jgit.transport.M0.b.UPDATE_NONFASTFORWARD) {
                V(m0, org.eclipse.jgit.transport.M0.a.REJECTED_NONFASTFORWARD, list);
                return false;
            }
        }
        return true;
    }

    public final boolean O(m60.O o2, java.util.List<org.eclipse.jgit.transport.M0> list) throws java.io.IOException {
        for (org.eclipse.jgit.transport.M0 m0 : list) {
            try {
                if (!m0.i().w(e60.M.P0())) {
                    o2.B2(m0.i());
                }
            } catch (H50.C0260v unused) {
                V(m0, org.eclipse.jgit.transport.M0.a.REJECTED_MISSING_OBJECT, list);
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x006c, code lost:
    
        r3 = r4;
     */
    @A50.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final java.util.Map<java.lang.String, U50.C0386e0> S(java.util.List<org.eclipse.jgit.transport.M0> list) throws java.io.IOException {
        java.util.HashMap map = new java.util.HashMap();
        try {
            java.util.Iterator<java.lang.Integer> it = this.n.T().iterator();
            org.eclipse.jgit.transport.M0 m0 = null;
            while (it.hasNext()) {
                int iIntValue = it.next().intValue();
                X(map);
                map.clear();
                U50.H0.x0(iIntValue);
                java.util.Iterator<org.eclipse.jgit.transport.M0> it2 = list.iterator();
                while (it2.hasNext()) {
                    org.eclipse.jgit.transport.M0 next = it2.next();
                    java.lang.String strO = next.o();
                    U50.C0386e0 c0386e0 = new U50.C0386e0(this.n.O(strO));
                    if (map.put(strO, c0386e0) != null) {
                        throw new java.io.IOException(java.text.MessageFormat.format(P50.a.d().z3, strO));
                    }
                    if (!c0386e0.l()) {
                        break;
                    }
                }
                X(null);
                return map;
            }
            X(map);
            if (m0 == null) {
                m0 = list.get(0);
            }
            R(m0, list);
            return null;
        } catch (java.lang.Throwable th) {
            X(map);
            throw th;
        }
    }

    public final java.lang.String W(org.eclipse.jgit.transport.M0 m0) {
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

    public final void Y(java.util.List<org.eclipse.jgit.transport.M0> list) {
        java.lang.String str;
        java.lang.String strW;
        e60.X xP = p();
        if (xP == null) {
            xP = new e60.X(this.n.S());
        }
        for (org.eclipse.jgit.transport.M0 m0 : list) {
            if (m0.p() == org.eclipse.jgit.transport.M0.a.OK) {
                java.lang.String strO = m0.o();
                if (m0.q() == org.eclipse.jgit.transport.M0.b.DELETE) {
                    try {
                        U50.H0.L(this.n.d0(strO), U50.H0.Z(strO));
                    } catch (java.io.IOException unused) {
                    }
                } else if (!z(m0)) {
                    java.lang.String strR = r(m0);
                    if (!B(m0) || (strW = W(m0)) == null) {
                        str = strR;
                    } else {
                        if (!strR.isEmpty()) {
                            strW = strR + ": " + strW;
                        }
                        str = strW;
                    }
                    new U50.M0(this.n, w(m0)).f(strO, m0.k(), m0.i(), xP, str);
                }
            }
        }
    }

    @Override // e60.C0792h
    public void j(m60.O o2, e60.Y y, java.util.List<java.lang.String> list) throws java.io.IOException {
        U50.H0.h hVarR;
        if (!u()) {
            super.j(o2, y, list);
            return;
        }
        java.util.List<org.eclipse.jgit.transport.M0> listG = org.eclipse.jgit.transport.M0.g(k(), org.eclipse.jgit.transport.M0.a.NOT_ATTEMPTED);
        if (listG.isEmpty()) {
            return;
        }
        if (listG.size() == 1) {
            super.j(o2, y, list);
            return;
        }
        if (P(listG)) {
            U(listG.get(0), org.eclipse.jgit.transport.M0.a.REJECTED_OTHER_REASON, P50.a.d().y, listG);
            return;
        }
        if (g(e60.C0792h.l)) {
            if (list != null) {
                H(list);
            }
            if (M(listG) && O(o2, listG) && N(o2, listG)) {
                try {
                    this.n.m0((java.util.List) listG.stream().map(new U50.B0()).collect(java.util.stream.Collectors.toList()));
                    this.n.l.lock();
                    java.util.Map<java.lang.String, U50.C0386e0> mapS = null;
                    try {
                        if (this.n.W()) {
                            hVarR = this.n.R();
                        } else {
                            mapS = S(listG);
                            if (mapS == null) {
                                try {
                                    X(mapS);
                                    return;
                                } finally {
                                }
                            }
                            hVarR = this.n.l0(mapS);
                        }
                        v60.V<e60.InterfaceC0783b0> vL = L(o2, hVarR, listG);
                        if (vL == null) {
                            try {
                                X(mapS);
                                return;
                            } finally {
                            }
                        }
                        U50.C0386e0 c0386e0A0 = this.n.a0();
                        if (c0386e0A0 == null) {
                            R(listG.get(0), listG);
                            try {
                                X(mapS);
                                return;
                            } finally {
                            }
                        }
                        this.n.I(c0386e0A0, vL, hVarR, true);
                        try {
                            X(mapS);
                            this.n.l.unlock();
                            this.n.P();
                            listG.forEach(new java.util.function.Consumer() { // from class: U50.C0
                                @Override // java.util.function.Consumer
                                public final void accept(java.lang.Object obj) {
                                    U50.E0.Q((org.eclipse.jgit.transport.M0) obj);
                                }
                            });
                            Y(listG);
                        } finally {
                        }
                    } catch (java.lang.Throwable th) {
                        try {
                            X(null);
                            throw th;
                        } finally {
                        }
                    }
                } catch (H50.C0258t unused) {
                    R(listG.get(0), listG);
                }
            }
        }
    }
}
