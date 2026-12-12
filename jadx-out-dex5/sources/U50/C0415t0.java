package U50;

/* renamed from: U50.t0, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0415t0 extends U50.AbstractC0411r0 {
    public static final long h = 2147483648L;
    public static final int i = 256;
    public static final int[] j = new int[0];
    public static final byte[] k = new byte[0];
    public long b;
    public final long[] c;
    public int[][] d;
    public byte[][] e;
    public byte[][] f;
    public byte[] g;

    /* renamed from: U50.t0$a */
    public class a extends U50.AbstractC0411r0.a {
        public int d;
        public int e;

        /* renamed from: U50.t0$a$a, reason: collision with other inner class name */
        public class C0070a extends U50.AbstractC0411r0.b {
            public C0070a() {
            }

            @Override // U50.AbstractC0411r0.b
            public void b() {
                this.a.J0(U50.C0415t0.this.d[U50.C0415t0.a.this.d], r2.e - 5);
            }
        }

        public a() {
            super();
        }

        @Override // U50.AbstractC0411r0.a
        public U50.AbstractC0411r0.b a() {
            return new U50.C0415t0.a.C0070a();
        }

        @Override // U50.AbstractC0411r0.a
        /* renamed from: b */
        public U50.AbstractC0411r0.b next() {
            while (true) {
                int i = this.d;
                U50.C0415t0 c0415t0 = U50.C0415t0.this;
                int[][] iArr = c0415t0.d;
                if (i >= iArr.length) {
                    throw new java.util.NoSuchElementException();
                }
                int i2 = this.e;
                if (i2 < iArr[i].length) {
                    long jG = v60.I.g(c0415t0.e[i], (i2 / 5) * 4);
                    if ((U50.C0415t0.h & jG) != 0) {
                        jG = v60.I.h(U50.C0415t0.this.g, ((int) (jG & (-2147483649L))) * 8);
                    }
                    U50.AbstractC0411r0.b bVar = this.a;
                    bVar.b = jG;
                    this.e += 5;
                    this.b++;
                    return bVar;
                }
                this.e = 0;
                this.d = i + 1;
            }
        }

        public /* synthetic */ a(U50.C0415t0 c0415t0, U50.C0415t0.a aVar) {
            this();
        }
    }

    public C0415t0(java.io.InputStream inputStream) throws java.io.IOException {
        long j2;
        byte[] bArr = new byte[1024];
        v60.A.c(inputStream, bArr, 0, 1024);
        this.c = new long[256];
        for (int i2 = 0; i2 < 256; i2++) {
            this.c[i2] = v60.I.g(bArr, i2 * 4);
        }
        this.b = this.c[255];
        this.d = new int[256][];
        this.e = new byte[256][];
        this.f = new byte[256][];
        for (int i3 = 0; i3 < 256; i3++) {
            if (i3 == 0) {
                j2 = this.c[i3];
            } else {
                long[] jArr = this.c;
                j2 = jArr[i3] - jArr[i3 - 1];
            }
            if (j2 == 0) {
                this.d[i3] = j;
                byte[][] bArr2 = this.e;
                byte[] bArr3 = k;
                bArr2[i3] = bArr3;
                this.f[i3] = bArr3;
            } else {
                if (j2 < 0) {
                    throw new java.io.IOException(java.text.MessageFormat.format(P50.a.d().j5, java.lang.Long.valueOf(j2)));
                }
                long j3 = 20 * j2;
                if (j3 > 2147483639) {
                    throw new java.io.IOException(P50.a.d().k5);
                }
                int i4 = (int) j3;
                byte[] bArr4 = new byte[i4];
                int i5 = i4 >>> 2;
                int[] iArr = new int[i5];
                v60.A.c(inputStream, bArr4, 0, i4);
                for (int i6 = 0; i6 < i5; i6++) {
                    iArr[i6] = v60.I.c(bArr4, i6 << 2);
                }
                this.d[i3] = iArr;
                int i7 = (int) (j2 * 4);
                this.e[i3] = new byte[i7];
                this.f[i3] = new byte[i7];
            }
        }
        for (int i8 = 0; i8 < 256; i8++) {
            byte[] bArr5 = this.f[i8];
            v60.A.c(inputStream, bArr5, 0, bArr5.length);
        }
        int i9 = 0;
        for (int i10 = 0; i10 < 256; i10++) {
            byte[] bArr6 = this.e[i10];
            v60.A.c(inputStream, bArr6, 0, bArr6.length);
            for (int i11 = 0; i11 < bArr6.length; i11 += 4) {
                if (bArr6[i11] < 0) {
                    i9++;
                }
            }
        }
        if (i9 > 0) {
            byte[] bArr7 = new byte[i9 * 8];
            this.g = bArr7;
            v60.A.c(inputStream, bArr7, 0, bArr7.length);
        } else {
            this.g = k;
        }
        byte[] bArr8 = new byte[20];
        this.a = bArr8;
        v60.A.c(inputStream, bArr8, 0, bArr8.length);
    }

    private static int A(int i2) {
        return (i2 << 2) + i2;
    }

    private int w(long j2) {
        int iBinarySearch = java.util.Arrays.binarySearch(this.c, j2 + 1);
        if (iBinarySearch < 0) {
            return -(iBinarySearch + 1);
        }
        long j3 = this.c[iBinarySearch];
        while (iBinarySearch > 0 && j3 == this.c[iBinarySearch - 1]) {
            iBinarySearch--;
        }
        return iBinarySearch;
    }

    private int y(long j2, int i2) {
        return (int) (j2 - (i2 > 0 ? this.c[i2 - 1] : 0L));
    }

    @Override // U50.AbstractC0411r0
    public long c(e60.AbstractC0782b abstractC0782b) throws H50.C0260v {
        int iB = abstractC0782b.B();
        int iV = v(abstractC0782b, iB);
        if (iV != -1) {
            return v60.I.g(this.f[iB], iV << 2);
        }
        throw new H50.C0260v(abstractC0782b.e(), "unknown");
    }

    @Override // U50.AbstractC0411r0
    public long d(e60.AbstractC0782b abstractC0782b) {
        int iB = abstractC0782b.B();
        int iV = v(abstractC0782b, iB);
        if (iV == -1) {
            return -1L;
        }
        return z(iB, iV);
    }

    @Override // U50.AbstractC0411r0
    public long h() {
        return this.b;
    }

    @Override // U50.AbstractC0411r0, java.lang.Iterable
    public java.util.Iterator<U50.AbstractC0411r0.b> iterator() {
        return new U50.C0415t0.a(this, null);
    }

    @Override // U50.AbstractC0411r0
    public e60.M k(long j2) {
        int iW = w(j2);
        int iY = y(j2, iW);
        return e60.M.I0(this.d[iW], (iY << 2) + iY);
    }

    @Override // U50.AbstractC0411r0
    public long l(long j2) {
        int iW = w(j2);
        return z(iW, y(j2, iW));
    }

    @Override // U50.AbstractC0411r0
    public long m() {
        return this.g.length / 8;
    }

    @Override // U50.AbstractC0411r0
    public boolean n() {
        return true;
    }

    @Override // U50.AbstractC0411r0
    public void u(java.util.Set<e60.M> set, e60.C0780a c0780a, int i2) throws java.io.IOException {
        int[] iArr = this.d[c0780a.e()];
        int length = this.e[c0780a.e()].length >>> 2;
        if (length == 0) {
            return;
        }
        int i3 = 0;
        int i4 = length;
        do {
            int i5 = (i3 + i4) >>> 1;
            int iO = c0780a.o(iArr, A(i5));
            if (iO < 0) {
                i4 = i5;
            } else {
                if (iO == 0) {
                    while (i5 > 0 && c0780a.o(iArr, A(i5 - 1)) == 0) {
                        i5--;
                    }
                    while (i5 < length && c0780a.o(iArr, A(i5)) == 0) {
                        set.add(e60.M.I0(iArr, A(i5)));
                        if (set.size() > i2) {
                            return;
                        } else {
                            i5++;
                        }
                    }
                    return;
                }
                i3 = i5 + 1;
            }
        } while (i3 < i4);
    }

    public final int v(e60.AbstractC0782b abstractC0782b, int i2) {
        int[] iArr = this.d[i2];
        int length = this.e[i2].length >>> 2;
        if (length == 0) {
            return -1;
        }
        int i3 = 0;
        do {
            int i4 = (i3 + length) >>> 1;
            int iD = abstractC0782b.d(iArr, (i4 << 2) + i4);
            if (iD < 0) {
                length = i4;
            } else {
                if (iD == 0) {
                    return i4;
                }
                i3 = i4 + 1;
            }
        } while (i3 < length);
        return -1;
    }

    public final long z(int i2, int i3) {
        long jG = v60.I.g(this.e[i2], i3 << 2);
        return (h & jG) != 0 ? v60.I.h(this.g, ((int) (jG & (-2147483649L))) * 8) : jG;
    }
}
