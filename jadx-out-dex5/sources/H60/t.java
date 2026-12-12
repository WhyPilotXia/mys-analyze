package H60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class t extends H60.n {
    public t(java.lang.String str) {
        this.e = str;
    }

    public static H60.t t0(java.lang.String str) {
        return new H60.t(H60.k.l(str));
    }

    public static boolean w0(java.lang.StringBuilder sb) {
        return sb.length() != 0 && sb.charAt(sb.length() - 1) == ' ';
    }

    public static java.lang.String x0(java.lang.String str) {
        return G60.f.n(str);
    }

    public static java.lang.String z0(java.lang.String str) {
        return str.replaceFirst("^\\s+", "");
    }

    public H60.t A0(java.lang.String str) {
        p0(str);
        return this;
    }

    public java.lang.String B0() {
        return G60.f.n(u0());
    }

    @Override // H60.n, H60.p
    public /* bridge */ /* synthetic */ boolean D(java.lang.String str) {
        return super.D(str);
    }

    @Override // H60.p
    public java.lang.String M() {
        return "#text";
    }

    @Override // H60.p
    public void Q(java.lang.Appendable appendable, int i, H60.f.a aVar) throws java.io.IOException {
        boolean z;
        boolean z2;
        boolean zP = aVar.p();
        H60.p pVar = this.a;
        H60.j jVar = pVar instanceof H60.j ? (H60.j) pVar : null;
        boolean z3 = zP && !H60.j.n2(pVar);
        if (z3) {
            boolean z4 = (this.b == 0 && jVar != null && jVar.D2().d()) || (this.a instanceof H60.f);
            boolean z5 = L() == null && jVar != null && jVar.D2().d();
            H60.p pVarL = L();
            if ((((pVarL instanceof H60.j) && ((H60.j) pVarL).B2(aVar)) || ((pVarL instanceof H60.t) && ((H60.t) pVarL).v0())) && v0()) {
                return;
            }
            if ((this.b == 0 && jVar != null && jVar.D2().b() && !v0()) || (aVar.m() && j0().size() > 0 && !v0())) {
                I(appendable, i, aVar);
            }
            z = z4;
            z2 = z5;
        } else {
            z = false;
            z2 = false;
        }
        H60.k.g(appendable, o0(), aVar, false, z3, z, z2);
    }

    @Override // H60.p
    public void R(java.lang.Appendable appendable, int i, H60.f.a aVar) {
    }

    @Override // H60.n, H60.p
    public /* bridge */ /* synthetic */ H60.p Y(java.lang.String str) {
        return super.Y(str);
    }

    @Override // H60.n, H60.p
    public /* bridge */ /* synthetic */ java.lang.String b(java.lang.String str) {
        return super.b(str);
    }

    @Override // H60.n, H60.p
    public /* bridge */ /* synthetic */ H60.p h(java.lang.String str, java.lang.String str2) {
        return super.h(str, str2);
    }

    @Override // H60.n, H60.p
    public /* bridge */ /* synthetic */ java.lang.String i(java.lang.String str) {
        return super.i(str);
    }

    @Override // H60.n, H60.p
    public /* bridge */ /* synthetic */ java.lang.String l() {
        return super.l();
    }

    @Override // H60.n, H60.p
    public /* bridge */ /* synthetic */ int p() {
        return super.p();
    }

    @Override // H60.p
    /* renamed from: s0, reason: merged with bridge method [inline-methods] */
    public H60.t u() {
        return (H60.t) super.u();
    }

    @Override // H60.p
    public java.lang.String toString() {
        return O();
    }

    public java.lang.String u0() {
        return o0();
    }

    public boolean v0() {
        return G60.f.g(o0());
    }

    @Override // H60.n, H60.p
    public /* bridge */ /* synthetic */ H60.p x() {
        return super.x();
    }

    public H60.t y0(int i) {
        java.lang.String strO0 = o0();
        F60.f.g(i >= 0, "Split offset must be not be negative");
        F60.f.g(i < strO0.length(), "Split offset must not be greater than current text length");
        java.lang.String strSubstring = strO0.substring(0, i);
        java.lang.String strSubstring2 = strO0.substring(i);
        A0(strSubstring);
        H60.t tVar = new H60.t(strSubstring2);
        H60.p pVar = this.a;
        if (pVar != null) {
            pVar.c(i0() + 1, tVar);
        }
        return tVar;
    }
}
