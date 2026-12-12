package W50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class x {
    public static final int n = 86400;
    public static final int o = 2000;
    public static final java.util.Comparator<m60.F> p = new java.util.Comparator() { // from class: W50.w
        @Override // java.util.Comparator
        public final int compare(java.lang.Object obj, java.lang.Object obj2) {
            return W50.x.d((m60.F) obj, (m60.F) obj2);
        }
    };
    public final e60.V a;
    public final e60.Y b;
    public final java.util.Set<? extends e60.M> c;
    public final U50.C0398k0 d;
    public final U50.C0381c e;
    public final U50.C0400l0 f;
    public final U50.C0381c g;
    public final int h;
    public final int i;
    public final int j;
    public final int k;
    public final int l;
    public final long m;

    public static final class a implements java.lang.Iterable<m60.F> {
        public final java.util.Set<? extends e60.M> a;
        public final java.util.List<m60.F> b;
        public final e60.InterfaceC0794j.b c;
        public final java.util.List<W50.c> d;
        public final m60.F[] e;
        public final int f;

        /* renamed from: W50.x$a$a, reason: collision with other inner class name */
        public class C0076a implements java.util.Iterator<m60.F> {
            public int a;

            public C0076a() {
                this.a = W50.x.a.this.f;
            }

            @Override // java.util.Iterator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public m60.F next() {
                m60.F[] fArr = W50.x.a.this.e;
                int i = this.a;
                this.a = i + 1;
                return fArr[i];
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.a < W50.x.a.this.e.length;
            }

            @Override // java.util.Iterator
            public void remove() {
                throw new java.lang.UnsupportedOperationException();
            }
        }

        public a(java.util.Set<? extends e60.M> set, m60.F[] fArr, int i, java.util.List<m60.F> list, e60.InterfaceC0794j.b bVar, java.util.List<W50.c> list2) {
            this.a = set;
            this.e = fArr;
            this.f = i;
            this.b = list;
            this.c = bVar;
            this.d = list2;
        }

        public int c() {
            return this.e.length - this.f;
        }

        @Override // java.lang.Iterable
        public java.util.Iterator<m60.F> iterator() {
            return new W50.x.a.C0076a();
        }
    }

    public static class b extends n60.k {
        public final e60.InterfaceC0794j.b f;

        public b(e60.InterfaceC0794j.b bVar) {
            this.f = bVar;
        }

        @Override // n60.k
        public final boolean b(m60.O o, m60.F f) {
            if (!this.f.o(f)) {
                return true;
            }
            for (m60.F f2 : f.v1()) {
                f2.Q0(m60.H.e);
            }
            return false;
        }

        @Override // n60.k
        public final boolean d() {
            return false;
        }

        @Override // n60.k
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public final W50.x.b clone() {
            throw new java.lang.UnsupportedOperationException();
        }
    }

    public x(e60.V v, U50.C0398k0 c0398k0, e60.Y y, java.util.Set<? extends e60.M> set, p60.C1432a c1432a) throws java.io.IOException {
        this.a = v;
        this.d = c0398k0;
        this.b = y;
        this.c = set;
        this.e = new U50.C0381c(c0398k0);
        U50.C0400l0 c0400l0N = U50.C0400l0.n(v.o(), c0398k0);
        this.f = c0400l0N;
        this.g = new U50.C0381c(c0400l0N);
        this.h = c1432a.d();
        this.i = c1432a.h();
        this.j = c1432a.i();
        this.k = c1432a.e();
        this.l = c1432a.f();
        this.m = (v60.g0.i().f() / 1000) - (c1432a.g() * 86400);
    }

    public static /* synthetic */ int d(m60.F f, m60.F f2) {
        return java.lang.Integer.signum(f2.l1() - f.l1());
    }

    public final W50.x.a b(m60.O o2, int i, java.util.Set<? extends e60.M> set) throws java.io.IOException {
        U50.C0381c.d dVarA = this.e.a();
        java.util.ArrayList arrayList = new java.util.ArrayList();
        java.util.Iterator<U50.C0400l0.b> it = this.f.iterator();
        while (it.hasNext()) {
            U50.C0400l0.b next = it.next();
            if ((next.Q0() & 1) == 1) {
                m60.J jI2 = o2.I2(o2.B2(next));
                if (jI2 instanceof m60.F) {
                    m60.F f = (m60.F) jI2;
                    arrayList.add(new W50.c(f, false, next.Q0()));
                    if (!dVarA.o(f)) {
                        U50.C0400l0 c0400l0 = this.f;
                        dVarA.a((e60.InterfaceC0794j.a) new U50.C0381c.C0067c(c0400l0.k(c0400l0.d(f), 1), this.e));
                    }
                }
            }
        }
        java.util.ArrayList arrayList2 = new java.util.ArrayList(this.c.size());
        java.util.HashSet hashSet = new java.util.HashSet(this.c.size());
        java.util.Iterator<? extends e60.M> it2 = this.c.iterator();
        while (it2.hasNext()) {
            m60.J jI22 = o2.I2(o2.B2(it2.next()));
            if ((jI22 instanceof m60.F) && !dVarA.o(jI22) && !set.contains(jI22)) {
                m60.F f2 = (m60.F) jI22;
                o2.v2(f2);
                hashSet.add(f2);
                arrayList2.add(f2);
            }
        }
        o2.R2(new W50.x.b(dVarA));
        m60.F[] fArr = new m60.F[i];
        int i2 = i;
        while (true) {
            m60.F fY2 = o2.y2();
            if (fY2 == null || i2 <= 0) {
                break;
            }
            i2--;
            fArr[i2] = fY2;
            this.b.update(1);
        }
        java.util.Collections.sort(arrayList2, p);
        return new W50.x.a(hashSet, fArr, i2, arrayList2, dVarA, arrayList);
    }

    public final boolean c(m60.F f) {
        return ((long) f.l1()) > this.m;
    }

    public m60.C1144c e() {
        return new m60.C1144c(new m60.y(this.a), this.g, null);
    }

    public int f(int i) {
        if (i < 0) {
            throw new java.lang.IllegalArgumentException();
        }
        int i2 = this.i;
        return i <= i2 ? this.j : java.lang.Math.max(java.lang.Math.min(i - i2, this.k), this.j);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x021e A[Catch: all -> 0x007a, TryCatch #4 {all -> 0x007a, blocks: (B:5:0x0010, B:6:0x0048, B:9:0x0050, B:10:0x0056, B:19:0x006b, B:22:0x007e, B:23:0x00ab, B:25:0x00b1, B:26:0x00b7, B:28:0x00bd, B:32:0x00d2, B:33:0x00e1, B:34:0x00fa, B:36:0x0100, B:38:0x0110, B:42:0x0119, B:46:0x0124, B:47:0x012a, B:52:0x0141, B:53:0x0145, B:56:0x014e, B:50:0x0131, B:57:0x0158, B:60:0x0162, B:84:0x01a8, B:88:0x01b3, B:89:0x01cd, B:91:0x01d3, B:92:0x01d8, B:95:0x01e0, B:96:0x01e8, B:100:0x01f7, B:101:0x021e, B:104:0x0240, B:69:0x0182, B:73:0x018b, B:76:0x0192, B:113:0x0262, B:114:0x027f), top: B:138:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:112:0x025c A[LOOP:5: B:89:0x01cd->B:112:0x025c, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01e0 A[Catch: all -> 0x007a, TryCatch #4 {all -> 0x007a, blocks: (B:5:0x0010, B:6:0x0048, B:9:0x0050, B:10:0x0056, B:19:0x006b, B:22:0x007e, B:23:0x00ab, B:25:0x00b1, B:26:0x00b7, B:28:0x00bd, B:32:0x00d2, B:33:0x00e1, B:34:0x00fa, B:36:0x0100, B:38:0x0110, B:42:0x0119, B:46:0x0124, B:47:0x012a, B:52:0x0141, B:53:0x0145, B:56:0x014e, B:50:0x0131, B:57:0x0158, B:60:0x0162, B:84:0x01a8, B:88:0x01b3, B:89:0x01cd, B:91:0x01d3, B:92:0x01d8, B:95:0x01e0, B:96:0x01e8, B:100:0x01f7, B:101:0x021e, B:104:0x0240, B:69:0x0182, B:73:0x018b, B:76:0x0192, B:113:0x0262, B:114:0x027f), top: B:138:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01f6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public java.util.Collection<W50.c> g(int i, java.util.Set<? extends e60.M> set) throws java.io.IOException {
        java.lang.Throwable th;
        U50.C0381c.d dVar;
        int i2;
        java.util.List arrayList;
        int i3;
        W50.x xVar = this;
        try {
            m60.O o2 = new m60.O(xVar.a);
            try {
                m60.O o3 = new m60.O(xVar.a);
                try {
                    boolean z = false;
                    xVar.b.b(P50.a.d().Ja, 0);
                    o2.Q2(false);
                    W50.x.a aVarB = xVar.b(o2, i, set);
                    xVar.b.c();
                    int iC = aVarB.c();
                    int i4 = 1;
                    v60.C1741b c1741b = new v60.C1741b(aVarB.d.size() + (iC / xVar.j) + 1);
                    java.util.Iterator<W50.c> it = aVarB.d.iterator();
                    while (it.hasNext()) {
                        W50.x.a aVar = aVarB;
                        boolean z2 = z ? 1 : 0;
                        int i5 = i4;
                        c1741b.add(it.next());
                        xVar = this;
                        i4 = i5;
                        z = z2;
                        aVarB = aVar;
                    }
                    if (iC == 0) {
                        java.util.Iterator<? extends e60.M> it2 = aVarB.a.iterator();
                        while (it2.hasNext()) {
                            c1741b.add(new W50.c(it2.next(), z, z ? 1 : 0));
                        }
                        o3.close();
                        o2.close();
                        return c1741b;
                    }
                    xVar.b.b(P50.a.d().Ja, iC);
                    int size = xVar.c.size();
                    U50.C0381c.d dVarA = xVar.e.a();
                    dVarA.a((e60.InterfaceC0794j.a) aVarB.c);
                    o3.Q2(z);
                    o3.R2(new W50.x.b(dVarA));
                    java.util.Iterator<m60.F> it3 = aVarB.b.iterator();
                    boolean z3 = z;
                    while (it3.hasNext()) {
                        m60.F next = it3.next();
                        U50.C0381c.d dVarA2 = xVar.e.a();
                        o3.v2((m60.F) o3.I2(o3.B2(next)));
                        int i6 = z3;
                        while (true) {
                            m60.F fY2 = o3.y2();
                            if (fY2 == null) {
                                break;
                            }
                            W50.x.a aVar2 = aVarB;
                            int i7 = i4;
                            dVarA2.X(fY2, i7);
                            xVar = this;
                            size = size;
                            i4 = i7;
                            dVarA = dVarA;
                            i6 = i6;
                            it3 = it3;
                            aVarB = aVar2;
                        }
                        int iE1 = dVarA2.e1();
                        dVarA.a((e60.InterfaceC0794j.a) dVarA2);
                        java.util.ArrayList<java.util.List> arrayList2 = new java.util.ArrayList();
                        int i8 = (size <= xVar.l || xVar.c(next)) ? i4 : i6;
                        int iF = xVar.f(iE1);
                        int i9 = iF == xVar.k ? i4 : i6;
                        java.util.Iterator<m60.F> it4 = aVarB.iterator();
                        int i10 = -1;
                        while (it4.hasNext()) {
                            m60.F next2 = it4.next();
                            int i11 = i9;
                            int i12 = (iE1 - i10) - 1;
                            if (i12 == 0) {
                                break;
                            }
                            if (dVarA2.o(next2)) {
                                i10++;
                                iF--;
                                int i13 = size;
                                xVar.b.update(i4);
                                if (aVarB.a.remove(next2)) {
                                    dVar = dVarA;
                                    if (iF > 0) {
                                        i2 = 0;
                                    }
                                    iF = xVar.f(i12);
                                    int i14 = iF != xVar.k ? 1 : 0;
                                    U50.C0381c.d dVarA3 = xVar.e.a();
                                    o2.J2();
                                    o2.v2(next2);
                                    int i15 = i14;
                                    java.util.Iterator<m60.F> it5 = it3;
                                    o2.R2(new S50.c(aVarB.c, dVarA3));
                                    while (o2.y2() != null) {
                                        xVar = this;
                                    }
                                    arrayList = null;
                                    for (java.util.List list : arrayList2) {
                                        W50.x.a aVar3 = aVarB;
                                        if (dVarA3.o((W50.c) list.get(list.size() - 1))) {
                                            if (arrayList != null) {
                                                i3 = i12;
                                                if (arrayList.size() < list.size()) {
                                                }
                                            } else {
                                                i3 = i12;
                                            }
                                            xVar = this;
                                            arrayList = list;
                                            i12 = i3;
                                            aVarB = aVar3;
                                        } else {
                                            i3 = i12;
                                        }
                                        xVar = this;
                                        i12 = i3;
                                        aVarB = aVar3;
                                    }
                                    if (arrayList == null) {
                                        arrayList = new java.util.ArrayList();
                                        arrayList2.add(arrayList);
                                    }
                                    arrayList.add(W50.c.V0(next2).c(i2).b(i12 < 2000).e(!arrayList.isEmpty()).a());
                                    xVar.d.q(next2, dVarA3, 0);
                                    i9 = i15;
                                    dVarA = dVar;
                                    it3 = it5;
                                    i4 = 1;
                                    size = i13;
                                } else {
                                    dVar = dVarA;
                                    int i16 = iF >= 0 ? i4 : 0;
                                    int i17 = next2.u1() > i4 ? i4 : 0;
                                    if (iF > (-xVar.j) && ((i8 == 0 || i12 > xVar.h) && i12 != 1 && (i16 != 0 || i17 == 0))) {
                                        i9 = i11;
                                        size = i13;
                                        dVarA = dVar;
                                        i4 = 1;
                                    }
                                }
                                i2 = i11;
                                iF = xVar.f(i12);
                                if (iF != xVar.k) {
                                }
                                U50.C0381c.d dVarA32 = xVar.e.a();
                                o2.J2();
                                o2.v2(next2);
                                int i152 = i14;
                                java.util.Iterator<m60.F> it52 = it3;
                                o2.R2(new S50.c(aVarB.c, dVarA32));
                                while (o2.y2() != null) {
                                }
                                arrayList = null;
                                while (r8.hasNext()) {
                                }
                                if (arrayList == null) {
                                }
                                arrayList.add(W50.c.V0(next2).c(i2).b(i12 < 2000).e(!arrayList.isEmpty()).a());
                                xVar.d.q(next2, dVarA32, 0);
                                i9 = i152;
                                dVarA = dVar;
                                it3 = it52;
                                i4 = 1;
                                size = i13;
                            } else {
                                i9 = i11;
                            }
                        }
                        java.util.Iterator it6 = arrayList2.iterator();
                        while (it6.hasNext()) {
                            c1741b.addAll((java.util.List) it6.next());
                        }
                        z3 = 0;
                    }
                    java.util.Iterator<? extends e60.M> it7 = aVarB.a.iterator();
                    while (it7.hasNext()) {
                        c1741b.add(new W50.c(it7.next(), z3, z3 ? 1 : 0));
                    }
                    xVar.d.E(c1741b.size());
                    xVar.b.c();
                    o3.close();
                    o2.close();
                    return c1741b;
                } catch (java.lang.Throwable th2) {
                    th = th2;
                    try {
                        o3.close();
                        throw th;
                    } catch (java.lang.Throwable th3) {
                        th = th3;
                        if (th == null) {
                            th = th;
                        } else if (th != th) {
                            try {
                                th.addSuppressed(th);
                            } catch (java.lang.Throwable th4) {
                                th = th4;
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
                        o2.close();
                        throw th;
                    }
                }
            } catch (java.lang.Throwable th5) {
                th = th5;
                th = null;
            }
        } catch (java.lang.Throwable th6) {
            th = th6;
            th = null;
        }
    }
}
