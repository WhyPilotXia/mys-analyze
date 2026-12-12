package r30;

/* renamed from: r30.f, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1519f extends r30.AbstractC1525l {
    public final java.lang.String l;
    public final java.lang.String m;
    public final java.lang.String n;
    public final java.lang.String o;

    public C1519f(int i, int i2, int i3, byte[] bArr) throws Z20.h, java.io.IOException {
        super(i, i2, i3, bArr);
        int iD = b30.C0522d.d(bArr);
        if (iD < 0) {
            throw new Z20.h("PNG iTXt chunk keyword is not terminated.");
        }
        java.nio.charset.Charset charset = java.nio.charset.StandardCharsets.ISO_8859_1;
        this.l = new java.lang.String(bArr, 0, iD, charset);
        int i4 = iD + 2;
        byte b = bArr[iD + 1];
        if (b != 0 && b != 1) {
            throw new Z20.h("PNG iTXt chunk has invalid compression flag: " + ((int) b));
        }
        boolean z = b == 1;
        int i5 = iD + 3;
        byte b2 = bArr[i4];
        if (z && b2 != 0) {
            throw new Z20.h("PNG iTXt chunk has unexpected compression method: " + ((int) b2));
        }
        int iE = b30.C0522d.e(bArr, i5);
        if (iE < 0) {
            throw new Z20.h("PNG iTXt chunk language tag is not terminated.");
        }
        this.n = new java.lang.String(bArr, i5, iE - i5, charset);
        int i6 = iE + 1;
        int iE2 = b30.C0522d.e(bArr, i6);
        if (iE2 < 0) {
            throw new Z20.h("PNG iTXt chunk translated keyword is not terminated.");
        }
        java.nio.charset.Charset charset2 = java.nio.charset.StandardCharsets.UTF_8;
        this.o = new java.lang.String(bArr, i6, iE2 - i6, charset2);
        int i7 = iE2 + 1;
        if (!z) {
            this.m = new java.lang.String(bArr, i7, bArr.length - i7, charset2);
            return;
        }
        int length = bArr.length - i7;
        byte[] bArr2 = new byte[length];
        java.lang.System.arraycopy(bArr, i7, bArr2, 0, length);
        this.m = new java.lang.String(b30.C0522d.g(new java.util.zip.InflaterInputStream(new java.io.ByteArrayInputStream(bArr2))), charset2);
    }

    @Override // r30.AbstractC1525l
    public org.apache.commons.imaging.formats.png.m r() {
        return new org.apache.commons.imaging.formats.png.m.a(this.l, this.m, this.n, this.o);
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
