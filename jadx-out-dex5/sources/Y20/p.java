package Y20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class p extends java.io.OutputStream implements java.nio.channels.WritableByteChannel {
    public final java.nio.channels.WritableByteChannel a;
    public final int b;
    public final java.nio.ByteBuffer c;
    public final java.util.concurrent.atomic.AtomicBoolean d = new java.util.concurrent.atomic.AtomicBoolean(false);

    public static class b implements java.nio.channels.WritableByteChannel {
        public final java.io.OutputStream a;
        public final java.util.concurrent.atomic.AtomicBoolean b;

        @Override // java.nio.channels.Channel, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws java.io.IOException {
            if (this.b.compareAndSet(false, true)) {
                this.a.close();
            }
        }

        @Override // java.nio.channels.Channel
        public boolean isOpen() {
            return !this.b.get();
        }

        @Override // java.nio.channels.WritableByteChannel
        public int write(java.nio.ByteBuffer byteBuffer) throws java.io.IOException {
            if (!isOpen()) {
                throw new java.nio.channels.ClosedChannelException();
            }
            if (!byteBuffer.hasArray()) {
                throw new java.io.IOException("Direct buffer somehow written to BufferAtATimeOutputChannel");
            }
            try {
                int iPosition = byteBuffer.position();
                int iLimit = byteBuffer.limit() - iPosition;
                this.a.write(byteBuffer.array(), byteBuffer.arrayOffset() + iPosition, iLimit);
                byteBuffer.position(byteBuffer.limit());
                return iLimit;
            } catch (java.io.IOException e) {
                try {
                    close();
                } catch (java.io.IOException unused) {
                }
                throw e;
            }
        }

        public b(java.io.OutputStream outputStream) {
            this.b = new java.util.concurrent.atomic.AtomicBoolean(false);
            this.a = outputStream;
        }
    }

    public p(java.io.OutputStream outputStream, int i) {
        if (outputStream instanceof java.io.FileOutputStream) {
            this.a = ((java.io.FileOutputStream) outputStream).getChannel();
            this.c = java.nio.ByteBuffer.allocateDirect(i);
        } else {
            this.a = new Y20.p.b(outputStream);
            this.c = java.nio.ByteBuffer.allocate(i);
        }
        this.b = i;
    }

    public void a() throws java.io.IOException {
        if (this.c.position() != 0) {
            c();
            d();
        }
    }

    public final void b() throws java.io.IOException {
        if (this.c.hasRemaining()) {
            return;
        }
        d();
    }

    public final void c() {
        this.c.order(java.nio.ByteOrder.nativeOrder());
        int iRemaining = this.c.remaining();
        if (iRemaining > 8) {
            int iPosition = this.c.position() & 7;
            if (iPosition != 0) {
                int i = 8 - iPosition;
                for (int i2 = 0; i2 < i; i2++) {
                    this.c.put((byte) 0);
                }
                iRemaining -= i;
            }
            while (iRemaining >= 8) {
                this.c.putLong(0L);
                iRemaining -= 8;
            }
        }
        while (this.c.hasRemaining()) {
            this.c.put((byte) 0);
        }
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    public void close() throws java.io.IOException {
        if (this.d.compareAndSet(false, true)) {
            try {
                a();
            } finally {
                this.a.close();
            }
        }
    }

    public final void d() throws java.io.IOException {
        this.c.flip();
        int iWrite = this.a.write(this.c);
        boolean zHasRemaining = this.c.hasRemaining();
        int i = this.b;
        if (iWrite != i || zHasRemaining) {
            throw new java.io.IOException(java.lang.String.format("Failed to write %,d bytes atomically. Only wrote  %,d", java.lang.Integer.valueOf(i), java.lang.Integer.valueOf(iWrite)));
        }
        this.c.clear();
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        if (!this.a.isOpen()) {
            this.d.set(true);
        }
        return !this.d.get();
    }

    @Override // java.io.OutputStream
    public void write(int i) throws java.io.IOException {
        if (!isOpen()) {
            throw new java.nio.channels.ClosedChannelException();
        }
        this.c.put((byte) i);
        b();
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) throws java.io.IOException {
        if (!isOpen()) {
            throw new java.nio.channels.ClosedChannelException();
        }
        while (i2 > 0) {
            int iMin = java.lang.Math.min(i2, this.c.remaining());
            this.c.put(bArr, i, iMin);
            b();
            i2 -= iMin;
            i += iMin;
        }
    }

    public p(java.nio.channels.WritableByteChannel writableByteChannel, int i) {
        this.a = writableByteChannel;
        this.b = i;
        this.c = java.nio.ByteBuffer.allocateDirect(i);
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(java.nio.ByteBuffer byteBuffer) throws java.io.IOException {
        int i;
        if (isOpen()) {
            int iRemaining = byteBuffer.remaining();
            if (iRemaining < this.c.remaining()) {
                this.c.put(byteBuffer);
            } else {
                int iLimit = byteBuffer.limit();
                if (this.c.position() != 0) {
                    int iRemaining2 = this.c.remaining();
                    byteBuffer.limit(byteBuffer.position() + iRemaining2);
                    this.c.put(byteBuffer);
                    d();
                    i = iRemaining - iRemaining2;
                } else {
                    i = iRemaining;
                }
                while (i >= this.b) {
                    byteBuffer.limit(byteBuffer.position() + this.b);
                    this.a.write(byteBuffer);
                    i -= this.b;
                }
                byteBuffer.limit(iLimit);
                this.c.put(byteBuffer);
            }
            return iRemaining;
        }
        throw new java.nio.channels.ClosedChannelException();
    }
}
