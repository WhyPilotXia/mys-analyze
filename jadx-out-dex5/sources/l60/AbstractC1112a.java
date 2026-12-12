package l60;

/* renamed from: l60.a, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class AbstractC1112a<TLane extends l60.d, TColor> {
    public static final int a = 14;
    public static final int b = 2;
    public static final int c = 2;

    public static int a(int i) {
        int iMin = (int) (java.lang.Math.min(i, 14) * 0.5f);
        return iMin + (iMin & 1);
    }

    public static int g(l60.d dVar) {
        return i(dVar) + 7;
    }

    public static int i(l60.d dVar) {
        return ((dVar != null ? dVar.a() : 0) * 14) + 2;
    }

    public abstract void b(int i, int i2, int i3, int i4);

    public abstract void c(int i, int i2, int i3, int i4);

    public abstract int d(int i, int i2, e60.InterfaceC0783b0 interfaceC0783b0);

    public abstract void e(TColor tcolor, int i, int i2, int i3, int i4, int i5);

    public abstract void f(java.lang.String str, int i, int i2);

    public abstract TColor h(TLane tlane);

    public void j(l60.C1113b<TLane> c1113b, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        TColor tcolor;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        l60.d[] dVarArr;
        int iA = a(i);
        l60.d dVarP1 = c1113b.P1();
        int iG = g(dVarP1);
        TColor tcolorH = h(dVarP1);
        l60.d[] dVarArr2 = c1113b.v;
        int length = dVarArr2.length;
        int iMax = iG;
        int i11 = 0;
        while (i11 < length) {
            TColor tcolor2 = tcolorH;
            l60.d dVar = dVarArr2[i11];
            int iG2 = g(dVar);
            e(h(dVar), iG2, 0, iG2, i, 2);
            iMax = java.lang.Math.max(iMax, iG2);
            i11++;
            tcolorH = tcolor2;
        }
        int i12 = (iG - (iA / 2)) - 1;
        int i13 = (i - iA) / 2;
        if (c1113b.u1() > 0) {
            int i14 = iMax;
            int i15 = 14;
            e(tcolorH, iG, i, iG, (i + iA) / 2, 2);
            l60.d[] dVarArr3 = c1113b.w;
            int length2 = dVarArr3.length;
            int iMax2 = i14;
            int i16 = 0;
            while (i16 < length2) {
                l60.d dVar2 = dVarArr3[i16];
                TColor tcolorH2 = h(dVar2);
                int iG3 = g(dVar2);
                if (java.lang.Math.abs(iG - iG3) > i15) {
                    int i17 = iG < iG3 ? iG3 - 7 : iG3 + 7;
                    int i18 = i / 2;
                    i7 = iG3;
                    i8 = i16;
                    i9 = iMax2;
                    i10 = length2;
                    dVarArr = dVarArr3;
                    e(tcolorH2, iG, i18, i17, i18, 2);
                    e(tcolorH2, i17, i18, i7, i, 2);
                } else {
                    i7 = iG3;
                    i8 = i16;
                    i9 = iMax2;
                    i10 = length2;
                    dVarArr = dVarArr3;
                    e(tcolorH2, iG, i / 2, i7, i, 2);
                }
                iMax2 = java.lang.Math.max(i9, i7);
                i16 = i8 + 1;
                length2 = i10;
                dVarArr3 = dVarArr;
                i15 = 14;
            }
            iMax = iMax2;
        }
        if (c1113b.N1() > 0) {
            l60.d[] dVarArr4 = c1113b.u;
            int i19 = 0;
            for (int length3 = dVarArr4.length; i19 < length3; length3 = i5) {
                l60.d dVar3 = dVarArr4[i19];
                TColor tcolorH3 = h(dVar3);
                int iG4 = g(dVar3);
                if (java.lang.Math.abs(iG - iG4) > 14) {
                    int i20 = iG < iG4 ? iG4 - 7 : iG4 + 7;
                    int i21 = i / 2;
                    i3 = iG4;
                    i4 = i19;
                    tcolor = tcolorH;
                    i6 = iMax;
                    i5 = length3;
                    e(tcolorH3, iG, i21, i20, i21, 2);
                    e(tcolorH3, i20, i21, i3, 0, 2);
                } else {
                    i3 = iG4;
                    i4 = i19;
                    i5 = length3;
                    tcolor = tcolorH;
                    i6 = iMax;
                    e(tcolorH3, iG, i / 2, i3, 0, 2);
                }
                iMax = java.lang.Math.max(i6, i3);
                i19 = i4 + 1;
                tcolorH = tcolor;
            }
            if (c1113b.N1() - c1113b.u.length > 0) {
                i2 = iMax;
                e(tcolorH, iG, 0, iG, i13, 2);
            } else {
                i2 = iMax;
            }
            iMax = i2;
        }
        if (c1113b.W0(m60.H.d)) {
            b(i12, i13, iA, iA);
        } else {
            c(i12, i13, iA, iA);
        }
        int iMax3 = java.lang.Math.max(iMax + 7, i12 + iA) + 8;
        int length4 = c1113b.z.length;
        for (int i22 = 0; i22 < length4; i22++) {
            iMax3 += d(iMax3 + iA, i / 2, c1113b.z[i22]);
        }
        f(c1113b.y1(), iMax3 + iA, i);
    }
}
