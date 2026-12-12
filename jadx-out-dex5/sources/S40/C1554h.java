package s40;

@Q30.c
/* renamed from: s40.h, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1554h extends java.io.OutputStream {
    public final u40.g a;
    public final long b;
    public long c = 0;
    public boolean d = false;

    public C1554h(u40.g gVar, long j) {
        if (gVar == null) {
            throw new java.lang.IllegalArgumentException("Session output buffer may not be null");
        }
        if (j < 0) {
            throw new java.lang.IllegalArgumentException("Content length may not be negative");
        }
        this.a = gVar;
        this.b = j;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws java.io.IOException {
        if (this.d) {
            return;
        }
        this.d = true;
        this.a.flush();
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws java.io.IOException {
        this.a.flush();
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) throws java.io.IOException {
        if (this.d) {
            throw new java.io.IOException("Attempted write to closed stream.");
        }
        long j = this.c;
        long j2 = this.b;
        if (j < j2) {
            long j3 = j2 - j;
            if (i2 > j3) {
                i2 = (int) j3;
            }
            this.a.write(bArr, i, i2);
            this.c += i2;
        }
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) throws java.io.IOException {
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.OutputStream
    public void write(int i) throws java.io.IOException {
        if (this.d) {
            throw new java.io.IOException("Attempted write to closed stream.");
        }
        if (this.c < this.b) {
            this.a.write(i);
            this.c++;
        }
    }
}
