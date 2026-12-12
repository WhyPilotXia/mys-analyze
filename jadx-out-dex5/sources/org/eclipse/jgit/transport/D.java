package org.eclipse.jgit.transport;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class D {
    public final org.eclipse.jgit.transport.AbstractC1365r1 a;
    public final java.util.Collection<org.eclipse.jgit.transport.V0> b;
    public final java.util.HashMap<e60.M, e60.InterfaceC0783b0> c = new java.util.HashMap<>();
    public final java.util.HashSet<e60.M> d = new java.util.HashSet<>();
    public final java.util.ArrayList<org.eclipse.jgit.transport.C1357o1> e = new java.util.ArrayList<>();
    public final java.util.ArrayList<org.eclipse.jgit.transport.C> f = new java.util.ArrayList<>();
    public final java.util.ArrayList<U50.C0427z0> g = new java.util.ArrayList<>();
    public org.eclipse.jgit.transport.B h;
    public java.util.Map<java.lang.String, e60.InterfaceC0783b0> i;

    public D(org.eclipse.jgit.transport.AbstractC1365r1 abstractC1365r1, java.util.Collection<org.eclipse.jgit.transport.V0> collection) {
        this.a = abstractC1365r1;
        this.b = collection;
    }

    public static java.lang.String n(e60.C0792h c0792h) {
        for (org.eclipse.jgit.transport.M0 m0 : c0792h.k()) {
            if (m0.p() != org.eclipse.jgit.transport.M0.a.OK) {
                return m0.o();
            }
        }
        return "";
    }

    public static boolean o(e60.InterfaceC0783b0 interfaceC0783b0) {
        return p(interfaceC0783b0.getName());
    }

    public static boolean p(java.lang.String str) {
        return str.startsWith(e60.C0805v.D);
    }

    public final void a(org.eclipse.jgit.transport.F f, e60.C0792h c0792h) throws H50.T {
        java.util.HashMap map = new java.util.HashMap();
        java.util.Iterator<org.eclipse.jgit.transport.C1357o1> it = this.e.iterator();
        while (it.hasNext()) {
            org.eclipse.jgit.transport.C1357o1 next = it.next();
            e60.M m = (e60.M) map.get(next.c());
            if (m == null) {
                map.put(next.c(), next.d());
                f.a(next);
                c0792h.c(next.b());
            } else if (!m.w(next.d())) {
                throw new H50.T(java.text.MessageFormat.format(P50.a.d().z3, next.c()));
            }
        }
    }

    public final boolean b() throws H50.T {
        java.lang.Throwable th = null;
        try {
            m60.y yVar = new m60.y(this.a.a);
            try {
                java.util.Iterator<e60.M> it = this.c.keySet().iterator();
                while (it.hasNext()) {
                    yVar.i3(yVar.B2(it.next()));
                }
                java.util.Iterator<e60.InterfaceC0783b0> it2 = r().values().iterator();
                while (it2.hasNext()) {
                    yVar.k3(yVar.B2(it2.next().a()));
                }
                yVar.Y2();
                return true;
            } finally {
                yVar.close();
            }
        } catch (java.lang.Throwable th2) {
            if (0 == 0) {
                throw th2;
            }
            if (null == th2) {
                throw null;
            }
            try {
                th.addSuppressed(th2);
                throw null;
            } catch (H50.C0260v unused) {
                return false;
            } catch (java.io.IOException e) {
                throw new H50.T(P50.a.d().wc, e);
            }
        }
    }

    public final void c(org.eclipse.jgit.transport.F f) {
        org.eclipse.jgit.transport.B b = this.h;
        if (b != null) {
            b.close();
            f.b(this.h.l());
            this.h = null;
        }
    }

    public final org.eclipse.jgit.transport.C1357o1 d(org.eclipse.jgit.transport.V0 v0, e60.M m) throws H50.T {
        e60.InterfaceC0783b0 interfaceC0783b0 = r().get(v0.j());
        return new org.eclipse.jgit.transport.C1357o1(v0.l(), v0.k(), v0.j(), (interfaceC0783b0 == null || interfaceC0783b0.a() == null) ? e60.M.P0() : interfaceC0783b0.a(), m);
    }

    public final void e(org.eclipse.jgit.transport.F f, e60.C0792h c0792h) throws java.io.IOException {
        java.util.HashSet hashSet = new java.util.HashSet();
        for (e60.InterfaceC0783b0 interfaceC0783b0 : r().values()) {
            if (!interfaceC0783b0.i()) {
                java.lang.String name = interfaceC0783b0.getName();
                for (org.eclipse.jgit.transport.V0 v0 : this.b) {
                    if (v0.r(name)) {
                        org.eclipse.jgit.transport.V0 v0D = v0.d(name);
                        if (f.c(v0D.k()) == null && hashSet.add(interfaceC0783b0)) {
                            f(f, c0792h, v0D, interfaceC0783b0);
                        }
                    }
                }
            }
        }
    }

    public final void f(org.eclipse.jgit.transport.F f, e60.C0792h c0792h, org.eclipse.jgit.transport.V0 v0, e60.InterfaceC0783b0 interfaceC0783b0) {
        if (interfaceC0783b0.a() == null) {
            return;
        }
        org.eclipse.jgit.transport.C1357o1 c1357o1 = new org.eclipse.jgit.transport.C1357o1(true, v0.k(), interfaceC0783b0.getName(), interfaceC0783b0.a(), e60.M.P0());
        f.a(c1357o1);
        c0792h.c(c1357o1.b());
    }

    public void g(e60.Y y, org.eclipse.jgit.transport.F f) throws H50.T, H50.B {
        this.c.clear();
        this.e.clear();
        this.f.clear();
        this.g.clear();
        this.i = null;
        try {
            h(y, f);
            try {
                java.util.Iterator<U50.C0427z0> it = this.g.iterator();
                while (it.hasNext()) {
                    it.next().b();
                }
            } catch (java.io.IOException e) {
                throw new H50.T(e.getMessage(), e);
            }
        } catch (java.lang.Throwable th) {
            try {
                java.util.Iterator<U50.C0427z0> it2 = this.g.iterator();
                while (it2.hasNext()) {
                    it2.next().b();
                }
                throw th;
            } catch (java.io.IOException e2) {
                throw new H50.T(e2.getMessage(), e2);
            }
        }
    }

    public final void h(e60.Y y, org.eclipse.jgit.transport.F f) throws H50.T, H50.B {
        boolean zW1;
        this.h = this.a.B1();
        try {
            f.j(this.a.l0(), this.h.O());
            f.e = this.h.u0();
            java.util.HashSet hashSet = new java.util.HashSet();
            for (org.eclipse.jgit.transport.V0 v0 : this.b) {
                if (v0.k() == null) {
                    throw new H50.T(java.text.MessageFormat.format(P50.a.d().db, v0));
                }
                if (v0.n()) {
                    l(v0, hashSet);
                } else {
                    k(v0, hashSet);
                }
            }
            java.util.Collection<e60.InterfaceC0783b0> collectionEmptyList = java.util.Collections.emptyList();
            org.eclipse.jgit.transport.EnumC1348l1 enumC1348l1X = this.a.X();
            org.eclipse.jgit.transport.EnumC1348l1 enumC1348l1 = org.eclipse.jgit.transport.EnumC1348l1.AUTO_FOLLOW;
            if (enumC1348l1X == enumC1348l1) {
                collectionEmptyList = i();
            } else if (enumC1348l1X == org.eclipse.jgit.transport.EnumC1348l1.FETCH_TAGS) {
                j();
            }
            if (this.c.isEmpty() || b()) {
                zW1 = false;
            } else {
                m(y);
                zW1 = this.h.W1();
                c(f);
            }
            if (enumC1348l1X == enumC1348l1 && !collectionEmptyList.isEmpty()) {
                this.d.addAll(this.c.keySet());
                this.c.clear();
                for (e60.InterfaceC0783b0 interfaceC0783b0 : collectionEmptyList) {
                    e60.M mD = interfaceC0783b0.d();
                    if (mD == null) {
                        mD = interfaceC0783b0.a();
                    }
                    if (q(mD)) {
                        y(interfaceC0783b0);
                    }
                }
                if (!this.c.isEmpty() && (!zW1 || !b())) {
                    u();
                    if (!this.c.isEmpty()) {
                        m(y);
                    }
                }
            }
            c(f);
            e60.C0792h c0792hJ = this.a.a.m0().z().D(true).J("fetch", true);
            java.lang.Throwable th = null;
            try {
                m60.O o = new m60.O(this.a.a);
                try {
                    o.Q2(false);
                    if (y instanceof e60.AbstractC0793i) {
                        ((e60.AbstractC0793i) y).h(250L, java.util.concurrent.TimeUnit.MILLISECONDS);
                    }
                    if (this.a.I0()) {
                        e(f, c0792hJ);
                    }
                    a(f, c0792hJ);
                    for (org.eclipse.jgit.transport.M0 m0 : c0792hJ.k()) {
                        m0.I(o);
                        if (m0.q() == org.eclipse.jgit.transport.M0.b.UPDATE_NONFASTFORWARD && (m0 instanceof org.eclipse.jgit.transport.C1357o1.a) && !((org.eclipse.jgit.transport.C1357o1.a) m0).K()) {
                            m0.D(org.eclipse.jgit.transport.M0.a.REJECTED_NONFASTFORWARD);
                        }
                    }
                    if (this.a.p0()) {
                        for (org.eclipse.jgit.transport.M0 m02 : c0792hJ.k()) {
                            if (m02.p() == org.eclipse.jgit.transport.M0.a.NOT_ATTEMPTED) {
                                m02.D(org.eclipse.jgit.transport.M0.a.OK);
                            }
                        }
                    } else {
                        c0792hJ.i(o, y);
                    }
                    if (this.f.isEmpty()) {
                        return;
                    }
                    try {
                        v(f);
                    } catch (java.io.IOException e) {
                        throw new H50.T(java.text.MessageFormat.format(P50.a.d().F4, e.getMessage()), e);
                    }
                } finally {
                    o.close();
                }
            } catch (java.lang.Throwable th2) {
                if (0 == 0) {
                    throw th2;
                }
                if (null != th2) {
                    try {
                        th.addSuppressed(th2);
                    } catch (H50.T e2) {
                        throw e2;
                    } catch (java.io.IOException e3) {
                        throw new H50.T(java.text.MessageFormat.format(P50.a.d().G4, n(c0792hJ), e3.getMessage()), e3);
                    }
                }
                throw null;
            }
        } catch (java.lang.Throwable th3) {
            c(f);
            throw th3;
        }
    }

    public final java.util.Collection<e60.InterfaceC0783b0> i() throws H50.T {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        java.util.Map<java.lang.String, e60.InterfaceC0783b0> mapR = r();
        for (e60.InterfaceC0783b0 interfaceC0783b0 : this.h.b1()) {
            if (o(interfaceC0783b0) && mapR.get(interfaceC0783b0.getName()) == null) {
                e60.M mD = interfaceC0783b0.d();
                if (mD == null) {
                    mD = interfaceC0783b0.a();
                }
                if (this.c.containsKey(mD) || q(mD)) {
                    y(interfaceC0783b0);
                } else {
                    arrayList.add(interfaceC0783b0);
                }
            }
        }
        return arrayList;
    }

    public final void j() throws H50.T {
        e60.M mA;
        e60.InterfaceC0783b0 interfaceC0783b0;
        java.util.Map<java.lang.String, e60.InterfaceC0783b0> mapR = r();
        for (e60.InterfaceC0783b0 interfaceC0783b02 : this.h.b1()) {
            if (o(interfaceC0783b02) && (mA = interfaceC0783b02.a()) != null && ((interfaceC0783b0 = mapR.get(interfaceC0783b02.getName())) == null || !mA.w(interfaceC0783b0.a()))) {
                y(interfaceC0783b02);
            }
        }
    }

    public final void k(org.eclipse.jgit.transport.V0 v0, java.util.Set<e60.InterfaceC0783b0> set) throws H50.T {
        java.lang.String strK = v0.k();
        if (e60.M.L0(strK)) {
            w(e60.M.J0(strK));
            return;
        }
        e60.InterfaceC0783b0 interfaceC0783b0G0 = this.h.g0(strK);
        if (interfaceC0783b0G0 == null) {
            throw new H50.T(java.text.MessageFormat.format(P50.a.d().T9, strK));
        }
        if (set.add(interfaceC0783b0G0)) {
            x(interfaceC0783b0G0, v0);
        }
    }

    public final void l(org.eclipse.jgit.transport.V0 v0, java.util.Set<e60.InterfaceC0783b0> set) throws H50.T {
        for (e60.InterfaceC0783b0 interfaceC0783b0 : this.h.b1()) {
            if (v0.s(interfaceC0783b0) && set.add(interfaceC0783b0)) {
                x(interfaceC0783b0, v0.f(interfaceC0783b0));
            }
        }
    }

    public final void m(e60.Y y) throws H50.T {
        try {
            this.h.X0("jgit fetch " + this.a.b);
            this.h.r1(y, this.c.values(), this.d);
            this.g.addAll(this.h.d1());
            if (this.a.o0() && !this.h.I1() && !b()) {
                throw new H50.T(this.a.l0(), P50.a.d().a9);
            }
        } catch (java.lang.Throwable th) {
            this.g.addAll(this.h.d1());
            throw th;
        }
    }

    public final boolean q(e60.M m) throws H50.T {
        try {
            return this.a.a.l0().d(m);
        } catch (java.io.IOException e) {
            throw new H50.T(java.text.MessageFormat.format(P50.a.d().w9, e.getMessage()), e);
        }
    }

    public final java.util.Map<java.lang.String, e60.InterfaceC0783b0> r() throws H50.T {
        if (this.i == null) {
            try {
                this.i = this.a.a.m0().o("");
            } catch (java.io.IOException e) {
                throw new H50.T(P50.a.d().B0, e);
            }
        }
        return this.i;
    }

    public final void s(e60.M m) {
        java.util.Iterator<org.eclipse.jgit.transport.C> it = this.f.iterator();
        while (it.hasNext()) {
            if (it.next().a.w(m)) {
                it.remove();
            }
        }
    }

    public final void t(e60.M m) {
        java.util.Iterator<org.eclipse.jgit.transport.C1357o1> it = this.e.iterator();
        while (it.hasNext()) {
            if (it.next().d().w(m)) {
                it.remove();
            }
        }
    }

    public final void u() throws H50.T, H50.B {
        if (this.h != null) {
            return;
        }
        this.h = this.a.B1();
        java.util.HashMap map = new java.util.HashMap();
        for (e60.InterfaceC0783b0 interfaceC0783b0 : this.h.b1()) {
            map.put(interfaceC0783b0.a(), interfaceC0783b0);
        }
        java.util.ArrayList<e60.InterfaceC0783b0> arrayList = new java.util.ArrayList(this.c.values());
        this.c.clear();
        for (e60.InterfaceC0783b0 interfaceC0783b02 : arrayList) {
            e60.InterfaceC0783b0 interfaceC0783b03 = (e60.InterfaceC0783b0) map.get(interfaceC0783b02.a());
            if (interfaceC0783b03 != null) {
                this.c.put(interfaceC0783b03.a(), interfaceC0783b03);
            } else {
                s(interfaceC0783b02.a());
                t(interfaceC0783b02.a());
            }
        }
    }

    public final void v(org.eclipse.jgit.transport.F f) throws java.io.IOException {
        java.io.File fileB = this.a.a.B();
        if (fileB == null) {
            return;
        }
        U50.C0386e0 c0386e0 = new U50.C0386e0(new java.io.File(fileB, e60.C0805v.e));
        try {
            if (c0386e0.l()) {
                try {
                    java.io.OutputStreamWriter outputStreamWriter = new java.io.OutputStreamWriter(c0386e0.j(), java.nio.charset.StandardCharsets.UTF_8);
                    try {
                        java.util.Iterator<org.eclipse.jgit.transport.C> it = this.f.iterator();
                        while (it.hasNext()) {
                            org.eclipse.jgit.transport.C next = it.next();
                            next.a(outputStreamWriter);
                            f.k(next);
                        }
                        c0386e0.c();
                    } finally {
                        outputStreamWriter.close();
                    }
                } finally {
                }
            }
        } finally {
            c0386e0.s();
        }
    }

    public final void w(e60.M m) {
        this.c.put(m, new e60.O.c(e60.InterfaceC0783b0.a.NETWORK, m.Q(), m));
    }

    public final void x(e60.InterfaceC0783b0 interfaceC0783b0, org.eclipse.jgit.transport.V0 v0) throws H50.T {
        e60.M mA = interfaceC0783b0.a();
        if (mA == null) {
            throw new java.lang.NullPointerException(java.text.MessageFormat.format(P50.a.d().oc, interfaceC0783b0.getName()));
        }
        if (v0.j() != null) {
            org.eclipse.jgit.transport.C1357o1 c1357o1D = d(v0, mA);
            if (mA.w(c1357o1D.e())) {
                return;
            } else {
                this.e.add(c1357o1D);
            }
        }
        this.c.put(mA, interfaceC0783b0);
        org.eclipse.jgit.transport.C c = new org.eclipse.jgit.transport.C();
        c.a = mA;
        c.b = v0.j() != null;
        c.c = interfaceC0783b0.getName();
        c.d = this.a.l0();
        this.f.add(c);
    }

    public final void y(e60.InterfaceC0783b0 interfaceC0783b0) throws H50.T {
        x(interfaceC0783b0, new org.eclipse.jgit.transport.V0().w(interfaceC0783b0.getName()).u(interfaceC0783b0.getName()).v(true));
    }
}
