package A40;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class b extends java.io.InputStream {
    public static final int e = 16384;
    public byte[] a;
    public int b;
    public int c;
    public final A40.l d;

    public b(java.io.InputStream inputStream) throws java.io.IOException {
        this(inputStream, 16384, null);
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws java.io.IOException {
        A40.l.a(this.d);
    }

    @Override // java.io.InputStream
    public int read() throws java.io.IOException {
        if (this.c >= this.b) {
            byte[] bArr = this.a;
            int i = read(bArr, 0, bArr.length);
            this.b = i;
            this.c = 0;
            if (i == -1) {
                return -1;
            }
        }
        byte[] bArr2 = this.a;
        int i2 = this.c;
        this.c = i2 + 1;
        return bArr2[i2] & v60.C1740a.b;
    }

    public b(java.io.InputStream inputStream, int i) throws java.io.IOException {
        this(inputStream, i, null);
    }

    public b(java.io.InputStream inputStream, int i, byte[] bArr) throws java.io.IOException {
        A40.l lVar = new A40.l();
        this.d = lVar;
        if (i <= 0) {
            throw new java.lang.IllegalArgumentException("Bad buffer size:" + i);
        }
        if (inputStream != null) {
            this.a = new byte[i];
            this.b = 0;
            this.c = 0;
            try {
                A40.l.c(lVar, inputStream);
                if (bArr != null) {
                    A40.e.s(lVar, bArr);
                    return;
                }
                return;
            } catch (A40.c e2) {
                throw new java.io.IOException("Brotli decoder initialization failed", e2);
            }
        }
        throw new java.lang.IllegalArgumentException("source is null");
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws java.io.IOException {
        if (i < 0) {
            throw new java.lang.IllegalArgumentException("Bad offset: " + i);
        }
        if (i2 >= 0) {
            int i3 = i + i2;
            if (i3 > bArr.length) {
                throw new java.lang.IllegalArgumentException("Buffer overflow: " + i3 + " > " + bArr.length);
            }
            if (i2 == 0) {
                return 0;
            }
            int iMax = java.lang.Math.max(this.b - this.c, 0);
            if (iMax != 0) {
                iMax = java.lang.Math.min(iMax, i2);
                java.lang.System.arraycopy(this.a, this.c, bArr, i, iMax);
                this.c += iMax;
                i += iMax;
                i2 -= iMax;
                if (i2 == 0) {
                    return iMax;
                }
            }
            try {
                A40.l lVar = this.d;
                lVar.Z = bArr;
                lVar.U = i;
                lVar.V = i2;
                lVar.W = 0;
                A40.e.i(lVar);
                int i4 = this.d.W;
                if (i4 == 0) {
                    return -1;
                }
                return i4 + iMax;
            } catch (A40.c e2) {
                throw new java.io.IOException("Brotli stream decoding failed", e2);
            }
        }
        throw new java.lang.IllegalArgumentException("Bad length: " + i2);
    }
}
