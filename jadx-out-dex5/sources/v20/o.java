package V20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class o extends V20.C {
    public o(int i, java.lang.String str) {
        super(i, str);
    }

    @Override // V20.AbstractC0428a
    public void m(U20.C0362e c0362e, U20.O o, int i) {
        int iF = o.f();
        int iO = o.o();
        int[] iArr = new int[iF];
        for (int i2 = 0; i2 < iF; i2++) {
            iArr[i2] = o.g();
        }
        int[] iArr2 = new int[iF];
        for (int i3 = 0; i3 < iF; i3++) {
            iArr2[i3] = o.o();
        }
        int i4 = iF + 1;
        int[] iArr3 = new int[i4];
        iArr3[0] = iO;
        int i5 = 1;
        for (int i6 = 1; i6 < i4; i6++) {
            iArr3[i6] = iArr2[i6 - 1];
        }
        c0362e.u(iArr3);
        int i7 = i % 4;
        int i8 = 3 - i7;
        int i9 = iF * 4;
        int[] iArr4 = new int[(12 - i7) + i9 + i9];
        iArr4[0] = c0362e.p();
        int i10 = 0;
        while (i10 < i8) {
            iArr4[i5] = 0;
            i10++;
            i5++;
        }
        iArr4[i5] = -1;
        iArr4[i5 + 1] = -1;
        iArr4[i5 + 2] = -1;
        iArr4[i5 + 3] = -1;
        o(iF, i5 + 4, iArr4);
        int i11 = i5 + 8;
        for (int i12 = 0; i12 < iF; i12++) {
            o(iArr[i12], i11, iArr4);
            iArr4[i11 + 4] = -1;
            iArr4[i11 + 5] = -1;
            int i13 = i11 + 7;
            iArr4[i11 + 6] = -1;
            i11 += 8;
            iArr4[i13] = -1;
        }
        c0362e.B(iArr4);
    }
}
