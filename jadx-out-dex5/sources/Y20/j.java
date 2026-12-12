package Y20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class j extends java.io.InputStream {
    public final java.io.InputStream a;
    public final java.util.zip.Checksum b;

    public j(java.util.zip.Checksum checksum, java.io.InputStream inputStream) {
        java.util.Objects.requireNonNull(checksum, "checksum");
        java.util.Objects.requireNonNull(inputStream, "in");
        this.b = checksum;
        this.a = inputStream;
    }

    public long a() {
        return this.b.getValue();
    }

    @Override // java.io.InputStream
    public int read() throws java.io.IOException {
        int i = this.a.read();
        if (i >= 0) {
            this.b.update(i);
        }
        return i;
    }

    @Override // java.io.InputStream
    public long skip(long j) throws java.io.IOException {
        return read() >= 0 ? 1L : 0L;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) throws java.io.IOException {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws java.io.IOException {
        if (i2 == 0) {
            return 0;
        }
        int i3 = this.a.read(bArr, i, i2);
        if (i3 >= 0) {
            this.b.update(bArr, i, i3);
        }
        return i3;
    }
}
