package U50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class V extends D50.d {
    public final e60.n0 b;

    public V(e60.n0 n0Var) {
        this.b = n0Var;
    }

    public D50.d d() throws java.io.IOException {
        D50.d dVar = new D50.d();
        v60.AbstractC1745f abstractC1745fP = this.b.P();
        java.lang.String strB = ((e60.C0807x) this.b.z().l(e60.C0807x.f)).b();
        if (strB != null) {
            U50.F.a.c(dVar, strB.startsWith("~/") ? abstractC1745fP.P(abstractC1745fP.l0(), strB.substring(2)) : abstractC1745fP.P(null, strB));
        }
        if (dVar.b().isEmpty()) {
            return null;
        }
        return dVar;
    }
}
