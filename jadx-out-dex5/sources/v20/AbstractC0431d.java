package V20;

/* renamed from: V20.d, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class AbstractC0431d extends V20.v {
    public AbstractC0431d(int i, java.lang.String str, int[] iArr) {
        super(i, str, iArr);
    }

    @Override // V20.v
    public abstract int n(U20.O o);

    @Override // V20.v
    public abstract int o();

    @Override // V20.v
    public void p(U20.C0362e c0362e, U20.O o, int i) throws S20.G {
        c0362e.v(new U20.B[]{o.d().b(o(), i, q(o))});
        c0362e.w(new int[][]{new int[]{0, 2}});
    }

    public abstract java.lang.String q(U20.O o);
}
