package s40;

@Q30.c
/* renamed from: s40.c, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class AbstractC1549c implements u40.f, u40.InterfaceC1616a {
    public static final java.nio.charset.Charset o = java.nio.charset.Charset.forName("US-ASCII");
    public java.io.InputStream a;
    public byte[] b;
    public int c;
    public int d;
    public java.nio.charset.Charset f;
    public java.nio.charset.CharsetDecoder g;
    public java.nio.CharBuffer h;
    public s40.C1561o l;
    public java.nio.charset.CodingErrorAction m;
    public java.nio.charset.CodingErrorAction n;
    public z40.C1927a e = null;
    public boolean i = true;
    public int j = -1;
    public int k = 512;

    @Override // u40.f
    public int a(z40.C1928b c1928b) throws java.io.IOException {
        if (c1928b == null) {
            throw new java.lang.IllegalArgumentException("Char array buffer may not be null");
        }
        boolean z = true;
        int iG = 0;
        while (z) {
            int iM = m();
            if (iM == -1) {
                if (i()) {
                    int i = this.d;
                    int i2 = this.c;
                    this.e.c(this.b, i2, i - i2);
                    this.c = this.d;
                }
                iG = g();
                if (iG == -1) {
                }
                if (this.j <= 0 && this.e.o() >= this.j) {
                    throw new java.io.IOException("Maximum line length limit exceeded");
                }
            } else {
                if (this.e.m()) {
                    return l(c1928b, iM);
                }
                int i3 = iM + 1;
                int i4 = this.c;
                this.e.c(this.b, i4, i3 - i4);
                this.c = i3;
            }
            z = false;
            if (this.j <= 0) {
            }
        }
        if (iG == -1 && this.e.m()) {
            return -1;
        }
        return k(c1928b);
    }

    @Override // u40.InterfaceC1616a
    public int available() {
        return c() - length();
    }

    @Override // u40.InterfaceC1616a
    public int c() {
        return this.b.length;
    }

    public final int e(z40.C1928b c1928b, java.nio.ByteBuffer byteBuffer) throws java.io.IOException {
        int iH = 0;
        if (!byteBuffer.hasRemaining()) {
            return 0;
        }
        if (this.g == null) {
            java.nio.charset.CharsetDecoder charsetDecoderNewDecoder = this.f.newDecoder();
            this.g = charsetDecoderNewDecoder;
            charsetDecoderNewDecoder.onMalformedInput(this.m);
            this.g.onUnmappableCharacter(this.n);
        }
        if (this.h == null) {
            this.h = java.nio.CharBuffer.allocate(1024);
        }
        this.g.reset();
        while (byteBuffer.hasRemaining()) {
            iH += h(this.g.decode(byteBuffer, this.h, true), c1928b, byteBuffer);
        }
        int iH2 = iH + h(this.g.flush(this.h), c1928b, byteBuffer);
        this.h.clear();
        return iH2;
    }

    public s40.C1561o f() {
        return new s40.C1561o();
    }

    public int g() throws java.io.IOException {
        int i = this.c;
        if (i > 0) {
            int i2 = this.d - i;
            if (i2 > 0) {
                byte[] bArr = this.b;
                java.lang.System.arraycopy(bArr, i, bArr, 0, i2);
            }
            this.c = 0;
            this.d = i2;
        }
        int i3 = this.d;
        byte[] bArr2 = this.b;
        int i4 = this.a.read(bArr2, i3, bArr2.length - i3);
        if (i4 == -1) {
            return -1;
        }
        this.d = i3 + i4;
        this.l.b(i4);
        return i4;
    }

    @Override // u40.f
    public u40.e getMetrics() {
        return this.l;
    }

    public final int h(java.nio.charset.CoderResult coderResult, z40.C1928b c1928b, java.nio.ByteBuffer byteBuffer) throws java.io.IOException {
        if (coderResult.isError()) {
            coderResult.throwException();
        }
        this.h.flip();
        int iRemaining = this.h.remaining();
        while (this.h.hasRemaining()) {
            c1928b.a(this.h.get());
        }
        this.h.compact();
        return iRemaining;
    }

    public boolean i() {
        return this.c < this.d;
    }

    public void j(java.io.InputStream inputStream, int i, w40.i iVar) {
        if (inputStream == null) {
            throw new java.lang.IllegalArgumentException("Input stream may not be null");
        }
        if (i <= 0) {
            throw new java.lang.IllegalArgumentException("Buffer size may not be negative or zero");
        }
        if (iVar == null) {
            throw new java.lang.IllegalArgumentException("HTTP parameters may not be null");
        }
        this.a = inputStream;
        this.b = new byte[i];
        this.c = 0;
        this.d = 0;
        this.e = new z40.C1927a(i);
        java.nio.charset.Charset charsetForName = java.nio.charset.Charset.forName(w40.l.b(iVar));
        this.f = charsetForName;
        this.i = charsetForName.equals(o);
        this.g = null;
        this.j = iVar.k(w40.InterfaceC1778c.E, -1);
        this.k = iVar.k(w40.InterfaceC1778c.G, 512);
        this.l = f();
        this.m = w40.l.c(iVar);
        this.n = w40.l.d(iVar);
    }

    public final int k(z40.C1928b c1928b) throws java.io.IOException {
        int iO = this.e.o();
        if (iO > 0) {
            if (this.e.f(iO - 1) == 10) {
                iO--;
            }
            if (iO > 0 && this.e.f(iO - 1) == 13) {
                iO--;
            }
        }
        if (this.i) {
            c1928b.d(this.e, 0, iO);
        } else {
            iO = e(c1928b, java.nio.ByteBuffer.wrap(this.e.e(), 0, iO));
        }
        this.e.h();
        return iO;
    }

    public final int l(z40.C1928b c1928b, int i) throws java.io.IOException {
        int i2 = this.c;
        this.c = i + 1;
        if (i > i2 && this.b[i - 1] == 13) {
            i--;
        }
        int i3 = i - i2;
        if (!this.i) {
            return e(c1928b, java.nio.ByteBuffer.wrap(this.b, i2, i3));
        }
        c1928b.g(this.b, i2, i3);
        return i3;
    }

    @Override // u40.InterfaceC1616a
    public int length() {
        return this.d - this.c;
    }

    public final int m() {
        for (int i = this.c; i < this.d; i++) {
            if (this.b[i] == 10) {
                return i;
            }
        }
        return -1;
    }

    @Override // u40.f
    public int read() throws java.io.IOException {
        while (!i()) {
            if (g() == -1) {
                return -1;
            }
        }
        byte[] bArr = this.b;
        int i = this.c;
        this.c = i + 1;
        return bArr[i] & v60.C1740a.b;
    }

    @Override // u40.f
    public java.lang.String readLine() throws java.io.IOException {
        z40.C1928b c1928b = new z40.C1928b(64);
        if (a(c1928b) != -1) {
            return c1928b.toString();
        }
        return null;
    }

    @Override // u40.f
    public int read(byte[] bArr, int i, int i2) throws java.io.IOException {
        if (bArr == null) {
            return 0;
        }
        if (i()) {
            int iMin = java.lang.Math.min(i2, this.d - this.c);
            java.lang.System.arraycopy(this.b, this.c, bArr, i, iMin);
            this.c += iMin;
            return iMin;
        }
        if (i2 > this.k) {
            int i3 = this.a.read(bArr, i, i2);
            if (i3 > 0) {
                this.l.b(i3);
            }
            return i3;
        }
        while (!i()) {
            if (g() == -1) {
                return -1;
            }
        }
        int iMin2 = java.lang.Math.min(i2, this.d - this.c);
        java.lang.System.arraycopy(this.b, this.c, bArr, i, iMin2);
        this.c += iMin2;
        return iMin2;
    }

    @Override // u40.f
    public int read(byte[] bArr) throws java.io.IOException {
        if (bArr == null) {
            return 0;
        }
        return read(bArr, 0, bArr.length);
    }
}
