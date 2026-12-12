package E20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class a extends C20.b implements E20.c, Y20.s {
    public static final int A = 2;
    public static final int B = 3;
    public static final int C = 4;
    public static final int D = 5;
    public static final int E = 6;
    public static final int F = 7;
    public static final int y = 0;
    public static final int z = 1;
    public int b;
    public int c;
    public int d;
    public boolean e;
    public final E20.f f;
    public int g;
    public Y20.b h;
    public final boolean i;
    public int j;
    public int k;
    public int l;
    public int m;
    public int n;
    public int o;
    public int p;
    public int q;
    public int r;
    public int s;
    public int t;
    public int u;
    public int v;
    public char w;
    public E20.a.C0016a x;

    /* renamed from: E20.a$a, reason: collision with other inner class name */
    public static final class C0016a {
        public final boolean[] a = new boolean[256];
        public final byte[] b = new byte[256];
        public final byte[] c = new byte[E20.c.J1];
        public final byte[] d = new byte[E20.c.J1];
        public final int[] e = new int[256];
        public final int[][] f;
        public final int[][] g;
        public final int[][] h;
        public final int[] i;
        public final int[] j;
        public final char[] k;
        public final char[][] l;
        public final byte[] m;
        public int[] n;
        public final byte[] o;

        public C0016a(int i) {
            int[] iArr = {6, E20.c.B1};
            java.lang.Class cls = java.lang.Integer.TYPE;
            this.f = (int[][]) java.lang.reflect.Array.newInstance((java.lang.Class<?>) cls, iArr);
            this.g = (int[][]) java.lang.reflect.Array.newInstance((java.lang.Class<?>) cls, 6, E20.c.B1);
            this.h = (int[][]) java.lang.reflect.Array.newInstance((java.lang.Class<?>) cls, 6, E20.c.B1);
            this.i = new int[6];
            this.j = new int[A20.i.p0];
            this.k = new char[256];
            this.l = (char[][]) java.lang.reflect.Array.newInstance((java.lang.Class<?>) java.lang.Character.TYPE, 6, E20.c.B1);
            this.m = new byte[6];
            this.o = new byte[i * E20.c.A1];
        }

        public int[] a(int i) {
            int[] iArr = this.n;
            if (iArr != null && iArr.length >= i) {
                return iArr;
            }
            int[] iArr2 = new int[i];
            this.n = iArr2;
            return iArr2;
        }
    }

    public a(java.io.InputStream inputStream) throws java.io.IOException {
        this(inputStream, false);
    }

    public static void Q(int[] iArr, int[] iArr2, int[] iArr3, char[] cArr, int i, int i2, int i3) throws java.io.IOException {
        int i4 = 0;
        int i5 = 0;
        for (int i6 = i; i6 <= i2; i6++) {
            for (int i7 = 0; i7 < i3; i7++) {
                if (cArr[i7] == i6) {
                    iArr3[i5] = i7;
                    i5++;
                }
            }
        }
        int i8 = 23;
        while (true) {
            i8--;
            if (i8 <= 0) {
                break;
            }
            iArr2[i8] = 0;
            iArr[i8] = 0;
        }
        for (int i9 = 0; i9 < i3; i9++) {
            char c = cArr[i9];
            s(c, E20.c.B1, "length");
            int i10 = c + 1;
            iArr2[i10] = iArr2[i10] + 1;
        }
        int i11 = iArr2[0];
        for (int i12 = 1; i12 < 23; i12++) {
            i11 += iArr2[i12];
            iArr2[i12] = i11;
        }
        int i13 = iArr2[i];
        int i14 = i;
        while (i14 <= i2) {
            int i15 = i14 + 1;
            int i16 = iArr2[i15];
            int i17 = i4 + (i16 - i13);
            iArr[i14] = i17 - 1;
            i4 = i17 << 1;
            i14 = i15;
            i13 = i16;
        }
        for (int i18 = i + 1; i18 <= i2; i18++) {
            iArr2[i18] = ((iArr[i18 - 1] + 1) << 1) - iArr2[i18];
        }
    }

    public static boolean a0(byte[] bArr, int i) {
        return i >= 3 && bArr[0] == 66 && bArr[1] == 90 && bArr[2] == 104;
    }

    public static boolean g(Y20.b bVar) throws java.io.IOException {
        return r(bVar, 1) != 0;
    }

    public static int j(Y20.b bVar) throws java.io.IOException {
        return r(bVar, 32);
    }

    public static char o(Y20.b bVar) throws java.io.IOException {
        return (char) r(bVar, 8);
    }

    public static int r(Y20.b bVar, int i) throws java.io.IOException {
        long j = bVar.j(i);
        if (j >= 0) {
            return (int) j;
        }
        throw new java.io.IOException("Unexpected end of stream");
    }

    public static void s(int i, int i2, java.lang.String str) throws java.io.IOException {
        if (i < 0) {
            throw new java.io.IOException("Corrupted input, " + str + " value negative");
        }
        if (i < i2) {
            return;
        }
        throw new java.io.IOException("Corrupted input, " + str + " value too big");
    }

    public final void B() throws java.io.IOException {
        int i;
        java.lang.String str;
        char c;
        int i2;
        E20.a aVar = this;
        Y20.b bVar = aVar.h;
        aVar.c = r(bVar, 24);
        m0();
        E20.a.C0016a c0016a = aVar.x;
        byte[] bArr = c0016a.o;
        int[] iArr = c0016a.e;
        byte[] bArr2 = c0016a.c;
        byte[] bArr3 = c0016a.b;
        char[] cArr = c0016a.k;
        int[] iArr2 = c0016a.i;
        int[][] iArr3 = c0016a.f;
        int[][] iArr4 = c0016a.g;
        int[][] iArr5 = c0016a.h;
        int i3 = aVar.d * E20.c.A1;
        int i4 = 256;
        while (true) {
            i4--;
            if (i4 < 0) {
                break;
            }
            cArr[i4] = (char) i4;
            iArr[i4] = 0;
        }
        int i5 = aVar.g + 1;
        int iP = P();
        int i6 = bArr2[0] & v60.C1740a.b;
        s(i6, 6, "zt");
        int[] iArr6 = iArr4[i6];
        int[] iArr7 = iArr3[i6];
        int[] iArr8 = iArr5[i6];
        int i7 = iArr2[i6];
        int i8 = iP;
        int i9 = 49;
        int i10 = -1;
        int i11 = 0;
        while (i8 != i5) {
            int i12 = i5;
            java.lang.String str2 = "groupNo";
            Y20.b bVar2 = bVar;
            if (i8 == 0 || i8 == 1) {
                int[] iArr9 = iArr2;
                int i13 = i8;
                int i14 = i3;
                byte[] bArr4 = bArr;
                i8 = i13;
                int i15 = -1;
                int i16 = i9;
                int i17 = i11;
                int i18 = i7;
                int[] iArr10 = iArr8;
                int[] iArr11 = iArr7;
                int[] iArr12 = iArr6;
                int i19 = 1;
                while (true) {
                    if (i8 != 0) {
                        i = i10;
                        if (i8 != 1) {
                            break;
                        } else {
                            i15 += i19 << 1;
                        }
                    } else {
                        i15 += i19;
                        i = i10;
                    }
                    if (i16 == 0) {
                        int i20 = i17 + 1;
                        s(i20, E20.c.J1, str2);
                        int i21 = bArr2[i20] & v60.C1740a.b;
                        str = str2;
                        s(i21, 6, "zt");
                        iArr12 = iArr4[i21];
                        iArr11 = iArr3[i21];
                        iArr10 = iArr5[i21];
                        i18 = iArr9[i21];
                        i17 = i20;
                        i16 = 49;
                    } else {
                        str = str2;
                        i16--;
                    }
                    int i22 = i18;
                    s(i22, E20.c.B1, "zn");
                    int iR = r(bVar2, i22);
                    int i23 = i22;
                    while (iR > iArr11[i23]) {
                        int i24 = i23 + 1;
                        s(i24, E20.c.B1, "zn");
                        iR = (iR << 1) | r(bVar2, 1);
                        i23 = i24;
                        iArr5 = iArr5;
                    }
                    int i25 = iR - iArr12[i23];
                    s(i25, E20.c.B1, "zvec");
                    i19 <<= 1;
                    i8 = iArr10[i25];
                    i18 = i22;
                    i10 = i;
                    str2 = str;
                    iArr5 = iArr5;
                }
                aVar = this;
                int[][] iArr13 = iArr5;
                s(i15, aVar.x.o.length, org.chromium.net.AbstractC1305s.a);
                char c2 = cArr[0];
                s(c2, 256, "yy");
                byte b = bArr3[c2];
                int i26 = b & v60.C1740a.b;
                iArr[i26] = iArr[i26] + i15 + 1;
                int i27 = i + 1;
                int i28 = i15 + i27;
                s(i28, aVar.x.o.length, "lastShadow");
                java.util.Arrays.fill(bArr4, i27, i28 + 1, b);
                if (i28 >= i14) {
                    throw new java.io.IOException("Block overrun while expanding RLE in MTF, " + i28 + " exceeds " + i14);
                }
                i10 = i28;
                iArr6 = iArr12;
                iArr7 = iArr11;
                iArr8 = iArr10;
                i7 = i18;
                i11 = i17;
                i5 = i12;
                i9 = i16;
                iArr2 = iArr9;
                bArr = bArr4;
                iArr5 = iArr13;
                i3 = i14;
                bVar = bVar2;
            } else {
                i10++;
                if (i10 >= i3) {
                    throw new java.io.IOException("Block overrun in MTF, " + i10 + " exceeds " + i3);
                }
                int i29 = i3;
                s(i8, A20.i.p0, "nextSym");
                int i31 = i8 - 1;
                char c3 = cArr[i31];
                int[] iArr14 = iArr2;
                s(c3, 256, "yy");
                byte b2 = bArr3[c3];
                int i32 = b2 & v60.C1740a.b;
                iArr[i32] = iArr[i32] + 1;
                bArr[i10] = b2;
                if (i8 <= 16) {
                    while (i31 > 0) {
                        int i33 = i31 - 1;
                        cArr[i31] = cArr[i33];
                        i31 = i33;
                    }
                    c = 0;
                } else {
                    c = 0;
                    java.lang.System.arraycopy(cArr, 0, cArr, 1, i31);
                }
                cArr[c] = c3;
                if (i9 == 0) {
                    int i34 = i11 + 1;
                    s(i34, E20.c.J1, "groupNo");
                    int i35 = bArr2[i34] & v60.C1740a.b;
                    s(i35, 6, "zt");
                    int[] iArr15 = iArr4[i35];
                    int[] iArr16 = iArr3[i35];
                    int[] iArr17 = iArr5[i35];
                    i2 = iArr14[i35];
                    i11 = i34;
                    iArr6 = iArr15;
                    iArr7 = iArr16;
                    iArr8 = iArr17;
                    i9 = 49;
                } else {
                    i9--;
                    i2 = i7;
                }
                s(i2, E20.c.B1, "zn");
                int iR2 = r(bVar2, i2);
                int i36 = i2;
                while (iR2 > iArr7[i36]) {
                    i36++;
                    s(i36, E20.c.B1, "zn");
                    iR2 = (iR2 << 1) | r(bVar2, 1);
                }
                int i37 = iR2 - iArr6[i36];
                s(i37, E20.c.B1, "zvec");
                i8 = iArr8[i37];
                i7 = i2;
                bVar = bVar2;
                i5 = i12;
                i3 = i29;
                iArr2 = iArr14;
                aVar = this;
            }
        }
        aVar.b = i10;
    }

    public final int F0() throws java.io.IOException {
        if (this.r > this.b) {
            z();
            V();
            return o0();
        }
        this.q = this.p;
        E20.a.C0016a c0016a = this.x;
        byte[] bArr = c0016a.o;
        int i = this.v;
        int i2 = bArr[i] & v60.C1740a.b;
        s(i, c0016a.n.length, "su_tPos");
        this.v = this.x.n[this.v];
        int i3 = this.t;
        if (i3 == 0) {
            this.t = E20.g.a(this.u) - 1;
            int i4 = this.u + 1;
            this.u = i4;
            if (i4 == 512) {
                this.u = 0;
            }
        } else {
            this.t = i3 - 1;
        }
        int i5 = i2 ^ (this.t == 1 ? 1 : 0);
        this.p = i5;
        this.r++;
        this.j = 3;
        this.f.e(i5);
        return i5;
    }

    public final int I0() throws java.io.IOException {
        if (this.p != this.q) {
            this.j = 2;
            this.o = 1;
            return F0();
        }
        int i = this.o + 1;
        this.o = i;
        if (i < 4) {
            this.j = 2;
            return F0();
        }
        E20.a.C0016a c0016a = this.x;
        byte[] bArr = c0016a.o;
        int i2 = this.v;
        this.w = (char) (bArr[i2] & v60.C1740a.b);
        s(i2, c0016a.n.length, "su_tPos");
        this.v = this.x.n[this.v];
        int i3 = this.t;
        if (i3 == 0) {
            this.t = E20.g.a(this.u) - 1;
            int i4 = this.u + 1;
            this.u = i4;
            if (i4 == 512) {
                this.u = 0;
            }
        } else {
            this.t = i3 - 1;
        }
        this.s = 0;
        this.j = 4;
        if (this.t == 1) {
            this.w = (char) (this.w ^ 1);
        }
        return M0();
    }

    public final int M0() throws java.io.IOException {
        if (this.s < this.w) {
            this.f.e(this.p);
            this.s++;
            return this.p;
        }
        this.j = 2;
        this.r++;
        this.o = 0;
        return F0();
    }

    public final int P() throws java.io.IOException {
        E20.a.C0016a c0016a = this.x;
        int i = c0016a.c[0] & v60.C1740a.b;
        s(i, 6, "zt");
        int[] iArr = c0016a.f[i];
        int i2 = c0016a.i[i];
        s(i2, E20.c.B1, "zn");
        int iR = r(this.h, i2);
        while (iR > iArr[i2]) {
            i2++;
            s(i2, E20.c.B1, "zn");
            iR = (iR << 1) | r(this.h, 1);
        }
        int i3 = iR - c0016a.g[i][i2];
        s(i3, E20.c.B1, "zvec");
        return c0016a.h[i][i3];
    }

    public final boolean R(boolean z2) throws java.io.IOException {
        Y20.b bVar = this.h;
        if (bVar == null) {
            throw new java.io.IOException("No InputStream");
        }
        if (!z2) {
            bVar.d();
        }
        int iL0 = l0(this.h);
        if (iL0 == -1 && !z2) {
            return false;
        }
        int iL02 = l0(this.h);
        int iL03 = l0(this.h);
        if (iL0 != 66 || iL02 != 90 || iL03 != 104) {
            throw new java.io.IOException(z2 ? "Stream is not in the BZip2 format" : "Garbage after a valid BZip2 stream");
        }
        int iL04 = l0(this.h);
        if (iL04 < 49 || iL04 > 57) {
            throw new java.io.IOException("BZip2 block size is invalid");
        }
        this.d = iL04 - 48;
        this.n = 0;
        return true;
    }

    public final void V() throws java.io.IOException {
        Y20.b bVar = this.h;
        do {
            char cO = o(bVar);
            char cO2 = o(bVar);
            char cO3 = o(bVar);
            char cO4 = o(bVar);
            char cO5 = o(bVar);
            char cO6 = o(bVar);
            if (cO != 23 || cO2 != 'r' || cO3 != 'E' || cO4 != '8' || cO5 != 'P' || cO6 != 144) {
                if (cO != '1' || cO2 != 'A' || cO3 != 'Y' || cO4 != '&' || cO5 != 'S' || cO6 != 'Y') {
                    this.j = 0;
                    throw new java.io.IOException("Bad block header");
                }
                this.k = j(bVar);
                this.e = r(bVar, 1) == 1;
                if (this.x == null) {
                    this.x = new E20.a.C0016a(this.d);
                }
                B();
                this.f.c();
                this.j = 1;
                return;
            }
        } while (!w());
    }

    public final void X() {
        E20.a.C0016a c0016a = this.x;
        boolean[] zArr = c0016a.a;
        byte[] bArr = c0016a.b;
        int i = 0;
        for (int i2 = 0; i2 < 256; i2++) {
            if (zArr[i2]) {
                bArr[i] = (byte) i2;
                i++;
            }
        }
        this.g = i;
    }

    @Override // Y20.s
    public long a() {
        return this.h.f();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws java.io.IOException {
        Y20.b bVar = this.h;
        if (bVar != null) {
            try {
                bVar.close();
            } finally {
                this.x = null;
                this.h = null;
            }
        }
    }

    public final int k0() throws java.io.IOException {
        switch (this.j) {
            case 0:
                return -1;
            case 1:
                return o0();
            case 2:
                throw new java.lang.IllegalStateException();
            case 3:
                return I0();
            case 4:
                return M0();
            case 5:
                throw new java.lang.IllegalStateException();
            case 6:
                return v0();
            case 7:
                return w0();
            default:
                throw new java.lang.IllegalStateException();
        }
    }

    public final int l0(Y20.b bVar) throws java.io.IOException {
        return (int) bVar.j(8);
    }

    public final void m0() throws java.io.IOException {
        Y20.b bVar = this.h;
        E20.a.C0016a c0016a = this.x;
        boolean[] zArr = c0016a.a;
        byte[] bArr = c0016a.m;
        byte[] bArr2 = c0016a.c;
        byte[] bArr3 = c0016a.d;
        int i = 0;
        for (int i2 = 0; i2 < 16; i2++) {
            if (g(bVar)) {
                i |= 1 << i2;
            }
        }
        java.util.Arrays.fill(zArr, false);
        for (int i3 = 0; i3 < 16; i3++) {
            if (((1 << i3) & i) != 0) {
                int i4 = i3 << 4;
                for (int i5 = 0; i5 < 16; i5++) {
                    if (g(bVar)) {
                        zArr[i4 + i5] = true;
                    }
                }
            }
        }
        X();
        int i6 = this.g + 2;
        int iR = r(bVar, 3);
        int iR2 = r(bVar, 15);
        if (iR2 < 0) {
            throw new java.io.IOException("Corrupted input, nSelectors value negative");
        }
        s(i6, 259, "alphaSize");
        s(iR, 7, "nGroups");
        for (int i7 = 0; i7 < iR2; i7++) {
            int i8 = 0;
            while (g(bVar)) {
                i8++;
            }
            if (i7 < 18002) {
                bArr3[i7] = (byte) i8;
            }
        }
        if (iR2 > 18002) {
            iR2 = 18002;
        }
        int i9 = iR;
        while (true) {
            i9--;
            if (i9 < 0) {
                break;
            } else {
                bArr[i9] = (byte) i9;
            }
        }
        for (int i10 = 0; i10 < iR2; i10++) {
            int i11 = bArr3[i10] & v60.C1740a.b;
            s(i11, 6, "selectorMtf");
            byte b = bArr[i11];
            while (i11 > 0) {
                bArr[i11] = bArr[i11 - 1];
                i11--;
            }
            bArr[0] = b;
            bArr2[i10] = b;
        }
        char[][] cArr = c0016a.l;
        for (int i12 = 0; i12 < iR; i12++) {
            int iR3 = r(bVar, 5);
            char[] cArr2 = cArr[i12];
            for (int i13 = 0; i13 < i6; i13++) {
                while (g(bVar)) {
                    iR3 += g(bVar) ? -1 : 1;
                }
                cArr2[i13] = (char) iR3;
            }
        }
        x(i6, iR);
    }

    public final int o0() throws java.io.IOException {
        E20.a.C0016a c0016a;
        if (this.j == 0 || (c0016a = this.x) == null) {
            return -1;
        }
        int[] iArr = c0016a.j;
        int i = this.b + 1;
        int[] iArrA = c0016a.a(i);
        E20.a.C0016a c0016a2 = this.x;
        byte[] bArr = c0016a2.o;
        iArr[0] = 0;
        java.lang.System.arraycopy(c0016a2.e, 0, iArr, 1, 256);
        int i2 = iArr[0];
        for (int i3 = 1; i3 <= 256; i3++) {
            i2 += iArr[i3];
            iArr[i3] = i2;
        }
        int i4 = this.b;
        for (int i5 = 0; i5 <= i4; i5++) {
            int i6 = bArr[i5] & v60.C1740a.b;
            int i7 = iArr[i6];
            iArr[i6] = i7 + 1;
            s(i7, i, "tt index");
            iArrA[i7] = i5;
        }
        int i8 = this.c;
        if (i8 < 0 || i8 >= iArrA.length) {
            throw new java.io.IOException("Stream corrupted");
        }
        this.v = iArrA[i8];
        this.o = 0;
        this.r = 0;
        this.p = 256;
        if (!this.e) {
            return p0();
        }
        this.t = 0;
        this.u = 0;
        return F0();
    }

    public final int p0() throws java.io.IOException {
        if (this.r > this.b) {
            this.j = 5;
            z();
            V();
            return o0();
        }
        this.q = this.p;
        E20.a.C0016a c0016a = this.x;
        byte[] bArr = c0016a.o;
        int i = this.v;
        int i2 = bArr[i] & v60.C1740a.b;
        this.p = i2;
        s(i, c0016a.n.length, "su_tPos");
        this.v = this.x.n[this.v];
        this.r++;
        this.j = 6;
        this.f.e(i2);
        return i2;
    }

    @Override // java.io.InputStream
    public int read() throws java.io.IOException {
        if (this.h == null) {
            throw new java.io.IOException("Stream closed");
        }
        int iK0 = k0();
        c(iK0 < 0 ? -1 : 1);
        return iK0;
    }

    public final int v0() throws java.io.IOException {
        if (this.p != this.q) {
            this.o = 1;
            return p0();
        }
        int i = this.o + 1;
        this.o = i;
        if (i < 4) {
            return p0();
        }
        s(this.v, this.x.o.length, "su_tPos");
        E20.a.C0016a c0016a = this.x;
        byte[] bArr = c0016a.o;
        int i2 = this.v;
        this.w = (char) (bArr[i2] & v60.C1740a.b);
        this.v = c0016a.n[i2];
        this.s = 0;
        return w0();
    }

    public final boolean w() throws java.io.IOException {
        int iJ = j(this.h);
        this.l = iJ;
        this.j = 0;
        this.x = null;
        if (iJ == this.n) {
            return (this.i && R(false)) ? false : true;
        }
        throw new java.io.IOException("BZip2 CRC error");
    }

    public final int w0() throws java.io.IOException {
        if (this.s >= this.w) {
            this.r++;
            this.o = 0;
            return p0();
        }
        int i = this.p;
        this.f.e(i);
        this.s++;
        this.j = 7;
        return i;
    }

    public final void x(int i, int i2) throws java.io.IOException {
        E20.a.C0016a c0016a = this.x;
        char[][] cArr = c0016a.l;
        int[] iArr = c0016a.i;
        int[][] iArr2 = c0016a.f;
        int[][] iArr3 = c0016a.g;
        int[][] iArr4 = c0016a.h;
        for (int i3 = 0; i3 < i2; i3++) {
            char[] cArr2 = cArr[i3];
            char c = ' ';
            int i4 = i;
            char c2 = 0;
            while (true) {
                i4--;
                if (i4 >= 0) {
                    char c3 = cArr2[i4];
                    if (c3 > c2) {
                        c2 = c3;
                    }
                    if (c3 < c) {
                        c = c3;
                    }
                }
            }
            Q(iArr2[i3], iArr3[i3], iArr4[i3], cArr[i3], c, c2, i);
            iArr[i3] = c;
        }
    }

    public final void z() throws java.io.IOException {
        int iA = this.f.a();
        this.m = iA;
        int i = this.k;
        if (i == iA) {
            int i2 = this.n;
            this.n = iA ^ ((i2 >>> 31) | (i2 << 1));
        } else {
            int i3 = this.l;
            this.n = ((i3 >>> 31) | (i3 << 1)) ^ i;
            throw new java.io.IOException("BZip2 CRC error");
        }
    }

    public a(java.io.InputStream inputStream, boolean z2) throws java.io.IOException {
        this.f = new E20.f();
        this.j = 1;
        this.h = new Y20.b(inputStream == java.lang.System.in ? new Y20.l(inputStream) : inputStream, java.nio.ByteOrder.BIG_ENDIAN);
        this.i = z2;
        R(true);
        V();
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws java.io.IOException {
        if (i < 0) {
            throw new java.lang.IndexOutOfBoundsException("offs(" + i + ") < 0.");
        }
        if (i2 < 0) {
            throw new java.lang.IndexOutOfBoundsException("len(" + i2 + ") < 0.");
        }
        int i3 = i + i2;
        if (i3 <= bArr.length) {
            if (this.h == null) {
                throw new java.io.IOException("Stream closed");
            }
            if (i2 == 0) {
                return 0;
            }
            int i4 = i;
            while (i4 < i3) {
                int iK0 = k0();
                if (iK0 < 0) {
                    break;
                }
                bArr[i4] = (byte) iK0;
                c(1);
                i4++;
            }
            if (i4 == i) {
                return -1;
            }
            return i4 - i;
        }
        throw new java.lang.IndexOutOfBoundsException("offs(" + i + ") + len(" + i2 + ") > dest.length(" + bArr.length + ").");
    }
}
