package R50;

/* renamed from: R50.a, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0316a extends R50.y {
    public static final R60.c f = R60.e.l(R50.C0316a.class);
    public long e;

    public C0316a(R50.d dVar, R50.n nVar) {
        super(dVar, nVar);
    }

    public static long h(java.util.List<java.lang.String> list) {
        if (list.isEmpty()) {
            return 0L;
        }
        java.lang.String strSubstring = list.get(0);
        int iIndexOf = strSubstring.indexOf(32);
        if (iIndexOf > 0) {
            strSubstring = strSubstring.substring(0, iIndexOf);
        }
        return java.lang.Long.parseLong(strSubstring, 10);
    }

    @Override // R50.y
    public void c() throws java.io.IOException {
        java.lang.Throwable th = null;
        try {
            e60.n0 n0VarP = this.a.p();
            try {
                y60.c cVarA = a().d().a();
                try {
                    e60.T tK1 = n0VarP.k1();
                    try {
                        e60.M mF = f(n0VarP, cVarA, tK1);
                        tK1.flush();
                        e(cVarA);
                        tK1.close();
                        if (cVarA != null) {
                            cVarA.close();
                        }
                        n0VarP.close();
                        b(mF);
                    } catch (java.lang.Throwable th2) {
                        if (tK1 != null) {
                            tK1.close();
                        }
                        throw th2;
                    }
                } finally {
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

    @Override // R50.y
    public void d() {
    }

    public final void e(y60.c cVar) throws java.io.IOException {
        try {
            cVar.b(a().g());
        } catch (java.lang.InterruptedException | java.util.concurrent.TimeoutException e) {
            throw new R50.A(e);
        }
    }

    public final e60.M f(e60.n0 n0Var, y60.c cVar, e60.T t) throws java.io.IOException {
        e60.C0801q c0801q = new e60.C0801q();
        if (e60.M.P0().w(this.b)) {
            this.e = 1L;
            c0801q.t(t.w(new e60.A0()));
        } else {
            try {
                m60.O o = new m60.O(n0Var);
                try {
                    m60.F fD2 = o.D2(this.b);
                    if (a().o() && cVar.g(java.util.concurrent.TimeUnit.SECONDS) < fD2.l1()) {
                        throw new R50.A();
                    }
                    c0801q.t(fD2.z1());
                    c0801q.p(this.b);
                    this.e = h(fD2.r1(R50.C0317b.e)) + 1;
                    o.close();
                } catch (java.lang.Throwable th) {
                    o.close();
                    throw th;
                }
            } finally {
            }
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append(R50.C0317b.e.a());
        sb.append(": ");
        sb.append(this.e);
        java.lang.String strN = this.a.h().n();
        if (strN != null && !strN.isEmpty()) {
            sb.append(' ');
            sb.append(strN);
        }
        c0801q.j(this.a.h().m(cVar));
        c0801q.k(c0801q.c());
        c0801q.o(sb.toString());
        R60.c cVar2 = f;
        if (cVar2.f()) {
            cVar2.h("Trying to elect myself " + c0801q.g());
        }
        return t.r(c0801q);
    }

    public long g() {
        return this.e;
    }
}
