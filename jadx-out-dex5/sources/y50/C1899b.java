package y50;

/* renamed from: y50.b, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C1899b extends y50.j {
    public static final int j = 16384;
    public static final /* synthetic */ boolean k = false;
    public final int d;
    public final y50.C1904g e;
    public final org.chromium.net.A0 f = new y50.C1899b.a();
    public java.nio.ByteBuffer g;
    public boolean h;
    public boolean i;

    /* renamed from: y50.b$a */
    public class a extends org.chromium.net.A0 {
        @Override // org.chromium.net.A0
        public long getLength() {
            if (y50.C1899b.this.d == -1) {
                return y50.C1899b.this.i ? y50.C1899b.this.g.limit() : y50.C1899b.this.g.position();
            }
            return y50.C1899b.this.d;
        }

        @Override // org.chromium.net.A0
        public void read(org.chromium.net.C0 uploadDataSink, java.nio.ByteBuffer byteBuffer) {
            i50.C1030i c1030iA = i50.C1030i.a("CronetBufferedOutputStream.UploadDataProviderImpl#read");
            try {
                int iRemaining = byteBuffer.remaining();
                if (iRemaining < y50.C1899b.this.g.remaining()) {
                    byteBuffer.put(y50.C1899b.this.g.array(), y50.C1899b.this.g.position(), iRemaining);
                } else {
                    byteBuffer.put(y50.C1899b.this.g);
                }
                uploadDataSink.b(false);
                if (c1030iA != null) {
                    c1030iA.close();
                }
            } catch (java.lang.Throwable th) {
                if (c1030iA != null) {
                    try {
                        c1030iA.close();
                    } catch (java.lang.Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        }

        @Override // org.chromium.net.A0
        public void rewind(org.chromium.net.C0 uploadDataSink) {
            i50.C1030i c1030iA = i50.C1030i.a("CronetBufferedOutputStream.UploadDataProviderImpl#rewind");
            try {
                uploadDataSink.d();
                if (c1030iA != null) {
                    c1030iA.close();
                }
            } catch (java.lang.Throwable th) {
                if (c1030iA != null) {
                    try {
                        c1030iA.close();
                    } catch (java.lang.Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        }

        public a() {
        }
    }

    public C1899b(final y50.C1904g connection, final long contentLength) {
        java.util.Objects.requireNonNull(connection, "Argument connection cannot be null.");
        if (contentLength > 2147483647L) {
            throw new java.lang.IllegalArgumentException("Use setFixedLengthStreamingMode() or setChunkedStreamingMode() for requests larger than 2GB.");
        }
        if (contentLength < 0) {
            throw new java.lang.IllegalArgumentException("Content length < 0.");
        }
        this.e = connection;
        int i = (int) contentLength;
        this.d = i;
        this.g = java.nio.ByteBuffer.allocate(i);
    }

    @Override // y50.j
    public void c() throws java.io.IOException {
    }

    @Override // y50.j, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws java.io.IOException {
        super.close();
        if (this.h) {
            this.e.connect();
            this.h = false;
        }
    }

    @Override // y50.j
    public boolean d() throws java.io.IOException {
        if (!isClosed()) {
            this.h = true;
            return false;
        }
        this.i = true;
        if (this.g.position() < this.d) {
            throw new java.net.ProtocolException("Content received is less than Content-Length");
        }
        return true;
    }

    @Override // y50.j
    public org.chromium.net.A0 e() {
        return this.f;
    }

    public final void r(int count) throws java.io.IOException {
        if (this.d != -1 && this.g.position() + count > this.d) {
            throw new java.net.ProtocolException("exceeded content-length limit of " + this.d + " bytes");
        }
        if (this.d == -1 && this.g.limit() - this.g.position() <= count) {
            java.nio.ByteBuffer byteBufferAllocate = java.nio.ByteBuffer.allocate(java.lang.Math.max(this.g.capacity() * 2, this.g.capacity() + count));
            byteBufferAllocate.put(this.g);
            this.g = byteBufferAllocate;
        }
    }

    @Override // java.io.OutputStream
    public void write(int oneByte) throws java.io.IOException {
        b();
        r(1);
        this.g.put((byte) oneByte);
    }

    @Override // java.io.OutputStream
    public void write(byte[] buffer, int offset, int count) throws java.io.IOException {
        b();
        r(count);
        this.g.put(buffer, offset, count);
    }

    public C1899b(final y50.C1904g connection) {
        java.util.Objects.requireNonNull(connection);
        this.e = connection;
        this.d = -1;
        this.g = java.nio.ByteBuffer.allocate(16384);
    }
}
