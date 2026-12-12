package X50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class a {
    public byte a;
    public long b;
    public boolean c;
    public byte[] d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public byte[] k = new byte[256];
    public int l;
    public int m;

    /* renamed from: X50.a$a, reason: collision with other inner class name */
    public class C0078a implements e60.k0 {
        public final /* synthetic */ e60.M b;
        public final /* synthetic */ e60.M c;
        public final /* synthetic */ e60.X d;
        public final /* synthetic */ java.lang.String e;

        public C0078a(e60.M m, e60.M m2, e60.X x, java.lang.String str) {
            this.b = m;
            this.c = m2;
            this.d = x;
            this.e = str;
        }

        @Override // e60.k0
        public java.lang.String c() {
            return this.e;
        }

        @Override // e60.k0
        public e60.M d() {
            return this.c;
        }

        @Override // e60.k0
        public e60.M e() {
            return this.b;
        }

        @Override // e60.k0
        public e60.X f() {
            return this.d;
        }

        @Override // e60.k0
        public e60.InterfaceC0800p g() {
            return null;
        }
    }

    public static int a(int i) {
        return i & X50.r.q;
    }

    public static java.io.IOException d() {
        return e(null);
    }

    public static java.io.IOException e(java.lang.Throwable th) {
        return new java.io.IOException(P50.a.d().m6, th);
    }

    public static e60.InterfaceC0783b0 h(java.lang.String str, long j) {
        return new e60.O.c(e60.InterfaceC0783b0.a.NEW, str, null, j);
    }

    public int A(byte[] bArr) {
        int iF;
        int iD;
        int i = this.i;
        int i2 = 0;
        do {
            int i3 = (i2 + i) >>> 1;
            iF = v60.I.f(this.d, this.j + (i3 * 3));
            this.f = iF + 1;
            iD = X50.c.d(bArr, 0, bArr.length, this.d, this.f, x() >>> 3);
            if (iD < 0) {
                i = i3;
            } else {
                if (iD == 0) {
                    this.f = iF;
                    return 0;
                }
                i2 = i3 + 1;
            }
        } while (i2 < i);
        return z(bArr, iF, i2, iD);
    }

    public final void B() {
        this.a = X50.r.e;
        this.f = 24;
        this.i = 0;
        int i = this.e;
        this.j = i;
        this.g = i;
        this.h = i;
    }

    public final void C() {
        this.f += x();
    }

    public void D() {
        byte b = this.a;
        if (b == 103) {
            int i = this.m;
            if ((i & 7) == 0) {
                return;
            }
            if ((i & 7) == 1) {
                this.f += 40;
                C();
                C();
                y();
                this.f += 2;
                C();
                return;
            }
        } else {
            if (b == 105) {
                x();
                return;
            }
            if (b == 111) {
                int iX = this.m & 7;
                if (iX == 0) {
                    iX = x();
                }
                while (true) {
                    int i2 = iX - 1;
                    if (iX <= 0) {
                        return;
                    }
                    x();
                    iX = i2;
                }
            } else if (b == 114) {
                y();
                int i3 = this.m & 7;
                if (i3 == 0) {
                    return;
                }
                if (i3 == 1) {
                    this.f += 20;
                    return;
                } else if (i3 == 2) {
                    this.f += 40;
                    return;
                } else if (i3 == 3) {
                    C();
                    return;
                }
            }
        }
        throw new java.lang.IllegalStateException();
    }

    public boolean E() {
        return this.c;
    }

    public byte F() {
        return this.a;
    }

    public void G() throws java.io.IOException {
        if (this.a != 105 || this.c) {
            throw d();
        }
    }

    public long b() {
        return this.b;
    }

    public final long c(V50.a aVar, long j, int i, int i2) throws java.io.IOException {
        byte[] bArr = new byte[i];
        int i3 = 4;
        java.lang.System.arraycopy(this.d, 0, bArr, 0, 4);
        java.util.zip.Inflater inflaterA = e60.H.a();
        try {
            try {
                byte[] bArr2 = this.d;
                int i4 = this.f;
                inflaterA.setInput(bArr2, i4, this.e - i4);
                while (true) {
                    int iInflate = inflaterA.inflate(bArr, i3, i - i3);
                    i3 += iInflate;
                    if (inflaterA.finished()) {
                        long bytesRead = inflaterA.getBytesRead();
                        e60.H.c(inflaterA);
                        this.d = bArr;
                        this.e = i;
                        return bytesRead;
                    }
                    if (iInflate <= 0 && inflaterA.needsInput()) {
                        m(aVar, 4 + j + inflaterA.getBytesRead(), i2);
                        inflaterA.setInput(this.d, 0, this.e);
                    } else if (iInflate <= 0) {
                        throw d();
                    }
                }
            } catch (java.util.zip.DataFormatException e) {
                throw e(e);
            }
        } catch (java.lang.Throwable th) {
            e60.H.c(inflaterA);
            throw th;
        }
    }

    public boolean f(byte[] bArr, boolean z) {
        int i = this.l;
        if (this.a == 103) {
            i -= 9;
        }
        int i2 = i;
        return z ? i2 >= bArr.length && X50.c.d(bArr, 0, bArr.length, this.k, 0, bArr.length) == 0 : X50.c.d(bArr, 0, bArr.length, this.k, 0, i2) == 0;
    }

    public java.lang.String g() {
        int i = this.l;
        if (this.a == 103) {
            i -= 9;
        }
        return v60.O.g(java.nio.charset.StandardCharsets.UTF_8, this.k, 0, i);
    }

    public boolean i() {
        return this.f < this.h;
    }

    public final void j(V50.a aVar, long j, int i) throws java.io.IOException {
        this.f = 0;
        if (j == 0) {
            if (this.e == 24) {
                B();
                return;
            }
            this.f = 24;
        }
        int iC = v60.I.c(this.d, this.f);
        this.f += 4;
        this.a = (byte) (iC >>> 24);
        int iA = a(iC);
        if (this.a == 103) {
            this.b = j + 4 + c(aVar, j, iA, i);
        }
        int i2 = this.e;
        if (i2 < iA) {
            if (this.a != 105) {
                throw d();
            }
            this.c = true;
        } else if (i2 > iA) {
            this.e = iA;
        }
        if (this.a == 82) {
            int i3 = this.f;
            this.g = i3;
            this.h = i3;
        } else {
            int iE = v60.I.e(this.d, this.e - 2);
            this.i = iE;
            int i4 = this.e - ((iE * 3) + 2);
            this.j = i4;
            this.g = this.f;
            this.h = i4;
        }
    }

    public void k() {
        int iX = x();
        int iX2 = x();
        this.m = iX2;
        int i = iX2 >>> 3;
        int i2 = iX + i;
        byte[] bArr = this.k;
        if (i2 > bArr.length) {
            this.k = java.util.Arrays.copyOf(this.k, java.lang.Math.max(i2, bArr.length * 2));
        }
        java.lang.System.arraycopy(this.d, this.f, this.k, iX, i);
        this.f += i;
        this.l = i2;
    }

    public void l(V50.a aVar, long j, int i) throws java.io.IOException {
        m(aVar, j, i);
        j(aVar, j, i);
    }

    public final void m(V50.a aVar, long j, int i) throws java.io.IOException {
        java.nio.ByteBuffer byteBufferE = aVar.e(j, i);
        int iPosition = byteBufferE.position();
        this.e = iPosition;
        if (iPosition <= 0) {
            throw d();
        }
        if (byteBufferE.hasArray() && byteBufferE.arrayOffset() == 0) {
            this.d = byteBufferE.array();
        } else {
            this.d = new byte[this.e];
            byteBufferE.flip();
            byteBufferE.get(this.d);
        }
        this.b = j + this.e;
    }

    @A50.b
    public v60.E n() {
        int iX = this.m & 7;
        if (iX == 0 && (iX = x()) == 0) {
            return null;
        }
        v60.E e = new v60.E(iX);
        e.a(y());
        for (int i = 1; i < iX; i++) {
            e.a(e.e(i - 1) + y());
        }
        return e;
    }

    public final short o() {
        short sE = (short) v60.I.e(this.d, this.f);
        this.f += 2;
        return sE;
    }

    @A50.b
    public e60.k0 p() {
        if ((this.m & 7) == 0) {
            return null;
        }
        return new X50.a.C0078a(v(), v(), r(), w());
    }

    public long q() {
        return X50.r.b(v60.I.h(this.k, this.l - 8));
    }

    public final e60.X r() {
        return new e60.X(w(), w(), y() * 1000, o());
    }

    public long s() throws java.io.IOException {
        if (this.a != 105) {
            throw d();
        }
        x();
        this.f += x() >>> 3;
        return y();
    }

    public e60.InterfaceC0783b0 t(long j) throws java.io.IOException {
        long jU = j + u();
        java.lang.String strG = v60.O.g(java.nio.charset.StandardCharsets.UTF_8, this.k, 0, this.l);
        int i = this.m & 7;
        if (i == 0) {
            return h(strG, jU);
        }
        if (i == 1) {
            return new e60.O.a(e60.InterfaceC0783b0.a.PACKED, strG, v(), jU);
        }
        if (i != 2) {
            if (i == 3) {
                return new e60.w0(strG, h(w(), jU), jU);
            }
            throw d();
        }
        return new e60.O.b(e60.InterfaceC0783b0.a.PACKED, strG, v(), v(), jU);
    }

    public long u() {
        return y();
    }

    public final e60.M v() {
        e60.M mW0 = e60.M.w0(this.d, this.f);
        this.f += 20;
        return mW0;
    }

    public final java.lang.String w() {
        int iX = x();
        int i = this.f;
        int i2 = iX + i;
        java.lang.String strG = v60.O.g(java.nio.charset.StandardCharsets.UTF_8, this.d, i, i2);
        this.f = i2;
        return strG;
    }

    public final int x() {
        byte[] bArr = this.d;
        int i = this.f;
        this.f = i + 1;
        byte b = bArr[i];
        int i2 = b & 127;
        while ((b & org.apache.commons.compress.archivers.zip.X.y) != 0) {
            byte[] bArr2 = this.d;
            int i3 = this.f;
            this.f = i3 + 1;
            b = bArr2[i3];
            i2 = ((i2 + 1) << 7) | (b & 127);
        }
        return i2;
    }

    public final long y() {
        byte[] bArr = this.d;
        int i = this.f;
        this.f = i + 1;
        byte b = bArr[i];
        long j = b & 127;
        while ((b & org.apache.commons.compress.archivers.zip.X.y) != 0) {
            byte[] bArr2 = this.d;
            int i2 = this.f;
            this.f = i2 + 1;
            b = bArr2[i2];
            j = ((j + 1) << 7) | (b & 127);
        }
        return j;
    }

    public final int z(byte[] bArr, int i, int i2, int i3) {
        int iD;
        if (i3 >= 0) {
            this.f = i;
        } else {
            if (i2 == 0) {
                this.f = this.g;
                return -1;
            }
            this.f = v60.I.f(this.d, this.j + ((i2 - 1) * 3));
        }
        do {
            int i4 = this.f;
            k();
            iD = X50.c.d(bArr, 0, bArr.length, this.k, 0, this.l);
            if (iD <= 0) {
                this.f = i4;
                return (iD >= 0 || i4 != this.g) ? 0 : -1;
            }
            D();
        } while (this.f < this.h);
        return iD;
    }
}
