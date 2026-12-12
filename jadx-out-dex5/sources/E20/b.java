package E20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class b extends C20.c implements E20.c {
    public static final int q = 1;
    public static final int r = 9;
    public static final int s = 15;
    public static final int t = 0;
    public int a;
    public final int b;
    public int c;
    public int d;
    public final E20.f e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public int k;
    public final int l;
    public E20.b.a m;
    public E20.e n;
    public java.io.OutputStream o;
    public volatile boolean p;

    public static final class a {
        public final boolean[] a = new boolean[256];
        public final byte[] b = new byte[256];
        public final int[] c = new int[E20.c.B1];
        public final byte[] d = new byte[E20.c.J1];
        public final byte[] e = new byte[E20.c.J1];
        public final byte[] f = new byte[256];
        public final byte[][] g = (byte[][]) java.lang.reflect.Array.newInstance((java.lang.Class<?>) java.lang.Byte.TYPE, 6, E20.c.B1);
        public final int[][] h;
        public final int[] i;
        public final short[] j;
        public final int[][] k;
        public final byte[] l;
        public final boolean[] m;
        public final int[] n;
        public final int[] o;
        public final int[] p;
        public final byte[] q;
        public final int[] r;
        public final char[] s;
        public int t;

        public a(int i) {
            int[] iArr = {6, E20.c.B1};
            java.lang.Class cls = java.lang.Integer.TYPE;
            this.h = (int[][]) java.lang.reflect.Array.newInstance((java.lang.Class<?>) cls, iArr);
            this.i = new int[6];
            this.j = new short[6];
            this.k = (int[][]) java.lang.reflect.Array.newInstance((java.lang.Class<?>) cls, 6, E20.c.B1);
            this.l = new byte[6];
            this.m = new boolean[16];
            this.n = new int[260];
            this.o = new int[516];
            this.p = new int[516];
            int i2 = E20.c.A1 * i;
            this.q = new byte[i2 + 21];
            this.r = new int[i2];
            this.s = new char[i * 200000];
        }
    }

    public b(java.io.OutputStream outputStream) throws java.io.IOException {
        this(outputStream, 9);
    }

    private void B() {
        this.e.c();
        this.a = -1;
        boolean[] zArr = this.m.a;
        int i = 256;
        while (true) {
            i--;
            if (i < 0) {
                return;
            } else {
                zArr[i] = false;
            }
        }
    }

    public static int f(long j) {
        if (j > 0) {
            return (int) java.lang.Math.min((j / 132000) + 1, 9L);
        }
        return 9;
    }

    private void g() throws java.io.IOException {
        int iA = this.e.a();
        this.j = iA;
        int i = this.k;
        this.k = iA ^ ((i >>> 31) | (i << 1));
        if (this.a == -1) {
            return;
        }
        a();
        d(49);
        d(65);
        d(89);
        d(38);
        d(83);
        d(89);
        c(this.j);
        e(1, 0);
        P();
    }

    public static void w(int[] iArr, byte[] bArr, int i, int i2, int i3) {
        int i4 = 0;
        while (i <= i2) {
            for (int i5 = 0; i5 < i3; i5++) {
                if ((bArr[i5] & 255) == i) {
                    iArr[i5] = i4;
                    i4++;
                }
            }
            i4 <<= 1;
            i++;
        }
    }

    public static void x(byte[] bArr, int[] iArr, E20.b.a aVar, int i, int i2) {
        int[] iArr2 = aVar.n;
        int[] iArr3 = aVar.o;
        int[] iArr4 = aVar.p;
        int i3 = i;
        while (true) {
            int i4 = i3 - 1;
            int i5 = 1;
            if (i4 < 0) {
                break;
            }
            int i6 = iArr[i4];
            if (i6 != 0) {
                i5 = i6;
            }
            iArr3[i3] = i5 << 8;
            i3 = i4;
        }
        boolean z = true;
        while (z) {
            iArr2[0] = 0;
            iArr3[0] = 0;
            iArr4[0] = -2;
            int i7 = 0;
            for (int i8 = 1; i8 <= i; i8++) {
                iArr4[i8] = -1;
                i7++;
                iArr2[i7] = i8;
                int i9 = i7;
                while (true) {
                    int i10 = iArr3[i8];
                    int i11 = i9 >> 1;
                    int i12 = iArr2[i11];
                    if (i10 < iArr3[i12]) {
                        iArr2[i9] = i12;
                        i9 = i11;
                    }
                }
                iArr2[i9] = i8;
            }
            int i13 = i;
            while (i7 > 1) {
                int i14 = iArr2[1];
                int i15 = iArr2[i7];
                iArr2[1] = i15;
                int i16 = i7 - 1;
                int i17 = 1;
                while (true) {
                    int i18 = i17 << 1;
                    if (i18 > i16) {
                        break;
                    }
                    if (i18 < i16) {
                        int i19 = i18 + 1;
                        if (iArr3[iArr2[i19]] < iArr3[iArr2[i18]]) {
                            i18 = i19;
                        }
                    }
                    int i20 = iArr3[i15];
                    int i21 = iArr2[i18];
                    if (i20 < iArr3[i21]) {
                        break;
                    }
                    iArr2[i17] = i21;
                    i17 = i18;
                }
                iArr2[i17] = i15;
                int i22 = iArr2[1];
                int i23 = iArr2[i16];
                iArr2[1] = i23;
                int i24 = i7 - 2;
                int i25 = 1;
                while (true) {
                    int i26 = i25 << 1;
                    if (i26 > i24) {
                        break;
                    }
                    if (i26 < i24) {
                        int i27 = i26 + 1;
                        if (iArr3[iArr2[i27]] < iArr3[iArr2[i26]]) {
                            i26 = i27;
                        }
                    }
                    int i28 = iArr3[i23];
                    int i29 = iArr2[i26];
                    if (i28 < iArr3[i29]) {
                        break;
                    }
                    iArr2[i25] = i29;
                    i25 = i26;
                }
                iArr2[i25] = i23;
                i13++;
                iArr4[i22] = i13;
                iArr4[i14] = i13;
                int i31 = iArr3[i14];
                int i32 = iArr3[i22];
                int i33 = (i31 & (-256)) + (i32 & (-256));
                int i34 = i31 & 255;
                int i35 = i32 & 255;
                if (i34 <= i35) {
                    i34 = i35;
                }
                iArr3[i13] = i33 | (i34 + 1);
                iArr4[i13] = -1;
                i7--;
                iArr2[i7] = i13;
                int i36 = iArr3[i13];
                int i37 = i7;
                while (true) {
                    int i38 = i37 >> 1;
                    int i39 = iArr2[i38];
                    if (i36 < iArr3[i39]) {
                        iArr2[i37] = i39;
                        i37 = i38;
                    }
                }
                iArr2[i37] = i13;
            }
            z = false;
            for (int i41 = 1; i41 <= i; i41++) {
                int i42 = i41;
                int i43 = 0;
                while (true) {
                    i42 = iArr4[i42];
                    if (i42 < 0) {
                        break;
                    } else {
                        i43++;
                    }
                }
                bArr[i41 - 1] = (byte) i43;
                if (i43 > i2) {
                    z = true;
                }
            }
            if (z) {
                for (int i44 = 1; i44 < i; i44++) {
                    iArr3[i44] = ((iArr3[i44] >> 9) + 1) << 8;
                }
            }
        }
    }

    private void z() throws java.io.IOException {
        d(66);
        d(90);
        this.m = new E20.b.a(this.b);
        this.n = new E20.e(this.m);
        d(104);
        d(this.b + 48);
        this.k = 0;
        B();
    }

    public final void P() throws java.io.IOException {
        e(24, this.m.t);
        r();
        Q();
    }

    public final void Q() throws java.io.IOException {
        byte[][] bArr = this.m.g;
        int i = this.f + 2;
        int i2 = 6;
        while (true) {
            i2--;
            if (i2 < 0) {
                break;
            }
            byte[] bArr2 = bArr[i2];
            int i3 = i;
            while (true) {
                i3--;
                if (i3 >= 0) {
                    bArr2[i3] = 15;
                }
            }
        }
        int i4 = this.g;
        int i5 = i4 >= 200 ? i4 < 600 ? 3 : i4 < 1200 ? 4 : i4 < 2400 ? 5 : 6 : 2;
        R(i5, i);
        int iV = V(i5, i);
        X(i5, iV);
        a0(i5, i);
        k0();
        l0(i5, iV);
        m0(i5, i);
        o0();
    }

    public final void R(int i, int i2) {
        E20.b.a aVar = this.m;
        byte[][] bArr = aVar.g;
        int[] iArr = aVar.c;
        int i3 = this.g;
        int i4 = 0;
        for (int i5 = i; i5 > 0; i5--) {
            int i6 = i3 / i5;
            int i7 = i4 - 1;
            int i8 = i2 - 1;
            int i9 = 0;
            while (i9 < i6 && i7 < i8) {
                i7++;
                i9 += iArr[i7];
            }
            if (i7 > i4 && i5 != i && i5 != 1 && (1 & (i - i5)) != 0) {
                i9 -= iArr[i7];
                i7--;
            }
            byte[] bArr2 = bArr[i5 - 1];
            int i10 = i2;
            while (true) {
                i10--;
                if (i10 >= 0) {
                    if (i10 < i4 || i10 > i7) {
                        bArr2[i10] = 15;
                    } else {
                        bArr2[i10] = 0;
                    }
                }
            }
            i4 = i7 + 1;
            i3 -= i9;
        }
    }

    public final int V(int i, int i2) {
        byte[] bArr;
        int i3;
        E20.b bVar = this;
        E20.b.a aVar = bVar.m;
        int[][] iArr = aVar.h;
        int[] iArr2 = aVar.i;
        short[] sArr = aVar.j;
        char[] cArr = aVar.s;
        byte[] bArr2 = aVar.d;
        byte[][] bArr3 = aVar.g;
        int i4 = 0;
        byte[] bArr4 = bArr3[0];
        byte[] bArr5 = bArr3[1];
        byte[] bArr6 = bArr3[2];
        byte[] bArr7 = bArr3[3];
        int i5 = 4;
        byte[] bArr8 = bArr3[4];
        byte[] bArr9 = bArr3[5];
        int i6 = bVar.g;
        int i7 = 0;
        int i8 = 0;
        while (i7 < i5) {
            int i9 = i;
            while (true) {
                i9--;
                if (i9 < 0) {
                    break;
                }
                iArr2[i9] = i4;
                int[] iArr3 = iArr[i9];
                int i10 = i2;
                while (true) {
                    i10--;
                    if (i10 >= 0) {
                        iArr3[i10] = i4;
                    }
                }
            }
            int i11 = i4;
            i8 = i11;
            while (i11 < bVar.g) {
                int i12 = i11;
                int iMin = java.lang.Math.min(i11 + 49, i6 - 1);
                if (i == 6) {
                    int i13 = i12;
                    short s2 = 0;
                    short s3 = 0;
                    short s4 = 0;
                    short s5 = 0;
                    short s6 = 0;
                    short s7 = 0;
                    while (i13 <= iMin) {
                        char c = cArr[i13];
                        int i14 = i6;
                        short s8 = (short) (s2 + (bArr4[c] & v60.C1740a.b));
                        byte[] bArr10 = bArr4;
                        short s9 = (short) (s3 + (bArr5[c] & v60.C1740a.b));
                        short s10 = (short) (s4 + (bArr6[c] & v60.C1740a.b));
                        short s11 = (short) (s5 + (bArr7[c] & v60.C1740a.b));
                        short s12 = (short) (s6 + (bArr8[c] & v60.C1740a.b));
                        i13++;
                        s7 = (short) (s7 + (bArr9[c] & v60.C1740a.b));
                        s6 = s12;
                        bArr4 = bArr10;
                        s5 = s11;
                        s4 = s10;
                        s3 = s9;
                        s2 = s8;
                        i6 = i14;
                    }
                    bArr = bArr4;
                    i3 = i6;
                    sArr[0] = s2;
                    sArr[1] = s3;
                    sArr[2] = s4;
                    sArr[3] = s5;
                    sArr[4] = s6;
                    sArr[5] = s7;
                } else {
                    bArr = bArr4;
                    i3 = i6;
                    int i15 = i;
                    while (true) {
                        i15--;
                        if (i15 < 0) {
                            break;
                        }
                        sArr[i15] = 0;
                    }
                    for (int i16 = i12; i16 <= iMin; i16++) {
                        char c2 = cArr[i16];
                        int i17 = i;
                        while (true) {
                            i17--;
                            if (i17 >= 0) {
                                sArr[i17] = (short) (sArr[i17] + (bArr3[i17][c2] & v60.C1740a.b));
                            }
                        }
                    }
                }
                short s13 = 999999999;
                int i18 = i;
                int i19 = -1;
                while (true) {
                    i18--;
                    if (i18 < 0) {
                        break;
                    }
                    byte[] bArr11 = bArr5;
                    short s14 = sArr[i18];
                    if (s14 < s13) {
                        s13 = s14;
                        i19 = i18;
                    }
                    bArr5 = bArr11;
                }
                byte[] bArr12 = bArr5;
                iArr2[i19] = iArr2[i19] + 1;
                bArr2[i8] = (byte) i19;
                i8++;
                int[] iArr4 = iArr[i19];
                for (int i20 = i12; i20 <= iMin; i20++) {
                    char c3 = cArr[i20];
                    iArr4[c3] = iArr4[c3] + 1;
                }
                i11 = iMin + 1;
                bArr5 = bArr12;
                i6 = i3;
                bArr4 = bArr;
            }
            byte[] bArr13 = bArr4;
            byte[] bArr14 = bArr5;
            int i21 = i6;
            int i22 = 0;
            while (i22 < i) {
                x(bArr3[i22], iArr[i22], bVar.m, i2, 20);
                i22++;
                bVar = this;
            }
            i7++;
            i4 = 0;
            bVar = this;
            i5 = 4;
            bArr5 = bArr14;
            i6 = i21;
            bArr4 = bArr13;
        }
        return i8;
    }

    public final void X(int i, int i2) {
        E20.b.a aVar = this.m;
        byte[] bArr = aVar.l;
        while (true) {
            i--;
            if (i < 0) {
                break;
            } else {
                bArr[i] = (byte) i;
            }
        }
        for (int i3 = 0; i3 < i2; i3++) {
            byte b = aVar.d[i3];
            byte b2 = bArr[0];
            int i4 = 0;
            while (b != b2) {
                i4++;
                byte b3 = bArr[i4];
                bArr[i4] = b2;
                b2 = b3;
            }
            bArr[0] = b2;
            aVar.e[i3] = (byte) i4;
        }
    }

    public final void a() {
        this.n.a(this.m, this.a);
    }

    public final void a0(int i, int i2) {
        E20.b.a aVar = this.m;
        int[][] iArr = aVar.k;
        byte[][] bArr = aVar.g;
        for (int i3 = 0; i3 < i; i3++) {
            byte[] bArr2 = bArr[i3];
            int i4 = 32;
            int i5 = i2;
            int i6 = 0;
            while (true) {
                i5--;
                if (i5 >= 0) {
                    int i7 = bArr2[i5] & v60.C1740a.b;
                    if (i7 > i6) {
                        i6 = i7;
                    }
                    if (i7 < i4) {
                        i4 = i7;
                    }
                }
            }
            w(iArr[i3], bArr[i3], i4, i6, i2);
        }
    }

    public final void b() throws java.io.IOException {
        while (this.d > 0) {
            this.o.write(this.c >> 24);
            this.c <<= 8;
            this.d -= 8;
        }
    }

    public final void c(int i) throws java.io.IOException {
        e(8, (i >> 24) & 255);
        e(8, (i >> 16) & 255);
        e(8, (i >> 8) & 255);
        e(8, i & 255);
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws java.io.IOException {
        if (this.p) {
            return;
        }
        java.io.OutputStream outputStream = this.o;
        try {
            o();
            if (outputStream != null) {
                outputStream.close();
            }
        } catch (java.lang.Throwable th) {
            try {
                throw th;
            } catch (java.lang.Throwable th2) {
                if (outputStream != null) {
                    try {
                        outputStream.close();
                    } catch (java.lang.Throwable th3) {
                        th.addSuppressed(th3);
                    }
                }
                throw th2;
            }
        }
    }

    public final void d(int i) throws java.io.IOException {
        e(8, i);
    }

    public final void e(int i, int i2) throws java.io.IOException {
        java.io.OutputStream outputStream = this.o;
        int i3 = this.d;
        int i4 = this.c;
        while (i3 >= 8) {
            outputStream.write(i4 >> 24);
            i4 <<= 8;
            i3 -= 8;
        }
        this.c = (i2 << ((32 - i3) - i)) | i4;
        this.d = i3 + i;
    }

    public void finalize() throws java.lang.Throwable {
        if (!this.p) {
            java.lang.System.err.println("Unclosed BZip2CompressorOutputStream detected, will *not* close it");
        }
        super.finalize();
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws java.io.IOException {
        java.io.OutputStream outputStream = this.o;
        if (outputStream != null) {
            outputStream.flush();
        }
    }

    public final void j() throws java.io.IOException {
        d(23);
        d(114);
        d(69);
        d(56);
        d(80);
        d(144);
        c(this.k);
        b();
    }

    public final void k0() throws java.io.IOException {
        E20.b.a aVar = this.m;
        boolean[] zArr = aVar.a;
        boolean[] zArr2 = aVar.m;
        int i = 16;
        while (true) {
            i--;
            if (i < 0) {
                break;
            }
            zArr2[i] = false;
            int i2 = i * 16;
            int i3 = 16;
            while (true) {
                i3--;
                if (i3 >= 0) {
                    if (zArr[i2 + i3]) {
                        zArr2[i] = true;
                        break;
                    }
                } else {
                    break;
                }
            }
        }
        for (int i4 = 0; i4 < 16; i4++) {
            e(1, zArr2[i4] ? 1 : 0);
        }
        java.io.OutputStream outputStream = this.o;
        int i5 = this.d;
        int i6 = this.c;
        for (int i7 = 0; i7 < 16; i7++) {
            if (zArr2[i7]) {
                int i8 = i7 * 16;
                for (int i9 = 0; i9 < 16; i9++) {
                    while (i5 >= 8) {
                        outputStream.write(i6 >> 24);
                        i6 <<= 8;
                        i5 -= 8;
                    }
                    if (zArr[i8 + i9]) {
                        i6 |= 1 << (31 - i5);
                    }
                    i5++;
                }
            }
        }
        this.c = i6;
        this.d = i5;
    }

    public final void l0(int i, int i2) throws java.io.IOException {
        e(3, i);
        e(15, i2);
        java.io.OutputStream outputStream = this.o;
        byte[] bArr = this.m.e;
        int i3 = this.d;
        int i4 = this.c;
        for (int i5 = 0; i5 < i2; i5++) {
            int i6 = bArr[i5] & v60.C1740a.b;
            for (int i7 = 0; i7 < i6; i7++) {
                while (i3 >= 8) {
                    outputStream.write(i4 >> 24);
                    i4 <<= 8;
                    i3 -= 8;
                }
                i4 |= 1 << (31 - i3);
                i3++;
            }
            while (i3 >= 8) {
                outputStream.write(i4 >> 24);
                i4 <<= 8;
                i3 -= 8;
            }
            i3++;
        }
        this.c = i4;
        this.d = i3;
    }

    public final void m0(int i, int i2) throws java.io.IOException {
        byte[][] bArr = this.m.g;
        java.io.OutputStream outputStream = this.o;
        int i3 = this.d;
        int i4 = this.c;
        for (int i5 = 0; i5 < i; i5++) {
            byte[] bArr2 = bArr[i5];
            int i6 = bArr2[0] & v60.C1740a.b;
            while (i3 >= 8) {
                outputStream.write(i4 >> 24);
                i4 <<= 8;
                i3 -= 8;
            }
            i4 |= i6 << (27 - i3);
            i3 += 5;
            for (int i7 = 0; i7 < i2; i7++) {
                int i8 = bArr2[i7] & v60.C1740a.b;
                while (i6 < i8) {
                    while (i3 >= 8) {
                        outputStream.write(i4 >> 24);
                        i4 <<= 8;
                        i3 -= 8;
                    }
                    i4 |= 2 << (30 - i3);
                    i3 += 2;
                    i6++;
                }
                while (i6 > i8) {
                    while (i3 >= 8) {
                        outputStream.write(i4 >> 24);
                        i4 <<= 8;
                        i3 -= 8;
                    }
                    i4 |= 3 << (30 - i3);
                    i3 += 2;
                    i6--;
                }
                while (i3 >= 8) {
                    outputStream.write(i4 >> 24);
                    i4 <<= 8;
                    i3 -= 8;
                }
                i3++;
            }
        }
        this.c = i4;
        this.d = i3;
    }

    public void o() throws java.io.IOException {
        if (this.p) {
            return;
        }
        this.p = true;
        try {
            if (this.i > 0) {
                v0();
            }
            this.h = -1;
            g();
            j();
            this.o = null;
            this.n = null;
            this.m = null;
        } catch (java.lang.Throwable th) {
            this.o = null;
            this.n = null;
            this.m = null;
            throw th;
        }
    }

    public final void o0() throws java.io.IOException {
        E20.b.a aVar = this.m;
        byte[][] bArr = aVar.g;
        int[][] iArr = aVar.k;
        java.io.OutputStream outputStream = this.o;
        byte[] bArr2 = aVar.d;
        char[] cArr = aVar.s;
        int i = this.g;
        int i2 = this.d;
        int i3 = this.c;
        int i4 = 0;
        int i5 = 0;
        while (i4 < i) {
            int iMin = java.lang.Math.min(i4 + 49, i - 1);
            int i6 = bArr2[i5] & v60.C1740a.b;
            int[] iArr2 = iArr[i6];
            byte[] bArr3 = bArr[i6];
            while (i4 <= iMin) {
                char c = cArr[i4];
                while (i2 >= 8) {
                    outputStream.write(i3 >> 24);
                    i3 <<= 8;
                    i2 -= 8;
                }
                int i7 = bArr3[c] & v60.C1740a.b;
                i3 |= iArr2[c] << ((32 - i2) - i7);
                i2 += i7;
                i4++;
            }
            i4 = iMin + 1;
            i5++;
        }
        this.c = i3;
        this.d = i2;
    }

    public final void p0(int i) throws java.io.IOException {
        int i2 = this.h;
        if (i2 == -1) {
            this.h = i & 255;
            this.i++;
            return;
        }
        int i3 = i & 255;
        if (i2 != i3) {
            v0();
            this.i = 1;
            this.h = i3;
            return;
        }
        int i4 = this.i + 1;
        this.i = i4;
        if (i4 > 254) {
            v0();
            this.h = -1;
            this.i = 0;
        }
    }

    public final void r() {
        int i = this.a;
        E20.b.a aVar = this.m;
        boolean[] zArr = aVar.a;
        byte[] bArr = aVar.q;
        int[] iArr = aVar.r;
        char[] cArr = aVar.s;
        int[] iArr2 = aVar.c;
        byte[] bArr2 = aVar.b;
        byte[] bArr3 = aVar.f;
        int i2 = 0;
        for (int i3 = 0; i3 < 256; i3++) {
            if (zArr[i3]) {
                bArr2[i3] = (byte) i2;
                i2++;
            }
        }
        this.f = i2;
        int i4 = i2 + 1;
        for (int i5 = i4; i5 >= 0; i5--) {
            iArr2[i5] = 0;
        }
        while (true) {
            i2--;
            if (i2 < 0) {
                break;
            } else {
                bArr3[i2] = (byte) i2;
            }
        }
        int i6 = 0;
        int i7 = 0;
        for (int i8 = 0; i8 <= i; i8++) {
            byte b = bArr2[bArr[iArr[i8]] & v60.C1740a.b];
            byte b2 = bArr3[0];
            int i9 = 0;
            while (b != b2) {
                i9++;
                byte b3 = bArr3[i9];
                bArr3[i9] = b2;
                b2 = b3;
            }
            bArr3[0] = b2;
            if (i9 == 0) {
                i6++;
            } else {
                if (i6 > 0) {
                    int i10 = i6 - 1;
                    while (true) {
                        if ((i10 & 1) == 0) {
                            cArr[i7] = 0;
                            i7++;
                            iArr2[0] = iArr2[0] + 1;
                        } else {
                            cArr[i7] = 1;
                            i7++;
                            iArr2[1] = iArr2[1] + 1;
                        }
                        if (i10 < 2) {
                            break;
                        } else {
                            i10 = (i10 - 2) >> 1;
                        }
                    }
                    i6 = 0;
                }
                int i11 = i9 + 1;
                cArr[i7] = (char) i11;
                i7++;
                iArr2[i11] = iArr2[i11] + 1;
            }
        }
        if (i6 > 0) {
            int i12 = i6 - 1;
            while (true) {
                if ((i12 & 1) == 0) {
                    cArr[i7] = 0;
                    i7++;
                    iArr2[0] = iArr2[0] + 1;
                } else {
                    cArr[i7] = 1;
                    i7++;
                    iArr2[1] = iArr2[1] + 1;
                }
                if (i12 < 2) {
                    break;
                } else {
                    i12 = (i12 - 2) >> 1;
                }
            }
        }
        cArr[i7] = (char) i4;
        iArr2[i4] = iArr2[i4] + 1;
        this.g = i7 + 1;
    }

    public final int s() {
        return this.b;
    }

    public final void v0() throws java.io.IOException {
        int i = this.a;
        if (i >= this.l) {
            g();
            B();
            v0();
            return;
        }
        int i2 = this.h;
        E20.b.a aVar = this.m;
        aVar.a[i2] = true;
        byte b = (byte) i2;
        int i3 = this.i;
        this.e.f(i2, i3);
        if (i3 == 1) {
            aVar.q[i + 2] = b;
            this.a = i + 1;
            return;
        }
        if (i3 == 2) {
            byte[] bArr = aVar.q;
            int i4 = i + 2;
            bArr[i4] = b;
            bArr[i + 3] = b;
            this.a = i4;
            return;
        }
        if (i3 == 3) {
            byte[] bArr2 = aVar.q;
            bArr2[i + 2] = b;
            int i5 = i + 3;
            bArr2[i5] = b;
            bArr2[i + 4] = b;
            this.a = i5;
            return;
        }
        int i6 = i3 - 4;
        aVar.a[i6] = true;
        byte[] bArr3 = aVar.q;
        bArr3[i + 2] = b;
        bArr3[i + 3] = b;
        bArr3[i + 4] = b;
        int i7 = i + 5;
        bArr3[i7] = b;
        bArr3[i + 6] = (byte) i6;
        this.a = i7;
    }

    @Override // java.io.OutputStream
    public void write(int i) throws java.io.IOException {
        if (this.p) {
            throw new java.io.IOException("Closed");
        }
        p0(i);
    }

    public b(java.io.OutputStream outputStream, int i) throws java.io.IOException {
        this.e = new E20.f();
        this.h = -1;
        if (i < 1) {
            throw new java.lang.IllegalArgumentException("blockSize(" + i + ") < 1");
        }
        if (i <= 9) {
            this.b = i;
            this.o = outputStream;
            this.l = (i * E20.c.A1) - 20;
            z();
            return;
        }
        throw new java.lang.IllegalArgumentException("blockSize(" + i + ") > 9");
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) throws java.io.IOException {
        if (i < 0) {
            throw new java.lang.IndexOutOfBoundsException("offs(" + i + ") < 0.");
        }
        if (i2 < 0) {
            throw new java.lang.IndexOutOfBoundsException("len(" + i2 + ") < 0.");
        }
        int i3 = i + i2;
        if (i3 <= bArr.length) {
            if (this.p) {
                throw new java.io.IOException("Stream closed");
            }
            while (i < i3) {
                p0(bArr[i]);
                i++;
            }
            return;
        }
        throw new java.lang.IndexOutOfBoundsException("offs(" + i + ") + len(" + i2 + ") > buf.length(" + bArr.length + ").");
    }
}
