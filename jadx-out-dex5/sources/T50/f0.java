package T50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class f0 extends java.io.InputStream {
    public final T50.M a;
    public final T50.G b;
    public long c;

    public f0(T50.G g, long j, T50.M m) throws java.io.IOException {
        this.b = g;
        this.c = j;
        this.a = m;
        m.E1(g, j);
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.a.close();
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws java.io.IOException {
        int iW0 = this.a.w0(this.b, this.c, bArr, i, i2);
        this.c += iW0;
        return iW0;
    }

    @Override // java.io.InputStream
    public int read() throws java.io.IOException {
        byte[] bArr = new byte[1];
        if (read(bArr, 0, 1) == 1) {
            return bArr[0] & v60.C1740a.b;
        }
        return -1;
    }
}
