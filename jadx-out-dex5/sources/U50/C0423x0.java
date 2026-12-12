package U50;

/* renamed from: U50.x0, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0423x0 extends java.io.InputStream {
    public final U50.X0 a;
    public final U50.C0408p0 b;
    public long c;

    public C0423x0(U50.C0408p0 c0408p0, long j, U50.X0 x0) throws java.io.IOException {
        this.b = c0408p0;
        this.c = j;
        this.a = x0;
        x0.I0(c0408p0, j);
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.a.close();
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws java.io.IOException {
        int iM0 = this.a.m0(this.b, this.c, bArr, i, i2);
        this.c += iM0;
        return iM0;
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
