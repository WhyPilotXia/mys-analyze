package O20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class b extends C20.c {
    public final org.tukaani.xz.XZOutputStream a;

    public b(java.io.OutputStream outputStream) throws java.io.IOException {
        this.a = new org.tukaani.xz.XZOutputStream(outputStream, new org.tukaani.xz.LZMA2Options());
    }

    public void a() throws java.io.IOException {
        this.a.finish();
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws java.io.IOException {
        this.a.close();
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws java.io.IOException {
        this.a.flush();
    }

    @Override // java.io.OutputStream
    public void write(int i) throws java.io.IOException {
        this.a.write(i);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) throws java.io.IOException {
        this.a.write(bArr, i, i2);
    }

    public b(java.io.OutputStream outputStream, int i) throws java.io.IOException {
        this.a = new org.tukaani.xz.XZOutputStream(outputStream, new org.tukaani.xz.LZMA2Options(i));
    }
}
