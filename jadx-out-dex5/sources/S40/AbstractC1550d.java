package s40;

@Q30.c
/* renamed from: s40.d, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class AbstractC1550d implements u40.g, u40.InterfaceC1616a {
    public static final java.nio.charset.Charset k = java.nio.charset.Charset.forName("US-ASCII");
    public static final byte[] l = {13, 10};
    public java.io.OutputStream a;
    public z40.C1927a b;
    public java.nio.charset.Charset c;
    public java.nio.charset.CharsetEncoder d;
    public java.nio.ByteBuffer e;
    public boolean f = true;
    public int g = 512;
    public s40.C1561o h;
    public java.nio.charset.CodingErrorAction i;
    public java.nio.charset.CodingErrorAction j;

    @Override // u40.g
    public void a(z40.C1928b c1928b) throws java.io.IOException {
        if (c1928b == null) {
            return;
        }
        int i = 0;
        if (this.f) {
            int iS = c1928b.s();
            while (iS > 0) {
                int iMin = java.lang.Math.min(this.b.g() - this.b.o(), iS);
                if (iMin > 0) {
                    this.b.b(c1928b, i, iMin);
                }
                if (this.b.n()) {
                    e();
                }
                i += iMin;
                iS -= iMin;
            }
        } else {
            h(java.nio.CharBuffer.wrap(c1928b.i(), 0, c1928b.s()));
        }
        write(l);
    }

    @Override // u40.InterfaceC1616a
    public int available() {
        return c() - length();
    }

    @Override // u40.g
    public void b(java.lang.String str) throws java.io.IOException {
        if (str == null) {
            return;
        }
        if (str.length() > 0) {
            if (this.f) {
                for (int i = 0; i < str.length(); i++) {
                    write(str.charAt(i));
                }
            } else {
                h(java.nio.CharBuffer.wrap(str));
            }
        }
        write(l);
    }

    @Override // u40.InterfaceC1616a
    public int c() {
        return this.b.g();
    }

    public s40.C1561o d() {
        return new s40.C1561o();
    }

    public void e() throws java.io.IOException {
        int iO = this.b.o();
        if (iO > 0) {
            this.a.write(this.b.e(), 0, iO);
            this.b.h();
            this.h.b(iO);
        }
    }

    public final void f(java.nio.charset.CoderResult coderResult) throws java.io.IOException {
        if (coderResult.isError()) {
            coderResult.throwException();
        }
        this.e.flip();
        while (this.e.hasRemaining()) {
            write(this.e.get());
        }
        this.e.compact();
    }

    @Override // u40.g
    public void flush() throws java.io.IOException {
        e();
        this.a.flush();
    }

    public void g(java.io.OutputStream outputStream, int i, w40.i iVar) {
        if (outputStream == null) {
            throw new java.lang.IllegalArgumentException("Input stream may not be null");
        }
        if (i <= 0) {
            throw new java.lang.IllegalArgumentException("Buffer size may not be negative or zero");
        }
        if (iVar == null) {
            throw new java.lang.IllegalArgumentException("HTTP parameters may not be null");
        }
        this.a = outputStream;
        this.b = new z40.C1927a(i);
        java.nio.charset.Charset charsetForName = java.nio.charset.Charset.forName(w40.l.b(iVar));
        this.c = charsetForName;
        this.f = charsetForName.equals(k);
        this.d = null;
        this.g = iVar.k(w40.InterfaceC1778c.G, 512);
        this.h = d();
        this.i = w40.l.c(iVar);
        this.j = w40.l.d(iVar);
    }

    @Override // u40.g
    public u40.e getMetrics() {
        return this.h;
    }

    public final void h(java.nio.CharBuffer charBuffer) throws java.io.IOException {
        if (charBuffer.hasRemaining()) {
            if (this.d == null) {
                java.nio.charset.CharsetEncoder charsetEncoderNewEncoder = this.c.newEncoder();
                this.d = charsetEncoderNewEncoder;
                charsetEncoderNewEncoder.onMalformedInput(this.i);
                this.d.onUnmappableCharacter(this.j);
            }
            if (this.e == null) {
                this.e = java.nio.ByteBuffer.allocate(1024);
            }
            this.d.reset();
            while (charBuffer.hasRemaining()) {
                f(this.d.encode(charBuffer, this.e, true));
            }
            f(this.d.flush(this.e));
            this.e.clear();
        }
    }

    @Override // u40.InterfaceC1616a
    public int length() {
        return this.b.o();
    }

    @Override // u40.g
    public void write(byte[] bArr, int i, int i2) throws java.io.IOException {
        if (bArr == null) {
            return;
        }
        if (i2 > this.g || i2 > this.b.g()) {
            e();
            this.a.write(bArr, i, i2);
            this.h.b(i2);
        } else {
            if (i2 > this.b.g() - this.b.o()) {
                e();
            }
            this.b.c(bArr, i, i2);
        }
    }

    @Override // u40.g
    public void write(byte[] bArr) throws java.io.IOException {
        if (bArr == null) {
            return;
        }
        write(bArr, 0, bArr.length);
    }

    @Override // u40.g
    public void write(int i) throws java.io.IOException {
        if (this.b.n()) {
            e();
        }
        this.b.a(i);
    }
}
