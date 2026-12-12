package U50;

/* renamed from: U50.e, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C0385e extends U50.AbstractC0387f {
    public final java.nio.ByteBuffer d;

    public C0385e(U50.C0408p0 c0408p0, long j, java.nio.ByteBuffer byteBuffer) {
        super(c0408p0, j, byteBuffer.capacity());
        this.d = byteBuffer;
    }

    @Override // U50.AbstractC0387f
    public int b(int i, byte[] bArr, int i2, int i3) {
        java.nio.ByteBuffer byteBufferSlice = this.d.slice();
        byteBufferSlice.position(i);
        int iMin = java.lang.Math.min(byteBufferSlice.remaining(), i3);
        byteBufferSlice.get(bArr, i2, iMin);
        return iMin;
    }

    @Override // U50.AbstractC0387f
    public int d(int i, java.util.zip.Inflater inflater) throws java.util.zip.DataFormatException {
        java.nio.ByteBuffer byteBufferSlice = this.d.slice();
        byteBufferSlice.position(i);
        int iMin = java.lang.Math.min(byteBufferSlice.remaining(), 512);
        byte[] bArr = new byte[iMin];
        byteBufferSlice.get(bArr, 0, iMin);
        inflater.setInput(bArr, 0, iMin);
        return iMin;
    }

    @Override // U50.AbstractC0387f
    public void g(W50.r rVar, long j, int i) throws java.io.IOException {
        java.nio.ByteBuffer byteBufferSlice = this.d.slice();
        byteBufferSlice.position((int) (j - this.b));
        while (i > 0) {
            byte[] bArrB = rVar.b();
            int iMin = java.lang.Math.min(i, bArrB.length);
            byteBufferSlice.get(bArrB, 0, iMin);
            rVar.write(bArrB, 0, iMin);
            i -= iMin;
        }
    }
}
