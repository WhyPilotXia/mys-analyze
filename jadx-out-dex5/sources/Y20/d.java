package Y20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class d extends java.io.InputStream {
    public final java.io.InputStream a;
    public long b;

    public d(java.io.InputStream inputStream, long j) {
        this.a = inputStream;
        this.b = j;
    }

    public long a() {
        return this.b;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // java.io.InputStream
    public int read() throws java.io.IOException {
        long j = this.b;
        if (j <= 0) {
            return -1;
        }
        this.b = j - 1;
        return this.a.read();
    }

    @Override // java.io.InputStream
    public long skip(long j) throws java.io.IOException {
        long jSkip = this.a.skip(java.lang.Math.min(this.b, j));
        this.b -= jSkip;
        return jSkip;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws java.io.IOException {
        if (i2 == 0) {
            return 0;
        }
        long j = this.b;
        if (j == 0) {
            return -1;
        }
        if (i2 > j) {
            i2 = (int) j;
        }
        int i3 = this.a.read(bArr, i, i2);
        if (i3 >= 0) {
            this.b -= i3;
        }
        return i3;
    }
}
