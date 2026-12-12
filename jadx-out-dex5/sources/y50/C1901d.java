package y50;

/* renamed from: y50.d, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C1901d extends y50.j {
    public final y50.l d;
    public final java.nio.ByteBuffer e;
    public final org.chromium.net.A0 f = new y50.C1901d.a();
    public boolean g;

    /* renamed from: y50.d$a */
    public class a extends org.chromium.net.A0 {
        @Override // org.chromium.net.A0
        public long getLength() {
            return -1L;
        }

        @Override // org.chromium.net.A0
        public void read(final org.chromium.net.C0 uploadDataSink, final java.nio.ByteBuffer byteBuffer) {
            i50.C1030i c1030iA = i50.C1030i.a("CronetChunkedOutputStream.UploadDataProviderImpl#read");
            try {
                if (byteBuffer.remaining() >= y50.C1901d.this.e.remaining()) {
                    byteBuffer.put(y50.C1901d.this.e);
                    uploadDataSink.b(y50.C1901d.this.g);
                    if (!y50.C1901d.this.g) {
                        y50.C1901d.this.d.quit();
                    }
                } else {
                    int iLimit = y50.C1901d.this.e.limit();
                    byteBuffer.put(y50.C1901d.this.e);
                    uploadDataSink.b(false);
                }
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
            uploadDataSink.c(new java.net.HttpRetryException("Cannot retry streamed Http body", -1));
        }

        public a() {
        }
    }

    public C1901d(y50.C1904g connection, int chunkLength, y50.l messageLoop) {
        java.util.Objects.requireNonNull(connection);
        if (chunkLength <= 0) {
            throw new java.lang.IllegalArgumentException("chunkLength should be greater than 0");
        }
        this.e = java.nio.ByteBuffer.allocate(chunkLength);
        this.d = messageLoop;
    }

    @Override // y50.j
    public void c() throws java.io.IOException {
    }

    @Override // y50.j, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws java.io.IOException {
        super.close();
        if (this.g) {
            return;
        }
        this.g = true;
    }

    @Override // y50.j
    public boolean d() throws java.io.IOException {
        return true;
    }

    @Override // y50.j
    public org.chromium.net.A0 e() {
        return this.f;
    }

    public final void r() throws java.io.IOException {
        if (this.e.hasRemaining()) {
            return;
        }
        s();
    }

    public final void s() throws java.io.IOException {
        i50.C1030i c1030iA = i50.C1030i.a("CronetChunkedOutputStream#uploadBufferInternal");
        try {
            b();
            this.d.d();
            a();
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

    @Override // java.io.OutputStream
    public void write(int oneByte) throws java.io.IOException {
        r();
        this.e.put((byte) oneByte);
    }

    @Override // java.io.OutputStream
    public void write(byte[] buffer, int offset, int count) throws java.io.IOException {
        b();
        if (buffer.length - offset < count || offset < 0 || count < 0) {
            throw new java.lang.IndexOutOfBoundsException();
        }
        int i = count;
        while (i > 0) {
            int iMin = java.lang.Math.min(i, this.e.remaining());
            this.e.put(buffer, (offset + count) - i, iMin);
            i -= iMin;
            r();
        }
    }
}
