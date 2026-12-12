package r30;

/* renamed from: r30.k, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1524k extends r30.AbstractC1525l {
    public final java.lang.String l;
    public final java.lang.String m;

    public C1524k(int i, int i2, int i3, byte[] bArr) throws Z20.h, java.io.IOException {
        super(i, i2, i3, bArr);
        int iD = b30.C0522d.d(bArr);
        if (iD < 0) {
            throw new Z20.h("PNG zTXt chunk keyword is unterminated.");
        }
        java.nio.charset.Charset charset = java.nio.charset.StandardCharsets.ISO_8859_1;
        this.l = new java.lang.String(bArr, 0, iD, charset);
        int i4 = iD + 1;
        int i5 = iD + 2;
        byte b = bArr[i4];
        if (b != 0) {
            throw new Z20.h("PNG zTXt chunk has unexpected compression method: " + ((int) b));
        }
        int length = bArr.length - i5;
        byte[] bArr2 = new byte[length];
        java.lang.System.arraycopy(bArr, i5, bArr2, 0, length);
        this.m = new java.lang.String(b30.C0522d.g(new java.util.zip.InflaterInputStream(new java.io.ByteArrayInputStream(bArr2))), charset);
    }

    @Override // r30.AbstractC1525l
    public org.apache.commons.imaging.formats.png.m r() {
        return new org.apache.commons.imaging.formats.png.m.c(this.l, this.m);
    }

    @Override // r30.AbstractC1525l
    public java.lang.String s() {
        return this.l;
    }

    @Override // r30.AbstractC1525l
    public java.lang.String u() {
        return this.m;
    }
}
