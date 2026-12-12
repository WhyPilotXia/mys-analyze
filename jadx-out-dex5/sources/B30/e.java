package b30;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class e extends java.io.OutputStream {
    public final java.io.OutputStream a;
    public java.nio.ByteOrder b;
    public int c;

    public e(java.io.OutputStream outputStream, java.nio.ByteOrder byteOrder) {
        java.nio.ByteOrder byteOrder2 = java.nio.ByteOrder.BIG_ENDIAN;
        this.b = byteOrder;
        this.a = outputStream;
    }

    public int a() {
        return this.c;
    }

    public java.nio.ByteOrder b() {
        return this.b;
    }

    public void c(java.nio.ByteOrder byteOrder) {
        this.b = byteOrder;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws java.io.IOException {
        this.a.close();
    }

    public final void d(int i) throws java.io.IOException {
        if (this.b == java.nio.ByteOrder.BIG_ENDIAN) {
            write((i >> 8) & 255);
            write(i & 255);
        } else {
            write(i & 255);
            write((i >> 8) & 255);
        }
    }

    public final void e(int i) throws java.io.IOException {
        if (this.b == java.nio.ByteOrder.BIG_ENDIAN) {
            write((i >> 16) & 255);
            write((i >> 8) & 255);
            write(i & 255);
        } else {
            write(i & 255);
            write((i >> 8) & 255);
            write((i >> 16) & 255);
        }
    }

    public final void f(int i) throws java.io.IOException {
        if (this.b == java.nio.ByteOrder.BIG_ENDIAN) {
            write((i >> 24) & 255);
            write((i >> 16) & 255);
            write((i >> 8) & 255);
            write(i & 255);
            return;
        }
        write(i & 255);
        write((i >> 8) & 255);
        write((i >> 16) & 255);
        write((i >> 24) & 255);
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws java.io.IOException {
        this.a.flush();
    }

    @Override // java.io.OutputStream
    public void write(int i) throws java.io.IOException {
        this.a.write(i);
        this.c++;
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr) throws java.io.IOException {
        this.a.write(bArr, 0, bArr.length);
        this.c += bArr.length;
    }

    public e(java.io.OutputStream outputStream) {
        this.b = java.nio.ByteOrder.BIG_ENDIAN;
        this.a = outputStream;
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i, int i2) throws java.io.IOException {
        this.a.write(bArr, i, i2);
        this.c += i2;
    }
}
