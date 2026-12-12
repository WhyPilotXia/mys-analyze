package org.eclipse.jgit.transport;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class K0 {
    public static final java.lang.String g = P50.a.d().w8;
    public final org.eclipse.jgit.transport.AbstractC1365r1 a;
    public org.eclipse.jgit.transport.J0 b;
    public final java.util.Map<java.lang.String, org.eclipse.jgit.transport.X0> c;
    public final m60.O d;
    public final java.io.OutputStream e;
    public java.util.List<java.lang.String> f;

    public K0(org.eclipse.jgit.transport.AbstractC1365r1 abstractC1365r1, java.util.Collection<org.eclipse.jgit.transport.X0> collection) throws H50.T {
        this(abstractC1365r1, collection, null);
    }

    public org.eclipse.jgit.transport.L0 a(e60.Y y) throws H50.T, H50.B {
        try {
            y.b(g, 0);
            org.eclipse.jgit.transport.L0 l0 = new org.eclipse.jgit.transport.L0();
            this.b = this.a.E1();
            try {
                l0.j(this.a.l0(), this.b.O());
                l0.e = this.b.u0();
                l0.m(this.c);
                y.c();
                java.util.Map<java.lang.String, org.eclipse.jgit.transport.X0> mapD = d();
                if (this.a.p0()) {
                    c();
                } else if (!mapD.isEmpty()) {
                    this.b.Q0(y, mapD, this.e);
                }
                this.b.close();
                l0.b(this.b.l());
                if (!this.a.p0()) {
                    f();
                }
                java.util.Iterator<org.eclipse.jgit.transport.X0> it = this.c.values().iterator();
                while (it.hasNext()) {
                    org.eclipse.jgit.transport.C1357o1 c1357o1G = it.next().g();
                    if (c1357o1G != null) {
                        l0.a(c1357o1G);
                    }
                }
                this.d.close();
                return l0;
            } catch (java.lang.Throwable th) {
                this.b.close();
                l0.b(this.b.l());
                throw th;
            }
        } catch (java.lang.Throwable th2) {
            this.d.close();
            throw th2;
        }
    }

    public java.util.List<java.lang.String> b() {
        return this.f;
    }

    public final void c() {
        for (org.eclipse.jgit.transport.X0 x0 : this.c.values()) {
            if (x0.f() == org.eclipse.jgit.transport.X0.a.NOT_ATTEMPTED) {
                x0.p(org.eclipse.jgit.transport.X0.a.OK);
            }
        }
    }

    public final java.util.Map<java.lang.String, org.eclipse.jgit.transport.X0> d() throws H50.T {
        m60.J jB2;
        m60.J jB22;
        boolean zW0 = this.a.w0();
        java.util.LinkedHashMap linkedHashMap = new java.util.LinkedHashMap();
        for (org.eclipse.jgit.transport.X0 x0 : this.c.values()) {
            e60.InterfaceC0783b0 interfaceC0783b0G0 = this.b.g0(x0.d());
            e60.M mA = interfaceC0783b0G0 != null ? interfaceC0783b0G0.a() : null;
            if (mA == null) {
                mA = e60.M.P0();
            }
            if (x0.c().w(mA)) {
                if (x0.i()) {
                    x0.p(org.eclipse.jgit.transport.X0.a.NON_EXISTING);
                } else {
                    x0.p(org.eclipse.jgit.transport.X0.a.UP_TO_DATE);
                }
            } else if (!x0.j() || x0.a().w(mA)) {
                if (!x0.j()) {
                    x0.m(mA);
                }
                if (mA.w(e60.M.P0()) || x0.i()) {
                    x0.n(true);
                    linkedHashMap.put(x0.d(), x0);
                } else {
                    try {
                        jB2 = this.d.B2(mA);
                        jB22 = this.d.B2(x0.c());
                    } catch (H50.C0260v unused) {
                    } catch (java.lang.Exception e) {
                        throw new H50.T(this.a.l0(), java.text.MessageFormat.format(P50.a.d().w9, e.getMessage()), e);
                    }
                    boolean z = (jB2 instanceof m60.F) && (jB22 instanceof m60.F) && this.d.F1((m60.F) jB2, (m60.F) jB22);
                    x0.n(z);
                    if (z || x0.l()) {
                        linkedHashMap.put(x0.d(), x0);
                    } else {
                        x0.p(org.eclipse.jgit.transport.X0.a.REJECTED_NONFASTFORWARD);
                        if (zW0) {
                            return e();
                        }
                    }
                }
            } else {
                x0.p(org.eclipse.jgit.transport.X0.a.REJECTED_REMOTE_CHANGED);
                if (zW0) {
                    return e();
                }
            }
        }
        return linkedHashMap;
    }

    public final java.util.Map<java.lang.String, org.eclipse.jgit.transport.X0> e() {
        for (org.eclipse.jgit.transport.X0 x0 : this.c.values()) {
            if (x0.f() == org.eclipse.jgit.transport.X0.a.NOT_ATTEMPTED) {
                x0.p(org.eclipse.jgit.transport.X0.a.REJECTED_OTHER_REASON);
                x0.o(P50.a.d().Rb);
            }
        }
        return java.util.Collections.emptyMap();
    }

    public final void f() {
        for (org.eclipse.jgit.transport.X0 x0 : this.c.values()) {
            org.eclipse.jgit.transport.X0.a aVarF = x0.f();
            if (x0.h() && (aVarF == org.eclipse.jgit.transport.X0.a.UP_TO_DATE || aVarF == org.eclipse.jgit.transport.X0.a.OK)) {
                try {
                    x0.q(this.d);
                } catch (java.io.IOException unused) {
                }
            }
        }
    }

    public K0(org.eclipse.jgit.transport.AbstractC1365r1 abstractC1365r1, java.util.Collection<org.eclipse.jgit.transport.X0> collection, java.io.OutputStream outputStream) throws H50.T {
        this.d = new m60.O(abstractC1365r1.a);
        this.a = abstractC1365r1;
        this.c = new java.util.LinkedHashMap();
        this.e = outputStream;
        this.f = abstractC1365r1.V();
        for (org.eclipse.jgit.transport.X0 x0 : collection) {
            if (this.c.put(x0.d(), x0) != null) {
                throw new H50.T(java.text.MessageFormat.format(P50.a.d().A3, x0.d()));
            }
        }
    }
}
