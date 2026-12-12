package M20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class b extends C20.b {
    public static final byte[] d;
    public static final int e;
    public final java.io.InputStream b;
    public final M20.f c;

    static {
        byte[] bArr = {-54, -2, -48, 13};
        d = bArr;
        e = bArr.length;
    }

    public b(java.io.InputStream inputStream) throws java.io.IOException {
        this(inputStream, M20.d.IN_MEMORY);
    }

    public static boolean g(byte[] bArr, int i) {
        if (i < e) {
            return false;
        }
        for (int i2 = 0; i2 < e; i2++) {
            if (bArr[i2] != d[i2]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.io.InputStream
    public int available() throws java.io.IOException {
        return this.c.a().available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws java.io.IOException {
        try {
            this.c.c();
        } finally {
            java.io.InputStream inputStream = this.b;
            if (inputStream != null) {
                inputStream.close();
            }
        }
    }

    @Override // java.io.InputStream
    public synchronized void mark(int i) {
        try {
            this.c.a().mark(i);
        } catch (java.io.IOException e2) {
            throw new java.lang.RuntimeException(e2);
        }
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        try {
            return this.c.a().markSupported();
        } catch (java.io.IOException unused) {
            return false;
        }
    }

    @Override // java.io.InputStream
    public int read() throws java.io.IOException {
        return this.c.a().read();
    }

    @Override // java.io.InputStream
    public synchronized void reset() throws java.io.IOException {
        this.c.a().reset();
    }

    @Override // java.io.InputStream
    public long skip(long j) throws java.io.IOException {
        return Y20.r.m(this.c.a(), j);
    }

    public b(java.io.InputStream inputStream, M20.d dVar) throws java.io.IOException {
        this(inputStream, null, dVar, null);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) throws java.io.IOException {
        return this.c.a().read(bArr);
    }

    public b(java.io.InputStream inputStream, java.util.Map<java.lang.String, java.lang.String> map) throws java.io.IOException {
        this(inputStream, M20.d.IN_MEMORY, map);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws java.io.IOException {
        return this.c.a().read(bArr, i, i2);
    }

    public b(java.io.InputStream inputStream, M20.d dVar, java.util.Map<java.lang.String, java.lang.String> map) throws java.io.IOException {
        this(inputStream, null, dVar, map);
    }

    public b(java.io.File file) throws java.io.IOException {
        this(file, M20.d.IN_MEMORY);
    }

    public b(java.io.File file, M20.d dVar) throws java.io.IOException {
        this(null, file, dVar, null);
    }

    public b(java.io.File file, java.util.Map<java.lang.String, java.lang.String> map) throws java.io.IOException {
        this(file, M20.d.IN_MEMORY, map);
    }

    public b(java.io.File file, M20.d dVar, java.util.Map<java.lang.String, java.lang.String> map) throws java.io.IOException {
        this(null, file, dVar, map);
    }

    public b(java.io.InputStream inputStream, java.io.File file, M20.d dVar, java.util.Map<java.lang.String, java.lang.String> map) throws java.io.IOException {
        this.b = inputStream;
        M20.f fVarNewStreamBridge = dVar.newStreamBridge();
        this.c = fVarNewStreamBridge;
        java.util.jar.JarOutputStream jarOutputStream = new java.util.jar.JarOutputStream(fVarNewStreamBridge);
        try {
            W20.a.d dVarB = W20.a.b();
            if (map != null) {
                dVarB.c().putAll(map);
            }
            if (file == null) {
                dVarB.f(new Y20.l(inputStream), jarOutputStream);
            } else {
                dVarB.g(file, jarOutputStream);
            }
            jarOutputStream.close();
        } catch (java.lang.Throwable th) {
            try {
                throw th;
            } catch (java.lang.Throwable th2) {
                try {
                    jarOutputStream.close();
                } catch (java.lang.Throwable th3) {
                    th.addSuppressed(th3);
                }
                throw th2;
            }
        }
    }
}
