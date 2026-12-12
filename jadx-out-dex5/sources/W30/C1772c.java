package w30;

/* renamed from: w30.c, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1772c extends w30.AbstractC1770a {
    @Override // w30.AbstractC1770a
    public int a() {
        return 4;
    }

    @Override // w30.AbstractC1770a
    public int b(int[][][] iArr, int i, int i2, v30.C1649d c1649d) {
        return a30.C0487f.p(255 - (iArr[0][i2][i] & 255), 255 - (iArr[1][i2][i] & 255), 255 - (iArr[2][i2][i] & 255), 255 - (iArr[3][i2][i] & 255));
    }
}
