package H60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class c extends H60.t {
    public c(java.lang.String str) {
        super(str);
    }

    @Override // H60.t
    public java.lang.String B0() {
        return u0();
    }

    @Override // H60.t, H60.p
    /* renamed from: C0, reason: merged with bridge method [inline-methods] */
    public H60.c u() {
        return (H60.c) super.u();
    }

    @Override // H60.t, H60.p
    public java.lang.String M() {
        return "#cdata";
    }

    @Override // H60.t, H60.p
    public void Q(java.lang.Appendable appendable, int i, H60.f.a aVar) throws java.io.IOException {
        appendable.append("<![CDATA[").append(u0());
    }

    @Override // H60.t, H60.p
    public void R(java.lang.Appendable appendable, int i, H60.f.a aVar) throws java.io.IOException {
        try {
            appendable.append("]]>");
        } catch (java.io.IOException e) {
            throw new E60.e(e);
        }
    }
}
