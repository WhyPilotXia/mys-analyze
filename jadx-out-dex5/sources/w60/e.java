package w60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class e extends java.io.OutputStream {
    public final java.io.OutputStream a;
    public long b;

    public e(java.io.OutputStream outputStream) {
        this.a = outputStream;
    }

    public long a() {
        return this.b;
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
        this.b++;
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) throws java.io.IOException {
        this.a.write(bArr, i, i2);
        this.b += i2;
    }
}
