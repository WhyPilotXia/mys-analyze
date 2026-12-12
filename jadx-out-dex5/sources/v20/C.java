package V20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class C extends V20.H {
    public C(int i, java.lang.String str) {
        super(i, str);
    }

    @Override // V20.AbstractC0428a
    public void c(U20.C0362e c0362e, U20.C c) {
        int[] iArrK = c0362e.k();
        int length = iArrK.length;
        int[] iArr = new int[length];
        int iJ = c0362e.j();
        int iIntValue = ((java.lang.Integer) c.g.get(iJ)).intValue();
        for (int i = 0; i < length; i++) {
            iArr[i] = ((java.lang.Integer) c.g.get(iArrK[i] + iJ)).intValue() - iIntValue;
        }
        int[] iArrQ = c0362e.q();
        for (int i2 = 0; i2 < length; i2++) {
            p(iArr[i2], iArrQ);
        }
    }
}
