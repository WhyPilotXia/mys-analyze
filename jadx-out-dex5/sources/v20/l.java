package V20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class l extends V20.AbstractC0428a {
    public boolean i;

    public l(int i, java.lang.String str, int[] iArr) {
        super(i, str, iArr);
    }

    @Override // V20.AbstractC0428a
    public void c(U20.C0362e c0362e, U20.C c) {
        int i = c0362e.k()[0];
        int iJ = c0362e.j();
        c0362e.A(((java.lang.Integer) c.g.get(i + iJ)).intValue() - ((java.lang.Integer) c.g.get(iJ)).intValue(), 0);
        if (this.i) {
            c0362e.w(new int[][]{new int[]{0, 4}});
        } else {
            c0362e.w(new int[][]{new int[]{0, 2}});
        }
    }

    @Override // V20.AbstractC0428a
    public void m(U20.C0362e c0362e, U20.O o, int i) {
        c0362e.u(new int[]{o.o()});
    }

    public l(int i, java.lang.String str, int[] iArr, boolean z) {
        this(i, str, iArr);
        this.i = z;
    }
}
