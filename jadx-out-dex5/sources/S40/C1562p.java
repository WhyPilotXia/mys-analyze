package s40;

@Q30.c
/* renamed from: s40.p, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1562p extends java.io.InputStream {
    public final u40.f a;
    public boolean b = false;

    public C1562p(u40.f fVar) {
        if (fVar == null) {
            throw new java.lang.IllegalArgumentException("Session input buffer may not be null");
        }
        this.a = fVar;
    }

    @Override // java.io.InputStream
    public int available() throws java.io.IOException {
        u40.f fVar = this.a;
        if (fVar instanceof u40.InterfaceC1616a) {
            return ((u40.InterfaceC1616a) fVar).length();
        }
        return 0;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws java.io.IOException {
        this.b = true;
    }

    @Override // java.io.InputStream
    public int read() throws java.io.IOException {
        if (this.b) {
            return -1;
        }
        return this.a.read();
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws java.io.IOException {
        if (this.b) {
            return -1;
        }
        return this.a.read(bArr, i, i2);
    }
}
