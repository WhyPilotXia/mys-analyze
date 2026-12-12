package G50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class f extends G50.a {
    public boolean d;

    public f(G50.d dVar, int i) {
        super(dVar, i);
    }

    public static java.lang.IllegalStateException m(G50.j jVar, java.lang.String str) {
        return new java.lang.IllegalStateException(java.lang.String.format("%s: %d %s", str, java.lang.Integer.valueOf(jVar.s()), jVar.p()));
    }

    public static t60.C1596b o(byte[] bArr, e60.V v, e60.AbstractC0782b abstractC0782b) throws java.io.IOException {
        return new t60.C1596b(bArr, v, abstractC0782b);
    }

    public static t60.C1596b p(t60.C1596b c1596b, e60.V v) throws java.io.IOException {
        t60.C1596b c1596bD = c1596b.d(v);
        return c1596bD.g() ? c1596bD.S() : c1596bD;
    }

    public static boolean q(t60.C1596b c1596b) {
        return (c1596b.r() & 61440) == 16384;
    }

    public static G50.j t(int i, t60.C1596b c1596b) {
        byte[] bArrN = c1596b.n();
        int iP = c1596b.p();
        byte[] bArr = new byte[iP];
        java.lang.System.arraycopy(bArrN, 0, bArr, 0, iP);
        G50.j jVar = new G50.j(bArr, i);
        jVar.H(c1596b.r());
        jVar.O(c1596b.x(), c1596b.z());
        return jVar;
    }

    @Override // G50.a
    public /* bridge */ /* synthetic */ boolean b() throws java.io.IOException {
        return super.b();
    }

    @Override // G50.a
    public void e() {
        if (!this.d) {
            s();
        }
        i();
    }

    @Override // G50.a
    public /* bridge */ /* synthetic */ G50.d f() {
        return super.f();
    }

    public void k(G50.j jVar) {
        if (jVar.q() == 0) {
            throw new java.lang.IllegalArgumentException(java.text.MessageFormat.format(P50.a.d().K4, jVar.p()));
        }
        n(jVar);
        c(jVar);
    }

    public void l(byte[] bArr, int i, e60.V v, e60.AbstractC0782b abstractC0782b) throws java.io.IOException {
        t60.C1596b c1596bO = o(bArr, v, abstractC0782b);
        while (true) {
            if (!c1596bO.g()) {
                if (!q(c1596bO)) {
                    G50.j jVarT = t(i, c1596bO);
                    n(jVarT);
                    c(jVarT);
                    c1596bO = c1596bO.S();
                    break;
                }
                c1596bO = p(c1596bO, v);
            } else {
                break;
            }
        }
        while (!c1596bO.g()) {
            if (q(c1596bO)) {
                c1596bO = p(c1596bO, v);
            } else {
                c(t(i, c1596bO));
                c1596bO = c1596bO.S();
            }
        }
    }

    public final void n(G50.j jVar) {
        int i;
        if (!this.d || (i = this.c) <= 0) {
            return;
        }
        G50.j jVar2 = this.b[i - 1];
        int iE = G50.d.e(jVar2, jVar);
        if (iE > 0) {
            this.d = false;
            return;
        }
        if (iE == 0) {
            int iS = jVar2.s();
            int iS2 = jVar.s();
            if (iS == iS2) {
                throw m(jVar, P50.a.d().B3);
            }
            if (iS == 0 || iS2 == 0) {
                throw m(jVar, P50.a.d().x7);
            }
            if (iS > iS2) {
                this.d = false;
            }
        }
    }

    public void r(int i, int i2) {
        n(this.a.p(i));
        d(i, i2);
    }

    public final void s() {
        java.util.Arrays.sort(this.b, 0, this.c, G50.d.p);
        for (int i = 1; i < this.c; i++) {
            G50.j[] jVarArr = this.b;
            G50.j jVar = jVarArr[i - 1];
            G50.j jVar2 = jVarArr[i];
            if (G50.d.e(jVar, jVar2) == 0) {
                int iS = jVar.s();
                int iS2 = jVar2.s();
                if (iS == iS2) {
                    throw m(jVar2, P50.a.d().B3);
                }
                if (iS == 0 || iS2 == 0) {
                    throw m(jVar2, P50.a.d().x7);
                }
            }
        }
        this.d = true;
    }
}
