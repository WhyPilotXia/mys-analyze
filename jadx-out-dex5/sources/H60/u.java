package H60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class u extends H60.n {
    public final boolean f;

    public u(java.lang.String str, boolean z) {
        F60.f.m(str);
        this.e = str;
        this.f = z;
    }

    @Override // H60.n, H60.p
    public /* bridge */ /* synthetic */ boolean D(java.lang.String str) {
        return super.D(str);
    }

    @Override // H60.p
    public java.lang.String M() {
        return "#declaration";
    }

    @Override // H60.p
    public void Q(java.lang.Appendable appendable, int i, H60.f.a aVar) throws java.io.IOException {
        appendable.append("<").append(this.f ? "!" : "?").append(o0());
        u0(appendable, aVar);
        appendable.append(this.f ? "!" : "?").append(">");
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
    public H60.u u() {
        return (H60.u) super.u();
    }

    public java.lang.String t0() {
        java.lang.StringBuilder sbB = G60.f.b();
        try {
            u0(sbB, new H60.f.a());
            return G60.f.q(sbB).trim();
        } catch (java.io.IOException e) {
            throw new E60.d(e);
        }
    }

    @Override // H60.p
    public java.lang.String toString() {
        return O();
    }

    public final void u0(java.lang.Appendable appendable, H60.f.a aVar) throws java.io.IOException {
        java.util.Iterator<H60.a> it = j().iterator();
        while (it.hasNext()) {
            H60.a next = it.next();
            java.lang.String key = next.getKey();
            java.lang.String value = next.getValue();
            if (!key.equals(M())) {
                appendable.append(' ');
                appendable.append(key);
                if (!value.isEmpty()) {
                    appendable.append("=\"");
                    H60.k.g(appendable, value, aVar, true, false, false, false);
                    appendable.append('\"');
                }
            }
        }
    }

    public java.lang.String v0() {
        return o0();
    }

    @Override // H60.n, H60.p
    public /* bridge */ /* synthetic */ H60.p x() {
        return super.x();
    }
}
