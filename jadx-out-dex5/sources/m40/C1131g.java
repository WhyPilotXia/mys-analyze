package m40;

/* renamed from: m40.g, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1131g extends java.io.OutputStream {
    public final java.security.MessageDigest a;
    public boolean b;
    public byte[] c;

    public C1131g(java.security.MessageDigest messageDigest) {
        this.a = messageDigest;
        messageDigest.reset();
    }

    public byte[] a() {
        return this.c;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws java.io.IOException {
        if (this.b) {
            return;
        }
        this.b = true;
        this.c = this.a.digest();
        super.close();
    }

    @Override // java.io.OutputStream
    public void write(int i) throws java.io.IOException {
        if (this.b) {
            throw new java.io.IOException("Stream has been already closed");
        }
        this.a.update((byte) i);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) throws java.io.IOException {
        if (!this.b) {
            this.a.update(bArr, i, i2);
            return;
        }
        throw new java.io.IOException("Stream has been already closed");
    }
}
