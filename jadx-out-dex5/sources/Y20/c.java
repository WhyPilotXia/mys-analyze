package Y20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class c extends java.io.InputStream {
    public final long a;
    public java.nio.ByteBuffer b;
    public long c;

    public c(long j, long j2) {
        long j3 = j + j2;
        this.a = j3;
        if (j3 >= j) {
            this.c = j;
            return;
        }
        throw new java.lang.IllegalArgumentException("Invalid length of stream at offset=" + j + ", length=" + j2);
    }

    public abstract int a(long j, java.nio.ByteBuffer byteBuffer) throws java.io.IOException;

    @Override // java.io.InputStream
    public synchronized int read() throws java.io.IOException {
        try {
            if (this.c >= this.a) {
                return -1;
            }
            java.nio.ByteBuffer byteBuffer = this.b;
            if (byteBuffer == null) {
                this.b = java.nio.ByteBuffer.allocate(1);
            } else {
                byteBuffer.rewind();
            }
            if (a(this.c, this.b) < 1) {
                return -1;
            }
            this.c++;
            return this.b.get() & v60.C1740a.b;
        } catch (java.lang.Throwable th) {
            throw th;
        }
    }

    @Override // java.io.InputStream
    public synchronized int read(byte[] bArr, int i, int i2) throws java.io.IOException {
        long j = this.c;
        long j2 = this.a;
        if (j >= j2) {
            return -1;
        }
        long jMin = java.lang.Math.min(i2, j2 - j);
        if (jMin <= 0) {
            return 0;
        }
        if (i >= 0 && i <= bArr.length && jMin <= bArr.length - i) {
            int iA = a(this.c, java.nio.ByteBuffer.wrap(bArr, i, (int) jMin));
            if (iA > 0) {
                this.c += iA;
            }
            return iA;
        }
        throw new java.lang.IndexOutOfBoundsException("offset or len are out of bounds");
    }
}
