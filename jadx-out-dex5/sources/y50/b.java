package Y50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class b {
    public final e60.InterfaceC0783b0 a;
    public final e60.InterfaceC0783b0 b;
    public final org.eclipse.jgit.transport.M0 c;
    public org.eclipse.jgit.transport.M0.a d;

    public b(@A50.b e60.InterfaceC0783b0 interfaceC0783b0, @A50.b e60.InterfaceC0783b0 interfaceC0783b02) {
        this.a = interfaceC0783b0;
        this.b = interfaceC0783b02;
        this.c = null;
        this.d = org.eclipse.jgit.transport.M0.a.NOT_ATTEMPTED;
        if (interfaceC0783b0 == null && interfaceC0783b02 == null) {
            throw new java.lang.IllegalArgumentException();
        }
        if (interfaceC0783b02 != null && !interfaceC0783b02.e() && !interfaceC0783b02.i()) {
            throw new java.lang.IllegalArgumentException();
        }
        if (interfaceC0783b0 != null && interfaceC0783b02 != null && !interfaceC0783b0.getName().equals(interfaceC0783b02.getName())) {
            throw new java.lang.IllegalArgumentException();
        }
    }

    public static void a(java.lang.Iterable<Y50.b> iterable, @A50.b java.lang.String str) {
        if (str == null || str.isEmpty()) {
            str = P50.a.d().Rb;
        }
        for (Y50.b bVar : iterable) {
            if (bVar.i() == org.eclipse.jgit.transport.M0.a.NOT_ATTEMPTED) {
                bVar.k(org.eclipse.jgit.transport.M0.a.REJECTED_OTHER_REASON, str);
                str = P50.a.d().Rb;
            }
        }
    }

    public static void b(java.lang.StringBuilder sb, e60.InterfaceC0783b0 interfaceC0783b0, java.lang.String str) {
        if (interfaceC0783b0 == null) {
            sb.append(str);
            return;
        }
        if (interfaceC0783b0.i()) {
            sb.append(interfaceC0783b0.getTarget().getName());
            return;
        }
        e60.M mA = interfaceC0783b0.a();
        if (mA != null) {
            sb.append(mA.Q());
        }
    }

    public static boolean c(@A50.b G50.j jVar, @A50.b e60.InterfaceC0783b0 interfaceC0783b0) {
        if (jVar == null) {
            return interfaceC0783b0 == null;
        }
        if (interfaceC0783b0 == null) {
            return false;
        }
        if (interfaceC0783b0.i()) {
            return jVar.q() == 40960 && jVar.o().w(l(interfaceC0783b0.getTarget().getName()));
        }
        return jVar.q() == 57344 && jVar.o().w(interfaceC0783b0.a());
    }

    public static e60.M l(java.lang.String str) {
        return new e60.T.b().d(3, e60.C0805v.b(str));
    }

    public static e60.InterfaceC0783b0 m(m60.O o, e60.M m, @A50.b java.lang.String str, java.lang.String str2, boolean z) throws java.io.IOException {
        if (str != null) {
            return new e60.w0(str2, new e60.O.c(e60.InterfaceC0783b0.a.NETWORK, str, m));
        }
        if (e60.M.P0().w(m)) {
            return null;
        }
        try {
            m60.J jB2 = o.B2(m);
            if (!(jB2 instanceof m60.M)) {
                return new e60.O.a(e60.InterfaceC0783b0.a.NETWORK, str2, m);
            }
            return new e60.O.b(e60.InterfaceC0783b0.a.NETWORK, str2, m, o.I2(jB2).e());
        } catch (H50.C0260v e) {
            if (z) {
                throw e;
            }
            return new e60.O.c(e60.InterfaceC0783b0.a.NETWORK, str2, m);
        }
    }

    public boolean d(@A50.b G50.j jVar) {
        if (jVar != null && jVar.q() == 0) {
            jVar = null;
        }
        return c(jVar, this.a) || c(jVar, this.b);
    }

    @A50.b
    public java.lang.String e() {
        org.eclipse.jgit.transport.M0 m0 = this.c;
        if (m0 != null) {
            return m0.h();
        }
        return null;
    }

    @A50.b
    public e60.InterfaceC0783b0 f() {
        return this.b;
    }

    @A50.b
    public e60.InterfaceC0783b0 g() {
        return this.a;
    }

    public java.lang.String h() {
        org.eclipse.jgit.transport.M0 m0 = this.c;
        if (m0 != null) {
            return m0.o();
        }
        e60.InterfaceC0783b0 interfaceC0783b0 = this.b;
        return interfaceC0783b0 != null ? interfaceC0783b0.getName() : this.a.getName();
    }

    public org.eclipse.jgit.transport.M0.a i() {
        org.eclipse.jgit.transport.M0 m0 = this.c;
        return m0 != null ? m0.p() : this.d;
    }

    public void j(org.eclipse.jgit.transport.M0.a aVar) {
        k(aVar, null);
    }

    public void k(org.eclipse.jgit.transport.M0.a aVar, @A50.b java.lang.String str) {
        org.eclipse.jgit.transport.M0 m0 = this.c;
        if (m0 != null) {
            m0.E(aVar, str);
        } else {
            this.d = aVar;
        }
    }

    public java.lang.String toString() {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        b(sb, this.a, "CREATE");
        sb.append(' ');
        b(sb, this.b, V30.b.h);
        sb.append(' ');
        sb.append(h());
        sb.append(' ');
        sb.append(i());
        if (e() != null) {
            sb.append(' ');
            sb.append(e());
        }
        return sb.toString();
    }

    public b(m60.O o, org.eclipse.jgit.transport.M0 m0) throws java.io.IOException {
        this.a = m(o, m0.k(), m0.l(), m0.o(), false);
        this.b = m(o, m0.i(), m0.j(), m0.o(), true);
        this.c = m0;
    }
}
