package F20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class b extends C20.c {
    public final java.util.zip.DeflaterOutputStream a;
    public final java.util.zip.Deflater b;

    public b(java.io.OutputStream outputStream) throws java.io.IOException {
        this(outputStream, new F20.c());
    }

    public void a() throws java.io.IOException {
        this.a.finish();
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws java.io.IOException {
        try {
            this.a.close();
        } finally {
            this.b.end();
        }
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws java.io.IOException {
        this.a.flush();
    }

    @Override // java.io.OutputStream
    public void write(int i) throws java.io.IOException {
        this.a.write(i);
    }

    public b(java.io.OutputStream outputStream, F20.c cVar) throws java.io.IOException {
        java.util.zip.Deflater deflater = new java.util.zip.Deflater(cVar.a(), !cVar.d());
        this.b = deflater;
        this.a = new java.util.zip.DeflaterOutputStream(outputStream, deflater);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) throws java.io.IOException {
        this.a.write(bArr, i, i2);
    }
}
