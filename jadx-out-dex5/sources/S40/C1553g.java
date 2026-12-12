package s40;

@Q30.c
/* renamed from: s40.g, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1553g extends java.io.InputStream {
    public static final int e = 2048;
    public long a;
    public long b = 0;
    public boolean c = false;
    public u40.f d;

    public C1553g(u40.f fVar, long j) {
        this.d = null;
        if (fVar == null) {
            throw new java.lang.IllegalArgumentException("Input stream may not be null");
        }
        if (j < 0) {
            throw new java.lang.IllegalArgumentException("Content length may not be negative");
        }
        this.d = fVar;
        this.a = j;
    }

    @Override // java.io.InputStream
    public int available() throws java.io.IOException {
        u40.f fVar = this.d;
        if (fVar instanceof u40.InterfaceC1616a) {
            return java.lang.Math.min(((u40.InterfaceC1616a) fVar).length(), (int) (this.a - this.b));
        }
        return 0;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws java.io.IOException {
        if (this.c) {
            return;
        }
        try {
            if (this.b < this.a) {
                do {
                } while (read(new byte[2048]) >= 0);
            }
        } finally {
            this.c = true;
        }
    }

    @Override // java.io.InputStream
    public int read() throws java.io.IOException {
        if (this.c) {
            throw new java.io.IOException("Attempted read from closed stream.");
        }
        if (this.b >= this.a) {
            return -1;
        }
        int i = this.d.read();
        if (i != -1) {
            this.b++;
        } else if (this.b < this.a) {
            throw new P30.C0301a("Premature end of Content-Length delimited message body (expected: " + this.a + "; received: " + this.b);
        }
        return i;
    }

    @Override // java.io.InputStream
    public long skip(long j) throws java.io.IOException {
        int i;
        if (j <= 0) {
            return 0L;
        }
        byte[] bArr = new byte[2048];
        long jMin = java.lang.Math.min(j, this.a - this.b);
        long j2 = 0;
        while (jMin > 0 && (i = read(bArr, 0, (int) java.lang.Math.min(2048L, jMin))) != -1) {
            long j3 = i;
            j2 += j3;
            jMin -= j3;
        }
        return j2;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws java.io.IOException {
        if (!this.c) {
            long j = this.b;
            long j2 = this.a;
            if (j >= j2) {
                return -1;
            }
            if (i2 + j > j2) {
                i2 = (int) (j2 - j);
            }
            int i3 = this.d.read(bArr, i, i2);
            if (i3 != -1 || this.b >= this.a) {
                if (i3 > 0) {
                    this.b += i3;
                }
                return i3;
            }
            throw new P30.C0301a("Premature end of Content-Length delimited message body (expected: " + this.a + "; received: " + this.b);
        }
        throw new java.io.IOException("Attempted read from closed stream.");
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) throws java.io.IOException {
        return read(bArr, 0, bArr.length);
    }
}
