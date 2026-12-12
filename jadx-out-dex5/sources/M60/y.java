package m60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class y extends m60.O {
    public static final int L = 20;
    public static final int M = 12;
    public static final int N = 4;
    public static final int O = 10;
    public static final int P = 8;
    public static final int Q = 14;
    public static final int R = 8;
    public static final m60.y.c S = new m60.y.a();
    public static final /* synthetic */ boolean T = false;
    public java.util.List<m60.J> C;
    public m60.C1149h D;
    public n60.h E;
    public m60.y.b F;
    public m60.y.b G;
    public byte[] H;
    public int I;
    public boolean J;
    public m60.y.c K;

    public class a implements m60.y.c {
        @Override // m60.y.c
        public boolean a(m60.J j) {
            return (j.l & 2) == 0;
        }

        @Override // m60.y.c
        public void b(m60.J j) {
            j.l |= 2;
        }
    }

    public static class b {
        public m60.y.b a;
        public m60.J b;
        public byte[] c;
        public int d;
        public int e;
        public int f;
        public int g;
        public int h;

        public b() {
        }

        public /* synthetic */ b(m60.y.b bVar) {
            this();
        }
    }

    public interface c {
        boolean a(m60.J j);

        void b(m60.J j);
    }

    public y(e60.n0 n0Var) {
        this(n0Var.m1());
    }

    public static int a3(byte[] bArr, int i) {
        while (bArr[i + 1] != 0) {
            if (bArr[i + 2] == 0) {
                return i + 3;
            }
            if (bArr[i + 3] == 0) {
                return i + 4;
            }
            if (bArr[i + 4] == 0) {
                return i + 5;
            }
            if (bArr[i + 5] == 0) {
                return i + 6;
            }
            if (bArr[i + 6] == 0) {
                return i + 7;
            }
            if (bArr[i + 7] == 0) {
                return i + 8;
            }
            if (bArr[i + 8] == 0) {
                return i + 9;
            }
            if (bArr[i + 9] == 0) {
                return i + 10;
            }
            if (bArr[i + 10] == 0) {
                return i + 11;
            }
            if (bArr[i + 11] == 0) {
                return i + 12;
            }
            if (bArr[i + 12] == 0) {
                return i + 13;
            }
            if (bArr[i + 13] == 0) {
                return i + 14;
            }
            if (bArr[i + 14] == 0) {
                return i + 15;
            }
            if (bArr[i + 15] == 0) {
                return i + 16;
            }
            int i2 = i + 16;
            if (bArr[i2] == 0) {
                return i + 17;
            }
            i = i2;
        }
        return i + 2;
    }

    public static int m3(byte[] bArr, int i, int i2, m60.y.b bVar) {
        int i3;
        int i4 = bArr[i] - 48;
        while (true) {
            i3 = i + 1;
            byte b2 = bArr[i3];
            if (32 == b2) {
                break;
            }
            i4 = (i4 << 3) + (b2 - 48);
            i3 = i + 2;
            byte b3 = bArr[i3];
            if (32 == b3) {
                break;
            }
            i4 = (i4 << 3) + (b3 - 48);
            i3 = i + 3;
            byte b4 = bArr[i3];
            if (32 == b4) {
                break;
            }
            i4 = (i4 << 3) + (b4 - 48);
            i3 = i + 4;
            byte b5 = bArr[i3];
            if (32 == b5) {
                break;
            }
            i4 = (i4 << 3) + (b5 - 48);
            i3 = i + 5;
            byte b6 = bArr[i3];
            if (32 == b6) {
                break;
            }
            i4 = (i4 << 3) + (b6 - 48);
            i3 = i + 6;
            byte b7 = bArr[i3];
            if (32 == b7) {
                break;
            }
            i4 = (i4 << 3) + (b7 - 48);
            i += 7;
            byte b8 = bArr[i];
            if (32 == b8) {
                i3 = i;
                break;
            }
            i4 = (i4 << 3) + (b8 - 48);
        }
        bVar.d = i2;
        bVar.e = i3 + 1;
        bVar.f = i2 - 21;
        return i4;
    }

    @Override // m60.O
    public void K2(int i) {
        super.K2(i);
        java.util.Iterator<m60.J> it = this.C.iterator();
        while (it.hasNext()) {
            it.next().l &= -9;
        }
        this.C = new java.util.ArrayList();
        this.D = new m60.C1149h();
        this.G = null;
        this.F = null;
    }

    @Override // m60.O
    public void U2(m60.L l) {
        super.U2(l);
        this.J = w1(m60.L.BOUNDARY);
    }

    @Override // m60.O
    public void V2(m60.L l, boolean z) {
        super.V2(l, z);
        this.J = w1(m60.L.BOUNDARY);
    }

    public final void X2(m60.J j) {
        int i = j.l;
        if ((i & 8) == 0) {
            j.l = i | 8;
            this.C.add(j);
            this.D.a(j);
        }
    }

    public void Y2() throws java.io.IOException {
        while (y2() != null) {
        }
        while (true) {
            m60.J jL3 = l3();
            if (jL3 == null) {
                return;
            }
            if ((jL3 instanceof m60.E) && !this.a.B(jL3)) {
                throw new H50.C0260v(jL3, 3);
            }
        }
    }

    public m60.x Z2() throws java.io.IOException {
        return this.a.o() != null ? new m60.C1146e(this) : new m60.z(this);
    }

    public n60.h b3() {
        return this.E;
    }

    public byte[] c3() {
        if (this.I == 0) {
            this.I = s3(this.G);
        }
        return this.H;
    }

    public int d3() {
        m60.y.b bVar;
        byte[] bArr;
        int iMax;
        m60.y.b bVar2 = this.G;
        int i = 0;
        if (bVar2 == null) {
            return 0;
        }
        int i2 = bVar2.f;
        if (i2 == 0) {
            m60.y.b bVar3 = bVar2.a;
            if (bVar3 == null) {
                return 0;
            }
            bVar = bVar3;
            i2 = bVar3.f;
        } else {
            bVar = bVar2;
        }
        if (16 <= i2 - bVar.e) {
            bArr = bVar.c;
            iMax = i2 - 16;
        } else {
            i2 = this.I;
            if (i2 == 0) {
                int iS3 = s3(bVar2);
                this.I = iS3;
                i2 = iS3;
            }
            bArr = this.H;
            iMax = java.lang.Math.max(0, i2 - 16);
        }
        while (iMax < i2) {
            byte b2 = bArr[iMax];
            if (b2 != 32) {
                i = (i >>> 2) + (b2 << 24);
            }
            iMax++;
        }
        return i;
    }

    @Override // m60.O
    public void dispose() {
        super.dispose();
        this.D = new m60.C1149h();
        this.G = null;
        this.F = null;
    }

    public int e3() {
        if (this.I == 0) {
            this.I = s3(this.G);
        }
        return this.I;
    }

    public java.lang.String f3() {
        if (this.I == 0) {
            int iS3 = s3(this.G);
            this.I = iS3;
            if (iS3 == 0) {
                return null;
            }
        }
        return v60.O.i(this.H, 0, this.I);
    }

    public int g3() {
        m60.y.b bVar = this.G;
        if (bVar == null) {
            return 0;
        }
        return bVar.h;
    }

    public final void h3(int i) {
        byte[] bArr = this.H;
        byte[] bArr2 = new byte[bArr.length << 1];
        java.lang.System.arraycopy(bArr, 0, bArr2, 0, i);
        this.H = bArr2;
    }

    public void i3(m60.J j) throws java.io.IOException {
        while (j instanceof m60.M) {
            X2(j);
            j = ((m60.M) j).f1();
            E2(j);
        }
        if (j instanceof m60.F) {
            super.v2((m60.F) j);
        } else {
            X2(j);
        }
    }

    public final void j3(m60.N n) throws H50.C0257s, java.io.IOException {
        int i = n.l;
        if ((i & 4) != 0) {
            return;
        }
        n.l = i | 4;
        byte[] bArrE = this.a.X(n, 2).e();
        int i2 = 0;
        while (i2 < bArrE.length) {
            int i3 = bArrE[i2] - 48;
            while (true) {
                i2++;
                byte b2 = bArrE[i2];
                if (32 == b2) {
                    break;
                } else {
                    i3 = (i3 << 3) + (b2 - 48);
                }
            }
            while (true) {
                int i4 = i2 + 1;
                if (bArrE[i4] == 0) {
                    break;
                } else {
                    i2 = i4;
                }
            }
            int i5 = i2 + 2;
            int i6 = i3 >>> 12;
            if (i6 == 4) {
                this.c.H0(bArrE, i5);
                j3(k2(this.c));
            } else if (i6 == 8 || i6 == 10) {
                this.c.H0(bArrE, i5);
                Y1(this.c).l |= 4;
            } else if (i6 != 14) {
                this.c.H0(bArrE, i5);
                throw new H50.C0247h(java.text.MessageFormat.format(P50.a.d().U1, java.lang.String.format("%o", java.lang.Integer.valueOf(i3)), this.c.Q(), "", n));
            }
            i2 += 22;
        }
    }

    public void k3(m60.J j) throws java.io.IOException {
        while (j instanceof m60.M) {
            j.l |= 4;
            if (this.J) {
                X2(j);
            }
            j = ((m60.M) j).f1();
            E2(j);
        }
        if (j instanceof m60.F) {
            super.w2((m60.F) j);
        } else if (j instanceof m60.N) {
            j3((m60.N) j);
        } else {
            j.l |= 4;
        }
        if (j.V0() == 1 || !this.J) {
            return;
        }
        X2(j);
    }

    public m60.J l3() throws java.io.IOException {
        m60.J jB;
        m60.J j;
        this.I = 0;
        m60.y.b bVar = this.G;
        while (bVar != null) {
            byte[] bArr = bVar.c;
            int i = bVar.d;
            while (i < bArr.length) {
                int iA3 = a3(bArr, i);
                this.c.H0(bArr, iA3);
                int i2 = iA3 + 20;
                if (this.E.a(this, this.c) && ((j = (m60.J) this.d.i(this.c)) == null || this.K.a(j))) {
                    int iM3 = m3(bArr, i, i2, bVar);
                    int i3 = iM3 >>> 12;
                    if (i3 == 4) {
                        if (j == null) {
                            m60.N n = new m60.N(this.c);
                            this.K.b(n);
                            this.d.c(n);
                            return n3(n);
                        }
                        if (!(j instanceof m60.N)) {
                            throw new H50.C0253n(j, 2);
                        }
                        this.K.b(j);
                        if ((j.l & 4) != 0 && !this.J) {
                        }
                        return n3(j);
                    }
                    if (i3 == 8 || i3 == 10) {
                        if (j == null) {
                            m60.E e = new m60.E(this.c);
                            this.K.b(e);
                            this.d.c(e);
                            return e;
                        }
                        if (!(j instanceof m60.E)) {
                            throw new H50.C0253n(j, 3);
                        }
                        this.K.b(j);
                        if ((j.l & 4) == 0 || this.J) {
                            return j;
                        }
                    } else if (i3 != 14) {
                        throw new H50.C0247h(java.text.MessageFormat.format(P50.a.d().U1, java.lang.String.format("%o", java.lang.Integer.valueOf(iM3)), this.c.Q(), v60.O.i(bArr, bVar.e, bVar.f), bVar.b));
                    }
                }
                i = i2;
            }
            this.G = bVar.a;
            o3(bVar);
            bVar = this.G;
        }
        while (true) {
            jB = this.D.b();
            if (jB == null) {
                return null;
            }
            if (this.K.a(jB)) {
                this.K.b(jB);
                if ((jB.l & 4) == 0 || this.J) {
                    break;
                }
            }
        }
        if (jB instanceof m60.N) {
            n3(jB);
        }
        return jB;
    }

    public final m60.J n3(m60.J j) throws H50.C0257s, java.io.IOException {
        m60.y.b bVar = this.F;
        if (bVar != null) {
            this.F = bVar.a;
            bVar.d = 0;
            bVar.e = 0;
            bVar.f = 0;
            bVar.g = 0;
        } else {
            bVar = new m60.y.b(null);
        }
        bVar.b = j;
        bVar.c = this.a.X(j, 2).e();
        m60.y.b bVar2 = this.G;
        bVar.a = bVar2;
        this.G = bVar;
        if (bVar2 == null) {
            bVar.h = 1;
        } else {
            bVar.h = bVar2.h + 1;
        }
        return j;
    }

    public final void o3(m60.y.b bVar) {
        bVar.c = null;
        bVar.a = this.F;
        this.F = bVar;
    }

    public void p3(n60.h hVar) {
        V();
        if (hVar == null) {
            hVar = n60.h.a;
        }
        this.E = hVar;
    }

    public void q3(m60.y.c cVar) {
        V();
        java.util.Objects.requireNonNull(cVar);
        this.K = cVar;
    }

    public void r3() {
        m60.y.b bVar = this.G;
        if (bVar != null) {
            bVar.d = bVar.c.length;
        }
    }

    public final int s3(m60.y.b bVar) {
        if (bVar == null) {
            return 0;
        }
        int i = bVar.f;
        if (i == 0) {
            return s3(bVar.a);
        }
        int iS3 = bVar.g;
        if (iS3 == 0) {
            iS3 = s3(bVar.a);
            if (iS3 == this.H.length) {
                h3(iS3);
            }
            if (iS3 != 0) {
                this.H[iS3] = 47;
                iS3++;
            }
            bVar.g = iS3;
        }
        int i2 = bVar.e;
        int i3 = i - i2;
        int i4 = iS3 + i3;
        while (true) {
            byte[] bArr = this.H;
            if (bArr.length >= i4) {
                java.lang.System.arraycopy(bVar.c, i2, bArr, iS3, i3);
                return i4;
            }
            h3(iS3);
        }
    }

    @Override // m60.O
    public m60.F y2() throws java.io.IOException {
        m60.F fY2;
        do {
            fY2 = super.y2();
            if (fY2 == null) {
                return null;
            }
            m60.N nZ1 = fY2.z1();
            if ((fY2.l & 4) == 0) {
                if (this.E.a(this, nZ1)) {
                    this.D.a(nZ1);
                }
                return fY2;
            }
            if (this.E.a(this, nZ1)) {
                j3(nZ1);
            }
        } while (!this.J);
        return fY2;
    }

    public y(e60.V v) {
        super(v);
        this.K = S;
        Q2(false);
        this.C = new java.util.ArrayList();
        this.D = new m60.C1149h();
        this.E = n60.h.a;
        this.H = new byte[256];
    }
}
