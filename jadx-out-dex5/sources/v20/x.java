package V20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class x extends V20.v {
    public boolean i;

    public x(int i, java.lang.String str, int[] iArr) {
        super(i, str, iArr);
    }

    @Override // V20.AbstractC0428a
    public boolean k() {
        return !this.i;
    }

    @Override // V20.v
    public abstract int n(U20.O o);

    @Override // V20.v
    public abstract int o();

    @Override // V20.v
    public void p(U20.C0362e c0362e, U20.O o, int i) throws S20.G {
        super.p(c0362e, o, i);
        if (this.i) {
            c0362e.w(new int[][]{new int[]{0, 2}});
        } else {
            c0362e.w(new int[][]{new int[]{0, 1}});
        }
    }
}
