package T50;

/* renamed from: T50.e, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C0337e {
    public final T50.b0 a;
    public final long b;
    public final long c;
    public final byte[] d;

    public C0337e(T50.b0 b0Var, long j, byte[] bArr) {
        this.a = b0Var;
        this.b = j;
        this.c = j + bArr.length;
        this.d = bArr;
    }

    public void a(java.util.zip.Inflater inflater, byte[] bArr, long j, int i) throws java.util.zip.DataFormatException {
        inflater.setInput(this.d, (int) (j - this.b), i);
        while (inflater.inflate(bArr, 0, bArr.length) > 0) {
        }
    }

    public boolean b(T50.b0 b0Var, long j) {
        return this.a.equals(b0Var) && this.b <= j && j < this.c;
    }

    public int c(int i, byte[] bArr, int i2, int i3) {
        int iMin = java.lang.Math.min(this.d.length - i, i3);
        java.lang.System.arraycopy(this.d, i, bArr, i2, iMin);
        return iMin;
    }

    public int d(long j, byte[] bArr, int i, int i2) {
        return c((int) (j - this.b), bArr, i, i2);
    }

    public void e(java.util.zip.CRC32 crc32, long j, int i) {
        crc32.update(this.d, (int) (j - this.b), i);
    }

    public int f(long j, java.util.zip.Inflater inflater) throws java.util.zip.DataFormatException {
        int i = (int) (j - this.b);
        byte[] bArr = this.d;
        int length = bArr.length - i;
        if (length > 0) {
            inflater.setInput(bArr, i, length);
            return length;
        }
        throw new java.util.zip.DataFormatException(java.lang.String.valueOf(length) + " bytes to inflate: at pos=" + j + "; block.start=" + this.b + "; ptr=" + i + "; block.length=" + this.d.length);
    }

    public int g() {
        return this.d.length;
    }

    public void h(W50.r rVar, long j, int i) throws java.io.IOException {
        rVar.write(this.d, (int) (j - this.b), i);
    }

    public java.nio.ByteBuffer i(int i) {
        java.nio.ByteBuffer byteBufferWrap = java.nio.ByteBuffer.wrap(this.d);
        byteBufferWrap.position(i);
        return byteBufferWrap;
    }
}
