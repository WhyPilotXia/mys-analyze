package k60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class g {
    public static final byte[] c = e60.C0805v.d("diff --git ");
    public static final byte[] d = e60.C0805v.d("diff --cc ");
    public static final byte[] e = e60.C0805v.d("diff --combined ");
    public static final byte[][] f = {e60.C0805v.d("Binary files "), e60.C0805v.d("Files ")};
    public static final byte[] g = e60.C0805v.d(" differ\n");
    public static final byte[] h = e60.C0805v.d("GIT binary patch\n");
    public static final byte[] i = e60.C0805v.d("-- \n");
    public final java.util.List<k60.d> a = new java.util.ArrayList();
    public final java.util.List<k60.e> b = new java.util.ArrayList(0);

    public static boolean f(byte[] bArr, int i2, byte[][] bArr2) {
        for (byte[] bArr3 : bArr2) {
            if (v60.O.v(bArr, i2, bArr3) >= 0) {
                return true;
            }
        }
        return false;
    }

    public static byte[] o(java.io.InputStream inputStream) throws java.io.IOException {
        try {
            v60.h0.d dVar = new v60.h0.d(Integer.MAX_VALUE);
            try {
                dVar.a(inputStream);
                return dVar.x();
            } finally {
                dVar.close();
            }
        } finally {
        }
    }

    public static int p(byte[] bArr, int i2) {
        int iX = v60.O.x(bArr, i2);
        return v60.O.v(bArr, iX, k60.d.H) >= 0 ? v60.O.x(bArr, iX) : iX;
    }

    public void a(k60.e eVar) {
        this.b.add(eVar);
    }

    public void b(k60.d dVar) {
        this.a.add(dVar);
    }

    public void c(byte[] bArr, int i2, java.lang.String str) {
        a(new k60.e(bArr, i2, k60.e.a.ERROR, str));
    }

    public java.util.List<k60.e> d() {
        return this.b;
    }

    public java.util.List<? extends k60.d> e() {
        return this.a;
    }

    public void g(java.io.InputStream inputStream) throws java.io.IOException {
        byte[] bArrO = o(inputStream);
        h(bArrO, 0, bArrO.length);
    }

    public void h(byte[] bArr, int i2, int i3) {
        while (i2 < i3) {
            i2 = k(bArr, i2, i3);
        }
    }

    public final int i(byte[] bArr, byte[] bArr2, int i2, int i3) {
        k60.C1089b c1089b = new k60.C1089b(bArr2, i2);
        int iQ = c1089b.Q(bArr.length + i2, i3);
        if (iQ < 0) {
            return p(bArr2, i2);
        }
        int iM = m(c1089b, c1089b.R(iQ, i3), i3);
        c1089b.p = iM;
        b(c1089b);
        return iM;
    }

    public final int j(byte[] bArr, int i2, int i3) {
        k60.d dVar = new k60.d(bArr, i2);
        int iQ = dVar.Q(c.length + i2, i3);
        if (iQ < 0) {
            return p(bArr, i2);
        }
        int iM = m(dVar, dVar.R(iQ, i3), i3);
        dVar.p = iM;
        b(dVar);
        return iM;
    }

    public final int k(byte[] bArr, int i2, int i3) {
        while (i2 < i3) {
            if (k60.d.M(bArr, i2, i3) >= 1) {
                c(bArr, i2, P50.a.d().b5);
                i2 = v60.O.x(bArr, i2);
            } else {
                if (v60.O.v(bArr, i2, c) >= 0) {
                    return j(bArr, i2, i3);
                }
                byte[] bArr2 = d;
                if (v60.O.v(bArr, i2, bArr2) >= 0) {
                    return i(bArr2, bArr, i2, i3);
                }
                byte[] bArr3 = e;
                if (v60.O.v(bArr, i2, bArr3) >= 0) {
                    return i(bArr3, bArr, i2, i3);
                }
                int iX = v60.O.x(bArr, i2);
                if (iX >= i3) {
                    return i3;
                }
                if (iX - i2 >= 6 && v60.O.v(bArr, i2, k60.d.H) >= 0 && v60.O.v(bArr, iX, k60.d.I) >= 0) {
                    int iX2 = v60.O.x(bArr, iX);
                    if (iX2 >= i3) {
                        return i3;
                    }
                    if (k60.d.M(bArr, iX2, i3) == 1) {
                        return n(bArr, i2, i3);
                    }
                }
                i2 = iX;
            }
        }
        return i2;
    }

    public final int l(k60.d dVar, int i2, int i3) {
        k60.C1088a c1088a = new k60.C1088a(dVar, i2);
        int iG = c1088a.g(i2, i3);
        if (iG < 0) {
            c(dVar.n, i2, P50.a.d().s7);
            return i2;
        }
        c1088a.c = iG;
        dVar.s = c1088a;
        k60.C1088a c1088a2 = new k60.C1088a(dVar, iG);
        int iG2 = c1088a2.g(iG, i3);
        if (iG2 < 0) {
            return iG;
        }
        c1088a2.c = iG2;
        dVar.t = c1088a2;
        return iG2;
    }

    public final int m(k60.d dVar, int i2, int i3) {
        int iX;
        byte b;
        byte[] bArr = dVar.n;
        while (i2 < i3 && v60.O.v(bArr, i2, c) < 0 && v60.O.v(bArr, i2, d) < 0 && v60.O.v(bArr, i2, e) < 0 && v60.O.v(bArr, i2, k60.d.H) < 0 && v60.O.v(bArr, i2, k60.d.I) < 0) {
            if (k60.d.M(bArr, i2, i3) == dVar.E()) {
                k60.f fVarN = dVar.N(i2);
                fVarN.m();
                iX = fVarN.l(this, i3);
                fVarN.c = iX;
                dVar.x(fVarN);
                if (iX < i3 && (b = bArr[iX]) != 10 && b != 64 && b != 100 && v60.O.v(bArr, iX, i) < 0) {
                    q(bArr, iX, P50.a.d().Ic);
                }
            } else {
                iX = v60.O.x(bArr, i2);
                if (dVar.D().isEmpty() && v60.O.v(bArr, i2, h) >= 0) {
                    dVar.q = k60.d.a.GIT_BINARY;
                    return l(dVar, iX, i3);
                }
                if (dVar.D().isEmpty()) {
                    byte[] bArr2 = g;
                    if (bArr2.length < iX - i2 && v60.O.v(bArr, iX - bArr2.length, bArr2) >= 0 && f(bArr, i2, f)) {
                        dVar.q = k60.d.a.BINARY;
                        return iX;
                    }
                } else {
                    continue;
                }
            }
            i2 = iX;
        }
        if (dVar.D().isEmpty() && dVar.F() == k60.d.a.UNIFIED && !dVar.L()) {
            dVar.q = k60.d.a.BINARY;
        }
        return i2;
    }

    public final int n(byte[] bArr, int i2, int i3) {
        k60.d dVar = new k60.d(bArr, i2);
        int iM = m(dVar, dVar.X(i2, i3), i3);
        dVar.p = iM;
        b(dVar);
        return iM;
    }

    public void q(byte[] bArr, int i2, java.lang.String str) {
        a(new k60.e(bArr, i2, k60.e.a.WARNING, str));
    }
}
