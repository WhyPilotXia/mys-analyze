package H60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class g extends H60.n {
    public static final java.lang.String f = "PUBLIC";
    public static final java.lang.String g = "SYSTEM";
    public static final java.lang.String h = "name";
    public static final java.lang.String i = "pubSysKey";
    public static final java.lang.String j = "publicId";
    public static final java.lang.String k = "systemId";

    public g(java.lang.String str, java.lang.String str2, java.lang.String str3) {
        F60.f.m(str);
        F60.f.m(str2);
        F60.f.m(str3);
        h("name", str);
        h(j, str2);
        h(k, str3);
        x0();
    }

    @Override // H60.n, H60.p
    public /* bridge */ /* synthetic */ boolean D(java.lang.String str) {
        return super.D(str);
    }

    @Override // H60.p
    public java.lang.String M() {
        return "#doctype";
    }

    @Override // H60.p
    public void Q(java.lang.Appendable appendable, int i2, H60.f.a aVar) throws java.io.IOException {
        if (this.b > 0 && aVar.p()) {
            appendable.append('\n');
        }
        if (aVar.q() != H60.f.a.EnumC0028a.html || s0(j) || s0(k)) {
            appendable.append("<!DOCTYPE");
        } else {
            appendable.append("<!doctype");
        }
        if (s0("name")) {
            appendable.append(org.eclipse.jgit.transport.M.c).append(i("name"));
        }
        if (s0(i)) {
            appendable.append(org.eclipse.jgit.transport.M.c).append(i(i));
        }
        if (s0(j)) {
            appendable.append(" \"").append(i(j)).append('\"');
        }
        if (s0(k)) {
            appendable.append(" \"").append(i(k)).append('\"');
        }
        appendable.append('>');
    }

    @Override // H60.p
    public void R(java.lang.Appendable appendable, int i2, H60.f.a aVar) {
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

    public final boolean s0(java.lang.String str) {
        return !G60.f.g(i(str));
    }

    public java.lang.String t0() {
        return i("name");
    }

    public java.lang.String u0() {
        return i(j);
    }

    public void v0(java.lang.String str) {
        if (str != null) {
            h(i, str);
        }
    }

    public java.lang.String w0() {
        return i(k);
    }

    @Override // H60.n, H60.p
    public /* bridge */ /* synthetic */ H60.p x() {
        return super.x();
    }

    public final void x0() {
        if (s0(j)) {
            h(i, f);
        } else if (s0(k)) {
            h(i, g);
        }
    }
}
