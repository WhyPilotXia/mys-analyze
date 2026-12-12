package V20;

/* renamed from: V20.c, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0430c extends V20.v {
    public boolean i;

    public C0430c(int i, java.lang.String str, int[] iArr) {
        super(i, str, iArr);
    }

    @Override // V20.v
    public int n(U20.O o) {
        return o.h();
    }

    @Override // V20.v
    public int o() {
        return 7;
    }

    @Override // V20.v
    public void p(U20.C0362e c0362e, U20.O o, int i) throws S20.G {
        if (i != 0) {
            super.p(c0362e, o, i - 1);
        } else {
            c0362e.v(new U20.B[]{o.d().a(o.a())});
            c0362e.w(new int[][]{new int[]{0, 2}});
        }
    }

    public C0430c(int i, java.lang.String str, int[] iArr, boolean z) {
        this(i, str, iArr);
        this.i = z;
    }
}
