package M20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class c extends C20.c {
    public boolean a;
    public final java.io.OutputStream b;
    public final M20.f c;
    public final java.util.Map<java.lang.String, java.lang.String> d;

    public c(java.io.OutputStream outputStream) throws java.io.IOException {
        this(outputStream, M20.d.IN_MEMORY);
    }

    public void a() throws java.io.IOException {
        if (this.a) {
            return;
        }
        this.a = true;
        W20.a.c cVarA = W20.a.a();
        if (this.d != null) {
            cVarA.c().putAll(this.d);
        }
        java.util.jar.JarInputStream jarInputStream = new java.util.jar.JarInputStream(this.c.a());
        try {
            cVarA.e(jarInputStream, this.b);
            jarInputStream.close();
        } catch (java.lang.Throwable th) {
            try {
                throw th;
            } catch (java.lang.Throwable th2) {
                try {
                    jarInputStream.close();
                } catch (java.lang.Throwable th3) {
                    th.addSuppressed(th3);
                }
                throw th2;
            }
        }
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws java.io.IOException {
        try {
            a();
            try {
                this.c.c();
            } finally {
            }
        } catch (java.lang.Throwable th) {
            try {
                this.c.c();
                throw th;
            } finally {
            }
        }
    }

    @Override // java.io.OutputStream
    public void write(int i) throws java.io.IOException {
        this.c.write(i);
    }

    public c(java.io.OutputStream outputStream, M20.d dVar) throws java.io.IOException {
        this(outputStream, dVar, null);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) throws java.io.IOException {
        this.c.write(bArr);
    }

    public c(java.io.OutputStream outputStream, java.util.Map<java.lang.String, java.lang.String> map) throws java.io.IOException {
        this(outputStream, M20.d.IN_MEMORY, map);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) throws java.io.IOException {
        this.c.write(bArr, i, i2);
    }

    public c(java.io.OutputStream outputStream, M20.d dVar, java.util.Map<java.lang.String, java.lang.String> map) throws java.io.IOException {
        this.b = outputStream;
        this.c = dVar.newStreamBridge();
        this.d = map;
    }
}
