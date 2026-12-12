package w60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class x extends java.io.OutputStream {
    public final java.io.OutputStream a;
    public final w60.h b;
    public int c;

    public x(java.io.OutputStream outputStream, w60.h hVar) {
        this.a = outputStream;
        this.b = hVar;
    }

    public final void a() {
        this.b.a(this.c);
    }

    public final void b() {
        this.b.b();
    }

    public int c() {
        return this.c;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws java.io.IOException {
        try {
            try {
                a();
                this.a.close();
            } catch (java.io.InterruptedIOException e) {
                throw e(e);
            }
        } finally {
            b();
        }
    }

    public void d(int i) {
        if (i < 0) {
            throw new java.lang.IllegalArgumentException(java.text.MessageFormat.format(P50.a.d().u6, java.lang.Integer.valueOf(i)));
        }
        this.c = i;
    }

    public final java.io.InterruptedIOException e(java.io.InterruptedIOException interruptedIOException) {
        java.io.InterruptedIOException interruptedIOException2 = new java.io.InterruptedIOException(java.text.MessageFormat.format(P50.a.d().Md, java.lang.Integer.valueOf(this.c)));
        interruptedIOException2.initCause(interruptedIOException);
        return interruptedIOException2;
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws java.io.IOException {
        try {
            try {
                a();
                this.a.flush();
            } catch (java.io.InterruptedIOException e) {
                throw e(e);
            }
        } finally {
            b();
        }
    }

    @Override // java.io.OutputStream
    public void write(int i) throws java.io.IOException {
        try {
            try {
                a();
                this.a.write(i);
            } catch (java.io.InterruptedIOException e) {
                throw e(e);
            }
        } finally {
            b();
        }
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) throws java.io.IOException {
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) throws java.io.IOException {
        try {
            try {
                a();
                this.a.write(bArr, i, i2);
            } catch (java.io.InterruptedIOException e) {
                throw e(e);
            }
        } finally {
            b();
        }
    }
}
