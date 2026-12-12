package I20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class e extends C20.b implements Y20.s {
    public static final byte[] p = {4, 34, 77, 24};
    public static final byte[] q = {42, 77, 24};
    public static final byte r = 80;
    public static final int s = 192;
    public static final int t = 64;
    public static final int u = 32;
    public static final int v = 16;
    public static final int w = 8;
    public static final int x = 4;
    public static final int y = 112;
    public static final int z = Integer.MIN_VALUE;
    public final byte[] b;
    public final Y20.f.b c;
    public final Y20.m d;
    public final boolean e;
    public boolean f;
    public boolean g;
    public boolean h;
    public boolean i;
    public java.io.InputStream j;
    public boolean k;
    public boolean l;
    public final I20.g m;
    public final I20.g n;
    public byte[] o;

    public e(java.io.InputStream inputStream) throws java.io.IOException {
        this(inputStream, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int P() throws java.io.IOException {
        int i = this.d.read();
        if (i == -1) {
            return -1;
        }
        c(1);
        return i & 255;
    }

    public static boolean r(byte[] bArr) {
        if ((bArr[0] & 80) != 80) {
            return false;
        }
        for (int i = 1; i < 4; i++) {
            if (bArr[i] != q[i - 1]) {
                return false;
            }
        }
        return true;
    }

    public static boolean s(byte[] bArr, int i) {
        byte[] bArr2 = p;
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

    public final int B(byte[] bArr, int i, int i2) throws java.io.IOException {
        if (this.l) {
            int i3 = this.j.read(bArr, i, i2);
            c(i3);
            return i3;
        }
        I20.a aVar = (I20.a) this.j;
        long jE = aVar.e();
        int i4 = this.j.read(bArr, i, i2);
        d(aVar.e() - jE);
        return i4;
    }

    public final boolean Q(boolean z2) throws java.io.IOException {
        java.lang.String str = z2 ? "Not a LZ4 frame stream" : "LZ4 frame stream followed by garbage";
        byte[] bArr = new byte[4];
        int iH = Y20.r.h(this.d, bArr);
        c(iH);
        if (iH == 0 && !z2) {
            this.k = true;
            return false;
        }
        if (4 != iH) {
            throw new java.io.IOException(str);
        }
        int iR = R(bArr);
        if (iR == 0 && !z2) {
            this.k = true;
            return false;
        }
        if (4 == iR && s(bArr, 4)) {
            return true;
        }
        throw new java.io.IOException(str);
    }

    public final int R(byte[] bArr) throws java.io.IOException {
        int iH = 4;
        while (iH == 4 && r(bArr)) {
            long jB = Y20.f.b(this.c, 4);
            if (jB < 0) {
                throw new java.io.IOException("Found illegal skippable frame with negative size");
            }
            long jM = Y20.r.m(this.d, jB);
            d(jM);
            if (jB != jM) {
                throw new java.io.IOException("Premature end of stream while skipping frame");
            }
            iH = Y20.r.h(this.d, bArr);
            c(iH);
        }
        return iH;
    }

    public final void V(I20.g gVar, java.lang.String str) throws java.io.IOException {
        byte[] bArr = new byte[4];
        int iH = Y20.r.h(this.d, bArr);
        c(iH);
        if (4 != iH) {
            throw new java.io.IOException("Premature end of stream while reading " + str + " checksum");
        }
        if (gVar.getValue() == Y20.f.e(bArr)) {
            return;
        }
        throw new java.io.IOException(str + " checksum mismatch.");
    }

    public final void X() throws java.io.IOException {
        if (this.i) {
            V(this.m, "content");
        }
        this.m.reset();
    }

    @Override // Y20.s
    public long a() {
        return this.d.d();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws java.io.IOException {
        try {
            java.io.InputStream inputStream = this.j;
            if (inputStream != null) {
                inputStream.close();
                this.j = null;
            }
        } finally {
            this.d.close();
        }
    }

    public final void j(byte[] bArr, int i, int i2) {
        int iMin = java.lang.Math.min(i2, this.o.length);
        if (iMin > 0) {
            byte[] bArr2 = this.o;
            int length = bArr2.length - iMin;
            if (length > 0) {
                java.lang.System.arraycopy(bArr2, iMin, bArr2, 0, length);
            }
            java.lang.System.arraycopy(bArr, i, this.o, length, iMin);
        }
    }

    public final void o(boolean z2) throws java.io.IOException {
        if (Q(z2)) {
            z();
            x();
        }
    }

    @Override // java.io.InputStream
    public int read() throws java.io.IOException {
        if (read(this.b, 0, 1) == -1) {
            return -1;
        }
        return this.b[0] & v60.C1740a.b;
    }

    public final void w() throws java.io.IOException {
        java.io.InputStream inputStream = this.j;
        if (inputStream != null) {
            inputStream.close();
            this.j = null;
            if (this.f) {
                V(this.n, "block");
                this.n.reset();
            }
        }
    }

    public final void x() throws java.io.IOException {
        w();
        long jB = Y20.f.b(this.c, 4);
        boolean z2 = ((-2147483648L) & jB) != 0;
        int i = (int) (jB & 2147483647L);
        if (i < 0) {
            throw new java.io.IOException("Found illegal block with negative size");
        }
        if (i == 0) {
            X();
            if (this.e) {
                o(false);
                return;
            } else {
                this.k = true;
                return;
            }
        }
        java.io.InputStream dVar = new Y20.d(this.d, i);
        if (this.f) {
            dVar = new Y20.j(this.n, dVar);
        }
        if (z2) {
            this.l = true;
            this.j = dVar;
            return;
        }
        this.l = false;
        I20.a aVar = new I20.a(dVar);
        if (this.g) {
            aVar.o(this.o);
        }
        this.j = aVar;
    }

    public final void z() throws java.io.IOException {
        int iP = P();
        if (iP == -1) {
            throw new java.io.IOException("Premature end of stream while reading frame flags");
        }
        this.m.update(iP);
        if ((iP & 192) != 64) {
            throw new java.io.IOException("Unsupported version " + (iP >> 6));
        }
        boolean z2 = (iP & 32) == 0;
        this.g = z2;
        if (!z2) {
            this.o = null;
        } else if (this.o == null) {
            this.o = new byte[65536];
        }
        this.f = (iP & 16) != 0;
        this.h = (iP & 8) != 0;
        this.i = (iP & 4) != 0;
        int iP2 = P();
        if (iP2 == -1) {
            throw new java.io.IOException("Premature end of stream while reading frame BD byte");
        }
        this.m.update(iP2);
        if (this.h) {
            byte[] bArr = new byte[8];
            int iH = Y20.r.h(this.d, bArr);
            c(iH);
            if (8 != iH) {
                throw new java.io.IOException("Premature end of stream while reading content size");
            }
            this.m.update(bArr, 0, 8);
        }
        int iP3 = P();
        if (iP3 == -1) {
            throw new java.io.IOException("Premature end of stream while reading frame header checksum");
        }
        int value = (int) ((this.m.getValue() >> 8) & 255);
        this.m.reset();
        if (iP3 != value) {
            throw new java.io.IOException("Frame header checksum mismatch");
        }
    }

    public e(java.io.InputStream inputStream, boolean z2) throws java.io.IOException {
        this.b = new byte[1];
        this.c = new Y20.f.b() { // from class: I20.d
            @Override // Y20.f.b
            public final int a() {
                return this.a.P();
            }
        };
        this.m = new I20.g();
        this.n = new I20.g();
        this.d = new Y20.m(inputStream);
        this.e = z2;
        o(true);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws java.io.IOException {
        if (i2 == 0) {
            return 0;
        }
        if (this.k) {
            return -1;
        }
        int iB = B(bArr, i, i2);
        if (iB == -1) {
            x();
            if (!this.k) {
                iB = B(bArr, i, i2);
            }
        }
        if (iB != -1) {
            if (this.g) {
                j(bArr, i, iB);
            }
            if (this.i) {
                this.m.update(bArr, i, iB);
            }
        }
        return iB;
    }
}
