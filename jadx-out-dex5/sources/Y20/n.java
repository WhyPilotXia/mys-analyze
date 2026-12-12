package Y20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class n extends java.io.FilterOutputStream {
    public long a;

    public n(java.io.OutputStream outputStream) {
        super(outputStream);
    }

    public void a(long j) {
        if (j != -1) {
            this.a += j;
        }
    }

    public long b() {
        return this.a;
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(int i) throws java.io.IOException {
        ((java.io.FilterOutputStream) this).out.write(i);
        a(1L);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bArr) throws java.io.IOException {
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) throws java.io.IOException {
        ((java.io.FilterOutputStream) this).out.write(bArr, i, i2);
        a(i2);
    }
}
