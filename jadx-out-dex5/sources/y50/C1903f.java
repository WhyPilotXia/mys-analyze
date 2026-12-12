package y50;

/* renamed from: y50.f, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C1903f extends y50.j {

    @i.n0
    public static int i = 16384;
    public final y50.l d;
    public final long e;
    public final java.nio.ByteBuffer f;
    public final org.chromium.net.A0 g = new y50.C1903f.a();
    public long h;

    /* renamed from: y50.f$a */
    public class a extends org.chromium.net.A0 {
        @Override // org.chromium.net.A0
        public long getLength() {
            return y50.C1903f.this.e;
        }

        @Override // org.chromium.net.A0
        public void read(final org.chromium.net.C0 uploadDataSink, final java.nio.ByteBuffer byteBuffer) {
            i50.C1030i c1030iA = i50.C1030i.a("CronetFixedModeOutputStream.UploadDataProviderImpl#read");
            try {
                if (byteBuffer.remaining() >= y50.C1903f.this.f.remaining()) {
                    byteBuffer.put(y50.C1903f.this.f);
                    uploadDataSink.b(false);
                    y50.C1903f.this.d.quit();
                } else {
                    int iLimit = y50.C1903f.this.f.limit();
                    byteBuffer.put(y50.C1903f.this.f);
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

    public C1903f(y50.C1904g connection, long contentLength, y50.l messageLoop) {
        java.util.Objects.requireNonNull(connection);
        if (contentLength < 0) {
            throw new java.lang.IllegalArgumentException("Content length must be larger than 0 for non-chunked upload.");
        }
        this.e = contentLength;
        this.f = java.nio.ByteBuffer.allocate((int) java.lang.Math.min(contentLength, i));
        this.d = messageLoop;
        this.h = 0L;
    }

    private void s() throws java.io.IOException {
        if (this.f.hasRemaining()) {
            return;
        }
        x();
    }

    public static void w(int length) {
        i = length;
    }

    private void x() throws java.io.IOException {
        i50.C1030i c1030iA = i50.C1030i.a("CronetFixedModeOutputStream#uploadBufferInternal");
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

    @Override // y50.j
    public void c() throws java.io.IOException {
        if (this.h < this.e) {
            throw new java.net.ProtocolException("Content received is less than Content-Length.");
        }
    }

    @Override // y50.j
    public boolean d() throws java.io.IOException {
        return true;
    }

    @Override // y50.j
    public org.chromium.net.A0 e() {
        return this.g;
    }

    public final void r(int numBytes) throws java.net.ProtocolException {
        if (this.h + numBytes <= this.e) {
            return;
        }
        throw new java.net.ProtocolException("expected " + (this.e - this.h) + " bytes but received " + numBytes);
    }

    @Override // java.io.OutputStream
    public void write(int oneByte) throws java.io.IOException {
        b();
        r(1);
        s();
        this.f.put((byte) oneByte);
        this.h++;
        z();
    }

    public final void z() throws java.io.IOException {
        if (this.h == this.e) {
            x();
        }
    }

    @Override // java.io.OutputStream
    public void write(byte[] buffer, int offset, int count) throws java.io.IOException {
        b();
        if (buffer.length - offset >= count && offset >= 0 && count >= 0) {
            r(count);
            int i2 = count;
            while (i2 > 0) {
                s();
                int iMin = java.lang.Math.min(i2, this.f.remaining());
                this.f.put(buffer, (offset + count) - i2, iMin);
                i2 -= iMin;
            }
            this.h += count;
            z();
            return;
        }
        throw new java.lang.IndexOutOfBoundsException();
    }
}
