package R50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class g {
    public static final R60.c s = R60.e.l(R50.g.class);
    public static final byte[] t = {32, 94};
    public final R50.d a;
    public final java.lang.String b;
    public final R50.g.c c;
    public final R50.g.a d;
    public final R50.g.b e;
    public final long f;
    public final long g;
    public final java.util.Map<e60.M, java.util.List<org.eclipse.jgit.transport.M0>> h;
    public final java.util.Map<java.lang.String, org.eclipse.jgit.transport.M0> i;
    public final java.util.Map<java.lang.String, org.eclipse.jgit.transport.M0> j;
    public final java.util.List<R50.w> k;
    public e60.M l;
    public e60.M m;
    public R50.g.d n = R50.g.d.UNKNOWN;
    public java.lang.String o;
    public java.util.concurrent.Future<?> p;
    public long q;
    public long r;

    public enum a {
        ALL_REFS,
        TXN_COMMITTED;

        /* renamed from: values, reason: to resolve conflict with enum method */
        public static R50.g.a[] valuesCustom() {
            R50.g.a[] aVarArrValuesCustom = values();
            int length = aVarArrValuesCustom.length;
            R50.g.a[] aVarArr = new R50.g.a[length];
            java.lang.System.arraycopy(aVarArrValuesCustom, 0, aVarArr, 0, length);
            return aVarArr;
        }
    }

    public enum b {
        FAST,
        BATCHED;

        /* renamed from: values, reason: to resolve conflict with enum method */
        public static R50.g.b[] valuesCustom() {
            R50.g.b[] bVarArrValuesCustom = values();
            int length = bVarArrValuesCustom.length;
            R50.g.b[] bVarArr = new R50.g.b[length];
            java.lang.System.arraycopy(bVarArrValuesCustom, 0, bVarArr, 0, length);
            return bVarArr;
        }
    }

    public enum c {
        FULL,
        FOLLOWER_ONLY;

        /* renamed from: values, reason: to resolve conflict with enum method */
        public static R50.g.c[] valuesCustom() {
            R50.g.c[] cVarArrValuesCustom = values();
            int length = cVarArrValuesCustom.length;
            R50.g.c[] cVarArr = new R50.g.c[length];
            java.lang.System.arraycopy(cVarArrValuesCustom, 0, cVarArr, 0, length);
            return cVarArr;
        }
    }

    public enum d {
        UNKNOWN,
        LAGGING,
        CURRENT,
        DIVERGENT,
        AHEAD,
        OFFLINE;

        /* renamed from: values, reason: to resolve conflict with enum method */
        public static R50.g.d[] valuesCustom() {
            R50.g.d[] dVarArrValuesCustom = values();
            int length = dVarArrValuesCustom.length;
            R50.g.d[] dVarArr = new R50.g.d[length];
            java.lang.System.arraycopy(dVarArrValuesCustom, 0, dVarArr, 0, length);
            return dVarArr;
        }
    }

    public static class e extends java.lang.ref.WeakReference<R50.g> implements java.util.concurrent.Callable<java.lang.Void> {
        public e(R50.g gVar) {
            super(gVar);
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public java.lang.Void call() throws java.lang.Exception {
            R50.g gVar = get();
            if (gVar == null) {
                return null;
            }
            gVar.i();
            return null;
        }
    }

    public g(R50.d dVar, java.lang.String str, R50.u uVar) {
        this.a = dVar;
        this.b = str;
        this.c = uVar.g();
        this.d = uVar.b();
        this.e = uVar.c();
        java.util.concurrent.TimeUnit timeUnit = java.util.concurrent.TimeUnit.MILLISECONDS;
        this.f = uVar.f(timeUnit);
        this.g = uVar.d(timeUnit);
        this.h = new java.util.HashMap();
        this.i = new java.util.HashMap();
        this.j = new java.util.HashMap();
        this.k = new java.util.ArrayList(4);
    }

    public static org.eclipse.jgit.transport.M0 e(org.eclipse.jgit.transport.M0 m0) {
        return new org.eclipse.jgit.transport.M0(m0.k(), m0.i(), m0.o());
    }

    public static void g(java.util.List<org.eclipse.jgit.transport.M0> list, java.util.List<org.eclipse.jgit.transport.M0> list2) {
        for (org.eclipse.jgit.transport.M0 m0 : list2) {
            list.add(new org.eclipse.jgit.transport.M0(m0.i(), e60.M.P0(), m0.o()));
        }
    }

    public static boolean j(@A50.b e60.M m, R50.n nVar) {
        return (m == null || nVar == null || !e60.AbstractC0782b.C(m, nVar)) ? false : true;
    }

    @A50.a
    public static e60.M m(@A50.b e60.InterfaceC0783b0 interfaceC0783b0) {
        e60.M mA;
        return (interfaceC0783b0 == null || (mA = interfaceC0783b0.a()) == null) ? e60.M.P0() : mA;
    }

    @A50.b
    public static e60.M z(R50.w wVar, @A50.b org.eclipse.jgit.transport.M0 m0) {
        if (m0 == null) {
            return null;
        }
        if (m0.p() == org.eclipse.jgit.transport.M0.a.OK) {
            return m0.i();
        }
        java.util.Map<java.lang.String, e60.InterfaceC0783b0> mapE = wVar.e();
        if (mapE != null) {
            return m(mapE.get(m0.o()));
        }
        return null;
    }

    public final void A(java.util.List<org.eclipse.jgit.transport.M0> list, e60.M m) {
        java.util.List<org.eclipse.jgit.transport.M0> listRemove = this.h.remove(m);
        if (listRemove != null) {
            g(list, listRemove);
        }
        if (this.h.isEmpty() || !(m instanceof R50.n)) {
            return;
        }
        R50.n nVar = (R50.n) m;
        java.util.Iterator<java.util.Map.Entry<e60.M, java.util.List<org.eclipse.jgit.transport.M0>>> it = this.h.entrySet().iterator();
        while (it.hasNext()) {
            java.util.Map.Entry<e60.M, java.util.List<org.eclipse.jgit.transport.M0>> next = it.next();
            if ((next.getKey() instanceof R50.n) && ((R50.n) next.getKey()).T0(nVar)) {
                g(list, next.getValue());
                it.remove();
            }
        }
    }

    public final void B(R50.w wVar) {
        java.util.Collection<org.eclipse.jgit.transport.M0> collectionC = wVar.c();
        for (org.eclipse.jgit.transport.M0 m0 : collectionC) {
            m0.E(org.eclipse.jgit.transport.M0.a.NOT_ATTEMPTED, null);
            if (!this.j.containsKey(m0.o())) {
                this.j.put(m0.o(), m0);
            }
        }
        this.k.add(0, new R50.w(this, collectionC));
        if (I()) {
            return;
        }
        long jF = v60.C1758t.f(this.q, this.f, this.g);
        R60.c cVar = s;
        if (cVar.f()) {
            cVar.k("Retrying {} after {} ms", h(), java.lang.Long.valueOf(jF));
        }
        this.q = jF;
        this.r = v60.g0.i().f() + jF;
        this.p = q().e().schedule(new R50.g.e(this), jF, java.util.concurrent.TimeUnit.MILLISECONDS);
    }

    public final void C() {
        R50.n nVarF = this.a.f();
        if (!j(this.m, nVarF) && D(nVarF, this.a.k())) {
            x(nVarF);
        }
        if (this.k.isEmpty() || !this.i.isEmpty() || I()) {
            return;
        }
        java.util.HashMap map = new java.util.HashMap();
        java.util.Iterator<R50.w> it = this.k.iterator();
        while (it.hasNext()) {
            for (org.eclipse.jgit.transport.M0 m0 : it.next().c()) {
                java.lang.String strO = m0.o();
                org.eclipse.jgit.transport.M0 m02 = (org.eclipse.jgit.transport.M0) map.remove(strO);
                if (m02 != null) {
                    m0 = new org.eclipse.jgit.transport.M0(m02.k(), m0.i(), strO);
                }
                map.put(strO, m0);
            }
        }
        this.k.clear();
        this.j.clear();
        java.util.ArrayList<org.eclipse.jgit.transport.M0> arrayList = new java.util.ArrayList(map.values());
        for (org.eclipse.jgit.transport.M0 m03 : arrayList) {
            this.i.put(m03.o(), m03);
        }
        G(new R50.w(this, arrayList));
    }

    public boolean D(R50.n nVar, boolean z) {
        return (z || this.e == R50.g.b.FAST) && s(nVar);
    }

    public void E() {
        java.util.concurrent.Future<?> future = this.p;
        if (future != null) {
            this.p = null;
            future.cancel(true);
        }
    }

    public R50.x F() {
        R50.x xVar = new R50.x(this);
        xVar.b = this.l;
        xVar.c = this.m;
        xVar.d = this.n;
        xVar.e = this.o;
        xVar.f = I() ? this.r : 0L;
        return xVar;
    }

    public abstract void G(R50.w wVar);

    public final void H(R50.w wVar, @A50.b e60.M m, org.eclipse.jgit.transport.M0 m0) {
        java.util.Map<java.lang.String, e60.InterfaceC0783b0> mapE;
        if (m != null) {
            this.l = m;
        }
        e60.M mZ = z(wVar, m0);
        if (mZ != null) {
            this.m = mZ;
        } else {
            if (m == null || this.m != null || (mapE = wVar.e()) == null) {
                return;
            }
            this.m = m(mapE.get(q().i()));
        }
    }

    public final boolean I() {
        java.util.concurrent.Future<?> future = this.p;
        return (future == null || future.isDone()) ? false : true;
    }

    public void b(@A50.b e60.n0 n0Var, R50.w wVar) {
        R50.g.d dVarA;
        org.eclipse.jgit.transport.M0 m0 = null;
        java.util.ArrayList arrayList = null;
        org.eclipse.jgit.transport.M0 m02 = null;
        for (org.eclipse.jgit.transport.M0 m03 : wVar.c()) {
            java.lang.String strO = m03.o();
            if (strO.equals(q().h())) {
                m0 = m03;
            } else if (strO.equals(q().i())) {
                m02 = m03;
            } else if (m03.p() == org.eclipse.jgit.transport.M0.a.OK && m03.q() == org.eclipse.jgit.transport.M0.b.CREATE && strO.startsWith(q().k())) {
                if (arrayList == null) {
                    arrayList = new java.util.ArrayList();
                }
                arrayList.add(m03);
            }
        }
        e60.M mZ = z(wVar, m0);
        if (n0Var == null || m0 == null || m0.p() == org.eclipse.jgit.transport.M0.a.OK || wVar.d() != null) {
            dVarA = null;
        } else {
            try {
                R50.j jVar = new R50.j(this, n0Var);
                try {
                    dVarA = jVar.a(mZ, m0);
                    mZ = jVar.b();
                    jVar.close();
                } catch (java.lang.Throwable th) {
                    jVar.close();
                    throw th;
                }
            } finally {
            }
        }
        this.a.e.lock();
        try {
            java.util.Iterator<org.eclipse.jgit.transport.M0> it = wVar.c().iterator();
            while (it.hasNext()) {
                this.i.remove(it.next().o());
            }
            java.lang.Throwable thD = wVar.d();
            if (thD != null) {
                this.n = R50.g.d.OFFLINE;
                this.o = thD.toString();
                B(wVar);
                this.a.o(this);
            } else {
                this.q = 0L;
                this.o = null;
                H(wVar, mZ, m02);
                if (m0 != null && m0.p() == org.eclipse.jgit.transport.M0.a.OK) {
                    this.n = s(this.a.g()) ? R50.g.d.CURRENT : R50.g.d.LAGGING;
                    if (arrayList != null) {
                        this.h.put(m0.i(), arrayList);
                    }
                } else if (dVarA != null) {
                    this.n = dVarA;
                }
                this.a.o(this);
                C();
            }
        } finally {
            this.a.e.unlock();
        }
    }

    public abstract void c(e60.n0 n0Var, R50.v vVar) throws java.io.IOException;

    public boolean d(e60.InterfaceC0783b0 interfaceC0783b0) {
        java.lang.String name = interfaceC0783b0.getName();
        return ("HEAD".equals(name) || name.startsWith(q().j())) ? false : true;
    }

    public final boolean f(R50.w wVar) {
        if (I()) {
            return true;
        }
        for (org.eclipse.jgit.transport.M0 m0 : wVar.c()) {
            org.eclipse.jgit.transport.M0 m02 = this.j.get(m0.o());
            if (m02 == null) {
                m02 = this.i.get(m0.o());
            }
            if (m02 != null) {
                return true;
            }
        }
        return false;
    }

    public java.lang.String h() {
        return o();
    }

    public final void i() {
        this.a.e.lock();
        try {
            this.p = null;
            C();
        } finally {
            this.a.e.unlock();
        }
    }

    public R50.g.a k() {
        return this.d;
    }

    public R50.g.b l() {
        return this.e;
    }

    public R50.d n() {
        return this.a;
    }

    public java.lang.String o() {
        return this.b;
    }

    public R50.g.c p() {
        return this.c;
    }

    public R50.h q() {
        return n().h();
    }

    public e60.M r() {
        return this.l;
    }

    public boolean s(R50.n nVar) {
        return j(this.l, nVar);
    }

    public void t(java.util.Map<java.lang.String, e60.InterfaceC0783b0> map) {
        if (this.l == null) {
            this.l = m(map.get(q().h()));
        }
        if (this.m == null) {
            this.m = m(map.get(q().i()));
        }
    }

    public java.util.Collection<org.eclipse.jgit.transport.M0> u(e60.n0 n0Var, java.util.Map<java.lang.String, e60.InterfaceC0783b0> map, e60.M m) throws java.io.IOException {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        java.util.HashMap map2 = new java.util.HashMap(map);
        java.lang.Throwable th = null;
        try {
            m60.O o = new m60.O(n0Var);
            try {
                t60.C1601g c1601g = new t60.C1601g(o.c1());
                try {
                    c1601g.f2(true);
                    c1601g.a(o.D2(m).z1());
                    while (c1601g.k1()) {
                        if (c1601g.o0(0) == 57344 && !c1601g.U0(t, 2)) {
                            java.lang.String strO = Y50.c.o(c1601g.m0());
                            e60.M m2 = m((e60.InterfaceC0783b0) map2.remove(strO));
                            e60.M mV = c1601g.V(0);
                            if (!e60.AbstractC0782b.C(m2, mV)) {
                                arrayList.add(new org.eclipse.jgit.transport.M0(m2, mV, strO));
                            }
                        }
                    }
                    o.close();
                    for (e60.InterfaceC0783b0 interfaceC0783b0 : map2.values()) {
                        if (d(interfaceC0783b0)) {
                            arrayList.add(new org.eclipse.jgit.transport.M0(interfaceC0783b0.a(), e60.M.P0(), interfaceC0783b0.getName()));
                        }
                    }
                    return arrayList;
                } finally {
                    c1601g.close();
                }
            } catch (java.lang.Throwable th2) {
                if (0 == 0) {
                    th = th2;
                } else if (null != th2) {
                    th.addSuppressed(th2);
                }
                o.close();
                throw th;
            }
        } catch (java.lang.Throwable th3) {
            if (0 == 0) {
                throw th3;
            }
            if (null != th3) {
                th.addSuppressed(th3);
            }
            throw null;
        }
    }

    public final void v(java.util.List<org.eclipse.jgit.transport.M0> list, e60.M m) {
        A(list, m);
        list.add(new org.eclipse.jgit.transport.M0(this.m, m, q().i()));
    }

    public final void w(R50.w wVar) {
        if (f(wVar)) {
            for (org.eclipse.jgit.transport.M0 m0 : wVar.c()) {
                this.j.put(m0.o(), m0);
            }
            this.k.add(wVar);
            return;
        }
        for (org.eclipse.jgit.transport.M0 m02 : wVar.c()) {
            this.i.put(m02.o(), m02);
        }
        G(wVar);
    }

    public void x(R50.n nVar) {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        v(arrayList, nVar);
        w(new R50.w(this, arrayList));
    }

    public void y(R50.y yVar) {
        java.util.List<org.eclipse.jgit.transport.M0> arrayList = new java.util.ArrayList<>();
        if (this.e == R50.g.b.BATCHED) {
            R50.n nVarF = this.a.f();
            if (j(this.l, nVarF) && !j(this.m, nVarF)) {
                v(arrayList, nVarF);
            }
        }
        java.util.List<org.eclipse.jgit.transport.M0> list = yVar.d;
        if (list != null) {
            java.util.Iterator<org.eclipse.jgit.transport.M0> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(e(it.next()));
            }
        }
        arrayList.add(new org.eclipse.jgit.transport.M0(yVar.b, yVar.c, q().h()));
        w(new R50.w(this, arrayList));
    }
}
