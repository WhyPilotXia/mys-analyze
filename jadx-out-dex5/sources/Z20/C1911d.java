package z20;

/* renamed from: z20.d, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1911d extends java.io.InputStream {
    public static final int d = 8192;
    public final java.nio.ByteBuffer a;
    public final java.nio.channels.SeekableByteChannel b;
    public long c;

    public C1911d(java.nio.channels.SeekableByteChannel seekableByteChannel, long j) {
        this.b = seekableByteChannel;
        this.c = j;
        if (j >= 8192 || j <= 0) {
            this.a = java.nio.ByteBuffer.allocate(8192);
        } else {
            this.a = java.nio.ByteBuffer.allocate((int) j);
        }
    }

    public final int a(int i) throws java.io.IOException {
        this.a.rewind().limit(i);
        int i2 = this.b.read(this.a);
        this.a.flip();
        return i2;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // java.io.InputStream
    public int read() throws java.io.IOException {
        long j = this.c;
        if (j <= 0) {
            return -1;
        }
        this.c = j - 1;
        int iA = a(1);
        return iA < 0 ? iA : this.a.get() & v60.C1740a.b;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws java.io.IOException {
        java.nio.ByteBuffer byteBufferAllocate;
        int iA;
        if (i2 == 0) {
            return 0;
        }
        long j = this.c;
        if (j <= 0) {
            return -1;
        }
        if (i2 > j) {
            i2 = (int) j;
        }
        if (i2 <= this.a.capacity()) {
            byteBufferAllocate = this.a;
            iA = a(i2);
        } else {
            byteBufferAllocate = java.nio.ByteBuffer.allocate(i2);
            iA = this.b.read(byteBufferAllocate);
            byteBufferAllocate.flip();
        }
        if (iA >= 0) {
            byteBufferAllocate.get(bArr, i, iA);
            this.c -= iA;
        }
        return iA;
    }
}
