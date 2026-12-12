package y50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class j extends java.io.OutputStream {
    public java.io.IOException a;
    public boolean b;
    public boolean c;

    public void a() throws java.io.IOException {
        java.io.IOException iOException = this.a;
        if (iOException != null) {
            throw iOException;
        }
    }

    public void b() throws java.io.IOException {
        if (this.c) {
            a();
            throw new java.io.IOException("Writing after request completed.");
        }
        if (this.b) {
            throw new java.io.IOException("Stream has been closed.");
        }
    }

    public abstract void c() throws java.io.IOException;

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws java.io.IOException {
        this.b = true;
    }

    public abstract boolean d() throws java.io.IOException;

    public abstract org.chromium.net.A0 e();

    public void f(java.io.IOException exception) {
        this.a = exception;
        this.c = true;
    }

    public boolean isClosed() {
        return this.b;
    }
}
