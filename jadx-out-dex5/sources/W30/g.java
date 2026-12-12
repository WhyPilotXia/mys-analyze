package w30;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class g extends w30.AbstractC1770a {
    @Override // w30.AbstractC1770a
    public int a() {
        return 3;
    }

    @Override // w30.AbstractC1770a
    public int b(int[][][] iArr, int i, int i2, v30.C1649d c1649d) {
        int i3 = iArr[0][i2][i];
        int i4 = iArr[1][i2][i];
        return (iArr[2][i2][i] & 255) | ((i3 & 255) << 16) | (-16777216) | ((i4 & 255) << 8);
    }
}
