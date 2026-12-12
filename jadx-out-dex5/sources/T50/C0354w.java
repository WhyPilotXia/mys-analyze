package T50;

/* renamed from: T50.w, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0354w {
    public final T50.Y a;
    public p60.b e;
    public T50.B f;
    public X50.q h;
    public m60.O i;
    public m60.H j;
    public m60.H k;
    public int g = 5242880;
    public final java.util.List<T50.G> b = new java.util.ArrayList();
    public final java.util.List<T50.U> c = new java.util.ArrayList();
    public final java.util.List<e60.Q> d = new java.util.ArrayList(4);

    /* renamed from: T50.w$a */
    public static class a extends e60.M {
        public final long k;

        public a(e60.AbstractC0782b abstractC0782b, long j) {
            super(abstractC0782b);
            this.k = j;
        }
    }

    public C0354w(T50.Y y) {
        this.a = y;
    }

    public static X50.q i(X50.q qVar, T50.AbstractC0351t abstractC0351t) {
        int iV1 = abstractC0351t.v1();
        if (iV1 <= 0) {
            return qVar;
        }
        X50.q qVar2 = new X50.q(qVar);
        qVar2.l(iV1);
        qVar2.h(true);
        return qVar2;
    }

    public static /* synthetic */ int q(T50.C0354w.a aVar, T50.C0354w.a aVar2) {
        return java.lang.Long.signum(aVar.k - aVar2.k);
    }

    public static void u(T50.AbstractC0348p abstractC0348p, T50.B b, W50.v vVar) throws java.io.IOException {
        try {
            W50.q qVar = W50.q.e;
            T50.AbstractC0351t abstractC0351tJ = abstractC0348p.J(b, qVar);
            try {
                w60.e eVar = new w60.e(abstractC0351tJ);
                vVar.X2(eVar);
                b.e(qVar);
                b.H(qVar, eVar.a());
                b.E(qVar, abstractC0351tJ.v1());
                b.I(vVar.o0());
                abstractC0351tJ.close();
            } finally {
            }
        } finally {
        }
    }

    public static void v(T50.AbstractC0348p abstractC0348p, T50.B b, W50.v vVar, e60.Y y) throws java.io.IOException {
        try {
            W50.q qVar = W50.q.d;
            T50.AbstractC0351t abstractC0351tJ = abstractC0348p.J(b, qVar);
            try {
                vVar.c3(y, y, abstractC0351tJ);
                b.e(qVar);
                b.E(qVar, abstractC0351tJ.v1());
                abstractC0351tJ.close();
            } finally {
            }
        } finally {
        }
    }

    public T50.C0354w b(T50.G g) {
        this.b.add(g);
        return this;
    }

    public T50.C0354w c(T50.U u) {
        this.c.add(u);
        return this;
    }

    public final void d(W50.v vVar, T50.M m, e60.Y y) throws java.io.IOException {
        java.util.Collections.sort(this.b, java.util.Comparator.comparing(new T50.C0352u(), T50.B.A()));
        m60.O o = new m60.O(m);
        this.i = o;
        this.j = o.x2("ADDED");
        this.k = this.i.x2("IS_BASE");
        v60.C1741b<m60.J> c1741b = new v60.C1741b();
        y.b(P50.a.d().S2, 0);
        java.util.Iterator<T50.G> it = this.b.iterator();
        while (true) {
            int i = 1;
            if (!it.hasNext()) {
                break;
            }
            T50.G next = it.next();
            java.util.List<T50.C0354w.a> listS = s(next, m);
            if (!listS.isEmpty()) {
                U50.A0 a0E = next.E(m);
                T50.r rVar = new T50.r(next);
                for (T50.C0354w.a aVar : listS) {
                    int iB = next.B(m, aVar.k);
                    m60.J jQ1 = this.i.Q1(aVar, iB);
                    if (!jQ1.W0(this.j)) {
                        y.update(i);
                        vVar.g(jQ1);
                        jQ1.Q0(this.j);
                        next.V(rVar, aVar.k, m, a0E);
                        if (rVar.b() == 0) {
                            m60.J jQ12 = this.i.Q1(rVar.a(), iB);
                            if (!jQ12.W0(this.j) && !jQ12.W0(this.k)) {
                                c1741b.add(jQ12);
                                jQ12.Q0(this.k);
                            }
                        }
                        i = 1;
                    }
                }
            }
        }
        for (m60.J j : c1741b) {
            if (!j.W0(this.j)) {
                y.update(1);
                vVar.g(j);
                j.Q0(this.j);
            }
        }
        y.c();
    }

    public T50.C0354w e() throws java.io.IOException {
        T50.AbstractC0348p abstractC0348pL0 = this.a.l0();
        for (T50.G g : abstractC0348pL0.s()) {
            if (g.C().k(W50.q.d) < this.g) {
                b(g);
            } else {
                k(g);
            }
        }
        if (this.h != null) {
            for (T50.U u : abstractC0348pL0.u()) {
                T50.B bK = u.k();
                if (bK.q() != T50.AbstractC0348p.d.GC && bK.k(W50.q.h) < this.g) {
                    c(u);
                }
            }
        }
        return this;
    }

    public void f(e60.Y y) throws java.lang.Throwable {
        java.lang.Throwable th;
        if (y == null) {
            y = e60.J.b;
        }
        T50.AbstractC0348p abstractC0348pL0 = this.a.l0();
        try {
            T50.M mG = abstractC0348pL0.g();
            try {
                if (this.h != null && !this.c.isEmpty()) {
                    h(mG);
                }
                g(mG, y);
                java.util.List<T50.B> listN = n();
                java.util.Collection<T50.B> collectionT = t();
                if (!listN.isEmpty() || !collectionT.isEmpty()) {
                    abstractC0348pL0.m(listN, collectionT);
                }
                if (mG != null) {
                    mG.close();
                }
                this.i = null;
            } catch (java.lang.Throwable th2) {
                if (mG != null) {
                    try {
                        mG.close();
                    } catch (java.lang.Throwable th3) {
                        th = th2;
                        th = th3;
                        if (th == null) {
                            throw th;
                        }
                        if (th != th) {
                            try {
                                th.addSuppressed(th);
                            } catch (java.lang.Throwable th4) {
                                this.i = null;
                                throw th4;
                            }
                        }
                        throw th;
                    }
                }
                throw th2;
            }
        } catch (java.lang.Throwable th5) {
            th = th5;
            th = null;
        }
    }

    public final void g(T50.M m, e60.Y y) throws java.io.IOException {
        T50.AbstractC0348p abstractC0348pL0 = this.a.l0();
        p60.C1432a c1432a = new p60.C1432a(this.a);
        c1432a.U(2);
        c1432a.Q(false);
        c1432a.Z(true);
        c1432a.a0(true);
        try {
            W50.v vVar = new W50.v(c1432a, m);
            try {
                vVar.D2(true);
                vVar.J2(false);
                d(vVar, m, y);
                if (vVar.v0() == 0) {
                    vVar.close();
                    return;
                }
                p(abstractC0348pL0);
                try {
                    v(abstractC0348pL0, this.f, vVar, y);
                    u(abstractC0348pL0, this.f, vVar);
                    p60.b bVarM0 = vVar.M0();
                    this.f.O(bVarM0);
                    this.e = bVarM0;
                    vVar.close();
                } catch (java.lang.Throwable th) {
                    abstractC0348pL0.F(java.util.Collections.singletonList(this.f));
                    throw th;
                }
            } catch (java.lang.Throwable th2) {
                vVar.close();
                throw th2;
            }
        } finally {
        }
    }

    public final void h(T50.M m) throws java.io.IOException {
        T50.AbstractC0348p abstractC0348pL0 = this.a.l0();
        java.util.Collections.sort(this.c, abstractC0348pL0.D());
        p(abstractC0348pL0);
        java.lang.Throwable th = null;
        try {
            T50.X xB = T50.X.b(m, this.c);
            try {
                T50.B b = this.f;
                W50.q qVar = W50.q.h;
                T50.AbstractC0351t abstractC0351tJ = abstractC0348pL0.J(b, qVar);
                try {
                    X50.p pVar = new X50.p(abstractC0351tJ);
                    pVar.a(xB.c());
                    pVar.g(true);
                    pVar.f(i(this.h, abstractC0351tJ));
                    pVar.b();
                    this.f.e(qVar);
                    this.f.P(pVar.c());
                    xB.close();
                } finally {
                    if (abstractC0351tJ != null) {
                        abstractC0351tJ.close();
                    }
                }
            } finally {
            }
        } finally {
        }
    }

    public final long j() {
        java.util.Iterator<T50.G> it = this.b.iterator();
        long jK = 32;
        while (it.hasNext()) {
            jK += it.next().C().k(W50.q.d) - 32;
        }
        return jK;
    }

    public T50.C0354w k(T50.G g) throws java.io.IOException {
        try {
            T50.M m = (T50.M) this.a.m1();
            try {
                return l(g.D(m));
            } finally {
                if (m != null) {
                    m.close();
                }
            }
        } finally {
        }
    }

    public T50.C0354w l(e60.Q q) {
        this.d.add(q);
        return this;
    }

    public java.util.List<p60.b> m() {
        return this.f != null ? java.util.Collections.singletonList(this.e) : java.util.Collections.emptyList();
    }

    public java.util.List<T50.B> n() {
        T50.B b = this.f;
        return b != null ? java.util.Collections.singletonList(b) : java.util.Collections.emptyList();
    }

    public java.util.Collection<T50.B> o() {
        java.util.HashSet hashSet = new java.util.HashSet();
        java.util.Iterator<T50.G> it = this.b.iterator();
        while (it.hasNext()) {
            hashSet.add(it.next().C());
        }
        java.util.Iterator<T50.U> it2 = this.c.iterator();
        while (it2.hasNext()) {
            hashSet.add(it2.next().k());
        }
        return hashSet;
    }

    public final void p(T50.AbstractC0348p abstractC0348p) throws java.io.IOException {
        if (this.f == null) {
            this.f = abstractC0348p.z(T50.AbstractC0348p.d.COMPACT, j());
        }
    }

    public T50.C0354w r(X50.q qVar) {
        this.h = qVar;
        return this;
    }

    public final java.util.List<T50.C0354w.a> s(T50.G g, T50.M m) throws java.io.IOException {
        U50.AbstractC0411r0 abstractC0411r0D = g.D(m);
        v60.C1741b c1741b = new v60.C1741b((int) abstractC0411r0D.h());
        java.util.Iterator<U50.AbstractC0411r0.b> it = abstractC0411r0D.iterator();
        while (it.hasNext()) {
            U50.AbstractC0411r0.b next = it.next();
            e60.M mE = next.e();
            m60.J jF2 = this.i.f2(mE);
            if (jF2 == null || (!jF2.W0(this.j) && !jF2.W0(this.k))) {
                java.util.Iterator<e60.Q> it2 = this.d.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        c1741b.add(new T50.C0354w.a(mE, next.c()));
                        break;
                    }
                    if (it2.next().o(mE)) {
                        break;
                    }
                }
            }
        }
        java.util.Collections.sort(c1741b, new java.util.Comparator() { // from class: T50.v
            @Override // java.util.Comparator
            public final int compare(java.lang.Object obj, java.lang.Object obj2) {
                return T50.C0354w.q((T50.C0354w.a) obj, (T50.C0354w.a) obj2);
            }
        });
        return c1741b;
    }

    public final java.util.Collection<T50.B> t() {
        java.util.HashSet hashSet = new java.util.HashSet();
        java.util.Iterator<T50.G> it = this.b.iterator();
        while (it.hasNext()) {
            hashSet.add(it.next().C());
        }
        java.util.HashSet hashSet2 = new java.util.HashSet();
        java.util.Iterator<T50.U> it2 = this.c.iterator();
        while (it2.hasNext()) {
            hashSet2.add(it2.next().k());
        }
        java.util.Iterator it3 = hashSet.iterator();
        while (it3.hasNext()) {
            T50.B b = (T50.B) it3.next();
            if (b.v(W50.q.h) && !hashSet2.contains(b)) {
                it3.remove();
            }
        }
        java.util.Iterator it4 = hashSet2.iterator();
        while (it4.hasNext()) {
            T50.B b2 = (T50.B) it4.next();
            if (b2.v(W50.q.d) && !hashSet.contains(b2)) {
                it4.remove();
            }
        }
        java.util.HashSet hashSet3 = new java.util.HashSet();
        hashSet3.addAll(hashSet);
        hashSet3.addAll(hashSet2);
        return hashSet3;
    }
}
