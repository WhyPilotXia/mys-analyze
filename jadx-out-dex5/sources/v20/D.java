package V20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class D extends V20.C {
    public D(int i, java.lang.String str) {
        super(i, str);
    }

    @Override // V20.AbstractC0428a
    public void m(U20.C0362e c0362e, U20.O o, int i) {
        int iF = o.f();
        int iO = o.o();
        int iG = o.g();
        int[] iArr = new int[iF];
        for (int i2 = 0; i2 < iF; i2++) {
            iArr[i2] = o.o();
        }
        int i3 = iF + 1;
        int[] iArr2 = new int[i3];
        iArr2[0] = iO;
        int i4 = 1;
        for (int i5 = 1; i5 < i3; i5++) {
            iArr2[i5] = iArr[i5 - 1];
        }
        c0362e.u(iArr2);
        int i6 = (iG + iF) - 1;
        int i7 = i % 4;
        int i8 = 3 - i7;
        int[] iArr3 = new int[(16 - i7) + (iF * 4)];
        iArr3[0] = c0362e.p();
        int i9 = 0;
        while (i9 < i8) {
            iArr3[i4] = 0;
            i9++;
            i4++;
        }
        iArr3[i4] = -1;
        iArr3[i4 + 1] = -1;
        iArr3[i4 + 2] = -1;
        iArr3[i4 + 3] = -1;
        o(iG, i4 + 4, iArr3);
        o(i6, i4 + 8, iArr3);
        int i10 = i4 + 12;
        for (int i11 = 0; i11 < iF; i11++) {
            iArr3[i10] = -1;
            iArr3[i10 + 1] = -1;
            int i12 = i10 + 3;
            iArr3[i10 + 2] = -1;
            i10 += 4;
            iArr3[i12] = -1;
        }
        c0362e.B(iArr3);
    }
}
