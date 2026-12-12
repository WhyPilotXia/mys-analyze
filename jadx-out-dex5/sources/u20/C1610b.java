package u20;

/* renamed from: u20.b, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1610b extends t20.AbstractC1578c {
    public static final java.lang.String A = "^/\\d+";
    public static final int k = 0;
    public static final int l = 16;
    public static final int m = 16;
    public static final int n = 12;
    public static final int o = 28;
    public static final int p = 6;
    public static final int q = 34;
    public static final int r = 6;
    public static final int s = 40;
    public static final int t = 8;
    public static final int u = 48;
    public static final int v = 10;
    public static final java.lang.String w = "#1/";
    public static final int x = 3;
    public static final java.lang.String y = "^#1/\\d+";
    public static final java.lang.String z = "//";
    public final java.io.InputStream d;
    public long e;
    public u20.C1609a g;
    public byte[] h;
    public long i = -1;
    public final byte[] j = new byte[58];
    public boolean f = false;

    public C1610b(java.io.InputStream inputStream) {
        this.d = inputStream;
    }

    public static boolean Q(java.lang.String str) {
        return str != null && str.matches(y);
    }

    public static boolean V(java.lang.String str) {
        return "//".equals(str);
    }

    public static boolean X(byte[] bArr, int i) {
        return i >= 8 && bArr[0] == 33 && bArr[1] == 60 && bArr[2] == 97 && bArr[3] == 114 && bArr[4] == 99 && bArr[5] == 104 && bArr[6] == 62 && bArr[7] == 10;
    }

    public final java.lang.String B(int i) throws java.io.IOException {
        byte[] bArr;
        if (this.h == null) {
            throw new java.io.IOException("Cannot process GNU long filename as no // record was found");
        }
        int i2 = i;
        while (true) {
            bArr = this.h;
            if (i2 >= bArr.length) {
                throw new java.io.IOException("Failed to read entry: " + i);
            }
            byte b = bArr[i2];
            if (b == 10 || b == 0) {
                break;
            }
            i2++;
        }
        if (bArr[i2 - 1] == 47) {
            i2--;
        }
        return Y20.C0465a.l(bArr, i, i2 - i);
    }

    public u20.C1609a P() throws java.io.IOException, java.lang.NumberFormatException {
        u20.C1609a c1609a = this.g;
        if (c1609a != null) {
            k0(Y20.r.m(this.d, (this.i + c1609a.d()) - this.e));
            this.g = null;
        }
        if (this.e == 0) {
            byte[] bArrJ = Y20.C0465a.j(u20.C1609a.g);
            byte[] bArrK = Y20.r.k(this.d, bArrJ.length);
            int length = bArrK.length;
            k0(length);
            if (length != bArrJ.length) {
                throw new java.io.IOException("Failed to read header. Occurred at byte: " + f());
            }
            if (!java.util.Arrays.equals(bArrJ, bArrK)) {
                throw new java.io.IOException("Invalid header " + Y20.C0465a.k(bArrK));
            }
        }
        if (this.e % 2 != 0) {
            if (this.d.read() < 0) {
                return null;
            }
            k0(1L);
        }
        int iH = Y20.r.h(this.d, this.j);
        k0(iH);
        if (iH == 0) {
            return null;
        }
        if (iH < this.j.length) {
            throw new java.io.IOException("Truncated ar archive");
        }
        byte[] bArrJ2 = Y20.C0465a.j(u20.C1609a.h);
        byte[] bArrK2 = Y20.r.k(this.d, bArrJ2.length);
        int length2 = bArrK2.length;
        k0(length2);
        if (length2 != bArrJ2.length) {
            throw new java.io.IOException("Failed to read entry trailer. Occurred at byte: " + f());
        }
        if (!java.util.Arrays.equals(bArrJ2, bArrK2)) {
            throw new java.io.IOException("Invalid entry trailer. not read the content? Occurred at byte: " + f());
        }
        this.i = this.e;
        java.lang.String strTrim = Y20.C0465a.l(this.j, 0, 16).trim();
        if (V(strTrim)) {
            this.g = a0(this.j, 48, 10);
            return P();
        }
        long jX = x(this.j, 48, 10);
        if (strTrim.endsWith(K50.c.r)) {
            strTrim = strTrim.substring(0, strTrim.length() - 1);
        } else if (R(strTrim)) {
            strTrim = B(java.lang.Integer.parseInt(strTrim.substring(1)));
        } else if (Q(strTrim)) {
            strTrim = z(strTrim);
            long length3 = strTrim.length();
            jX -= length3;
            this.i += length3;
        }
        java.lang.String str = strTrim;
        long j = jX;
        if (j < 0) {
            throw new java.io.IOException("broken archive, entry with negative size");
        }
        u20.C1609a c1609a2 = new u20.C1609a(str, j, w(this.j, 28, 6, true), w(this.j, 34, 6, true), r(this.j, 40, 8, 8), x(this.j, 16, 12));
        this.g = c1609a2;
        return c1609a2;
    }

    public final boolean R(java.lang.String str) {
        return str != null && str.matches(A);
    }

    public final u20.C1609a a0(byte[] bArr, int i, int i2) throws java.io.IOException {
        int iO = o(bArr, i, i2);
        byte[] bArrK = Y20.r.k(this.d, iO);
        this.h = bArrK;
        int length = bArrK.length;
        k0(length);
        if (length == iO) {
            return new u20.C1609a("//", iO);
        }
        throw new java.io.IOException("Failed to read complete // record: expected=" + iO + " read=" + length);
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws java.io.IOException {
        if (!this.f) {
            this.f = true;
            this.d.close();
        }
        this.g = null;
    }

    @Override // t20.AbstractC1578c
    public t20.InterfaceC1576a g() throws java.io.IOException {
        return P();
    }

    public final void k0(long j) {
        e(j);
        if (j > 0) {
            this.e += j;
        }
    }

    public final int o(byte[] bArr, int i, int i2) {
        return s(bArr, i, i2, 10, false);
    }

    public final int r(byte[] bArr, int i, int i2, int i3) {
        return s(bArr, i, i2, i3, false);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws java.io.IOException {
        if (i2 == 0) {
            return 0;
        }
        u20.C1609a c1609a = this.g;
        if (c1609a == null) {
            throw new java.lang.IllegalStateException("No current ar entry");
        }
        long jD = this.i + c1609a.d();
        if (i2 < 0) {
            return -1;
        }
        long j = this.e;
        if (j >= jD) {
            return -1;
        }
        int i3 = this.d.read(bArr, i, (int) java.lang.Math.min(i2, jD - j));
        k0(i3);
        return i3;
    }

    public final int s(byte[] bArr, int i, int i2, int i3, boolean z2) {
        java.lang.String strTrim = Y20.C0465a.l(bArr, i, i2).trim();
        if (strTrim.isEmpty() && z2) {
            return 0;
        }
        return java.lang.Integer.parseInt(strTrim, i3);
    }

    public final int w(byte[] bArr, int i, int i2, boolean z2) {
        return s(bArr, i, i2, 10, z2);
    }

    public final long x(byte[] bArr, int i, int i2) {
        return java.lang.Long.parseLong(Y20.C0465a.l(bArr, i, i2).trim());
    }

    public final java.lang.String z(java.lang.String str) throws java.lang.NumberFormatException, java.io.IOException {
        int i = java.lang.Integer.parseInt(str.substring(x));
        byte[] bArrK = Y20.r.k(this.d, i);
        int length = bArrK.length;
        k0(length);
        if (length == i) {
            return Y20.C0465a.k(bArrK);
        }
        throw new java.io.EOFException();
    }
}
