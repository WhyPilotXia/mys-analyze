package G20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class a extends C20.b implements Y20.s {
    public java.io.InputStream b;
    public G20.b c;
    public long d;
    public final byte[] e;

    public a(java.io.InputStream inputStream) {
        this(new G20.b(inputStream));
        this.b = inputStream;
    }

    @Override // Y20.s
    public long a() {
        return this.d;
    }

    @Override // java.io.InputStream
    public int available() throws java.io.IOException {
        G20.b bVar = this.c;
        if (bVar != null) {
            return bVar.available();
        }
        return 0;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws java.io.IOException {
        try {
            g();
            java.io.InputStream inputStream = this.b;
            if (inputStream != null) {
                inputStream.close();
                this.b = null;
            }
        } catch (java.lang.Throwable th) {
            if (this.b != null) {
                this.b.close();
                this.b = null;
            }
            throw th;
        }
    }

    public final void g() throws java.io.IOException {
        Y20.r.a(this.c);
        this.c = null;
    }

    @Override // java.io.InputStream
    public int read() throws java.io.IOException {
        int i;
        do {
            i = read(this.e);
            if (i == -1) {
                return -1;
            }
        } while (i == 0);
        if (i == 1) {
            return this.e[0] & v60.C1740a.b;
        }
        throw new java.lang.IllegalStateException("Invalid return value from read: " + i);
    }

    public a(G20.b bVar) {
        this.e = new byte[1];
        this.c = bVar;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws java.io.IOException {
        if (i2 == 0) {
            return 0;
        }
        G20.b bVar = this.c;
        if (bVar == null) {
            return -1;
        }
        try {
            int iS = bVar.s(bArr, i, i2);
            this.d = this.c.w();
            c(iS);
            if (iS == -1) {
                g();
            }
            return iS;
        } catch (java.lang.RuntimeException e) {
            throw new java.io.IOException("Invalid Deflate64 input", e);
        }
    }
}
