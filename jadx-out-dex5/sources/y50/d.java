package Y50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class d extends e60.C0792h {
    public final Y50.e n;
    public e60.InterfaceC0783b0 o;
    public e60.M p;
    public e60.M q;
    public Y50.c r;
    public e60.X s;
    public e60.M t;

    public d(Y50.e eVar) {
        super(eVar);
        this.n = eVar;
    }

    public final boolean K(java.util.List<Y50.b> list) throws java.io.IOException {
        if (!this.r.e(list)) {
            return false;
        }
        e60.n0 n0VarH = this.n.H();
        try {
            e60.T tK1 = n0VarH.k1();
            try {
                e60.C0801q c0801q = new e60.C0801q();
                c0801q.t(this.r.s(tK1));
                if (this.q.w(c0801q.i())) {
                    java.util.Iterator<Y50.b> it = list.iterator();
                    while (it.hasNext()) {
                        it.next().j(org.eclipse.jgit.transport.M0.a.OK);
                    }
                    if (tK1 != null) {
                        tK1.close();
                    }
                    return true;
                }
                if (!this.p.w(e60.M.P0())) {
                    c0801q.p(this.p);
                }
                e60.X xP = p();
                this.s = xP;
                if (xP == null) {
                    this.s = new e60.X(n0VarH);
                }
                c0801q.j(this.s);
                c0801q.k(this.s);
                c0801q.o(q());
                this.t = tK1.r(c0801q);
                tK1.flush();
                tK1.close();
                return true;
            } finally {
            }
        } finally {
        }
    }

    public final void L(m60.O o, java.util.List<Y50.b> list) throws java.io.IOException {
        org.eclipse.jgit.transport.M0 m0 = new org.eclipse.jgit.transport.M0(this.p, this.t, this.n.I());
        P(o, m0);
        if (m0.p() != org.eclipse.jgit.transport.M0.a.OK) {
            Y50.b.a(list, m0.p().name());
            return;
        }
        java.util.Iterator<Y50.b> it = list.iterator();
        while (it.hasNext()) {
            it.next().j(org.eclipse.jgit.transport.M0.a.OK);
        }
    }

    @A50.b
    public e60.InterfaceC0783b0 M(e60.V v, java.lang.String str) throws java.io.IOException {
        return this.r.i(v, str);
    }

    public void N(m60.O o, java.util.List<Y50.b> list) throws java.io.IOException {
        for (Y50.b bVar : list) {
            if (bVar.i() != org.eclipse.jgit.transport.M0.a.NOT_ATTEMPTED) {
                Y50.b.a(list, null);
                return;
            } else if (this.n.F(bVar.h())) {
                bVar.k(org.eclipse.jgit.transport.M0.a.REJECTED_OTHER_REASON, java.text.MessageFormat.format(P50.a.d().l6, bVar.h()));
                Y50.b.a(list, null);
                return;
            }
        }
        if (!K(list) || this.t == null) {
            return;
        }
        L(o, list);
    }

    public void O(m60.O o) throws java.io.IOException {
        e60.InterfaceC0783b0 interfaceC0783b0F = this.n.G().f(this.n.I());
        this.o = interfaceC0783b0F;
        if (interfaceC0783b0F != null && interfaceC0783b0F.a() != null) {
            m60.F fD2 = o.D2(this.o.a());
            this.p = fD2;
            this.q = fD2.z1();
            this.r = Y50.c.m(o.c1(), fD2.z1());
            return;
        }
        this.p = e60.M.P0();
        java.lang.Throwable th = null;
        try {
            e60.T.b bVar = new e60.T.b();
            try {
                this.q = bVar.d(2, new byte[0]);
                this.r = Y50.c.k();
            } finally {
                bVar.close();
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
    }

    public final void P(m60.O o, org.eclipse.jgit.transport.M0 m0) throws java.io.IOException {
        e60.C0792h c0792hZ = this.n.G().z();
        c0792hZ.D(true);
        c0792hZ.G(n());
        if (y()) {
            c0792hZ.h();
        } else {
            c0792hZ.I(this.s);
            c0792hZ.J(q(), false);
        }
        c0792hZ.c(m0);
        c0792hZ.i(o, e60.J.b);
    }

    @Override // e60.C0792h
    public void i(m60.O o, e60.Y y) throws java.io.IOException {
        java.util.ArrayList arrayList = new java.util.ArrayList(k().size());
        for (org.eclipse.jgit.transport.M0 m0 : k()) {
            if (!t()) {
                if (m0.q() == org.eclipse.jgit.transport.M0.b.UPDATE) {
                    m0.I(o);
                }
                if (m0.q() == org.eclipse.jgit.transport.M0.b.UPDATE_NONFASTFORWARD) {
                    m0.D(org.eclipse.jgit.transport.M0.a.REJECTED_NONFASTFORWARD);
                    if (u()) {
                        org.eclipse.jgit.transport.M0.c(k());
                        return;
                    }
                }
            }
            arrayList.add(new Y50.b(o, m0));
        }
        O(o);
        N(o, arrayList);
    }
}
