package Y20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class x implements java.nio.channels.SeekableByteChannel {
    public static final int e = 1073741823;
    public byte[] a;
    public final java.util.concurrent.atomic.AtomicBoolean b;
    public int c;
    public int d;

    public x(byte[] bArr) {
        this.b = new java.util.concurrent.atomic.AtomicBoolean();
        this.a = bArr;
        this.d = bArr.length;
    }

    public byte[] a() {
        return this.a;
    }

    public final void b() throws java.nio.channels.ClosedChannelException {
        if (!isOpen()) {
            throw new java.nio.channels.ClosedChannelException();
        }
    }

    public final void c(int i) {
        int length = this.a.length;
        if (length <= 0) {
            length = 1;
        }
        if (i < 1073741823) {
            while (length < i) {
                length <<= 1;
            }
            i = length;
        }
        this.a = java.util.Arrays.copyOf(this.a, i);
    }

    @Override // java.nio.channels.Channel, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.b.set(true);
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return !this.b.get();
    }

    @Override // java.nio.channels.SeekableByteChannel
    public long position() {
        return this.c;
    }

    @Override // java.nio.channels.SeekableByteChannel, java.nio.channels.ReadableByteChannel
    public int read(java.nio.ByteBuffer byteBuffer) throws java.io.IOException {
        b();
        int iRemaining = byteBuffer.remaining();
        int i = this.d;
        int i2 = this.c;
        int i3 = i - i2;
        if (i3 <= 0) {
            return -1;
        }
        if (iRemaining > i3) {
            iRemaining = i3;
        }
        byteBuffer.put(this.a, i2, iRemaining);
        this.c += iRemaining;
        return iRemaining;
    }

    @Override // java.nio.channels.SeekableByteChannel
    public long size() {
        return this.d;
    }

    @Override // java.nio.channels.SeekableByteChannel
    public java.nio.channels.SeekableByteChannel truncate(long j) {
        if (j < 0 || j > 2147483647L) {
            throw new java.lang.IllegalArgumentException("Size has to be in range 0.. 2147483647");
        }
        if (this.d > j) {
            this.d = (int) j;
        }
        if (this.c > j) {
            this.c = (int) j;
        }
        return this;
    }

    @Override // java.nio.channels.SeekableByteChannel, java.nio.channels.WritableByteChannel
    public int write(java.nio.ByteBuffer byteBuffer) throws java.io.IOException {
        b();
        int iRemaining = byteBuffer.remaining();
        int i = this.d;
        int i2 = this.c;
        if (iRemaining > i - i2) {
            int i3 = i2 + iRemaining;
            if (i3 < 0) {
                c(Integer.MAX_VALUE);
                iRemaining = Integer.MAX_VALUE - this.c;
            } else {
                c(i3);
            }
        }
        byteBuffer.get(this.a, this.c, iRemaining);
        int i4 = this.c + iRemaining;
        this.c = i4;
        if (this.d < i4) {
            this.d = i4;
        }
        return iRemaining;
    }

    @Override // java.nio.channels.SeekableByteChannel
    public java.nio.channels.SeekableByteChannel position(long j) throws java.io.IOException {
        b();
        if (j < 0 || j > 2147483647L) {
            throw new java.io.IOException("Position has to be in range 0.. 2147483647");
        }
        this.c = (int) j;
        return this;
    }

    public x() {
        this(Y20.f.a);
    }

    public x(int i) {
        this(new byte[i]);
    }
}
