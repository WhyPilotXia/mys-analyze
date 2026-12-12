package J20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class b extends C20.b implements Y20.s {
    public final int b;
    public final byte[] c;
    public int d;
    public int e;
    public final Y20.m f;
    public long g;
    public int h;
    public int i;
    public final byte[] j = new byte[1];
    public final Y20.f.b k = new Y20.f.b() { // from class: J20.a
        @Override // Y20.f.b
        public final int a() {
            return this.a.x();
        }
    };

    public b(java.io.InputStream inputStream, int i) throws java.io.IOException {
        this.f = new Y20.m(inputStream);
        if (i <= 0) {
            throw new java.lang.IllegalArgumentException("windowSize must be bigger than 0");
        }
        this.b = i;
        this.c = new byte[i * 3];
        this.e = 0;
        this.d = 0;
        this.g = 0L;
    }

    public final void B(int i, long j) {
        if (i <= 0 || i > this.d) {
            throw new java.lang.IllegalArgumentException("offset must be bigger than 0 but not bigger than the number of bytes available for back-references");
        }
        if (j < 0) {
            throw new java.lang.IllegalArgumentException("length must not be negative");
        }
        this.h = i;
        this.g = j;
    }

    public final void P(long j) {
        if (j < 0) {
            throw new java.lang.IllegalArgumentException("length must not be negative");
        }
        this.g = j;
    }

    public final void Q(int i) {
        int iMin = java.lang.Math.min((int) java.lang.Math.min(i, this.g), this.c.length - this.d);
        if (iMin != 0) {
            int i2 = this.h;
            if (i2 == 1) {
                byte[] bArr = this.c;
                int i3 = this.d;
                java.util.Arrays.fill(bArr, i3, i3 + iMin, bArr[i3 - 1]);
                this.d += iMin;
            } else if (iMin < i2) {
                byte[] bArr2 = this.c;
                int i4 = this.d;
                java.lang.System.arraycopy(bArr2, i4 - i2, bArr2, i4, iMin);
                this.d += iMin;
            } else {
                int i5 = iMin / i2;
                for (int i6 = 0; i6 < i5; i6++) {
                    byte[] bArr3 = this.c;
                    int i7 = this.d;
                    int i8 = this.h;
                    java.lang.System.arraycopy(bArr3, i7 - i8, bArr3, i7, i8);
                    this.d += this.h;
                }
                int i9 = this.h;
                int i10 = iMin - (i5 * i9);
                if (i10 > 0) {
                    byte[] bArr4 = this.c;
                    int i11 = this.d;
                    java.lang.System.arraycopy(bArr4, i11 - i9, bArr4, i11, i10);
                    this.d += i10;
                }
            }
        }
        this.g -= iMin;
    }

    public final void R(int i) throws java.io.IOException {
        int iMin = java.lang.Math.min((int) java.lang.Math.min(i, this.g), this.c.length - this.d);
        int i2 = iMin > 0 ? Y20.r.i(this.f, this.c, this.d, iMin) : 0;
        c(i2);
        if (iMin != i2) {
            throw new java.io.IOException("Premature end of stream reading literal");
        }
        this.d += iMin;
        this.g -= iMin;
    }

    @Override // Y20.s
    public long a() {
        return this.f.d();
    }

    @Override // java.io.InputStream
    public int available() {
        return this.d - this.e;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws java.io.IOException {
        this.f.close();
    }

    public int g() {
        return this.i;
    }

    public final boolean j() {
        return this.g > 0;
    }

    public void o(byte[] bArr) {
        if (this.d != 0) {
            throw new java.lang.IllegalStateException("The stream has already been read from, can't prefill anymore");
        }
        int iMin = java.lang.Math.min(this.b, bArr.length);
        java.lang.System.arraycopy(bArr, bArr.length - iMin, this.c, 0, iMin);
        this.d += iMin;
        this.e += iMin;
    }

    public final int r(byte[] bArr, int i, int i2) {
        int iAvailable = available();
        if (i2 > iAvailable) {
            Q(i2 - iAvailable);
        }
        return s(bArr, i, i2);
    }

    @Override // java.io.InputStream
    public int read() throws java.io.IOException {
        if (read(this.j, 0, 1) == -1) {
            return -1;
        }
        return this.j[0] & v60.C1740a.b;
    }

    public final int s(byte[] bArr, int i, int i2) {
        int iMin = java.lang.Math.min(i2, available());
        if (iMin > 0) {
            java.lang.System.arraycopy(this.c, this.e, bArr, i, iMin);
            int i3 = this.e + iMin;
            this.e = i3;
            if (i3 > this.b * 2) {
                z();
            }
        }
        this.i += iMin;
        return iMin;
    }

    public final int w(byte[] bArr, int i, int i2) throws java.io.IOException {
        int iAvailable = available();
        if (i2 > iAvailable) {
            R(i2 - iAvailable);
        }
        return s(bArr, i, i2);
    }

    public final int x() throws java.io.IOException {
        int i = this.f.read();
        if (i == -1) {
            return -1;
        }
        c(1);
        return i & 255;
    }

    public final void z() {
        byte[] bArr = this.c;
        int i = this.b;
        java.lang.System.arraycopy(bArr, i, bArr, 0, i * 2);
        int i2 = this.d;
        int i3 = this.b;
        this.d = i2 - i3;
        this.e -= i3;
    }
}
