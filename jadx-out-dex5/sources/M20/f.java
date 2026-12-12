package M20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class f extends java.io.FilterOutputStream {
    public java.io.InputStream a;
    public final java.lang.Object b;

    public f(java.io.OutputStream outputStream) {
        super(outputStream);
        this.b = new java.lang.Object();
    }

    public java.io.InputStream a() throws java.io.IOException {
        synchronized (this.b) {
            try {
                if (this.a == null) {
                    this.a = b();
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
        return this.a;
    }

    public abstract java.io.InputStream b() throws java.io.IOException;

    public void c() throws java.io.IOException {
        close();
        synchronized (this.b) {
            try {
                java.io.InputStream inputStream = this.a;
                if (inputStream != null) {
                    inputStream.close();
                    this.a = null;
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    public f() {
        this(null);
    }
}
