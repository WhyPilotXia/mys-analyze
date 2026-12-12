package R50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class d {
    public static final R60.c o = R60.e.l(R50.d.class);
    public static volatile /* synthetic */ int[] p;
    public static volatile /* synthetic */ int[] q;
    public static final /* synthetic */ boolean r = false;
    public final R50.h a;
    public R50.g[] b;
    public R50.g[] c;
    public R50.m d;
    public long g;
    public Y50.c i;
    public volatile boolean j;
    public R50.n k;
    public R50.n l;
    public R50.y n;
    public R50.d.a f = R50.d.a.CANDIDATE;
    public final java.util.concurrent.locks.Lock e = new java.util.concurrent.locks.ReentrantLock(true);
    public final java.util.List<R50.o> h = new java.util.ArrayList(4);
    public boolean m = true;

    public enum a {
        CANDIDATE,
        LEADER,
        DEPOSED,
        SHUTDOWN;

        /* renamed from: values, reason: to resolve conflict with enum method */
        public static R50.d.a[] valuesCustom() {
            R50.d.a[] aVarArrValuesCustom = values();
            int length = aVarArrValuesCustom.length;
            R50.d.a[] aVarArr = new R50.d.a[length];
            java.lang.System.arraycopy(aVarArrValuesCustom, 0, aVarArr, 0, length);
            return aVarArr;
        }
    }

    public d(R50.h hVar) {
        this.a = hVar;
    }

    public static /* synthetic */ int[] a() {
        int[] iArr = q;
        if (iArr != null) {
            return iArr;
        }
        int[] iArr2 = new int[R50.d.a.valuesCustom().length];
        try {
            iArr2[R50.d.a.CANDIDATE.ordinal()] = 1;
        } catch (java.lang.NoSuchFieldError unused) {
        }
        try {
            iArr2[R50.d.a.DEPOSED.ordinal()] = 3;
        } catch (java.lang.NoSuchFieldError unused2) {
        }
        try {
            iArr2[R50.d.a.LEADER.ordinal()] = 2;
        } catch (java.lang.NoSuchFieldError unused3) {
        }
        try {
            iArr2[R50.d.a.SHUTDOWN.ordinal()] = 4;
        } catch (java.lang.NoSuchFieldError unused4) {
        }
        q = iArr2;
        return iArr2;
    }

    public static /* synthetic */ int[] b() {
        int[] iArr = p;
        if (iArr != null) {
            return iArr;
        }
        int[] iArr2 = new int[R50.g.c.valuesCustom().length];
        try {
            iArr2[R50.g.c.FOLLOWER_ONLY.ordinal()] = 2;
        } catch (java.lang.NoSuchFieldError unused) {
        }
        try {
            iArr2[R50.g.c.FULL.ordinal()] = 1;
        } catch (java.lang.NoSuchFieldError unused2) {
        }
        p = iArr2;
        return iArr2;
    }

    public static R50.m e(java.util.Collection<R50.g> collection) {
        for (R50.g gVar : collection) {
            if (gVar instanceof R50.m) {
                return (R50.m) gVar;
            }
        }
        return null;
    }

    public static java.util.Collection<java.lang.Integer> x() {
        return java.util.Arrays.asList(1, 3, 5, 7, 9);
    }

    public final void d(R50.g gVar) {
        for (R50.g gVar2 : this.b) {
            if (gVar2 != gVar && gVar2.D(this.l, k())) {
                gVar2.x(this.l);
            }
        }
        for (R50.g gVar3 : this.c) {
            if (gVar3 != gVar && gVar3.D(this.l, k())) {
                gVar3.x(this.l);
            }
        }
    }

    public R50.n f() {
        return this.l;
    }

    public R50.n g() {
        return this.k;
    }

    public R50.h h() {
        return this.a;
    }

    public long i() {
        return this.g;
    }

    public final void j() throws java.io.IOException {
        java.lang.Throwable th = null;
        try {
            e60.n0 n0VarP = p();
            try {
                m60.O o2 = new m60.O(n0VarP);
                try {
                    this.d.L(n0VarP);
                    e60.M mR = this.d.r();
                    if (e60.M.P0().w(mR)) {
                        this.k = R50.n.V0(e60.M.P0());
                        this.i = Y50.c.k();
                    } else {
                        m60.F fD2 = o2.D2(mR);
                        this.k = R50.n.V0(mR);
                        this.i = Y50.c.m(o2.c1(), fD2.z1());
                    }
                    o2.close();
                    if (n0VarP != null) {
                        n0VarP.close();
                    }
                } catch (java.lang.Throwable th2) {
                    o2.close();
                    throw th2;
                }
            } finally {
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

    public boolean k() {
        return this.m;
    }

    public final R50.r l() {
        java.util.ArrayList arrayList = new java.util.ArrayList(this.h);
        this.h.clear();
        this.j = true;
        return new R50.r(this, this.k, arrayList, this.i);
    }

    public void m() {
        this.n = null;
        if (this.h.isEmpty()) {
            this.m = true;
        } else {
            t();
        }
    }

    public final void n(R50.y yVar) {
        this.e.unlock();
        try {
            yVar.d();
        } finally {
            this.e.lock();
        }
    }

    public void o(R50.g gVar) {
        R60.c cVar = o;
        if (cVar.f()) {
            cVar.k("Replica {} finished:\n{}", gVar.h(), w());
        }
        if (gVar.p() == R50.g.c.FOLLOWER_ONLY || this.n == null) {
            return;
        }
        int i = 0;
        for (R50.g gVar2 : this.b) {
            if (gVar2.s(this.k)) {
                i++;
            }
        }
        if (i >= (this.b.length / 2) + 1) {
            int i2 = a()[this.f.ordinal()];
            if (i2 == 1) {
                this.g = ((R50.C0316a) this.n).g();
                this.f = R50.d.a.LEADER;
                R60.c cVar2 = o;
                if (cVar2.f()) {
                    cVar2.h("Won election, running term " + this.g);
                }
            } else if (i2 != 2) {
                o.G("Leader ignoring replica while in {}", this.f);
                return;
            }
            this.l = this.k;
            R60.c cVar3 = o;
            if (cVar3.f()) {
                cVar3.k("Committed {} in term {}", this.l.Q0(), java.lang.Long.valueOf(this.g));
            }
            m();
            d(gVar);
            n(this.n);
            if (cVar3.f()) {
                cVar3.G("Leader state:\n{}", w());
            }
        }
    }

    public abstract e60.n0 p() throws java.io.IOException;

    public void q(R50.o oVar) throws java.lang.InterruptedException, java.io.IOException {
        try {
            this.e.lockInterruptibly();
            try {
                if (this.i == null) {
                    j();
                    java.util.Iterator<R50.o> it = this.h.iterator();
                    while (it.hasNext()) {
                        this.i.e(it.next().j());
                    }
                } else if (this.j) {
                    this.i = this.i.h();
                    this.j = false;
                }
                if (this.i.e(oVar.j())) {
                    this.h.add(oVar);
                    oVar.p(R50.o.a.QUEUED);
                    if (this.m) {
                        t();
                    }
                } else {
                    oVar.a();
                }
                this.e.unlock();
            } catch (java.lang.Throwable th) {
                this.e.unlock();
                throw th;
            }
        } catch (java.lang.InterruptedException e) {
            oVar.a();
            throw e;
        }
    }

    public void r(R50.y yVar) {
        this.e.lock();
        try {
            this.k = yVar.c;
            this.n = yVar;
            for (R50.g gVar : this.b) {
                gVar.y(yVar);
            }
            for (R50.g gVar2 : this.c) {
                gVar2.y(yVar);
            }
            this.e.unlock();
        } catch (java.lang.Throwable th) {
            this.e.unlock();
            throw th;
        }
    }

    public final void s() {
        R50.y c0316a;
        this.e.lock();
        try {
            int i = a()[this.f.ordinal()];
            if (i == 1) {
                c0316a = new R50.C0316a(this, this.k);
            } else {
                if (i != 2) {
                    o.D("Leader cannot run {}", this.f);
                    return;
                }
                c0316a = l();
            }
            try {
                c0316a.c();
            } catch (java.io.IOException e) {
                o.b(R50.i.d().g, e);
                this.e.lock();
                try {
                    m();
                } finally {
                }
            }
        } finally {
        }
    }

    public final void t() {
        this.m = false;
        this.a.e().execute(new java.lang.Runnable() { // from class: R50.c
            @Override // java.lang.Runnable
            public final void run() {
                this.a.s();
            }
        });
    }

    public java.lang.String toString() {
        return w().toString();
    }

    public void u(java.util.Collection<R50.g> collection) {
        java.util.ArrayList arrayList = new java.util.ArrayList(5);
        java.util.ArrayList arrayList2 = new java.util.ArrayList(5);
        for (R50.g gVar : collection) {
            int i = b()[gVar.p().ordinal()];
            if (i == 1) {
                arrayList.add(gVar);
            } else if (i == 2) {
                arrayList2.add(gVar);
            }
        }
        java.util.Collection<java.lang.Integer> collectionX = x();
        if (!collectionX.contains(java.lang.Integer.valueOf(arrayList.size()))) {
            throw new java.lang.IllegalArgumentException(java.text.MessageFormat.format(R50.i.d().n, java.lang.Integer.valueOf(arrayList.size()), collectionX));
        }
        R50.m mVarE = e(arrayList);
        if (mVarE == null) {
            throw new java.lang.IllegalArgumentException(R50.i.d().h);
        }
        this.e.lock();
        try {
            this.b = (R50.g[]) arrayList.toArray(new R50.g[0]);
            this.c = (R50.g[]) arrayList2.toArray(new R50.g[0]);
            this.d = mVarE;
        } finally {
            this.e.unlock();
        }
    }

    public void v() {
        this.e.lock();
        try {
            R50.d.a aVar = this.f;
            R50.d.a aVar2 = R50.d.a.SHUTDOWN;
            if (aVar != aVar2) {
                this.f = aVar2;
                for (R50.g gVar : this.b) {
                    gVar.E();
                }
                for (R50.g gVar2 : this.c) {
                    gVar2.E();
                }
            }
        } finally {
            this.e.unlock();
        }
    }

    public R50.k w() {
        this.e.lock();
        try {
            R50.k kVar = new R50.k();
            kVar.b = this.f;
            kVar.c = this.g;
            kVar.d = this.k;
            kVar.e = this.l;
            kVar.f = k();
            for (R50.g gVar : this.b) {
                kVar.a.add(gVar.F());
            }
            for (R50.g gVar2 : this.c) {
                kVar.a.add(gVar2.F());
            }
            this.e.unlock();
            return kVar;
        } catch (java.lang.Throwable th) {
            this.e.unlock();
            throw th;
        }
    }
}
