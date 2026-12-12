package D20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class a extends C20.b implements Y20.s {
    public final Y20.m b;
    public final A40.b c;

    public a(java.io.InputStream inputStream) throws java.io.IOException {
        Y20.m mVar = new Y20.m(inputStream);
        this.b = mVar;
        this.c = new A40.b(mVar);
    }

    @Override // Y20.s
    public long a() {
        return this.b.d();
    }

    @Override // java.io.InputStream
    public int available() throws java.io.IOException {
        return this.c.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws java.io.IOException {
        this.c.close();
    }

    @Override // java.io.InputStream
    public synchronized void mark(int i) {
        this.c.mark(i);
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return this.c.markSupported();
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) throws java.io.IOException {
        return this.c.read(bArr);
    }

    @Override // java.io.InputStream
    public synchronized void reset() throws java.io.IOException {
        this.c.reset();
    }

    @Override // java.io.InputStream
    public long skip(long j) throws java.io.IOException {
        return Y20.r.m(this.c, j);
    }

    public java.lang.String toString() {
        return this.c.toString();
    }

    @Override // java.io.InputStream
    public int read() throws java.io.IOException {
        int i = this.c.read();
        c(i == -1 ? 0 : 1);
        return i;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws java.io.IOException {
        int i3 = this.c.read(bArr, i, i2);
        c(i3);
        return i3;
    }
}
