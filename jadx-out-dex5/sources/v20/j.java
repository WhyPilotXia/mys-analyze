package V20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class j extends V20.AbstractC0431d {
    public j(int i, java.lang.String str, int[] iArr) {
        super(i, str, iArr);
    }

    @Override // V20.AbstractC0431d, V20.v
    public int n(U20.O o) {
        return o.m();
    }

    @Override // V20.AbstractC0431d, V20.v
    public int o() {
        return 11;
    }

    @Override // V20.AbstractC0431d, V20.v
    public void p(U20.C0362e c0362e, U20.O o, int i) throws S20.G {
        c0362e.v(new U20.B[]{o.d().d(11, i, q(o))});
        c0362e.w(new int[][]{new int[]{0, 2}});
    }

    @Override // V20.AbstractC0431d
    public abstract java.lang.String q(U20.O o);
}
