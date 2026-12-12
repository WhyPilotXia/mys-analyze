package V20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class y extends V20.x {
    public y(int i, java.lang.String str, int[] iArr) {
        super(i, str, iArr);
    }

    @Override // V20.x, V20.v
    public int n(U20.O o) {
        return o.t();
    }

    @Override // V20.x, V20.v
    public int o() {
        return 6;
    }

    @Override // V20.x, V20.v
    public void p(U20.C0362e c0362e, U20.O o, int i) throws S20.G {
        c0362e.v(new U20.B[]{(U20.u) o.d().e(o(), i)});
        if (this.i) {
            c0362e.w(new int[][]{new int[]{0, 2}});
        } else {
            c0362e.w(new int[][]{new int[]{0, 1}});
        }
    }

    public y(int i, java.lang.String str, int[] iArr, boolean z) {
        this(i, str, iArr);
        this.i = z;
    }
}
