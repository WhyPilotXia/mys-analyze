package N20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class b extends C20.b implements Y20.s {
    public static final long o = 2726488792L;
    public static final int p = 255;
    public static final int q = 0;
    public static final int r = 1;
    public static final int s = 254;
    public static final int t = 2;
    public static final int u = 127;
    public static final int v = 253;
    public static final byte[] w = {-1, 6, 0, 0, 115, 78, 97, 80, 112, 89};
    public long b;
    public final Y20.m c;
    public final java.io.PushbackInputStream d;
    public final N20.d e;
    public N20.f f;
    public final byte[] g;
    public boolean h;
    public boolean i;
    public int j;
    public long k;
    public final int l;
    public final N20.e m;
    public final Y20.f.b n;

    public b(java.io.InputStream inputStream) throws java.io.IOException {
        this(inputStream, N20.d.STANDARD);
    }

    public static long P(long j) {
        long j2 = (j - o) & 4294967295L;
        return ((j2 << 15) | (j2 >> 17)) & 4294967295L;
    }

    public static boolean j(byte[] bArr, int i) {
        byte[] bArr2 = w;
        if (i < bArr2.length) {
            return false;
        }
        if (bArr.length > bArr2.length) {
            byte[] bArr3 = new byte[bArr2.length];
            java.lang.System.arraycopy(bArr, 0, bArr3, 0, bArr2.length);
            bArr = bArr3;
        }
        return java.util.Arrays.equals(bArr, bArr2);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int s(byte[] bArr, int i, int i2) throws java.io.IOException {
        int i3;
        int i4 = -1;
        if (!this.i) {
            N20.f fVar = this.f;
            if (fVar != null) {
                long jE = fVar.e();
                i3 = this.f.read(bArr, i, i2);
                if (i3 == -1) {
                    this.f.close();
                    this.f = null;
                } else {
                    d(this.f.e() - jE);
                }
            }
            if (i4 > 0) {
                this.m.update(bArr, i, i4);
            }
            return i4;
        }
        int iMin = java.lang.Math.min(this.j, i2);
        if (iMin == 0) {
            return -1;
        }
        i3 = this.d.read(bArr, i, iMin);
        if (i3 != -1) {
            this.j -= i3;
            c(i3);
        }
        i4 = i3;
        if (i4 > 0) {
        }
        return i4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int w() throws java.io.IOException {
        int i = this.d.read();
        if (i == -1) {
            return -1;
        }
        c(1);
        return i & 255;
    }

    public final void B() throws java.io.IOException {
        int iX = x();
        if (iX < 0) {
            throw new java.io.IOException("Found illegal chunk with negative size");
        }
        long j = iX;
        long jM = Y20.r.m(this.d, j);
        d(jM);
        if (jM != j) {
            throw new java.io.IOException("Premature end of stream");
        }
    }

    public final void Q() throws java.io.IOException {
        long j = this.k;
        if (j >= 0 && j != this.m.getValue()) {
            throw new java.io.IOException("Checksum verification failed");
        }
        this.k = -1L;
        this.m.reset();
    }

    @Override // Y20.s
    public long a() {
        return this.c.d() - this.b;
    }

    @Override // java.io.InputStream
    public int available() throws java.io.IOException {
        if (this.i) {
            return java.lang.Math.min(this.j, this.d.available());
        }
        N20.f fVar = this.f;
        if (fVar != null) {
            return fVar.available();
        }
        return 0;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws java.io.IOException {
        try {
            N20.f fVar = this.f;
            if (fVar != null) {
                fVar.close();
                this.f = null;
            }
        } finally {
            this.d.close();
        }
    }

    public final long o() throws java.io.IOException {
        byte[] bArr = new byte[4];
        int iH = Y20.r.h(this.d, bArr);
        c(iH);
        if (iH == 4) {
            return Y20.f.e(bArr);
        }
        throw new java.io.IOException("Premature end of stream");
    }

    public final void r() throws java.io.IOException {
        Q();
        this.i = false;
        int iW = w();
        if (iW == -1) {
            this.h = true;
            return;
        }
        if (iW == 255) {
            this.d.unread(iW);
            this.b++;
            f(1L);
            z();
            r();
            return;
        }
        if (iW == 254 || (iW > 127 && iW <= 253)) {
            B();
            r();
            return;
        }
        if (iW >= 2 && iW <= 127) {
            throw new java.io.IOException("Unskippable chunk with type " + iW + " (hex " + java.lang.Integer.toHexString(iW) + ") detected.");
        }
        if (iW == 1) {
            this.i = true;
            int iX = x() - 4;
            this.j = iX;
            if (iX < 0) {
                throw new java.io.IOException("Found illegal chunk with negative size");
            }
            this.k = P(o());
            return;
        }
        if (iW != 0) {
            throw new java.io.IOException("Unknown chunk type " + iW + " detected.");
        }
        boolean zUsesChecksumWithCompressedChunks = this.e.usesChecksumWithCompressedChunks();
        long jX = x() - (zUsesChecksumWithCompressedChunks ? 4L : 0L);
        if (jX < 0) {
            throw new java.io.IOException("Found illegal chunk with negative size");
        }
        if (zUsesChecksumWithCompressedChunks) {
            this.k = P(o());
        } else {
            this.k = -1L;
        }
        N20.f fVar = new N20.f(new Y20.d(this.d, jX), this.l);
        this.f = fVar;
        d(fVar.e());
    }

    @Override // java.io.InputStream
    public int read() throws java.io.IOException {
        if (read(this.g, 0, 1) == -1) {
            return -1;
        }
        return this.g[0] & v60.C1740a.b;
    }

    public final int x() throws java.io.IOException {
        return (int) Y20.f.b(this.n, 3);
    }

    public final void z() throws java.io.IOException {
        byte[] bArr = new byte[10];
        int iH = Y20.r.h(this.d, bArr);
        c(iH);
        if (10 != iH || !j(bArr, 10)) {
            throw new java.io.IOException("Not a framed Snappy stream");
        }
    }

    public b(java.io.InputStream inputStream, N20.d dVar) throws java.io.IOException {
        this(inputStream, 32768, dVar);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws java.io.IOException {
        if (i2 == 0) {
            return 0;
        }
        int iS = s(bArr, i, i2);
        if (iS != -1) {
            return iS;
        }
        r();
        if (this.h) {
            return -1;
        }
        return s(bArr, i, i2);
    }

    public b(java.io.InputStream inputStream, int i, N20.d dVar) throws java.io.IOException {
        this.g = new byte[1];
        this.k = -1L;
        this.m = new N20.e();
        this.n = new Y20.f.b() { // from class: N20.a
            @Override // Y20.f.b
            public final int a() {
                return this.a.w();
            }
        };
        if (i > 0) {
            Y20.m mVar = new Y20.m(inputStream);
            this.c = mVar;
            this.d = new java.io.PushbackInputStream(mVar, 1);
            this.l = i;
            this.e = dVar;
            if (dVar.hasStreamIdentifier()) {
                z();
                return;
            }
            return;
        }
        throw new java.lang.IllegalArgumentException("blockSize must be bigger than 0");
    }
}
