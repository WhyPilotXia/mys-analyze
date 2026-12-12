package T50;

/* renamed from: T50.m, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0345m {
    public final T50.Y a;
    public final e60.g0 b;
    public final T50.AbstractC0348p c;
    public T50.M g;
    public p60.C1432a h;
    public X50.q i;
    public boolean k;
    public long p;
    public java.util.List<T50.G> q;
    public java.util.List<T50.U> r;
    public java.util.List<T50.G> s;
    public java.util.Collection<e60.InterfaceC0783b0> t;
    public java.util.Set<e60.M> u;
    public java.util.Set<e60.M> v;
    public java.util.Set<e60.M> w;
    public java.util.Set<e60.M> x;
    public java.util.Set<e60.M> y;
    public boolean j = true;
    public long l = 1;
    public long m = 1;
    public long n = p60.C1432a.N;
    public long o = java.util.concurrent.TimeUnit.DAYS.toMillis(1);
    public final java.util.List<T50.B> d = new java.util.ArrayList(4);
    public final java.util.List<p60.b> e = new java.util.ArrayList(4);
    public final java.util.List<e60.Q> f = new java.util.ArrayList(4);

    public C0345m(T50.Y y) {
        this.a = y;
        this.b = y.m0();
        this.c = y.l0();
        p60.C1432a c1432a = new p60.C1432a(y);
        this.h = c1432a;
        c1432a.U(2);
    }

    public static long b(long j) {
        java.util.GregorianCalendar gregorianCalendar = new java.util.GregorianCalendar(v60.g0.i().q());
        gregorianCalendar.setTimeInMillis(j);
        gregorianCalendar.set(11, 0);
        gregorianCalendar.set(12, 0);
        gregorianCalendar.set(13, 0);
        gregorianCalendar.set(14, 0);
        return gregorianCalendar.getTimeInMillis();
    }

    public static boolean l(e60.InterfaceC0783b0 interfaceC0783b0) {
        return interfaceC0783b0.getName().startsWith(e60.C0805v.B);
    }

    public static boolean m(e60.InterfaceC0783b0 interfaceC0783b0) {
        return interfaceC0783b0.getName().startsWith(e60.C0805v.D);
    }

    public T50.C0345m A(long j, java.util.concurrent.TimeUnit timeUnit) {
        this.o = timeUnit.toMillis(j);
        return this;
    }

    public T50.C0345m B(boolean z) {
        this.k = z;
        return this;
    }

    public T50.C0345m C(p60.C1432a c1432a) {
        this.h = c1432a;
        return this;
    }

    public T50.C0345m D(X50.q qVar) {
        this.i = qVar;
        return this;
    }

    public T50.C0345m E(long j) {
        this.m = java.lang.Math.max(0L, j);
        return this;
    }

    public T50.C0345m F(long j) {
        this.l = java.lang.Math.max(j, 0L);
        return this;
    }

    public final java.util.Set<T50.B> G() {
        java.util.HashSet hashSet = new java.util.HashSet();
        java.util.Iterator<T50.G> it = this.q.iterator();
        while (it.hasNext()) {
            hashSet.add(it.next().C());
        }
        if (this.i != null) {
            java.util.Iterator<T50.U> it2 = this.r.iterator();
            while (it2.hasNext()) {
                hashSet.add(it2.next().k());
            }
        }
        java.util.Iterator<T50.G> it3 = this.s.iterator();
        while (it3.hasNext()) {
            hashSet.add(it3.next().C());
        }
        return hashSet;
    }

    public final T50.B H(T50.AbstractC0348p.d dVar, W50.v vVar, e60.Y y, long j) throws java.io.IOException {
        T50.B bZ = this.a.l0().z(dVar, j);
        if (dVar == T50.AbstractC0348p.d.GC && this.i != null) {
            J(bZ);
        }
        java.lang.Throwable th = null;
        try {
            T50.AbstractC0348p abstractC0348p = this.c;
            W50.q qVar = W50.q.d;
            T50.AbstractC0351t abstractC0351tJ = abstractC0348p.J(bZ, qVar);
            try {
                vVar.c3(y, y, abstractC0351tJ);
                bZ.e(qVar);
                bZ.E(qVar, abstractC0351tJ.v1());
                abstractC0351tJ.close();
                try {
                    T50.AbstractC0348p abstractC0348p2 = this.c;
                    W50.q qVar2 = W50.q.e;
                    T50.AbstractC0351t abstractC0351tJ2 = abstractC0348p2.J(bZ, qVar2);
                    try {
                        w60.e eVar = new w60.e(abstractC0351tJ2);
                        vVar.X2(eVar);
                        bZ.e(qVar2);
                        bZ.H(qVar2, eVar.a());
                        bZ.E(qVar2, abstractC0351tJ2.v1());
                        bZ.I(vVar.o0());
                        abstractC0351tJ2.close();
                        if (vVar.H1(y)) {
                            try {
                                T50.AbstractC0348p abstractC0348p3 = this.c;
                                W50.q qVar3 = W50.q.g;
                                abstractC0351tJ = abstractC0348p3.J(bZ, qVar3);
                                try {
                                    w60.e eVar2 = new w60.e(abstractC0351tJ);
                                    vVar.U2(eVar2);
                                    bZ.e(qVar3);
                                    bZ.H(qVar3, eVar2.a());
                                    bZ.E(qVar3, abstractC0351tJ.v1());
                                    abstractC0351tJ.close();
                                } finally {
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
                        p60.b bVarM0 = vVar.M0();
                        bZ.O(bVarM0);
                        bZ.J(this.p);
                        this.d.add(bZ);
                        this.e.add(bVarM0);
                        this.f.add(vVar.w0());
                        return bZ;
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
                    throw null;
                }
            } finally {
                if (abstractC0351tJ != null) {
                    abstractC0351tJ.close();
                }
            }
        } catch (java.lang.Throwable th4) {
            if (0 == 0) {
                throw th4;
            }
            if (null == th4) {
                throw null;
            }
            th.addSuppressed(th4);
            throw null;
        }
    }

    public final void I() throws java.io.IOException {
        if (this.i != null) {
            T50.B bY = this.c.y(T50.AbstractC0348p.d.GC);
            this.d.add(bY);
            this.e.add(null);
            J(bY);
        }
    }

    public final void J(T50.B b) throws java.io.IOException {
        if (this.j && !k()) {
            K(b, this.t);
            return;
        }
        java.lang.Throwable th = null;
        try {
            T50.X xB = T50.X.b(this.g, this.r);
            try {
                T50.AbstractC0348p abstractC0348p = this.c;
                W50.q qVar = W50.q.h;
                T50.AbstractC0351t abstractC0351tJ = abstractC0348p.J(b, qVar);
                try {
                    X50.p pVar = new X50.p(abstractC0351tJ);
                    pVar.a(xB.c());
                    pVar.g(this.k);
                    pVar.f(T50.C0354w.i(this.i, abstractC0351tJ));
                    pVar.b();
                    b.e(qVar);
                    b.P(pVar.c());
                    if (abstractC0351tJ != null) {
                        abstractC0351tJ.close();
                    }
                    xB.close();
                } finally {
                }
            } finally {
            }
        } finally {
        }
    }

    public final void K(T50.B b, java.util.Collection<e60.InterfaceC0783b0> collection) throws java.io.IOException {
        try {
            T50.AbstractC0348p abstractC0348p = this.c;
            W50.q qVar = W50.q.h;
            T50.AbstractC0351t abstractC0351tJ = abstractC0348p.J(b, qVar);
            try {
                X50.y yVarU = new X50.y(T50.C0354w.i(this.i, abstractC0351tJ), abstractC0351tJ).F(this.l).E(this.m).p().I(collection).u();
                b.e(qVar);
                b.P(yVarU.y());
                if (abstractC0351tJ != null) {
                    abstractC0351tJ.close();
                }
            } finally {
            }
        } finally {
        }
    }

    public final boolean a(e60.AbstractC0782b abstractC0782b) {
        java.util.Iterator<e60.Q> it = this.f.iterator();
        while (it.hasNext()) {
            if (it.next().o(abstractC0782b)) {
                return true;
            }
        }
        return false;
    }

    public final long c(T50.AbstractC0348p.d dVar, T50.AbstractC0348p.d... dVarArr) {
        java.util.EnumSet enumSetOf = java.util.EnumSet.of(dVar, dVarArr);
        long jK = 32;
        for (T50.B b : j()) {
            if (enumSetOf.contains(b.q())) {
                jK += b.k(W50.q.d) - 32;
            }
        }
        return jK;
    }

    public final java.util.Collection<e60.InterfaceC0783b0> d() throws java.io.IOException {
        java.util.List<e60.InterfaceC0783b0> listN = this.b.n();
        java.util.List<e60.InterfaceC0783b0> listK = this.b.k();
        if (listK.isEmpty()) {
            return listN;
        }
        java.util.ArrayList arrayList = new java.util.ArrayList(listN.size() + listK.size());
        arrayList.addAll(listN);
        for (e60.InterfaceC0783b0 interfaceC0783b0 : listK) {
            if (interfaceC0783b0.getName().startsWith(e60.C0805v.G)) {
                arrayList.add(interfaceC0783b0);
            }
        }
        return arrayList;
    }

    public long e() {
        return this.n;
    }

    public long f() {
        return this.o;
    }

    public java.util.List<p60.b> g() {
        return this.e;
    }

    public java.util.List<T50.B> h() {
        return this.d;
    }

    public p60.C1432a i() {
        return this.h;
    }

    public java.util.Set<T50.B> j() {
        return G();
    }

    public final boolean k() {
        java.util.Iterator<T50.U> it = this.r.iterator();
        while (it.hasNext()) {
            if (it.next().k().q() == T50.AbstractC0348p.d.GC) {
                return true;
            }
        }
        return false;
    }

    public final W50.v n() {
        W50.v vVar = new W50.v(this.h, this.g);
        vVar.D2(true);
        vVar.J2(false);
        return vVar;
    }

    public final int o() {
        java.util.Iterator<T50.G> it = this.q.iterator();
        int iP = 0;
        while (it.hasNext()) {
            iP += (int) it.next().C().p();
        }
        return iP;
    }

    public boolean p(e60.Y y) throws java.io.IOException {
        if (y == null) {
            y = e60.J.b;
        }
        if (this.h.q() != 2) {
            throw new java.lang.IllegalStateException(P50.a.d().Lb);
        }
        this.p = v60.g0.i().f();
        this.g = this.c.g();
        try {
            this.b.E();
            this.c.l();
            this.t = d();
            w();
            x();
            java.util.HashSet hashSet = new java.util.HashSet();
            this.u = new java.util.HashSet();
            this.v = new java.util.HashSet();
            this.w = new java.util.HashSet();
            this.x = new java.util.HashSet();
            this.y = new java.util.HashSet();
            for (e60.InterfaceC0783b0 interfaceC0783b0 : this.t) {
                if (!interfaceC0783b0.i() && interfaceC0783b0.a() != null) {
                    if (l(interfaceC0783b0)) {
                        hashSet.add(interfaceC0783b0.a());
                    } else if (m(interfaceC0783b0)) {
                        this.v.add(interfaceC0783b0.a());
                    } else if (Y50.f.a(this.b, interfaceC0783b0.getName())) {
                        this.x.add(interfaceC0783b0.a());
                    } else {
                        this.w.add(interfaceC0783b0.a());
                    }
                    if (interfaceC0783b0.d() != null) {
                        this.y.add(interfaceC0783b0.d());
                    }
                }
            }
            this.v.removeAll(hashSet);
            this.u.addAll(hashSet);
            this.u.addAll(this.v);
            this.y.addAll(this.u);
            if (this.h.t()) {
                this.u.addAll(this.w);
                this.w.clear();
            }
            try {
                r(y);
                v(y);
                u(y);
                q(y);
                this.c.m(this.d, G());
                this.g.close();
                return true;
            } finally {
            }
        } catch (java.lang.Throwable th) {
            this.g.close();
            throw th;
        }
    }

    public final void q(e60.Y y) throws java.lang.Throwable {
        java.lang.Throwable th;
        W50.v vVar;
        p60.C1432a c1432a = new p60.C1432a(this.h);
        c1432a.Z(true);
        c1432a.a0(true);
        c1432a.Q(false);
        c1432a.K(false);
        try {
            W50.v vVar2 = new W50.v(c1432a, this.g);
            try {
                m60.O o = new m60.O(this.g);
                try {
                    vVar2.D2(true);
                    vVar2.J2(true);
                    y.b(P50.a.d().O4, o());
                    long jB = 32;
                    for (T50.G g : this.q) {
                        U50.AbstractC0411r0 abstractC0411r0D = g.D(this.g);
                        U50.A0 a0E = g.E(this.g);
                        long jK = g.C().k(W50.q.d) - 20;
                        java.util.Iterator<U50.AbstractC0411r0.b> it = abstractC0411r0D.iterator();
                        while (it.hasNext()) {
                            U50.AbstractC0411r0.b next = it.next();
                            y.update(1);
                            e60.M mE = next.e();
                            if (o.f2(mE) != null || a(mE)) {
                                vVar = vVar2;
                            } else {
                                W50.v vVar3 = vVar2;
                                try {
                                    long jC = next.c();
                                    m60.J jQ1 = o.Q1(mE, g.B(this.g, jC));
                                    vVar = vVar3;
                                    try {
                                        vVar.g(jQ1);
                                        jB += a0E.b(jC, jK) - jC;
                                    } catch (java.lang.Throwable th2) {
                                        th = th2;
                                        th = th;
                                        try {
                                            o.close();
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
                                            vVar.close();
                                            throw th;
                                        }
                                    }
                                } catch (java.lang.Throwable th5) {
                                    th = th5;
                                    vVar = vVar3;
                                }
                            }
                            vVar2 = vVar;
                        }
                    }
                    try {
                        y.c();
                        if (0 < vVar2.v0()) {
                            H(T50.AbstractC0348p.d.UNREACHABLE_GARBAGE, vVar2, y, jB);
                        }
                        o.close();
                        vVar2.close();
                    } catch (java.lang.Throwable th6) {
                        th = th6;
                        vVar = vVar2;
                        o.close();
                        throw th;
                    }
                } catch (java.lang.Throwable th7) {
                    th = th7;
                    vVar = vVar2;
                }
            } catch (java.lang.Throwable th8) {
                th = th8;
                vVar = vVar2;
                th = null;
            }
        } catch (java.lang.Throwable th9) {
            th = th9;
            th = null;
        }
    }

    public final void r(e60.Y y) throws java.io.IOException {
        if (this.u.isEmpty()) {
            I();
            return;
        }
        try {
            W50.v vVarN = n();
            try {
                vVarN.M2(this.y);
                java.util.Set<e60.M> set = this.u;
                java.util.Set<e60.M> set2 = W50.v.N;
                vVarN.Y1(y, set, set2, set2, this.v);
                if (0 < vVarN.v0()) {
                    T50.AbstractC0348p.d dVar = T50.AbstractC0348p.d.INSERT;
                    T50.AbstractC0348p.d dVar2 = T50.AbstractC0348p.d.RECEIVE;
                    T50.AbstractC0348p.d dVar3 = T50.AbstractC0348p.d.COMPACT;
                    T50.AbstractC0348p.d dVar4 = T50.AbstractC0348p.d.GC;
                    H(dVar4, vVarN, y, c(dVar, dVar2, dVar3, dVar4));
                } else {
                    I();
                }
                vVarN.close();
            } finally {
            }
        } finally {
        }
    }

    public final boolean s(T50.B b, long j) {
        if (b.q() == T50.AbstractC0348p.d.UNREACHABLE_GARBAGE && b.k(W50.q.d) < this.n) {
            if (this.o == 0) {
                return true;
            }
            long jM = b.m();
            long jB = b(jM);
            long jB2 = b(j);
            if (jB != jB2) {
                return false;
            }
            if (this.o > java.util.concurrent.TimeUnit.DAYS.toMillis(1L)) {
                return true;
            }
            long j2 = this.o / 3;
            if (j2 != 0 && (jM - jB) / j2 == (j - jB2) / j2) {
                return true;
            }
        }
        return false;
    }

    public final boolean t(T50.B b, long j) {
        return b.q() == T50.AbstractC0348p.d.UNREACHABLE_GARBAGE && this.o > 0 && j - b.m() >= this.o;
    }

    public final void u(e60.Y y) throws java.io.IOException {
        if (this.x.isEmpty()) {
            return;
        }
        try {
            W50.v vVarN = n();
            try {
                java.util.Iterator<e60.Q> it = this.f.iterator();
                while (it.hasNext()) {
                    vVarN.V(it.next());
                }
                vVarN.O1(y, this.x, W50.v.N);
                if (0 < vVarN.v0()) {
                    H(T50.AbstractC0348p.d.GC_TXN, vVarN, y, 0L);
                }
                vVarN.close();
            } finally {
            }
        } finally {
        }
    }

    public final void v(e60.Y y) throws java.io.IOException {
        if (this.w.isEmpty()) {
            return;
        }
        try {
            W50.v vVarN = n();
            try {
                java.util.Iterator<e60.Q> it = this.f.iterator();
                while (it.hasNext()) {
                    vVarN.V(it.next());
                }
                vVarN.O1(y, this.w, this.u);
                if (0 < vVarN.v0()) {
                    T50.AbstractC0348p.d dVar = T50.AbstractC0348p.d.GC_REST;
                    H(dVar, vVarN, y, c(T50.AbstractC0348p.d.INSERT, T50.AbstractC0348p.d.RECEIVE, T50.AbstractC0348p.d.COMPACT, dVar));
                }
                vVarN.close();
            } finally {
            }
        } finally {
        }
    }

    public final void w() throws java.io.IOException {
        T50.G[] gArrS = this.c.s();
        this.q = new java.util.ArrayList(gArrS.length);
        this.s = new java.util.ArrayList(gArrS.length);
        long jF = v60.g0.i().f();
        for (T50.G g : gArrS) {
            T50.B bC = g.C();
            if (bC.q() != T50.AbstractC0348p.d.UNREACHABLE_GARBAGE) {
                this.q.add(g);
            } else if (t(bC, jF)) {
                this.s.add(g);
            } else if (s(bC, jF)) {
                this.q.add(g);
            }
        }
    }

    public final void x() throws java.io.IOException {
        this.r = new java.util.ArrayList(java.util.Arrays.asList(this.c.u()));
    }

    public T50.C0345m y(long j) {
        this.n = j;
        return this;
    }

    public T50.C0345m z(boolean z) {
        this.j = z;
        return this;
    }
}
