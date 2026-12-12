package a60;

/* renamed from: a60.a, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C0510a implements org.eclipse.jgit.transport.r {
    @Override // org.eclipse.jgit.transport.r
    public void a(org.eclipse.jgit.transport.r.a aVar, java.util.Set<e60.M> set, e60.Y y) throws java.io.IOException {
        y.b(P50.a.d().S2, 0);
        java.lang.Throwable th = null;
        try {
            m60.y yVar = new m60.y(aVar.c());
            try {
                if (!d(aVar, yVar, set, y)) {
                    yVar.close();
                    y.c();
                } else {
                    b(aVar, yVar, y);
                    c(aVar, yVar, y);
                    yVar.close();
                    y.c();
                }
            } catch (java.lang.Throwable th2) {
                yVar.close();
                throw th2;
            }
        } catch (java.lang.Throwable th3) {
            if (0 == 0) {
                throw th3;
            }
            if (null != th3) {
                try {
                    th.addSuppressed(th3);
                } catch (java.lang.Throwable th4) {
                    y.c();
                    throw th4;
                }
            }
            throw null;
        }
    }

    public final void b(org.eclipse.jgit.transport.r.a aVar, m60.y yVar, e60.Y y) throws java.io.IOException {
        e60.S<e60.M> sN = aVar.b().n();
        while (true) {
            m60.F fY2 = yVar.y2();
            if (fY2 == null) {
                return;
            }
            y.update(1);
            if (aVar.e() && !fY2.W0(m60.H.d) && !sN.o(fY2)) {
                throw new H50.C0260v(fY2, "commit");
            }
        }
    }

    public final void c(org.eclipse.jgit.transport.r.a aVar, m60.y yVar, e60.Y y) throws java.io.IOException {
        e60.S<e60.M> sN = aVar.b().n();
        while (true) {
            m60.J jL3 = yVar.l3();
            if (jL3 == null) {
                if (aVar.e()) {
                    java.util.Iterator<V> it = aVar.b().l().iterator();
                    while (it.hasNext()) {
                        m60.J jB2 = yVar.B2((e60.M) it.next());
                        if (!jB2.W0(m60.H.d)) {
                            throw new H50.C0260v(jB2, jB2.V0());
                        }
                    }
                    return;
                }
                return;
            }
            y.update(1);
            if (!jL3.W0(m60.H.d)) {
                if (aVar.e()) {
                    if (!sN.o(jL3)) {
                        throw new H50.C0260v(jL3, jL3.V0());
                    }
                } else if ((jL3 instanceof m60.E) && !aVar.c().l0().d(jL3)) {
                    throw new H50.C0260v(jL3, e60.C0805v.g);
                }
            }
        }
    }

    public final boolean d(org.eclipse.jgit.transport.r.a aVar, m60.y yVar, java.util.Set<e60.M> set, e60.Y y) throws java.io.IOException {
        boolean z = aVar.e() && !aVar.b().l().isEmpty();
        if (aVar.e()) {
            yVar.U2(m60.L.TOPO);
            if (!aVar.b().l().isEmpty()) {
                yVar.V2(m60.L.BOUNDARY, true);
            }
        }
        boolean z2 = false;
        for (org.eclipse.jgit.transport.M0 m0 : aVar.a()) {
            if (m0.p() == org.eclipse.jgit.transport.M0.a.NOT_ATTEMPTED && m0.q() != org.eclipse.jgit.transport.M0.b.DELETE && !set.contains(m0.i())) {
                yVar.i3(yVar.B2(m0.i()));
                y.update(1);
                z2 = true;
            }
        }
        if (!z2) {
            return false;
        }
        java.util.Iterator<e60.M> it = set.iterator();
        while (it.hasNext()) {
            m60.J jB2 = yVar.B2(it.next());
            yVar.k3(jB2);
            y.update(1);
            if (z) {
                m60.J jI2 = yVar.I2(jB2);
                if (jI2 instanceof m60.F) {
                    jI2 = ((m60.F) jI2).z1();
                }
                if (jI2 instanceof m60.N) {
                    yVar.k3(jI2);
                }
            }
        }
        return true;
    }
}
