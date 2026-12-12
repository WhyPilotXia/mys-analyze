package H60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class d extends H60.n {
    public d(java.lang.String str) {
        this.e = str;
    }

    public static boolean w0(java.lang.String str) {
        return str.length() > 1 && (str.startsWith("!") || str.startsWith("?"));
    }

    @Override // H60.n, H60.p
    public /* bridge */ /* synthetic */ boolean D(java.lang.String str) {
        return super.D(str);
    }

    @Override // H60.p
    public java.lang.String M() {
        return "#comment";
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001e  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0024  */
    @Override // H60.p
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void Q(java.lang.Appendable appendable, int i, H60.f.a aVar) throws java.io.IOException {
        if (aVar.p()) {
            if (i0() == 0) {
                H60.p pVar = this.a;
                if (!(pVar instanceof H60.j) || !((H60.j) pVar).D2().b()) {
                    if (aVar.m()) {
                        I(appendable, i, aVar);
                    }
                }
            }
        }
        appendable.append("<!--").append(u0()).append("-->");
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

    @javax.annotation.Nullable
    public H60.u s0() {
        java.lang.String strU0 = u0();
        java.lang.String strSubstring = strU0.substring(1, strU0.length() - 1);
        if (w0(strSubstring)) {
            return null;
        }
        H60.f fVarN = org.jsoup.parser.g.c().t(org.jsoup.parser.f.d).n("<" + strSubstring + ">", l());
        if (fVarN.Q2().M0().size() <= 0) {
            return null;
        }
        H60.j jVarK0 = fVarN.Q2().K0(0);
        H60.u uVar = new H60.u(H60.q.b(fVarN).s().d(jVarK0.F2()), strU0.startsWith("!"));
        uVar.j().k(jVarK0.j());
        return uVar;
    }

    @Override // H60.p
    /* renamed from: t0, reason: merged with bridge method [inline-methods] */
    public H60.d u() {
        return (H60.d) super.u();
    }

    @Override // H60.p
    public java.lang.String toString() {
        return O();
    }

    public java.lang.String u0() {
        return o0();
    }

    public boolean v0() {
        return w0(u0());
    }

    @Override // H60.n, H60.p
    public /* bridge */ /* synthetic */ H60.p x() {
        return super.x();
    }

    public H60.d x0(java.lang.String str) {
        p0(str);
        return this;
    }
}
