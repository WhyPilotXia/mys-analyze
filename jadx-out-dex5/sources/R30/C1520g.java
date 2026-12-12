package r30;

/* renamed from: r30.g, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1520g extends r30.C1514a {
    public final int l;
    public final int m;
    public final int n;

    public C1520g(int i, int i2, int i3, byte[] bArr) throws java.io.IOException {
        super(i, i2, i3, bArr);
        java.io.ByteArrayInputStream byteArrayInputStream = new java.io.ByteArrayInputStream(bArr);
        this.l = b30.C0522d.o("PixelsPerUnitXAxis", byteArrayInputStream, "Not a Valid Png File: pHYs Corrupt", j());
        this.m = b30.C0522d.o("PixelsPerUnitYAxis", byteArrayInputStream, "Not a Valid Png File: pHYs Corrupt", j());
        this.n = b30.C0522d.r("Unit specifier", byteArrayInputStream, "Not a Valid Png File: pHYs Corrupt");
    }
}
