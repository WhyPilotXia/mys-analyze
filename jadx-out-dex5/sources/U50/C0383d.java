package U50;

/* renamed from: U50.d, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C0383d extends U50.AbstractC0387f {
    public final byte[] d;

    public C0383d(U50.C0408p0 c0408p0, long j, byte[] bArr) {
        super(c0408p0, j, bArr.length);
        this.d = bArr;
    }

    @Override // U50.AbstractC0387f
    public int b(int i, byte[] bArr, int i2, int i3) {
        int iMin = java.lang.Math.min(this.d.length - i, i3);
        java.lang.System.arraycopy(this.d, i, bArr, i2, iMin);
        return iMin;
    }

    @Override // U50.AbstractC0387f
    public int d(int i, java.util.zip.Inflater inflater) throws java.util.zip.DataFormatException {
        byte[] bArr = this.d;
        int length = bArr.length - i;
        inflater.setInput(bArr, i, length);
        return length;
    }

    @Override // U50.AbstractC0387f
    public void g(W50.r rVar, long j, int i) throws java.io.IOException {
        rVar.write(this.d, (int) (j - this.b), i);
    }

    public void h(java.util.zip.Inflater inflater, byte[] bArr, long j, int i) throws java.util.zip.DataFormatException {
        inflater.setInput(this.d, (int) (j - this.b), i);
        while (inflater.inflate(bArr, 0, bArr.length) > 0) {
        }
    }

    public void i(java.util.zip.CRC32 crc32, long j, int i) {
        crc32.update(this.d, (int) (j - this.b), i);
    }
}
