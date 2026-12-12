package m60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class F extends m60.J {
    public static final int s = 500;
    public static final m60.F[] t = new m60.F[0];
    public m60.N n;
    public m60.F[] o;
    public int p;
    public int q;
    public byte[] r;

    public F(e60.AbstractC0782b abstractC0782b) {
        super(abstractC0782b);
    }

    public static boolean B1(byte[] bArr, int i, int i2) {
        while (i < i2) {
            int i3 = i + 1;
            if (bArr[i] == 10) {
                return true;
            }
            i = i3;
        }
        return false;
    }

    public static m60.F C1(m60.O o, byte[] bArr) throws java.io.IOException {
        try {
            e60.T.b bVar = new e60.T.b();
            try {
                m60.F fB2 = o.b2(bVar.d(1, bArr));
                fB2.E1(o, bArr);
                fB2.r = bArr;
                return fB2;
            } finally {
                bVar.close();
            }
        } finally {
        }
    }

    public static m60.F D1(byte[] bArr) {
        try {
            return C1(new m60.O((e60.V) null), bArr);
        } catch (java.io.IOException e) {
            throw new java.lang.RuntimeException(e);
        }
    }

    public static void G1(m60.C1157p c1157p, int i) {
        while (true) {
            m60.F fA = c1157p.a();
            if (fA == null) {
                return;
            }
            for (m60.F f : fA.o) {
                g1(c1157p, i, f);
            }
        }
    }

    public static void e1(m60.F f, int i) {
        m60.C1157p c1157pF1 = f1(f, i, 0);
        if (c1157pF1 != null) {
            G1(c1157pF1, i);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0046, code lost:
    
        return null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static m60.C1157p f1(m60.F f, int i, int i2) {
        while (true) {
            m60.F[] fArr = f.o;
            if (fArr == null || fArr.length == 0) {
                break;
            }
            if (fArr.length != 1) {
                if (i2 == 500) {
                    return i1(f);
                }
                for (int i3 = 1; i3 < fArr.length; i3++) {
                    m60.F f2 = fArr[i3];
                    int i4 = f2.l;
                    if ((i4 & i) != i) {
                        f2.l = i4 | i;
                        m60.C1157p c1157pF1 = f1(f2, i, i2 + 1);
                        if (c1157pF1 != null) {
                            return h1(c1157pF1, i, fArr, i3 + 1);
                        }
                    }
                }
            }
            f = fArr[0];
            int i5 = f.l;
            if ((i5 & i) == i) {
                return null;
            }
            f.l = i5 | i;
        }
    }

    public static void g1(m60.C1157p c1157p, int i, m60.F f) {
        int i2 = f.l;
        if ((i2 & i) != i) {
            f.l = i | i2;
            if (f.o != null) {
                c1157p.d(f);
            }
        }
    }

    public static m60.C1157p h1(m60.C1157p c1157p, int i, m60.F[] fArr, int i2) {
        g1(c1157p, i, fArr[0]);
        while (i2 < fArr.length) {
            g1(c1157p, i, fArr[i2]);
            i2++;
        }
        return c1157p;
    }

    public static m60.C1157p i1(m60.F f) {
        m60.C1157p c1157p = new m60.C1157p();
        c1157p.d(f);
        return c1157p;
    }

    public final java.nio.charset.Charset A1() {
        try {
            return n1();
        } catch (java.nio.charset.IllegalCharsetNameException | java.nio.charset.UnsupportedCharsetException unused) {
            return java.nio.charset.StandardCharsets.UTF_8;
        }
    }

    public void E1(m60.O o, byte[] bArr) throws java.io.IOException {
        int i;
        if (!o.r) {
            o.B1(this);
        }
        e60.I i2 = o.c;
        i2.L0(bArr, 5);
        this.n = o.k2(i2);
        int i3 = 46;
        if (this.o == null) {
            m60.F[] fArr = new m60.F[1];
            int i4 = 0;
            while (bArr[i3] == 112) {
                i2.L0(bArr, i3 + 7);
                m60.F fB2 = o.b2(i2);
                if (i4 == 0) {
                    i = i4 + 1;
                    fArr[i4] = fB2;
                } else if (i4 != 1) {
                    if (fArr.length <= i4) {
                        m60.F[] fArr2 = new m60.F[fArr.length + 32];
                        java.lang.System.arraycopy(fArr, 0, fArr2, 0, i4);
                        fArr = fArr2;
                    }
                    i = i4 + 1;
                    fArr[i4] = fB2;
                } else {
                    i4 = 2;
                    fArr = new m60.F[]{fArr[0], fB2};
                    i3 += 48;
                }
                i4 = i;
                i3 += 48;
            }
            if (i4 != fArr.length) {
                m60.F[] fArr3 = new m60.F[i4];
                java.lang.System.arraycopy(fArr, 0, fArr3, 0, i4);
                fArr = fArr3;
            }
            this.o = fArr;
        }
        int iD = v60.O.d(bArr, i3);
        if (iD > 0) {
            this.p = v60.O.z(bArr, v60.O.y(bArr, iD, '>'), null);
        }
        if (o.O1()) {
            this.r = bArr;
        }
        this.l |= 1;
    }

    public void F1() {
        this.q = 0;
    }

    @Override // m60.J
    public final int V0() {
        return 1;
    }

    @Override // m60.J
    public void Z0(m60.O o) throws H50.C0257s, java.io.IOException {
        if (this.r == null) {
            byte[] bArrU0 = o.U0(this);
            this.r = bArrU0;
            if ((this.l & 1) == 0) {
                E1(o, bArrU0);
            }
        }
    }

    @Override // m60.J
    public void a1(m60.O o) throws java.io.IOException {
        E1(o, o.U0(this));
    }

    public void d1(m60.H h) {
        int i = h.c & this.l;
        if (i != 0) {
            e1(this, i);
        }
    }

    public final void j1() {
        this.r = null;
    }

    public final e60.X k1() {
        byte[] bArr = this.r;
        int iA = v60.O.a(bArr, 0);
        if (iA < 0) {
            return null;
        }
        return v60.O.I(bArr, iA);
    }

    public final int l1() {
        return this.p;
    }

    public final e60.X m1() {
        byte[] bArr = this.r;
        int iD = v60.O.d(bArr, 0);
        if (iD < 0) {
            return null;
        }
        return v60.O.I(bArr, iD);
    }

    public final java.nio.charset.Charset n1() {
        return v60.O.A(this.r);
    }

    @A50.b
    public final java.lang.String o1() {
        return v60.O.B(this.r);
    }

    public final java.util.List<m60.C1160t> p1() {
        byte[] bArr = this.r;
        int length = bArr.length;
        do {
            length--;
        } while (bArr[length] == 10);
        int iC = v60.O.c(bArr, 0);
        java.util.ArrayList arrayList = new java.util.ArrayList(4);
        java.nio.charset.Charset charsetA1 = A1();
        while (true) {
            int iN = v60.O.N(bArr, length);
            if (iN <= iC) {
                break;
            }
            int i = iN + 2;
            if (bArr[i] == 10) {
                break;
            }
            int iL = v60.O.l(bArr, i);
            if (iL >= 0) {
                int i2 = iL + 1;
                while (i2 < bArr.length && bArr[i2] == 32) {
                    i2++;
                }
                int iX = v60.O.x(bArr, i2);
                if (bArr[iX - 1] == 10) {
                    iX--;
                }
                arrayList.add(new m60.C1160t(bArr, charsetA1, i, iL, i2, iX));
            }
            length = iN;
        }
        java.util.Collections.reverse(arrayList);
        return arrayList;
    }

    public final java.util.List<java.lang.String> q1(java.lang.String str) {
        return r1(new m60.C1159s(str));
    }

    public final java.util.List<java.lang.String> r1(m60.C1159s c1159s) {
        java.util.List<m60.C1160t> listP1 = p1();
        if (listP1.isEmpty()) {
            return java.util.Collections.emptyList();
        }
        java.util.ArrayList arrayList = new java.util.ArrayList(listP1.size());
        for (m60.C1160t c1160t : listP1) {
            if (c1160t.d(c1159s)) {
                arrayList.add(c1160t.c());
            }
        }
        return arrayList;
    }

    public final java.lang.String s1() {
        byte[] bArr = this.r;
        int iC = v60.O.c(bArr, 0);
        return iC < 0 ? "" : v60.O.g(A1(), bArr, iC, bArr.length);
    }

    public final m60.F t1(int i) {
        return this.o[i];
    }

    @Override // m60.J, e60.AbstractC0782b
    public java.lang.String toString() {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append(e60.C0805v.g(V0()));
        sb.append(' ');
        sb.append(Q());
        sb.append(' ');
        sb.append(this.p);
        sb.append(' ');
        T0(sb);
        return sb.toString();
    }

    public final int u1() {
        return this.o.length;
    }

    public final m60.F[] v1() {
        return this.o;
    }

    public final byte[] w1() {
        return this.r;
    }

    public final byte[] x1() {
        byte[] bArr = this.r;
        int iQ = v60.O.q(new byte[]{103, 112, 103, 115, X50.r.i, 103}, bArr, 0);
        if (iQ < 0) {
            return null;
        }
        return java.util.Arrays.copyOfRange(bArr, iQ, v60.O.p(bArr, iQ));
    }

    public final java.lang.String y1() {
        byte[] bArr = this.r;
        int iC = v60.O.c(bArr, 0);
        if (iC < 0) {
            return "";
        }
        int iM = v60.O.m(bArr, iC);
        java.lang.String strG = v60.O.g(A1(), bArr, iC, iM);
        return B1(bArr, iC, iM) ? v60.e0.h(strG) : strG;
    }

    public final m60.N z1() {
        return this.n;
    }
}
