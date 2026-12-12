package R50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class j implements java.lang.AutoCloseable {
    public final R50.g a;
    public final e60.n0 b;
    public m60.O c;
    public e60.M d;

    public static class a extends java.lang.Exception {
        public static final long a = 1;

        public a() {
        }

        public /* synthetic */ a(R50.j.a aVar) {
            this();
        }
    }

    public j(R50.g gVar, e60.n0 n0Var) {
        this.a = gVar;
        this.b = n0Var;
        c();
    }

    public R50.g.d a(e60.M m, org.eclipse.jgit.transport.M0 m0) {
        this.d = m;
        if (m == null) {
            return R50.g.d.UNKNOWN;
        }
        try {
            if (e60.AbstractC0782b.C(m, e60.M.P0())) {
                return R50.g.d.LAGGING;
            }
            try {
                m60.F fD = d(m0.o());
                m60.F fD2 = this.c.D2(m0.i());
                return this.c.F1(fD, fD2) ? R50.g.d.LAGGING : this.c.F1(fD2, fD) ? R50.g.d.AHEAD : R50.g.d.DIVERGENT;
            } catch (H50.C0260v unused) {
                return R50.g.d.DIVERGENT;
            } catch (R50.j.a unused2) {
                return R50.g.d.LAGGING;
            }
        } catch (java.io.IOException e) {
            R50.g.s.b(java.lang.String.format("Cannot compare %s", m0.o()), e);
            return R50.g.d.UNKNOWN;
        }
    }

    public e60.M b() {
        return this.d;
    }

    public final void c() {
        m60.O o = this.c;
        if (o != null) {
            o.close();
        }
        m60.O o2 = new m60.O(this.b);
        this.c = o2;
        o2.Q2(false);
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        m60.O o = this.c;
        if (o != null) {
            o.close();
            this.c = null;
        }
    }

    public final m60.F d(java.lang.String str) throws java.io.IOException, R50.j.a {
        try {
            return this.c.D2(this.d);
        } catch (H50.C0260v unused) {
            R50.v vVar = new R50.v(java.util.Collections.singleton(str), java.util.Collections.emptySet());
            try {
                this.a.c(this.b, vVar);
                java.util.Map<java.lang.String, e60.InterfaceC0783b0> mapA = vVar.a();
                if (mapA == null) {
                    throw new H50.C0260v(this.d, 1);
                }
                e60.InterfaceC0783b0 interfaceC0783b0 = mapA.get(str);
                if (interfaceC0783b0 == null || interfaceC0783b0.a() == null) {
                    throw new R50.j.a(null);
                }
                c();
                e60.M mA = interfaceC0783b0.a();
                this.d = mA;
                return this.c.D2(mA);
            } catch (java.io.IOException e) {
                R50.g.s.b(java.lang.String.format("Cannot fetch %s (%s) from %s", this.d.a(8).l(), str, this.a.h()), e);
                throw new H50.C0260v(this.d, 1);
            }
        }
    }
}
