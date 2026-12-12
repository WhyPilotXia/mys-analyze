package w60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class t extends java.io.OutputStream {
    public final java.io.OutputStream a;
    public final java.io.OutputStream b;

    public t(java.io.OutputStream outputStream, java.io.OutputStream outputStream2) {
        this.a = outputStream;
        this.b = outputStream2;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws java.io.IOException {
        try {
            this.a.close();
        } finally {
            this.b.close();
        }
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws java.io.IOException {
        this.a.flush();
        this.b.flush();
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) throws java.io.IOException {
        this.a.write(bArr);
        this.b.write(bArr);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) throws java.io.IOException {
        this.a.write(bArr, i, i2);
        this.b.write(bArr, i, i2);
    }

    @Override // java.io.OutputStream
    public void write(int i) throws java.io.IOException {
        this.a.write(i);
        this.b.write(i);
    }
}
