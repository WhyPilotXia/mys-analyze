package t30;

/* renamed from: t30.d, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1590d extends t30.AbstractC1587a {
    public final int d;

    public C1590d(byte[] bArr) throws java.io.IOException {
        super(bArr);
        java.io.ByteArrayInputStream byteArrayInputStream = new java.io.ByteArrayInputStream(bArr);
        this.d = ((b30.C0522d.m("transparentRed", byteArrayInputStream, "tRNS: Missing transparentColor", j()) & 255) << 16) | ((b30.C0522d.m("transparentGreen", byteArrayInputStream, "tRNS: Missing transparentColor", j()) & 255) << 8) | (b30.C0522d.m("transparentBlue", byteArrayInputStream, "tRNS: Missing transparentColor", j()) & 255);
    }

    @Override // t30.AbstractC1587a
    public int o(int i, int i2) throws Z20.h, java.io.IOException {
        if ((16777215 & i) == this.d) {
            return 0;
        }
        return i;
    }
}
