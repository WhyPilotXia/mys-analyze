package w60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class s extends java.io.InputStream {
    public byte[] a;
    public java.io.InputStream b;
    public java.io.OutputStream c;

    public s(java.io.InputStream inputStream, java.io.OutputStream outputStream) {
        this.b = inputStream;
        this.c = outputStream;
    }

    public final byte[] a() {
        if (this.a == null) {
            this.a = new byte[2048];
        }
        return this.a;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws java.io.IOException {
        byte[] bArrA = a();
        while (true) {
            int i = this.b.read(bArrA);
            if (i <= 0) {
                this.c.close();
                this.b.close();
                return;
            }
            this.c.write(bArrA, 0, i);
        }
    }

    @Override // java.io.InputStream
    public int read() throws java.io.IOException {
        byte[] bArrA = a();
        if (read(bArrA, 0, 1) == 1) {
            return bArrA[0] & v60.C1740a.b;
        }
        return -1;
    }

    @Override // java.io.InputStream
    public long skip(long j) throws java.io.IOException {
        int i;
        byte[] bArrA = a();
        long j2 = 0;
        while (0 < j && (i = this.b.read(bArrA, 0, (int) java.lang.Math.min(bArrA.length, j))) > 0) {
            this.c.write(bArrA, 0, i);
            long j3 = i;
            j2 += j3;
            j -= j3;
        }
        return j2;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws java.io.IOException {
        if (i2 == 0) {
            return 0;
        }
        int i3 = this.b.read(bArr, i, i2);
        if (i3 > 0) {
            this.c.write(bArr, i, i3);
        }
        return i3;
    }
}
