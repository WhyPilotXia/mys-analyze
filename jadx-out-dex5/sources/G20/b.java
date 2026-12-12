package G20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class b implements java.io.Closeable {
    public static final short[] f = {96, 128, 160, 192, 224, 256, 288, 320, 353, 417, 481, 545, 610, 738, 866, 994, 1123, 1379, 1635, 1891, 2148, 2660, 3172, 3684, 4197, 5221, 6245, 7269, 112};
    public static final int[] g = {16, 32, 48, 64, 81, 113, 146, 210, 275, 403, 532, 788, n30.C1175b.S, 1557, 2070, 3094, 4119, 6167, 8216, 12312, 16409, 24601, 32794, 49178, 65563, 98331, 131100, 196636, 262173, 393245, 524318, 786462};
    public static final int[] h = {16, 17, 18, 0, 8, 7, 9, 6, 10, 5, 11, 4, 12, 3, 13, 2, 14, 1, 15};
    public static final int[] i;
    public static final int[] j;
    public boolean a;
    public G20.b.c b;
    public Y20.b c;
    public final java.io.InputStream d;
    public final G20.b.d e;

    /* renamed from: G20.b$b, reason: collision with other inner class name */
    public static class C0024b {
        public final int a;
        public int b;
        public G20.b.C0024b c;
        public G20.b.C0024b d;

        public void a(int i) {
            this.b = i;
            this.c = null;
            this.d = null;
        }

        public G20.b.C0024b b() {
            if (this.c == null && this.b == -1) {
                this.c = new G20.b.C0024b(this.a + 1);
            }
            return this.c;
        }

        public G20.b.C0024b c() {
            if (this.d == null && this.b == -1) {
                this.d = new G20.b.C0024b(this.a + 1);
            }
            return this.d;
        }

        public C0024b(int i) {
            this.b = -1;
            this.a = i;
        }
    }

    public static abstract class c {
        public c() {
        }

        public abstract int a() throws java.io.IOException;

        public abstract boolean b();

        public abstract int c(byte[] bArr, int i, int i2) throws java.io.IOException;

        public abstract G20.c d();
    }

    public static class d {
        public final byte[] a;
        public final int b;
        public int c;
        public boolean d;

        public byte a(byte b) {
            byte[] bArr = this.a;
            int i = this.c;
            bArr[i] = b;
            this.c = c(i);
            return b;
        }

        public void b(byte[] bArr, int i, int i2) {
            for (int i3 = i; i3 < i + i2; i3++) {
                a(bArr[i3]);
            }
        }

        public final int c(int i) {
            int i2 = (i + 1) & this.b;
            if (!this.d && i2 < i) {
                this.d = true;
            }
            return i2;
        }

        public void d(int i, int i2, byte[] bArr) {
            if (i > this.a.length) {
                throw new java.lang.IllegalStateException("Illegal distance parameter: " + i);
            }
            int i3 = this.c;
            int iC = (i3 - i) & this.b;
            if (!this.d && iC >= i3) {
                throw new java.lang.IllegalStateException("Attempt to read beyond memory: dist=" + i);
            }
            int i4 = 0;
            while (i4 < i2) {
                bArr[i4] = a(this.a[iC]);
                i4++;
                iC = c(iC);
            }
        }

        public d() {
            this(16);
        }

        public d(int i) {
            byte[] bArr = new byte[1 << i];
            this.a = bArr;
            this.b = bArr.length - 1;
        }
    }

    public class e extends G20.b.c {
        public boolean a;
        public final G20.c b;
        public final G20.b.C0024b c;
        public final G20.b.C0024b d;
        public int e;
        public byte[] f;
        public int g;

        public e(G20.c cVar, int[] iArr, int[] iArr2) {
            super();
            this.f = Y20.f.a;
            this.b = cVar;
            this.c = G20.b.o(iArr);
            this.d = G20.b.o(iArr2);
        }

        @Override // G20.b.c
        public int a() {
            return this.g - this.e;
        }

        @Override // G20.b.c
        public boolean b() {
            return !this.a;
        }

        @Override // G20.b.c
        public int c(byte[] bArr, int i, int i2) throws java.io.IOException {
            if (i2 == 0) {
                return 0;
            }
            return f(bArr, i, i2);
        }

        @Override // G20.b.c
        public G20.c d() {
            return this.a ? G20.c.INITIAL : this.b;
        }

        public final int e(byte[] bArr, int i, int i2) {
            int i3 = this.g - this.e;
            if (i3 <= 0) {
                return 0;
            }
            int iMin = java.lang.Math.min(i2, i3);
            java.lang.System.arraycopy(this.f, this.e, bArr, i, iMin);
            this.e += iMin;
            return iMin;
        }

        public final int f(byte[] bArr, int i, int i2) throws java.io.IOException {
            if (this.a) {
                return -1;
            }
            int iE = e(bArr, i, i2);
            while (true) {
                if (iE < i2) {
                    int iZ = G20.b.z(G20.b.this.c, this.c);
                    if (iZ >= 256) {
                        if (iZ <= 256) {
                            this.a = true;
                            break;
                        }
                        int iP = (int) ((r1 >>> 5) + G20.b.this.P(G20.b.f[iZ - 257] & 31));
                        int iP2 = (int) ((r2 >>> 4) + G20.b.this.P(G20.b.g[G20.b.z(G20.b.this.c, this.d)] & 15));
                        if (this.f.length < iP) {
                            this.f = new byte[iP];
                        }
                        this.g = iP;
                        this.e = 0;
                        G20.b.this.e.d(iP2, iP, this.f);
                        iE += e(bArr, i + iE, i2 - iE);
                    } else {
                        bArr[iE + i] = G20.b.this.e.a((byte) iZ);
                        iE++;
                    }
                } else {
                    break;
                }
            }
            return iE;
        }
    }

    public static class f extends G20.b.c {
        public f() {
            super();
        }

        @Override // G20.b.c
        public int a() {
            return 0;
        }

        @Override // G20.b.c
        public boolean b() {
            return false;
        }

        @Override // G20.b.c
        public int c(byte[] bArr, int i, int i2) throws java.io.IOException {
            if (i2 == 0) {
                return 0;
            }
            throw new java.lang.IllegalStateException("Cannot read in this state");
        }

        @Override // G20.b.c
        public G20.c d() {
            return G20.c.INITIAL;
        }
    }

    public class g extends G20.b.c {
        public final long a;
        public long b;

        @Override // G20.b.c
        public int a() throws java.io.IOException {
            return (int) java.lang.Math.min(this.a - this.b, G20.b.this.c.b() / 8);
        }

        @Override // G20.b.c
        public boolean b() {
            return this.b < this.a;
        }

        @Override // G20.b.c
        public int c(byte[] bArr, int i, int i2) throws java.io.IOException {
            int i3;
            int i4 = 0;
            if (i2 == 0) {
                return 0;
            }
            int iMin = (int) java.lang.Math.min(this.a - this.b, i2);
            while (i4 < iMin) {
                if (G20.b.this.c.c() > 0) {
                    bArr[i + i4] = G20.b.this.e.a((byte) G20.b.this.P(8));
                    i3 = 1;
                } else {
                    int i5 = i + i4;
                    i3 = G20.b.this.d.read(bArr, i5, iMin - i4);
                    if (i3 == -1) {
                        throw new java.io.EOFException("Truncated Deflate64 Stream");
                    }
                    G20.b.this.e.b(bArr, i5, i3);
                }
                this.b += i3;
                i4 += i3;
            }
            return iMin;
        }

        @Override // G20.b.c
        public G20.c d() {
            return this.b < this.a ? G20.c.STORED : G20.c.INITIAL;
        }

        public g(long j) {
            super();
            this.a = j;
        }
    }

    static {
        int[] iArr = new int[288];
        i = iArr;
        java.util.Arrays.fill(iArr, 0, 144, 8);
        java.util.Arrays.fill(iArr, 144, 256, 9);
        java.util.Arrays.fill(iArr, 256, 280, 7);
        java.util.Arrays.fill(iArr, 280, 288, 8);
        int[] iArr2 = new int[32];
        j = iArr2;
        java.util.Arrays.fill(iArr2, 5);
    }

    public b(java.io.InputStream inputStream) {
        this.e = new G20.b.d();
        this.c = new Y20.b(inputStream, java.nio.ByteOrder.LITTLE_ENDIAN);
        this.d = inputStream;
        this.b = new G20.b.f();
    }

    public static void B(Y20.b bVar, int[] iArr, int[] iArr2) throws java.io.IOException {
        long jQ;
        int iQ = (int) (Q(bVar, 4) + 4);
        int[] iArr3 = new int[19];
        for (int i2 = 0; i2 < iQ; i2++) {
            iArr3[h[i2]] = (int) Q(bVar, 3);
        }
        G20.b.C0024b c0024bO = o(iArr3);
        int length = iArr.length + iArr2.length;
        int[] iArr4 = new int[length];
        int i3 = -1;
        int i4 = 0;
        int iQ2 = 0;
        while (i4 < length) {
            if (iQ2 > 0) {
                iArr4[i4] = i3;
                iQ2--;
                i4++;
            } else {
                int iZ = z(bVar, c0024bO);
                if (iZ < 16) {
                    iArr4[i4] = iZ;
                    i4++;
                    i3 = iZ;
                } else {
                    long j2 = 3;
                    switch (iZ) {
                        case 16:
                            iQ2 = (int) (Q(bVar, 2) + 3);
                            continue;
                        case 17:
                            jQ = Q(bVar, 3);
                            break;
                        case 18:
                            jQ = Q(bVar, 7);
                            j2 = 11;
                            break;
                    }
                    iQ2 = (int) (jQ + j2);
                    i3 = 0;
                }
            }
        }
        java.lang.System.arraycopy(iArr4, 0, iArr, 0, iArr.length);
        java.lang.System.arraycopy(iArr4, iArr.length, iArr2, 0, iArr2.length);
    }

    public static long Q(Y20.b bVar, int i2) throws java.io.IOException {
        long j2 = bVar.j(i2);
        if (j2 != -1) {
            return j2;
        }
        throw new java.io.EOFException("Truncated Deflate64 Stream");
    }

    public static G20.b.C0024b o(int[] iArr) {
        int[] iArrX = x(iArr);
        int i2 = 0;
        G20.b.C0024b c0024b = new G20.b.C0024b(i2);
        while (i2 < iArr.length) {
            int i3 = iArr[i2];
            if (i3 != 0) {
                int i4 = i3 - 1;
                int i5 = iArrX[i4];
                G20.b.C0024b c0024bB = c0024b;
                for (int i6 = i4; i6 >= 0; i6--) {
                    c0024bB = ((1 << i6) & i5) == 0 ? c0024bB.b() : c0024bB.c();
                    if (c0024bB == null) {
                        throw new java.lang.IllegalStateException("node doesn't exist in Huffman tree");
                    }
                }
                c0024bB.a(i2);
                iArrX[i4] = iArrX[i4] + 1;
            }
            i2++;
        }
        return c0024b;
    }

    public static int[] x(int[] iArr) {
        int[] iArr2 = new int[65];
        int iMax = 0;
        for (int i2 : iArr) {
            if (i2 < 0 || i2 > 64) {
                throw new java.lang.IllegalArgumentException("Invalid code " + i2 + " in literal table");
            }
            iMax = java.lang.Math.max(iMax, i2);
            iArr2[i2] = iArr2[i2] + 1;
        }
        int i3 = iMax + 1;
        int[] iArrCopyOf = java.util.Arrays.copyOf(iArr2, i3);
        int[] iArr3 = new int[i3];
        int i4 = 0;
        for (int i5 = 0; i5 <= iMax; i5++) {
            i4 = (i4 + iArrCopyOf[i5]) << 1;
            iArr3[i5] = i4;
        }
        return iArr3;
    }

    public static int z(Y20.b bVar, G20.b.C0024b c0024b) throws java.io.IOException {
        while (c0024b != null && c0024b.b == -1) {
            c0024b = Q(bVar, 1) == 0 ? c0024b.c : c0024b.d;
        }
        if (c0024b != null) {
            return c0024b.b;
        }
        return -1;
    }

    public final long P(int i2) throws java.io.IOException {
        return Q(this.c, i2);
    }

    public final int[][] R() throws java.io.IOException {
        int[][] iArr = {new int[(int) (P(5) + 257)], new int[(int) (P(5) + 1)]};
        B(this.c, iArr[0], iArr[1]);
        return iArr;
    }

    public final void V() throws java.io.IOException {
        this.c.a();
        long jP = P(16);
        if ((65535 & (jP ^ 65535)) != P(16)) {
            throw new java.lang.IllegalStateException("Illegal LEN / NLEN values");
        }
        this.b = new G20.b.g(jP);
    }

    public int available() throws java.io.IOException {
        return this.b.a();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.b = new G20.b.f();
        this.c = null;
    }

    public int r(byte[] bArr) throws java.io.IOException {
        return s(bArr, 0, bArr.length);
    }

    public int s(byte[] bArr, int i2, int i3) throws java.io.IOException {
        while (true) {
            if (this.a && !this.b.b()) {
                return -1;
            }
            if (this.b.d() == G20.c.INITIAL) {
                this.a = P(1) == 1;
                int iP = (int) P(2);
                if (iP == 0) {
                    V();
                } else if (iP == 1) {
                    this.b = new G20.b.e(G20.c.FIXED_CODES, i, j);
                } else {
                    if (iP != 2) {
                        throw new java.lang.IllegalStateException("Unsupported compression: " + iP);
                    }
                    int[][] iArrR = R();
                    this.b = new G20.b.e(G20.c.DYNAMIC_CODES, iArrR[0], iArrR[1]);
                }
            } else {
                int iC = this.b.c(bArr, i2, i3);
                if (iC != 0) {
                    return iC;
                }
            }
        }
    }

    public long w() {
        return this.c.f();
    }
}
