package s40;

@Q30.c
/* renamed from: s40.e, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1551e extends java.io.InputStream {
    public static final int i = 1;
    public static final int j = 2;
    public static final int k = 3;
    public static final int l = 2048;
    public final u40.f a;
    public final z40.C1928b b;
    public int c;
    public int d;
    public int e;
    public boolean f = false;
    public boolean g = false;
    public P30.InterfaceC0306f[] h = new P30.InterfaceC0306f[0];

    public C1551e(u40.f fVar) {
        if (fVar == null) {
            throw new java.lang.IllegalArgumentException("Session input buffer may not be null");
        }
        this.a = fVar;
        this.e = 0;
        this.b = new z40.C1928b(16);
        this.c = 1;
    }

    public final int a() throws java.io.IOException {
        int i2 = this.c;
        if (i2 != 1) {
            if (i2 != 3) {
                throw new java.lang.IllegalStateException("Inconsistent codec state");
            }
            this.b.l();
            if (this.a.a(this.b) == -1) {
                return 0;
            }
            if (!this.b.q()) {
                throw new P30.C("Unexpected content at the end of chunk");
            }
            this.c = 1;
        }
        this.b.l();
        if (this.a.a(this.b) == -1) {
            return 0;
        }
        int iO = this.b.o(59);
        if (iO < 0) {
            iO = this.b.s();
        }
        try {
            return java.lang.Integer.parseInt(this.b.v(0, iO), 16);
        } catch (java.lang.NumberFormatException unused) {
            throw new P30.C("Bad chunk header");
        }
    }

    @Override // java.io.InputStream
    public int available() throws java.io.IOException {
        u40.f fVar = this.a;
        if (fVar instanceof u40.InterfaceC1616a) {
            return java.lang.Math.min(((u40.InterfaceC1616a) fVar).length(), this.d - this.e);
        }
        return 0;
    }

    public P30.InterfaceC0306f[] b() {
        return (P30.InterfaceC0306f[]) this.h.clone();
    }

    public final void c() throws java.io.IOException {
        int iA = a();
        this.d = iA;
        if (iA < 0) {
            throw new P30.C("Negative chunk size");
        }
        this.c = 2;
        this.e = 0;
        if (iA == 0) {
            this.f = true;
            d();
        }
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws java.io.IOException {
        if (this.g) {
            return;
        }
        try {
            if (!this.f) {
                do {
                } while (read(new byte[2048]) >= 0);
            }
        } finally {
            this.f = true;
            this.g = true;
        }
    }

    public final void d() throws java.io.IOException {
        try {
            this.h = s40.AbstractC1547a.b(this.a, -1, -1, null);
        } catch (P30.C0315o e) {
            P30.C c = new P30.C("Invalid footer: " + e.getMessage());
            c.initCause(e);
            throw c;
        }
    }

    @Override // java.io.InputStream
    public int read() throws java.io.IOException {
        if (this.g) {
            throw new java.io.IOException("Attempted read from closed stream.");
        }
        if (this.f) {
            return -1;
        }
        if (this.c != 2) {
            c();
            if (this.f) {
                return -1;
            }
        }
        int i2 = this.a.read();
        if (i2 != -1) {
            int i3 = this.e + 1;
            this.e = i3;
            if (i3 >= this.d) {
                this.c = 3;
            }
        }
        return i2;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i2, int i3) throws java.io.IOException {
        if (!this.g) {
            if (this.f) {
                return -1;
            }
            if (this.c != 2) {
                c();
                if (this.f) {
                    return -1;
                }
            }
            int i4 = this.a.read(bArr, i2, java.lang.Math.min(i3, this.d - this.e));
            if (i4 != -1) {
                int i5 = this.e + i4;
                this.e = i5;
                if (i5 >= this.d) {
                    this.c = 3;
                }
                return i4;
            }
            this.f = true;
            throw new P30.N("Truncated chunk ( expected size: " + this.d + "; actual size: " + this.e + ")");
        }
        throw new java.io.IOException("Attempted read from closed stream.");
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) throws java.io.IOException {
        return read(bArr, 0, bArr.length);
    }
}
