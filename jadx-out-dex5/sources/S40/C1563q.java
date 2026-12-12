package s40;

@Q30.c
/* renamed from: s40.q, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1563q extends java.io.OutputStream {
    public final u40.g a;
    public boolean b = false;

    public C1563q(u40.g gVar) {
        if (gVar == null) {
            throw new java.lang.IllegalArgumentException("Session output buffer may not be null");
        }
        this.a = gVar;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws java.io.IOException {
        if (this.b) {
            return;
        }
        this.b = true;
        this.a.flush();
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws java.io.IOException {
        this.a.flush();
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) throws java.io.IOException {
        if (this.b) {
            throw new java.io.IOException("Attempted write to closed stream.");
        }
        this.a.write(bArr, i, i2);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) throws java.io.IOException {
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.OutputStream
    public void write(int i) throws java.io.IOException {
        if (!this.b) {
            this.a.write(i);
            return;
        }
        throw new java.io.IOException("Attempted write to closed stream.");
    }
}
