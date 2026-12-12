package w30;

/* renamed from: w30.b, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1771b extends w30.AbstractC1770a {
    @Override // w30.AbstractC1770a
    public int a() {
        return 1;
    }

    @Override // w30.AbstractC1770a
    public int b(int[][][] iArr, int i, int i2, v30.C1649d c1649d) {
        int i3 = ((iArr[0][i2][i] & 255) == 0 ? 255 : 0) & 255;
        return i3 | (i3 << 16) | (-16777216) | (i3 << 8);
    }
}
