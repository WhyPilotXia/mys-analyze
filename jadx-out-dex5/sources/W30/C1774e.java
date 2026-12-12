package w30;

/* renamed from: w30.e, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1774e extends w30.AbstractC1770a {
    public final int[] a = new int[256];

    public C1774e(byte[] bArr) {
        for (int i = 0; i < 256; i++) {
            this.a[i] = ((bArr[i] & v60.C1740a.b) << 16) | (-16777216) | ((bArr[i + 256] & v60.C1740a.b) << 8) | (bArr[i + 512] & v60.C1740a.b);
        }
    }

    @Override // w30.AbstractC1770a
    public int a() {
        return 1;
    }

    @Override // w30.AbstractC1770a
    public int b(int[][][] iArr, int i, int i2, v30.C1649d c1649d) {
        return this.a[iArr[0][i2][i] & 255];
    }
}
