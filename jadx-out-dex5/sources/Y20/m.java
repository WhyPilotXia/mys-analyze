package Y20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class m extends java.io.FilterInputStream {
    public long a;

    public m(java.io.InputStream inputStream) {
        super(inputStream);
    }

    public final void c(long j) {
        if (j != -1) {
            this.a += j;
        }
    }

    public long d() {
        return this.a;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() throws java.io.IOException {
        int i = ((java.io.FilterInputStream) this).in.read();
        if (i >= 0) {
            c(1L);
        }
        return i;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr) throws java.io.IOException {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws java.io.IOException {
        if (i2 == 0) {
            return 0;
        }
        int i3 = ((java.io.FilterInputStream) this).in.read(bArr, i, i2);
        if (i3 >= 0) {
            c(i3);
        }
        return i3;
    }
}
