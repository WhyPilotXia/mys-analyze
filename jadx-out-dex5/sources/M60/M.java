package m60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class M extends m60.J {
    public m60.J n;
    public byte[] o;
    public java.lang.String p;

    public M(e60.AbstractC0782b abstractC0782b) {
        super(abstractC0782b);
    }

    private java.nio.charset.Charset j1() {
        try {
            return v60.O.A(this.o);
        } catch (java.nio.charset.IllegalCharsetNameException | java.nio.charset.UnsupportedCharsetException unused) {
            return java.nio.charset.StandardCharsets.UTF_8;
        }
    }

    public static m60.M k1(m60.O o, byte[] bArr) throws H50.C0247h {
        try {
            e60.T.b bVar = new e60.T.b();
            try {
                m60.M mI2 = o.i2(bVar.d(4, bArr));
                mI2.m1(o, bArr);
                mI2.o = bArr;
                return mI2;
            } finally {
                bVar.close();
            }
        } finally {
        }
    }

    public static m60.M l1(byte[] bArr) throws H50.C0247h {
        return k1(new m60.O((e60.V) null), bArr);
    }

    @Override // m60.J
    public final int V0() {
        return 4;
    }

    @Override // m60.J
    public void Z0(m60.O o) throws H50.C0257s, java.io.IOException {
        if (this.o == null) {
            byte[] bArrU0 = o.U0(this);
            this.o = bArrU0;
            if ((this.l & 1) == 0) {
                m1(o, bArrU0);
            }
        }
    }

    @Override // m60.J
    public void a1(m60.O o) throws java.io.IOException {
        m1(o, o.U0(this));
    }

    public final void d1() {
        this.o = null;
    }

    public final java.lang.String e1() {
        byte[] bArr = this.o;
        int iP = v60.O.P(bArr, 0);
        return iP < 0 ? "" : v60.O.g(j1(), bArr, iP, bArr.length);
    }

    public final m60.J f1() {
        return this.n;
    }

    public final java.lang.String g1() {
        byte[] bArr = this.o;
        int iP = v60.O.P(bArr, 0);
        if (iP < 0) {
            return "";
        }
        int iM = v60.O.m(bArr, iP);
        java.lang.String strG = v60.O.g(j1(), bArr, iP, iM);
        return m60.F.B1(bArr, iP, iM) ? v60.e0.h(strG) : strG;
    }

    public final java.lang.String h1() {
        return this.p;
    }

    public final e60.X i1() {
        byte[] bArr = this.o;
        int iQ = v60.O.Q(bArr, 0);
        if (iQ < 0) {
            return null;
        }
        return v60.O.I(bArr, iQ);
    }

    public void m1(m60.O o, byte[] bArr) throws H50.C0247h {
        v60.H h = new v60.H();
        h.a = 53;
        int iA = e60.C0805v.a(this, bArr, (byte) 10, h);
        o.c.L0(bArr, 7);
        this.n = o.Q1(o.c, iA);
        int i = h.a + 4;
        h.a = i;
        this.p = v60.O.g(java.nio.charset.StandardCharsets.UTF_8, bArr, i, v60.O.x(bArr, i) - 1);
        if (o.O1()) {
            this.o = bArr;
        }
        this.l |= 1;
    }
}
