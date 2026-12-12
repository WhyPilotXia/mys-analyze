package V20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class I extends V20.H {
    public I(int i, java.lang.String str) {
        super(i, str);
    }

    @Override // V20.AbstractC0428a
    public void m(U20.C0362e c0362e, U20.O o, int i) {
        int iY = o.y();
        if (iY == 132) {
            r(iY, c0362e, o, i);
        } else {
            q(iY, c0362e, o, i);
        }
    }

    public void q(int i, U20.C0362e c0362e, U20.O o, int i2) {
        int iP = o.p();
        int[] iArr = {c0362e.p(), i, 0, 0};
        n(iP, 2, iArr);
        c0362e.B(iArr);
    }

    public void r(int i, U20.C0362e c0362e, U20.O o, int i2) {
        int iP = o.p();
        int iS = o.s();
        int[] iArr = new int[6];
        iArr[0] = c0362e.p();
        iArr[1] = i;
        n(iP, 2, iArr);
        n(iS, 4, iArr);
        c0362e.B(iArr);
    }
}
