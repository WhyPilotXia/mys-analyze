package w20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class b extends t20.AbstractC1578c implements w20.d {
    public boolean d;
    public w20.C1769a e;
    public long f;
    public boolean g;
    public final byte[] h;
    public long i;
    public final java.io.InputStream j;
    public final byte[] k;
    public final byte[] l;
    public final byte[] m;
    public final int n;
    public final org.apache.commons.compress.archivers.zip.Y o;
    public final java.lang.String p;

    public b(java.io.InputStream inputStream) {
        this(inputStream, 512, "US-ASCII");
    }

    private final byte[] X(int i) throws java.io.IOException {
        byte[] bArrK = Y20.r.k(this.j, i);
        d(bArrK.length);
        if (bArrK.length >= i) {
            return bArrK;
        }
        throw new java.io.EOFException();
    }

    private void o() throws java.io.IOException {
        while (skip(2147483647L) == 2147483647L) {
        }
    }

    public static boolean w(byte[] bArr, int i) {
        if (i < 6) {
            return false;
        }
        byte b = bArr[0];
        if (b == 113 && (bArr[1] & v60.C1740a.b) == 199) {
            return true;
        }
        byte b2 = bArr[1];
        if (b2 == 113 && (b & v60.C1740a.b) == 199) {
            return true;
        }
        if (b != 48 || b2 != 55 || bArr[2] != 48 || bArr[3] != 55 || bArr[4] != 48) {
            return false;
        }
        byte b3 = bArr[5];
        return b3 == 49 || b3 == 50 || b3 == 55;
    }

    public final java.lang.String B(int i) throws java.io.IOException {
        byte[] bArrX = X(i - 1);
        if (this.j.read() != -1) {
            return this.o.decode(bArrX);
        }
        throw new java.io.EOFException();
    }

    public final int P(byte[] bArr, int i, int i2) throws java.io.IOException {
        int i3 = Y20.r.i(this.j, bArr, i, i2);
        d(i3);
        if (i3 >= i2) {
            return i3;
        }
        throw new java.io.EOFException();
    }

    public final w20.C1769a Q(boolean z) throws java.io.IOException {
        w20.C1769a c1769a = z ? new w20.C1769a((short) 2) : new w20.C1769a((short) 1);
        c1769a.J(x(8, 16));
        long jX = x(8, 16);
        if (w20.e.b(jX) != 0) {
            c1769a.K(jX);
        }
        c1769a.T(x(8, 16));
        c1769a.I(x(8, 16));
        c1769a.M(x(8, 16));
        c1769a.R(x(8, 16));
        c1769a.Q(x(8, 16));
        if (c1769a.getSize() < 0) {
            throw new java.io.IOException("Found illegal entry with negative length");
        }
        c1769a.G(x(8, 16));
        c1769a.H(x(8, 16));
        c1769a.O(x(8, 16));
        c1769a.P(x(8, 16));
        long jX2 = x(8, 16);
        if (jX2 < 0) {
            throw new java.io.IOException("Found illegal entry with negative name length");
        }
        c1769a.E(x(8, 16));
        java.lang.String strB = B((int) jX2);
        c1769a.L(strB);
        if (w20.e.b(jX) != 0 || strB.equals(w20.d.p5)) {
            a0(c1769a.m(jX2 - 1));
            return c1769a;
        }
        throw new java.io.IOException("Mode 0 only allowed in the trailer. Found entry name: " + Y20.C0465a.i(strB) + " Occurred at byte: " + f());
    }

    public final w20.C1769a R() throws java.io.IOException {
        w20.C1769a c1769a = new w20.C1769a((short) 4);
        c1769a.F(x(6, 8));
        c1769a.J(x(6, 8));
        long jX = x(6, 8);
        if (w20.e.b(jX) != 0) {
            c1769a.K(jX);
        }
        c1769a.T(x(6, 8));
        c1769a.I(x(6, 8));
        c1769a.M(x(6, 8));
        c1769a.N(x(6, 8));
        c1769a.R(x(11, 8));
        long jX2 = x(6, 8);
        if (jX2 < 0) {
            throw new java.io.IOException("Found illegal entry with negative name length");
        }
        c1769a.Q(x(11, 8));
        if (c1769a.getSize() < 0) {
            throw new java.io.IOException("Found illegal entry with negative length");
        }
        java.lang.String strB = B((int) jX2);
        c1769a.L(strB);
        if (w20.e.b(jX) != 0 || strB.equals(w20.d.p5)) {
            return c1769a;
        }
        throw new java.io.IOException("Mode 0 only allowed in the trailer. Found entry: " + Y20.C0465a.i(strB) + " Occurred at byte: " + f());
    }

    public final w20.C1769a V(boolean z) throws java.io.IOException {
        w20.C1769a c1769a = new w20.C1769a((short) 8);
        c1769a.F(z(2, z));
        c1769a.J(z(2, z));
        long jZ = z(2, z);
        if (w20.e.b(jZ) != 0) {
            c1769a.K(jZ);
        }
        c1769a.T(z(2, z));
        c1769a.I(z(2, z));
        c1769a.M(z(2, z));
        c1769a.N(z(2, z));
        c1769a.R(z(4, z));
        long jZ2 = z(2, z);
        if (jZ2 < 0) {
            throw new java.io.IOException("Found illegal entry with negative name length");
        }
        c1769a.Q(z(4, z));
        if (c1769a.getSize() < 0) {
            throw new java.io.IOException("Found illegal entry with negative length");
        }
        java.lang.String strB = B((int) jZ2);
        c1769a.L(strB);
        if (w20.e.b(jZ) != 0 || strB.equals(w20.d.p5)) {
            a0(c1769a.m(jZ2 - 1));
            return c1769a;
        }
        throw new java.io.IOException("Mode 0 only allowed in the trailer. Found entry: " + Y20.C0465a.i(strB) + "Occurred at byte: " + f());
    }

    public final void a0(int i) throws java.io.IOException {
        if (i > 0) {
            P(this.l, 0, i);
        }
    }

    @Override // java.io.InputStream
    public int available() throws java.io.IOException {
        r();
        return this.g ? 0 : 1;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws java.io.IOException {
        if (this.d) {
            return;
        }
        this.j.close();
        this.d = true;
    }

    @Override // t20.AbstractC1578c
    public t20.InterfaceC1576a g() throws java.io.IOException {
        return s();
    }

    public final void k0() throws java.io.IOException {
        long jF = f();
        int i = this.n;
        long j = jF % i;
        long j2 = j == 0 ? 0L : i - j;
        while (j2 > 0) {
            long jSkip = skip(this.n - j);
            if (jSkip <= 0) {
                return;
            } else {
                j2 -= jSkip;
            }
        }
    }

    public final void r() throws java.io.IOException {
        if (this.d) {
            throw new java.io.IOException("Stream closed");
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws java.io.IOException {
        r();
        if (i < 0 || i2 < 0 || i > bArr.length - i2) {
            throw new java.lang.IndexOutOfBoundsException();
        }
        if (i2 == 0) {
            return 0;
        }
        w20.C1769a c1769a = this.e;
        if (c1769a == null || this.g) {
            return -1;
        }
        if (this.f == c1769a.getSize()) {
            a0(this.e.f());
            this.g = true;
            if (this.e.j() != 2 || this.i == this.e.e()) {
                return -1;
            }
            throw new java.io.IOException("CRC Error. Occurred at byte: " + f());
        }
        int iMin = (int) java.lang.Math.min(i2, this.e.getSize() - this.f);
        if (iMin < 0) {
            return -1;
        }
        int iP = P(bArr, i, iMin);
        if (this.e.j() == 2) {
            for (int i3 = 0; i3 < iP; i3++) {
                this.i = (this.i + (bArr[i3] & v60.C1740a.b)) & 4294967295L;
            }
        }
        if (iP > 0) {
            this.f += iP;
        }
        return iP;
    }

    public w20.C1769a s() throws java.io.IOException {
        java.lang.String strK;
        r();
        if (this.e != null) {
            o();
        }
        byte[] bArr = this.k;
        P(bArr, 0, bArr.length);
        if (w20.e.a(this.k, false) == 29127) {
            this.e = V(false);
        } else if (w20.e.a(this.k, true) == 29127) {
            this.e = V(true);
        } else {
            byte[] bArr2 = this.k;
            java.lang.System.arraycopy(bArr2, 0, this.m, 0, bArr2.length);
            P(this.m, this.k.length, this.l.length);
            strK = Y20.C0465a.k(this.m);
            strK.hashCode();
            switch (strK) {
                case "070701":
                    this.e = Q(false);
                    break;
                case "070702":
                    this.e = Q(true);
                    break;
                case "070707":
                    this.e = R();
                    break;
                default:
                    throw new java.io.IOException("Unknown magic [" + strK + "]. Occurred at byte: " + f());
            }
        }
        this.f = 0L;
        this.g = false;
        this.i = 0L;
        if (!this.e.getName().equals(w20.d.p5)) {
            return this.e;
        }
        this.g = true;
        k0();
        return null;
    }

    @Override // java.io.InputStream
    public long skip(long j) throws java.io.IOException {
        if (j < 0) {
            throw new java.lang.IllegalArgumentException("Negative skip length");
        }
        r();
        int iMin = (int) java.lang.Math.min(j, 2147483647L);
        int i = 0;
        while (true) {
            if (i >= iMin) {
                break;
            }
            int length = iMin - i;
            byte[] bArr = this.h;
            if (length > bArr.length) {
                length = bArr.length;
            }
            int i2 = read(bArr, 0, length);
            if (i2 == -1) {
                this.g = true;
                break;
            }
            i += i2;
        }
        return i;
    }

    public final long x(int i, int i2) throws java.io.IOException {
        return java.lang.Long.parseLong(Y20.C0465a.k(X(i)), i2);
    }

    public final long z(int i, boolean z) throws java.io.IOException {
        return w20.e.a(X(i), z);
    }

    public b(java.io.InputStream inputStream, java.lang.String str) {
        this(inputStream, 512, str);
    }

    public b(java.io.InputStream inputStream, int i) {
        this(inputStream, i, "US-ASCII");
    }

    public b(java.io.InputStream inputStream, int i, java.lang.String str) {
        this.h = new byte[4096];
        this.k = new byte[2];
        this.l = new byte[4];
        this.m = new byte[6];
        this.j = inputStream;
        if (i > 0) {
            this.n = i;
            this.p = str;
            this.o = org.apache.commons.compress.archivers.zip.Z.a(str);
            return;
        }
        throw new java.lang.IllegalArgumentException("blockSize must be bigger than 0");
    }
}
