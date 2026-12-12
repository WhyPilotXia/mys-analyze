package K30;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class a extends java.io.InputStream {
    public final java.io.InputStream a;
    public final java.io.ByteArrayOutputStream b = new java.io.ByteArrayOutputStream();

    public a(java.io.InputStream inputStream) {
        this.a = inputStream;
    }

    public byte[] a() {
        return this.b.toByteArray();
    }

    @Override // java.io.InputStream
    public int available() throws java.io.IOException {
        return this.a.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws java.io.IOException {
        this.a.close();
    }

    @Override // java.io.InputStream
    public int read() throws java.io.IOException {
        int i = this.a.read();
        this.b.write(i);
        return i;
    }
}
