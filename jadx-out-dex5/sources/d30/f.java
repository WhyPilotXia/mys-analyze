package D30;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class f extends D30.a {
    public final int[] f;
    public final int g;

    public f(int i, int[] iArr, int i2, int i3, int i4, int[] iArr2) {
        super(i, iArr, i2, i3, i4);
        int iA = a(0);
        int i5 = 1 << iA;
        this.f = new int[i5];
        for (int i6 = 0; i6 < i5; i6++) {
            this.f[i6] = (((iArr2[i6] >> 8) & 255) << 16) | (-16777216) | (((iArr2[i6 + i5] >> 8) & 255) << 8) | ((iArr2[(i5 * 2) + i6] >> 8) & 255);
        }
        int i7 = 0;
        for (int i8 = 0; i8 < iA; i8++) {
            i7 = (i7 << 1) | 1;
        }
        this.g = i7;
    }

    @Override // D30.a
    public void b(b30.j jVar, int[] iArr, int i, int i2) throws Z20.h, java.io.IOException {
        jVar.j(i, i2, this.f[iArr[0] & this.g]);
    }
}
