package G50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class j {
    public static final byte[] e = new byte[8];
    public static final int f = 0;
    public static final int g = 1;
    public static final int h = 2;
    public static final int i = 3;
    public static final int j = 0;
    public static final int k = 8;
    public static final int l = 24;
    public static final int m = 36;
    public static final int n = 40;
    public static final int o = 60;
    public static final int p = 62;
    public static final int q = 4095;
    public static final int r = 536870912;
    public static final int s = 1073741824;
    public static final int t = 1610612736;
    public static final int u = 62;
    public static final int v = 64;
    public static final int w = 64;
    public static final int x = 128;
    public static final int y = 1;
    public final byte[] a;
    public final int b;
    public final byte[] c;
    public byte d;

    public j(byte[] bArr, v60.H h2, java.io.InputStream inputStream, java.security.MessageDigest messageDigest, java.time.Instant instant, G50.d.b bVar, G50.j jVar) throws java.io.IOException {
        int i2;
        int i3;
        this.a = bArr;
        int i4 = h2.a;
        this.b = i4;
        int i5 = 62;
        v60.A.c(inputStream, bArr, i4, 62);
        if (w()) {
            v60.A.c(inputStream, bArr, i4 + 62, 2);
            if ((i() & (-1610612737)) != 0) {
                throw new java.io.IOException(java.text.MessageFormat.format(P50.a.d().v3, java.lang.String.valueOf(i())));
            }
            i5 = 64;
        }
        h2.a += i5;
        messageDigest.update(bArr, i4, i5);
        if (bVar == G50.d.b.DIRC_VERSION_PATHCOMPRESS) {
            int i6 = inputStream.read();
            messageDigest.update((byte) i6);
            i2 = i6 & 127;
            while ((i6 & 128) != 0) {
                i6 = inputStream.read();
                messageDigest.update((byte) i6);
                i2 = ((i2 + 1) << 7) | (i6 & 127);
            }
            if (i2 < 0 || (jVar != null && i2 > jVar.c.length)) {
                if (jVar != null) {
                    throw new java.io.IOException(java.text.MessageFormat.format(P50.a.d().q3, java.lang.Integer.valueOf(i2), jVar.p()));
                }
                throw new java.io.IOException(java.text.MessageFormat.format(P50.a.d().r3, java.lang.Integer.valueOf(i2)));
            }
        } else {
            i2 = 0;
        }
        int iE = v60.I.e(this.a, this.b + 60) & 4095;
        if (iE < 4095) {
            byte[] bArr2 = new byte[iE];
            this.c = bArr2;
            if (bVar != G50.d.b.DIRC_VERSION_PATHCOMPRESS || jVar == null) {
                v60.A.c(inputStream, bArr2, 0, iE);
                messageDigest.update(bArr2, 0, iE);
            } else {
                byte[] bArr3 = jVar.c;
                java.lang.System.arraycopy(bArr3, 0, bArr2, 0, bArr3.length - i2);
                byte[] bArr4 = jVar.c;
                v60.A.c(inputStream, bArr2, bArr4.length - i2, iE - (bArr4.length - i2));
                byte[] bArr5 = jVar.c;
                messageDigest.update(bArr2, bArr5.length - i2, iE - (bArr5.length - i2));
                iE -= jVar.c.length - i2;
            }
            i3 = 0;
        } else {
            i3 = 1;
            if (bVar != G50.d.b.DIRC_VERSION_PATHCOMPRESS || jVar == null || i2 == jVar.c.length) {
                java.io.ByteArrayOutputStream byteArrayOutputStream = new java.io.ByteArrayOutputStream();
                byte[] bArr6 = new byte[4095];
                v60.A.c(inputStream, bArr6, 0, 4095);
                byteArrayOutputStream.write(bArr6);
                E(inputStream, byteArrayOutputStream);
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                this.c = byteArray;
                int length = byteArray.length;
                messageDigest.update(byteArray, 0, length);
                messageDigest.update((byte) 0);
                iE = length;
            } else {
                java.io.ByteArrayOutputStream byteArrayOutputStream2 = new java.io.ByteArrayOutputStream();
                byte[] bArr7 = jVar.c;
                byteArrayOutputStream2.write(bArr7, 0, bArr7.length - i2);
                int iE2 = E(inputStream, byteArrayOutputStream2);
                byte[] byteArray2 = byteArrayOutputStream2.toByteArray();
                this.c = byteArray2;
                messageDigest.update(byteArray2, jVar.c.length - i2, iE2);
                messageDigest.update((byte) 0);
                iE = iE2;
            }
        }
        try {
            a(this.c);
            if (bVar != G50.d.b.DIRC_VERSION_PATHCOMPRESS) {
                int i7 = i5 + iE;
                int i8 = (((i7 + 8) & (-8)) - i7) - i3;
                if (i8 > 0) {
                    v60.A.k(inputStream, i8);
                    messageDigest.update(e, 0, i8);
                }
            } else if (i3 == 0) {
                int i9 = inputStream.read();
                if (i9 < 0) {
                    throw new java.io.EOFException(P50.a.d().Ra);
                }
                messageDigest.update((byte) i9);
            }
            if (D(instant)) {
                R();
            }
        } catch (G50.n e2) {
            H50.C0247h c0247h = new H50.C0247h(e2.getMessage());
            if (e2.getCause() == null) {
                throw c0247h;
            }
            c0247h.initCause(e2.getCause());
            throw c0247h;
        }
    }

    public static java.lang.String S(byte[] bArr) {
        return java.nio.charset.StandardCharsets.UTF_8.decode(java.nio.ByteBuffer.wrap(bArr)).toString();
    }

    public static void a(byte[] bArr) {
        try {
            v60.g0.i().d(bArr);
        } catch (H50.C0247h e2) {
            G50.n nVar = new G50.n(S(bArr));
            nVar.initCause(e2);
            throw nVar;
        }
    }

    public static int n(boolean z) {
        return z ? 64 : 62;
    }

    public final boolean A() {
        return m() == 0 && e60.C0805v.J0.c(this.a, this.b + 40) != 0;
    }

    public boolean B() {
        return (this.d & 1) != 0;
    }

    @java.lang.Deprecated
    public final boolean C(int i2, int i3) {
        return D(java.time.Instant.ofEpochSecond(i2, i3));
    }

    public final boolean D(java.time.Instant instant) {
        int i2 = this.b;
        return ((int) instant.getEpochSecond()) == v60.I.c(this.a, i2 + 8) && instant.getNano() <= v60.I.c(this.a, i2 + 12);
    }

    public final int E(java.io.InputStream inputStream, java.io.OutputStream outputStream) throws java.io.IOException {
        int i2 = 0;
        while (true) {
            int i3 = inputStream.read();
            if (i3 < 0) {
                throw new java.io.EOFException(P50.a.d().Ra);
            }
            if (i3 == 0) {
                return i2;
            }
            outputStream.write(i3);
            i2++;
        }
    }

    public void F(boolean z) {
        if (z) {
            byte[] bArr = this.a;
            int i2 = this.b + 60;
            bArr[i2] = (byte) (bArr[i2] | org.apache.commons.compress.archivers.zip.X.y);
        } else {
            byte[] bArr2 = this.a;
            int i3 = this.b + 60;
            bArr2[i3] = (byte) (bArr2[i3] & 127);
        }
    }

    public void G(long j2) {
        f(0, j2);
    }

    public void H(int i2) {
        v60.I.k(this.a, this.b + 24, i2);
    }

    public void I(e60.AbstractC0773A abstractC0773A) {
        int iF = abstractC0773A.f() & 61440;
        if (iF == 0 || iF == 16384) {
            throw new java.lang.IllegalArgumentException(java.text.MessageFormat.format(P50.a.d().b6, abstractC0773A, p()));
        }
        v60.I.k(this.a, this.b + 24, abstractC0773A.f());
    }

    @java.lang.Deprecated
    public void J(long j2) {
        f(8, j2);
    }

    public void K(java.time.Instant instant) {
        g(8, instant);
    }

    public void L(int i2) {
        v60.I.k(this.a, this.b + 36, i2);
    }

    public void M(long j2) {
        L((int) j2);
    }

    public void N(e60.AbstractC0782b abstractC0782b) {
        abstractC0782b.n(t(), u());
    }

    public void O(byte[] bArr, int i2) {
        java.lang.System.arraycopy(bArr, i2, t(), u(), 20);
    }

    public void P(int i2) {
        if ((i2 & (-4)) != 0) {
            throw new java.lang.IllegalArgumentException("Invalid stage, must be in range [0..3]");
        }
        byte[] bArr = this.a;
        int i3 = this.b;
        int i4 = i2 << 4;
        bArr[i3 + 60] = (byte) (i4 | (bArr[i3 + 60] & 207));
    }

    public void Q(boolean z) {
        if (z) {
            this.d = (byte) (this.d | 1);
        } else {
            this.d = (byte) (this.d & (-2));
        }
    }

    public final void R() {
        int i2 = this.b;
        java.util.Arrays.fill(this.a, i2 + 36, i2 + 40, (byte) 0);
    }

    public void T(java.io.OutputStream outputStream, G50.d.b bVar, G50.j jVar) throws java.io.IOException {
        int length;
        int i2;
        int i3 = w() ? 64 : 62;
        if (bVar != G50.d.b.DIRC_VERSION_PATHCOMPRESS) {
            outputStream.write(this.a, this.b, i3);
            byte[] bArr = this.c;
            outputStream.write(bArr, 0, bArr.length);
            int length2 = i3 + this.c.length;
            int i4 = (length2 + 8) & (-8);
            if (length2 != i4) {
                outputStream.write(e, 0, i4 - length2);
                return;
            }
            return;
        }
        if (jVar != null) {
            int iMin = java.lang.Math.min(this.c.length, jVar.c.length);
            i2 = 0;
            while (i2 < iMin && this.c[i2] == jVar.c[i2]) {
                i2++;
            }
            length = jVar.c.length - i2;
        } else {
            length = 0;
            i2 = 0;
        }
        byte[] bArr2 = new byte[16];
        int i5 = 15;
        bArr2[15] = (byte) (length & 127);
        while (true) {
            int i6 = length >>> 7;
            if (i6 == 0) {
                outputStream.write(this.a, this.b, i3);
                outputStream.write(bArr2, i5, 16 - i5);
                byte[] bArr3 = this.c;
                outputStream.write(bArr3, i2, bArr3.length - i2);
                outputStream.write(0);
                return;
            }
            i5--;
            length = i6 - 1;
            bArr2[i5] = (byte) ((length & 127) | 128);
        }
    }

    public void b(G50.j jVar) {
        c(jVar, false);
    }

    public void c(G50.j jVar, boolean z) {
        int iE = v60.I.e(this.a, this.b + 60);
        int iE2 = v60.I.e(jVar.a, jVar.b + 60);
        java.lang.System.arraycopy(jVar.a, jVar.b, this.a, this.b, 62);
        v60.I.i(this.a, this.b + 60, (iE & 4095) | (z ? iE & 12288 : iE2 & 12288) | (iE2 & (-16384)));
    }

    public final long d(int i2) {
        int i3 = this.b + i2;
        return (v60.I.c(this.a, i3) * 1000) + (v60.I.c(this.a, i3 + 4) / 1000000);
    }

    public final java.time.Instant e(int i2) {
        int i3 = this.b + i2;
        return java.time.Instant.ofEpochSecond(v60.I.c(this.a, i3), v60.I.c(this.a, i3 + 4));
    }

    public final void f(int i2, long j2) {
        int i3 = this.b + i2;
        v60.I.k(this.a, i3, (int) (j2 / 1000));
        v60.I.k(this.a, i3 + 4, ((int) (j2 % 1000)) * 1000000);
    }

    public final void g(int i2, java.time.Instant instant) {
        int i3 = this.b + i2;
        v60.I.k(this.a, i3, (int) instant.getEpochSecond());
        v60.I.k(this.a, i3 + 4, instant.getNano());
    }

    public long h() {
        return d(0);
    }

    public final int i() {
        if (w()) {
            return v60.I.e(this.a, this.b + 62) << 16;
        }
        return 0;
    }

    public e60.AbstractC0773A j() {
        return e60.AbstractC0773A.e(q());
    }

    @java.lang.Deprecated
    public long k() {
        return d(8);
    }

    public java.time.Instant l() {
        return e(8);
    }

    public int m() {
        return v60.I.c(this.a, this.b + 36);
    }

    public e60.M o() {
        return e60.M.w0(t(), u());
    }

    public java.lang.String p() {
        return S(this.c);
    }

    public int q() {
        return v60.I.c(this.a, this.b + 24);
    }

    public byte[] r() {
        return (byte[]) this.c.clone();
    }

    public int s() {
        return (this.a[this.b + 60] >>> 4) & 3;
    }

    public final byte[] t() {
        return this.a;
    }

    public java.lang.String toString() {
        return j() + org.eclipse.jgit.transport.M.c + m() + org.eclipse.jgit.transport.M.c + l() + org.eclipse.jgit.transport.M.c + o() + org.eclipse.jgit.transport.M.c + s() + org.eclipse.jgit.transport.M.c + p() + b60.C0535b.h;
    }

    public final int u() {
        return this.b + 40;
    }

    public boolean v() {
        return (this.a[this.b + 60] & org.apache.commons.compress.archivers.zip.X.y) != 0;
    }

    public boolean w() {
        return (this.a[this.b + 60] & 64) != 0;
    }

    public boolean x() {
        return (i() & 536870912) != 0;
    }

    public boolean y() {
        return s() == 0;
    }

    public boolean z() {
        return (i() & 1073741824) != 0;
    }

    public j(java.lang.String str) {
        this(e60.C0805v.b(str), 0);
    }

    public j(java.lang.String str, int i2) {
        this(e60.C0805v.b(str), i2);
    }

    public j(byte[] bArr) {
        this(bArr, 0);
    }

    public j(byte[] bArr, int i2) {
        a(bArr);
        if (i2 >= 0 && 3 >= i2) {
            byte[] bArr2 = new byte[62];
            this.a = bArr2;
            this.b = 0;
            this.c = bArr;
            int i3 = (i2 & 3) << 12;
            v60.I.i(bArr2, 60, bArr.length < 4095 ? bArr.length | i3 : i3 | 4095);
            return;
        }
        throw new java.lang.IllegalArgumentException(java.text.MessageFormat.format(P50.a.d().r6, java.lang.Integer.valueOf(i2), S(bArr)));
    }

    public j(G50.j jVar) {
        this.c = jVar.c;
        byte[] bArr = new byte[62];
        this.a = bArr;
        this.b = 0;
        java.lang.System.arraycopy(jVar.a, jVar.b, bArr, 0, 62);
    }
}
