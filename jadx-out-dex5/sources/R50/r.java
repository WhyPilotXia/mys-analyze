package R50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class r extends R50.y {
    public final java.util.List<R50.o> e;
    public Y50.c f;

    public static class a extends java.lang.Exception {
        public static final long a = 1;

        public a() {
        }

        public /* synthetic */ a(R50.r.a aVar) {
            this();
        }
    }

    public r(R50.d dVar, R50.n nVar, java.util.List<R50.o> list, @A50.b Y50.c cVar) {
        super(dVar, nVar);
        this.e = list;
        if (cVar == null || !j(list)) {
            dVar.j = false;
        } else {
            this.f = cVar;
        }
    }

    private void g(y60.c cVar) throws R50.A {
        java.util.List list = (java.util.List) this.e.stream().flatMap(new java.util.function.Function() { // from class: R50.p
            @Override // java.util.function.Function
            public final java.lang.Object apply(java.lang.Object obj) {
                return R50.r.n((R50.o) obj);
            }
        }).collect(java.util.stream.Collectors.toCollection(new R50.q()));
        list.add(cVar);
        try {
            y60.c.a(list, a().g());
        } catch (java.lang.InterruptedException | java.util.concurrent.TimeoutException e) {
            throw new R50.A(e);
        }
    }

    public static boolean h(R50.o oVar, R50.o oVar2) {
        return q(oVar.k()).equals(q(oVar2.k())) && i(oVar.i(), oVar2.i());
    }

    public static boolean i(@A50.b e60.X x, @A50.b e60.X x2) {
        return (x == null || x2 == null) ? x == null && x2 == null : x.getName().equals(x2.getName()) && x.c().equals(x2.c());
    }

    public static boolean j(java.util.List<R50.o> list) {
        R50.o oVar = list.get(0);
        for (int i = 1; i < list.size(); i++) {
            if (!h(oVar, list.get(i))) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ java.util.stream.Stream n(R50.o oVar) {
        return oVar.l().stream();
    }

    public static java.lang.String q(@A50.b java.lang.String str) {
        return str != null ? str : "";
    }

    @Override // R50.y
    public void c() throws java.io.IOException {
        java.util.Iterator<R50.o> it = this.e.iterator();
        while (it.hasNext()) {
            it.next().p(R50.o.a.RUNNING);
        }
        java.lang.Throwable th = null;
        try {
            try {
                e60.n0 n0VarP = this.a.p();
                try {
                    y60.c cVarA = a().d().a();
                    try {
                        e60.M mL = l(n0VarP, cVarA);
                        g(cVarA);
                        if (n0VarP != null) {
                            n0VarP.close();
                        }
                        b(mL);
                    } finally {
                        if (cVarA != null) {
                            cVarA.close();
                        }
                    }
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
            }
        } catch (R50.r.a unused) {
            java.util.Iterator<R50.o> it2 = this.e.iterator();
            while (it2.hasNext()) {
                it2.next().t();
            }
            this.a.e.lock();
            try {
                this.a.m();
            } finally {
                this.a.e.unlock();
            }
        } catch (java.io.IOException e) {
            f();
            throw e;
        }
    }

    @Override // R50.y
    public void d() {
        java.util.Iterator<R50.o> it = this.e.iterator();
        while (it.hasNext()) {
            it.next().t();
        }
    }

    public void f() {
        java.util.Iterator<R50.o> it = this.e.iterator();
        while (it.hasNext()) {
            it.next().a();
        }
    }

    public final e60.M k(e60.n0 n0Var, y60.c cVar, e60.T t) throws R50.r.a, java.io.IOException {
        Y50.c cVarK;
        e60.M mP0;
        e60.M mR = this.b;
        R50.r.a aVar = null;
        if (e60.M.P0().w(mR)) {
            mP0 = e60.M.P0();
            cVarK = Y50.c.k();
        } else {
            try {
                m60.O o = new m60.O(n0Var);
                try {
                    m60.F fD2 = o.D2(mR);
                    m60.N nZ1 = fD2.z1();
                    Y50.c cVarM = Y50.c.m(o.c1(), fD2.z1());
                    o.close();
                    cVarK = cVarM;
                    mP0 = nZ1;
                } catch (java.lang.Throwable th) {
                    o.close();
                    throw th;
                }
            } finally {
            }
        }
        e60.X xM = this.a.h().m(cVar);
        for (R50.o oVar : this.e) {
            if (!cVarK.e(oVar.j())) {
                throw new java.io.IOException(R50.i.d().l);
            }
            e60.M mS = cVarK.s(t);
            if (!mS.w(mP0)) {
                e60.C0801q c0801q = new e60.C0801q();
                c0801q.t(mS);
                if (!e60.M.P0().w(mR)) {
                    c0801q.p(mR);
                }
                c0801q.j(oVar.i() != null ? oVar.i() : xM);
                c0801q.k(xM);
                c0801q.o(p(oVar));
                mR = t.r(c0801q);
            }
        }
        if (mR.w(this.b)) {
            throw new R50.r.a(aVar);
        }
        return mR;
    }

    public final e60.M l(e60.n0 n0Var, y60.c cVar) throws R50.r.a, java.io.IOException {
        try {
            e60.T tK1 = n0Var.k1();
            try {
                e60.M m = this.f != null ? m(n0Var, cVar, tK1) : k(n0Var, cVar, tK1);
                this.d = o(n0Var, tK1);
                tK1.flush();
                tK1.close();
                return m;
            } finally {
            }
        } finally {
        }
    }

    public final e60.M m(e60.n0 n0Var, y60.c cVar, e60.T t) throws R50.r.a, java.io.IOException {
        e60.M mS = this.f.s(t);
        R50.r.a aVar = null;
        this.f = null;
        this.a.j = false;
        if (!e60.M.P0().w(this.b)) {
            try {
                m60.O o = new m60.O(n0Var);
                try {
                    if (mS.w(o.D2(this.b).z1())) {
                        throw new R50.r.a(aVar);
                    }
                    o.close();
                } catch (java.lang.Throwable th) {
                    o.close();
                    throw th;
                }
            } finally {
            }
        }
        R50.o oVar = this.e.get(0);
        e60.C0801q c0801q = new e60.C0801q();
        c0801q.t(mS);
        if (!e60.M.P0().w(this.b)) {
            c0801q.p(this.b);
        }
        c0801q.k(this.a.h().m(cVar));
        c0801q.j(oVar.i() != null ? oVar.i() : c0801q.d());
        c0801q.o(p(oVar));
        return t.r(c0801q);
    }

    public final java.util.List<org.eclipse.jgit.transport.M0> o(e60.n0 n0Var, e60.T t) throws java.io.IOException {
        java.util.HashMap map = new java.util.HashMap();
        java.util.Iterator<R50.o> it = this.e.iterator();
        while (it.hasNext()) {
            java.util.Iterator<Y50.b> it2 = it.next().j().iterator();
            while (it2.hasNext()) {
                e60.InterfaceC0783b0 interfaceC0783b0F = it2.next().f();
                if (interfaceC0783b0F != null && !interfaceC0783b0F.i()) {
                    map.put(interfaceC0783b0F.getName(), interfaceC0783b0F.a());
                }
            }
        }
        if (map.isEmpty()) {
            return java.util.Collections.emptyList();
        }
        return new R50.z(this.a.h().k(), this.c).b(new java.util.HashSet(map.values()), n0Var, t);
    }

    public final java.lang.String p(R50.o oVar) {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        java.lang.String strK = oVar.k();
        if (strK != null && !strK.isEmpty()) {
            sb.append(strK);
            while (true) {
                if (sb.length() >= 2 && sb.charAt(sb.length() - 2) == '\n' && sb.charAt(sb.length() - 1) == '\n') {
                    break;
                }
                sb.append('\n');
            }
        }
        sb.append(R50.C0317b.e.a());
        sb.append(": ");
        sb.append(this.a.i());
        return sb.toString();
    }
}
