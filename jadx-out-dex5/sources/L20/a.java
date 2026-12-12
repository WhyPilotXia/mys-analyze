package L20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class a extends C20.b implements Y20.s {
    public static final int m = 9;
    public static final int n = -1;
    public final Y20.b c;
    public byte f;
    public int h;
    public int[] i;
    public byte[] j;
    public byte[] k;
    public int l;
    public final byte[] b = new byte[1];
    public int d = -1;
    public int e = 9;
    public int g = -1;

    public a(java.io.InputStream inputStream, java.nio.ByteOrder byteOrder) {
        this.c = new Y20.b(inputStream, byteOrder);
    }

    public int B() {
        return this.i.length;
    }

    public int P() {
        return this.h;
    }

    public void Q() {
        this.e++;
    }

    public void R(int i) {
        if (i <= 0) {
            throw new java.lang.IllegalArgumentException("maxCodeSize is " + i + ", must be bigger than 0");
        }
        int i2 = 1 << i;
        this.i = new int[i2];
        this.j = new byte[i2];
        this.k = new byte[i2];
        this.l = i2;
        for (int i3 = 0; i3 < 256; i3++) {
            this.i[i3] = -1;
            this.j[i3] = (byte) i3;
        }
    }

    public void V(int i, int i2) throws s20.C1542a {
        if (i <= 0) {
            throw new java.lang.IllegalArgumentException("maxCodeSize is " + i + ", must be bigger than 0");
        }
        if (i2 > -1) {
            long j = ((1 << i) * 6) >> 10;
            if (j > i2) {
                throw new s20.C1542a(j, i2);
            }
        }
        R(i);
    }

    public final int X(byte[] bArr, int i, int i2) {
        int length = this.k.length - this.l;
        if (length <= 0) {
            return 0;
        }
        int iMin = java.lang.Math.min(length, i2);
        java.lang.System.arraycopy(this.k, this.l, bArr, i, iMin);
        this.l += iMin;
        return iMin;
    }

    @Override // Y20.s
    public long a() {
        return this.c.f();
    }

    public int a0() throws java.io.IOException {
        int i = this.e;
        if (i <= 31) {
            return (int) this.c.j(i);
        }
        throw new java.lang.IllegalArgumentException("Code size must not be bigger than 31");
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws java.io.IOException {
        this.c.close();
    }

    public abstract int g(int i, byte b) throws java.io.IOException;

    public int j(int i, byte b, int i2) {
        int i3 = this.h;
        if (i3 >= i2) {
            return -1;
        }
        this.i[i3] = i;
        this.j[i3] = b;
        this.h = i3 + 1;
        return i3;
    }

    public void k0() {
        o0(9);
    }

    public void l0() {
        this.g = -1;
    }

    public void m0(int i) {
        this.d = 1 << (i - 1);
    }

    public int o() throws java.io.IOException {
        int i = this.g;
        if (i != -1) {
            return g(i, this.f);
        }
        throw new java.io.IOException("The first code can't be a reference to its preceding code");
    }

    public void o0(int i) {
        this.e = i;
    }

    public void p0(int i, int i2) {
        this.i[i] = i2;
    }

    public abstract int r() throws java.io.IOException;

    @Override // java.io.InputStream
    public int read() throws java.io.IOException {
        int i = read(this.b);
        return i < 0 ? i : this.b[0] & v60.C1740a.b;
    }

    public int s(int i, boolean z) throws java.io.IOException {
        int i2 = i;
        while (i2 >= 0) {
            byte[] bArr = this.k;
            int i3 = this.l - 1;
            this.l = i3;
            bArr[i3] = this.j[i2];
            i2 = this.i[i2];
        }
        int i4 = this.g;
        if (i4 != -1 && !z) {
            g(i4, this.k[this.l]);
        }
        this.g = i;
        byte[] bArr2 = this.k;
        int i5 = this.l;
        this.f = bArr2[i5];
        return i5;
    }

    public void v0(int i) {
        this.h = i;
    }

    public int w() {
        return this.d;
    }

    public int x() {
        return this.e;
    }

    public int z(int i) {
        return this.i[i];
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws java.io.IOException {
        if (i2 == 0) {
            return 0;
        }
        int iX = X(bArr, i, i2);
        while (true) {
            int i3 = i2 - iX;
            if (i3 > 0) {
                int iR = r();
                if (iR < 0) {
                    if (iX <= 0) {
                        return iR;
                    }
                    c(iX);
                    return iX;
                }
                iX += X(bArr, i + iX, i3);
            } else {
                c(iX);
                return iX;
            }
        }
    }
}
