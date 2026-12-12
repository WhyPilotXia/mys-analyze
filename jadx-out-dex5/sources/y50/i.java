package Y50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class i {
    public static final int a = 10240;
    public static final byte[] b = e60.C0805v.b(e60.C0805v.G);
    public static final byte[] c = e60.C0805v.b("refs/..");

    public static class a {
        public final e60.M a;
        public final v60.V<e60.InterfaceC0783b0> b;
        public final v60.V<e60.InterfaceC0783b0> c;

        public a(e60.M m, v60.V<e60.InterfaceC0783b0> v, v60.V<e60.InterfaceC0783b0> v2) {
            this.a = m;
            this.b = v;
            this.c = v2;
        }
    }

    public static t60.C1596b a(e60.V v, e60.AbstractC0782b abstractC0782b, java.lang.String str) throws java.io.IOException {
        m60.N nI = i(v, abstractC0782b);
        if (str.isEmpty()) {
            return new t60.C1596b(b, v, nI);
        }
        t60.C1601g c1601gE = t60.C1601g.e(v, Y50.c.p(v60.J.e(str)), nI);
        if (c1601gE == null || !c1601gE.e1()) {
            return null;
        }
        return new t60.C1596b(e60.C0805v.b(str), v, c1601gE.V(0));
    }

    public static boolean b(t60.AbstractC1595a abstractC1595a) {
        int iP = abstractC1595a.p();
        byte[] bArrN = abstractC1595a.n();
        return iP > 2 && bArrN[iP + (-2)] == 32 && bArrN[iP - 1] == 94;
    }

    public static void c(v60.V.b<e60.InterfaceC0783b0> bVar, t60.C1596b c1596b) {
        java.lang.String strD = d(c1596b, true);
        for (int iH = bVar.h() - 1; iH >= 0; iH--) {
            e60.InterfaceC0783b0 interfaceC0783b0E = bVar.e(iH);
            int iCompareTo = interfaceC0783b0E.getName().compareTo(strD);
            if (iCompareTo == 0) {
                bVar.g(iH, new e60.O.b(e60.InterfaceC0783b0.a.PACKED, interfaceC0783b0E.getName(), interfaceC0783b0E.a(), c1596b.l()));
                return;
            } else {
                if (iCompareTo < 0) {
                    return;
                }
            }
        }
    }

    public static java.lang.String d(t60.C1596b c1596b, boolean z) {
        byte[] bArrN = c1596b.n();
        int iP = c1596b.p();
        if (z) {
            iP -= 2;
        }
        return v60.O.i(bArrN, v60.O.v(bArrN, 0, c) > 0 ? 7 : 0, iP);
    }

    public static e60.InterfaceC0783b0 e(e60.InterfaceC0783b0 interfaceC0783b0, int i, v60.V<e60.InterfaceC0783b0> v) throws java.io.IOException {
        if (!interfaceC0783b0.i()) {
            return interfaceC0783b0;
        }
        if (5 <= i) {
            return null;
        }
        e60.InterfaceC0783b0 interfaceC0783b0Q = v.q(interfaceC0783b0.getTarget().getName());
        if (interfaceC0783b0Q == null) {
            return interfaceC0783b0;
        }
        e60.InterfaceC0783b0 interfaceC0783b0E = e(interfaceC0783b0Q, i + 1, v);
        if (interfaceC0783b0E == null) {
            return null;
        }
        return new e60.w0(interfaceC0783b0.getName(), interfaceC0783b0E);
    }

    public static void f(e60.V v, e60.AbstractC0782b abstractC0782b, java.lang.String str, boolean z, v60.V.b<e60.InterfaceC0783b0> bVar, v60.V.b<e60.InterfaceC0783b0> bVar2) throws java.io.IOException {
        t60.C1596b c1596bA = a(v, abstractC0782b, str);
        if (c1596bA == null) {
            return;
        }
        while (!c1596bA.g()) {
            int iR = c1596bA.r();
            if (iR == 16384) {
                c1596bA = z ? c1596bA.d(v) : c1596bA.S();
            } else {
                if (!b(c1596bA)) {
                    e60.InterfaceC0783b0 interfaceC0783b0H = h(v, iR, c1596bA);
                    if (interfaceC0783b0H != null) {
                        bVar.a(interfaceC0783b0H);
                        if (interfaceC0783b0H.i()) {
                            bVar2.a(interfaceC0783b0H);
                        }
                    }
                } else if (iR == 57344) {
                    c(bVar, c1596bA);
                }
                c1596bA = c1596bA.S();
            }
        }
    }

    public static Y50.i.a g(e60.n0 n0Var, @A50.b e60.InterfaceC0783b0 interfaceC0783b0, java.lang.String str, boolean z) throws java.io.IOException {
        e60.M mP0;
        v60.V.b bVar = new v60.V.b();
        v60.V.b bVar2 = new v60.V.b();
        if (interfaceC0783b0 == null || interfaceC0783b0.a() == null) {
            mP0 = e60.M.P0();
        } else {
            try {
                e60.V vM1 = n0Var.m1();
                try {
                    mP0 = interfaceC0783b0.a();
                    f(vM1, mP0, str, z, bVar, bVar2);
                    if (vM1 != null) {
                        vM1.close();
                    }
                } finally {
                }
            } finally {
            }
        }
        v60.V vJ = bVar.j();
        int i = 0;
        while (i < bVar2.h()) {
            e60.InterfaceC0783b0 interfaceC0783b0E = bVar2.e(i);
            e60.InterfaceC0783b0 interfaceC0783b0E2 = e(interfaceC0783b0E, 0, vJ);
            if (interfaceC0783b0E2 != null) {
                bVar2.g(i, interfaceC0783b0E2);
                i++;
            } else {
                bVar2.f(i);
                int iN = vJ.n(interfaceC0783b0E.getName());
                if (iN >= 0) {
                    vJ = vJ.w(iN);
                }
            }
        }
        return new Y50.i.a(mP0, vJ, bVar2.j());
    }

    public static e60.InterfaceC0783b0 h(e60.V v, int i, t60.C1596b c1596b) throws java.io.IOException {
        if (i == 57344) {
            return new e60.O.a(e60.InterfaceC0783b0.a.PACKED, d(c1596b, false), c1596b.l());
        }
        if (i != 40960) {
            return null;
        }
        return new e60.w0(d(c1596b, false), new e60.O.c(e60.InterfaceC0783b0.a.NEW, v60.O.h(v.X(c1596b.l(), 3).f(10240)), null));
    }

    public static m60.N i(e60.V v, e60.AbstractC0782b abstractC0782b) throws java.io.IOException {
        try {
            m60.O o = new m60.O(v);
            try {
                return o.H2(abstractC0782b);
            } finally {
                o.close();
            }
        } finally {
        }
    }
}
