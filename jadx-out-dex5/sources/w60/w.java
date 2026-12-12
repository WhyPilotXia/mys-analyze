package w60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class w extends java.io.FilterInputStream {
    public final w60.h a;
    public int b;

    public w(java.io.InputStream inputStream, w60.h hVar) {
        super(inputStream);
        this.a = hVar;
    }

    public final void a() {
        this.a.a(this.b);
    }

    public final void b() {
        this.a.b();
    }

    public int c() {
        return this.b;
    }

    public final java.io.InterruptedIOException d(java.io.InterruptedIOException interruptedIOException) {
        java.io.InterruptedIOException interruptedIOException2 = new java.io.InterruptedIOException(java.text.MessageFormat.format(P50.a.d().A9, java.lang.Integer.valueOf(this.b)));
        interruptedIOException2.initCause(interruptedIOException);
        return interruptedIOException2;
    }

    public void e(int i) {
        if (i < 0) {
            throw new java.lang.IllegalArgumentException(java.text.MessageFormat.format(P50.a.d().u6, java.lang.Integer.valueOf(i)));
        }
        this.b = i;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() throws java.io.IOException {
        try {
            try {
                a();
                return super.read();
            } catch (java.io.InterruptedIOException e) {
                throw d(e);
            }
        } finally {
            b();
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public long skip(long j) throws java.io.IOException {
        try {
            try {
                a();
                return super.skip(j);
            } catch (java.io.InterruptedIOException e) {
                throw d(e);
            }
        } finally {
            b();
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr) throws java.io.IOException {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws java.io.IOException {
        try {
            try {
                a();
                return super.read(bArr, i, i2);
            } catch (java.io.InterruptedIOException e) {
                throw d(e);
            }
        } finally {
            b();
        }
    }
}
