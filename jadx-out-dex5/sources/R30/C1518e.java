package r30;

/* renamed from: r30.e, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1518e extends r30.C1514a {
    public final int l;
    public final int m;
    public final int n;
    public final org.apache.commons.imaging.formats.png.g o;
    public final int p;
    public final int q;
    public final org.apache.commons.imaging.formats.png.e r;

    public C1518e(int i, int i2, int i3, byte[] bArr) throws Z20.h, java.io.IOException {
        super(i, i2, i3, bArr);
        java.io.ByteArrayInputStream byteArrayInputStream = new java.io.ByteArrayInputStream(bArr);
        this.l = b30.C0522d.o("Width", byteArrayInputStream, "Not a Valid Png File: IHDR Corrupt", j());
        this.m = b30.C0522d.o("Height", byteArrayInputStream, "Not a Valid Png File: IHDR Corrupt", j());
        this.n = b30.C0522d.r("BitDepth", byteArrayInputStream, "Not a Valid Png File: IHDR Corrupt");
        byte bR = b30.C0522d.r("ColorType", byteArrayInputStream, "Not a Valid Png File: IHDR Corrupt");
        org.apache.commons.imaging.formats.png.g colorType = org.apache.commons.imaging.formats.png.g.getColorType(bR);
        this.o = colorType;
        if (colorType == null) {
            throw new Z20.h("PNG: unknown color type: " + ((int) bR));
        }
        this.p = b30.C0522d.r("CompressionMethod", byteArrayInputStream, "Not a Valid Png File: IHDR Corrupt");
        this.q = b30.C0522d.r("FilterMethod", byteArrayInputStream, "Not a Valid Png File: IHDR Corrupt");
        byte bR2 = b30.C0522d.r("InterlaceMethod", byteArrayInputStream, "Not a Valid Png File: IHDR Corrupt");
        if (bR2 >= 0 && bR2 < org.apache.commons.imaging.formats.png.e.values().length) {
            this.r = org.apache.commons.imaging.formats.png.e.values()[bR2];
            return;
        }
        throw new Z20.h("PNG: unknown interlace method: " + ((int) bR2));
    }
}
