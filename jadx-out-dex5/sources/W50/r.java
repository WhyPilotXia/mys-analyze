package W50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class r extends java.io.OutputStream {
    public static final int j = 131072;
    public final e60.Y a;
    public final java.io.OutputStream b;
    public final W50.v c;
    public long e;
    public boolean i;
    public final java.security.MessageDigest d = e60.C0805v.f();
    public final byte[] f = new byte[32];
    public final byte[] g = new byte[65536];
    public long h = 131072;

    public r(e60.Y y, java.io.OutputStream outputStream, W50.v vVar) {
        this.a = y;
        this.b = outputStream;
        this.c = vVar;
    }

    public static final int e(long j2, int i, byte[] bArr) {
        byte b = (byte) ((i << 4) | (15 & j2));
        long j3 = j2 >>> 4;
        int i2 = 0;
        while (j3 != 0) {
            bArr[i2] = (byte) (b | org.apache.commons.compress.archivers.zip.X.y);
            b = (byte) (127 & j3);
            j3 >>>= 7;
            i2++;
        }
        int i3 = i2 + 1;
        bArr[i2] = b;
        return i3;
    }

    public static final int f(long j2, byte[] bArr, int i) {
        int iG = i + g(j2);
        int i2 = iG - 1;
        bArr[i2] = (byte) (j2 & 127);
        while (true) {
            long j3 = j2 >>> 7;
            if (j3 == 0) {
                return iG;
            }
            i2--;
            j2 = j3 - 1;
            bArr[i2] = (byte) ((j2 & 127) | 128);
        }
    }

    public static final int g(long j2) {
        int i = 1;
        while (true) {
            long j3 = j2 >>> 7;
            if (j3 == 0) {
                return i;
            }
            j2 = j3 - 1;
            i++;
        }
    }

    public void a() {
        this.a.update(1);
    }

    public final byte[] b() {
        return this.g;
    }

    public final byte[] c() {
        return this.d.digest();
    }

    public final long d() {
        return this.e;
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws java.io.IOException {
        this.b.flush();
    }

    public final void j(int i, long j2) throws java.io.IOException {
        java.lang.System.arraycopy(e60.C0805v.w, 0, this.f, 0, 4);
        v60.I.k(this.f, 4, i);
        v60.I.k(this.f, 8, (int) j2);
        write(this.f, 0, 12);
        this.i = this.c.W0();
    }

    public final void o(W50.p pVar, long j2) throws java.io.IOException {
        W50.p pVarG1 = pVar.g1();
        if (pVarG1 != null && (pVarG1.s1() && this.i)) {
            write(this.f, 0, f(this.e - pVarG1.S0(), this.f, e(j2, 6, this.f)));
        } else if (!pVar.n1()) {
            write(this.f, 0, e(j2, pVar.U0(), this.f));
        } else {
            int iE = e(j2, 7, this.f);
            pVar.h1().n(this.f, iE);
            write(this.f, 0, iE + 20);
        }
    }

    public final void r(W50.p pVar) throws java.io.IOException {
        this.c.Y2(this, pVar);
    }

    @Override // java.io.OutputStream
    public final void write(int i) throws java.io.IOException {
        this.e++;
        this.b.write(i);
        this.d.update((byte) i);
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i, int i2) throws java.io.IOException {
        while (i2 > 0) {
            int iMin = java.lang.Math.min(i2, 131072);
            long j2 = this.e + iMin;
            this.e = j2;
            if (this.h <= j2) {
                if (!this.a.isCancelled()) {
                    this.h = this.e + 131072;
                } else {
                    throw new java.io.IOException(P50.a.d().N8);
                }
            }
            this.b.write(bArr, i, iMin);
            this.d.update(bArr, i, iMin);
            i += iMin;
            i2 -= iMin;
        }
    }
}
