package K20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class a extends C20.b implements Y20.s {
    public final Y20.m b;
    public final java.io.InputStream c;

    public a(java.io.InputStream inputStream) throws java.io.IOException {
        Y20.m mVar = new Y20.m(inputStream);
        this.b = mVar;
        this.c = new org.tukaani.xz.LZMAInputStream(mVar, -1);
    }

    public static boolean g(byte[] bArr, int i) {
        return bArr != null && i >= 3 && bArr[0] == 93 && bArr[1] == 0 && bArr[2] == 0;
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
    public int read() throws java.io.IOException {
        int i = this.c.read();
        c(i == -1 ? 0 : 1);
        return i;
    }

    @Override // java.io.InputStream
    public long skip(long j) throws java.io.IOException {
        return Y20.r.m(this.c, j);
    }

    public a(java.io.InputStream inputStream, int i) throws java.io.IOException {
        try {
            Y20.m mVar = new Y20.m(inputStream);
            this.b = mVar;
            this.c = new org.tukaani.xz.LZMAInputStream(mVar, i);
        } catch (org.tukaani.xz.MemoryLimitException e) {
            throw new s20.C1542a(e.getMemoryNeeded(), e.getMemoryLimit(), e);
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws java.io.IOException {
        int i3 = this.c.read(bArr, i, i2);
        c(i3);
        return i3;
    }
}
