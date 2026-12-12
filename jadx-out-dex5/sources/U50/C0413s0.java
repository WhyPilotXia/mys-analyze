package U50;

/* renamed from: U50.s0, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0413s0 extends U50.AbstractC0411r0 {
    public static final int e = 1024;
    public final long[] b;
    public byte[][] c;
    public long d;

    /* renamed from: U50.s0$a */
    public class a extends U50.AbstractC0411r0.a {
        public int d;
        public int e;

        /* renamed from: U50.s0$a$a, reason: collision with other inner class name */
        public class C0069a extends U50.AbstractC0411r0.b {
            public C0069a() {
            }

            @Override // U50.AbstractC0411r0.b
            public void b() {
                this.a.H0(U50.C0413s0.this.c[U50.C0413s0.a.this.d], r2.e - 20);
            }
        }

        public a() {
            super();
        }

        @Override // U50.AbstractC0411r0.a
        public U50.AbstractC0411r0.b a() {
            return new U50.C0413s0.a.C0069a();
        }

        @Override // U50.AbstractC0411r0.a
        /* renamed from: b */
        public U50.AbstractC0411r0.b next() {
            while (true) {
                int i = this.d;
                byte[][] bArr = U50.C0413s0.this.c;
                if (i >= bArr.length) {
                    throw new java.util.NoSuchElementException();
                }
                byte[] bArr2 = bArr[i];
                if (bArr2 != null) {
                    int i2 = this.e;
                    if (i2 < bArr2.length) {
                        this.a.b = v60.I.g(bArr2, i2);
                        this.e += 24;
                        this.b++;
                        return this.a;
                    }
                    this.e = 0;
                }
                this.d = i + 1;
            }
        }

        public /* synthetic */ a(U50.C0413s0 c0413s0, U50.C0413s0.a aVar) {
            this();
        }
    }

    public C0413s0(java.io.InputStream inputStream, byte[] bArr) throws java.io.IOException {
        long[] jArr;
        byte[] bArr2 = new byte[1024];
        java.lang.System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        v60.A.c(inputStream, bArr2, bArr.length, 1024 - bArr.length);
        this.b = new long[256];
        int i = 0;
        while (true) {
            jArr = this.b;
            if (i >= jArr.length) {
                break;
            }
            jArr[i] = v60.I.g(bArr2, i * 4);
            i++;
        }
        this.c = new byte[jArr.length][];
        int i2 = 0;
        while (true) {
            long[] jArr2 = this.b;
            if (i2 >= jArr2.length) {
                this.d = jArr2[255];
                byte[] bArr3 = new byte[20];
                this.a = bArr3;
                v60.A.c(inputStream, bArr3, 0, bArr3.length);
                return;
            }
            long j = i2 == 0 ? jArr2[i2] : jArr2[i2] - jArr2[i2 - 1];
            if (j > 0) {
                long j2 = j * 24;
                if (j2 > 2147483639) {
                    throw new java.io.IOException(P50.a.d().k5);
                }
                byte[] bArr4 = new byte[(int) j2];
                this.c[i2] = bArr4;
                v60.A.c(inputStream, bArr4, 0, bArr4.length);
            }
            i2++;
        }
    }

    public static int y(int i) {
        return (i * 24) + 4;
    }

    @Override // U50.AbstractC0411r0
    public long c(e60.AbstractC0782b abstractC0782b) {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // U50.AbstractC0411r0
    public long d(e60.AbstractC0782b abstractC0782b) {
        byte[] bArr = this.c[abstractC0782b.B()];
        if (bArr == null) {
            return -1L;
        }
        int length = bArr.length / 24;
        int i = 0;
        do {
            int i2 = (i + length) >>> 1;
            int iY = y(i2);
            int iC = abstractC0782b.c(bArr, iY);
            if (iC < 0) {
                length = i2;
            } else {
                if (iC == 0) {
                    int i3 = bArr[iY - 4] & v60.C1740a.b;
                    int i4 = bArr[iY - 3] & v60.C1740a.b;
                    return ((bArr[iY - 2] & v60.C1740a.b) << 8) | (i3 << 24) | (i4 << 16) | (bArr[iY - 1] & v60.C1740a.b);
                }
                i = i2 + 1;
            }
        } while (i < length);
        return -1L;
    }

    @Override // U50.AbstractC0411r0
    public long h() {
        return this.d;
    }

    @Override // U50.AbstractC0411r0, java.lang.Iterable
    public java.util.Iterator<U50.AbstractC0411r0.b> iterator() {
        return new U50.C0413s0.a(this, null);
    }

    @Override // U50.AbstractC0411r0
    public e60.M k(long j) {
        int iV = v(j);
        return e60.M.w0(this.c[iV], y(w(j, iV)));
    }

    @Override // U50.AbstractC0411r0
    public long l(long j) {
        int iV = v(j);
        return v60.I.g(this.c[iV], w(j, iV) * 24);
    }

    @Override // U50.AbstractC0411r0
    public long m() {
        java.util.Iterator<U50.AbstractC0411r0.b> it = iterator();
        long j = 0;
        while (it.hasNext()) {
            if (it.next().c() >= 2147483647L) {
                j++;
            }
        }
        return j;
    }

    @Override // U50.AbstractC0411r0
    public boolean n() {
        return false;
    }

    @Override // U50.AbstractC0411r0
    public void u(java.util.Set<e60.M> set, e60.C0780a c0780a, int i) throws java.io.IOException {
        byte[] bArr = this.c[c0780a.e()];
        if (bArr == null) {
            return;
        }
        int length = bArr.length / 24;
        int i2 = 0;
        int i3 = length;
        do {
            int i4 = (i2 + i3) >>> 1;
            int iN = c0780a.n(bArr, y(i4));
            if (iN < 0) {
                i3 = i4;
            } else {
                if (iN == 0) {
                    while (i4 > 0 && c0780a.n(bArr, y(i4 - 1)) == 0) {
                        i4--;
                    }
                    while (i4 < length && c0780a.n(bArr, y(i4)) == 0) {
                        set.add(e60.M.w0(bArr, y(i4)));
                        if (set.size() > i) {
                            return;
                        } else {
                            i4++;
                        }
                    }
                    return;
                }
                i2 = i4 + 1;
            }
        } while (i2 < i3);
    }

    public final int v(long j) {
        int iBinarySearch = java.util.Arrays.binarySearch(this.b, j + 1);
        if (iBinarySearch < 0) {
            return -(iBinarySearch + 1);
        }
        long j2 = this.b[iBinarySearch];
        while (iBinarySearch > 0 && j2 == this.b[iBinarySearch - 1]) {
            iBinarySearch--;
        }
        return iBinarySearch;
    }

    public final int w(long j, int i) {
        return (int) (j - (i > 0 ? this.b[i - 1] : 0L));
    }
}
