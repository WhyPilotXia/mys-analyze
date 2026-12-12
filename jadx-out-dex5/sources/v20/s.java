package V20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class s extends V20.C0430c {
    public s(int i, java.lang.String str, int[] iArr) {
        super(i, str, iArr);
    }

    @Override // V20.v, V20.AbstractC0428a
    public void m(U20.C0362e c0362e, U20.O o, int i) {
        int iN = n(o);
        if (iN == 0) {
            c0362e.v(new U20.B[]{o.d().a(o.a())});
            c0362e.w(new int[][]{new int[]{0, 2}});
        } else {
            try {
                p(c0362e, o, iN);
            } catch (S20.G unused) {
                throw new java.lang.Error("Got a pack200 exception. What to do?");
            }
        }
        o.A(((U20.C0363f) c0362e.b()[0]).j());
    }
}
