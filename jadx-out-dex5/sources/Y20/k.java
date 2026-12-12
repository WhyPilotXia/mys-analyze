package Y20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class k extends java.io.InputStream {
    public final java.io.InputStream a;
    public long b;
    public final long c;
    public final java.util.zip.Checksum d;

    public k(java.util.zip.Checksum checksum, java.io.InputStream inputStream, long j, long j2) {
        this.d = checksum;
        this.a = inputStream;
        this.c = j2;
        this.b = j;
    }

    public long a() {
        return this.b;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws java.io.IOException {
        this.a.close();
    }

    @Override // java.io.InputStream
    public int read() throws java.io.IOException {
        if (this.b <= 0) {
            return -1;
        }
        int i = this.a.read();
        if (i >= 0) {
            this.d.update(i);
            this.b--;
        }
        if (this.b != 0 || this.c == this.d.getValue()) {
            return i;
        }
        throw new java.io.IOException("Checksum verification failed");
    }

    @Override // java.io.InputStream
    public long skip(long j) throws java.io.IOException {
        return read() >= 0 ? 1L : 0L;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) throws java.io.IOException {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws java.io.IOException {
        if (i2 == 0) {
            return 0;
        }
        int i3 = this.a.read(bArr, i, i2);
        if (i3 >= 0) {
            this.d.update(bArr, i, i3);
            this.b -= i3;
        }
        if (this.b > 0 || this.c == this.d.getValue()) {
            return i3;
        }
        throw new java.io.IOException("Checksum verification failed");
    }
}
