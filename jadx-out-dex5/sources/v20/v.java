package V20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class v extends V20.AbstractC0428a {
    public v(int i, java.lang.String str, int[] iArr) {
        super(i, str, iArr);
    }

    @Override // V20.AbstractC0428a
    public void m(U20.C0362e c0362e, U20.O o, int i) {
        try {
            p(c0362e, o, n(o));
        } catch (S20.G unused) {
            throw new java.lang.Error("Got a pack200 exception. What to do?");
        }
    }

    public abstract int n(U20.O o);

    public abstract int o();

    public void p(U20.C0362e c0362e, U20.O o, int i) throws S20.G {
        U20.B[] bArr = {o.d().c(o(), i)};
        if (bArr[0] == null) {
            throw new java.lang.NullPointerException("Null nested entries are not allowed");
        }
        c0362e.v(bArr);
        c0362e.w(new int[][]{new int[]{0, 2}});
    }
}
