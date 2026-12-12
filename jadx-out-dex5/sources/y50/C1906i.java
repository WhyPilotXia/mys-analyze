package y50;

/* renamed from: y50.i, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1906i extends java.io.InputStream {
    public static final int e = 32768;
    public final y50.C1904g a;
    public boolean b;
    public java.nio.ByteBuffer c;
    public java.io.IOException d;

    public C1906i(y50.C1904g httpURLConnection) {
        this.a = httpURLConnection;
    }

    public final void a() throws java.io.IOException {
        if (this.b) {
            java.io.IOException iOException = this.d;
            if (iOException != null) {
                throw iOException;
            }
        } else {
            if (b()) {
                return;
            }
            if (this.c == null) {
                this.c = java.nio.ByteBuffer.allocateDirect(32768);
            }
            this.a.t(this.c);
            java.io.IOException iOException2 = this.d;
            if (iOException2 != null) {
                throw iOException2;
            }
            java.nio.ByteBuffer byteBuffer = this.c;
            if (byteBuffer != null) {
            }
        }
    }

    @Override // java.io.InputStream
    public int available() throws java.io.IOException {
        if (!this.b) {
            if (b()) {
                return this.c.remaining();
            }
            return 0;
        }
        java.io.IOException iOException = this.d;
        if (iOException == null) {
            return 0;
        }
        throw iOException;
    }

    public final boolean b() {
        java.nio.ByteBuffer byteBuffer = this.c;
        return byteBuffer != null && byteBuffer.hasRemaining();
    }

    public void c(java.io.IOException exception) {
        this.d = exception;
        this.b = true;
        this.c = null;
    }

    @Override // java.io.InputStream
    public int read() throws java.io.IOException {
        a();
        if (b()) {
            return this.c.get() & v60.C1740a.b;
        }
        return -1;
    }

    @Override // java.io.InputStream
    public int read(byte[] buffer, int byteOffset, int byteCount) throws java.io.IOException {
        if (byteOffset < 0 || byteCount < 0 || byteOffset + byteCount > buffer.length) {
            throw new java.lang.IndexOutOfBoundsException();
        }
        if (byteCount == 0) {
            return 0;
        }
        a();
        if (!b()) {
            return -1;
        }
        int iMin = java.lang.Math.min(this.c.limit() - this.c.position(), byteCount);
        this.c.get(buffer, byteOffset, iMin);
        return iMin;
    }
}
