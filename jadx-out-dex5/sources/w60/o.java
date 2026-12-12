package w60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class o extends java.io.Writer {
    public final java.io.ByteArrayOutputStream a = new java.io.ByteArrayOutputStream();
    public final java.io.OutputStreamWriter b = new java.io.OutputStreamWriter(a(), java.nio.charset.StandardCharsets.UTF_8);

    public java.io.OutputStream a() {
        return this.a;
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws java.io.IOException {
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() throws java.io.IOException {
    }

    public java.lang.String toString() {
        return v60.O.h(this.a.toByteArray());
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i, int i2) throws java.io.IOException {
        synchronized (this.a) {
            this.b.write(cArr, i, i2);
            this.b.flush();
        }
    }
}
