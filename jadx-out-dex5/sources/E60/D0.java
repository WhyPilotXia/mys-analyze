package e60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class D0 {
    public static final e60.r.b<e60.D0> i = new e60.r.b() { // from class: e60.C0
        @Override // e60.r.b
        public final java.lang.Object a(e60.r rVar) {
            return e60.D0.a(rVar);
        }
    };
    public java.lang.String a;
    public java.lang.String b;
    public java.lang.String c;
    public java.lang.String d;
    public boolean e;
    public boolean f;
    public boolean g;
    public boolean h;

    public D0(e60.r rVar) {
        java.lang.String strI = i(rVar, "GIT_AUTHOR_NAME");
        this.a = strI;
        if (strI == null) {
            this.a = g();
            this.e = true;
        }
        java.lang.String strH = h(rVar, "GIT_AUTHOR_EMAIL");
        this.b = strH;
        if (strH == null) {
            this.b = f();
            this.f = true;
        }
        java.lang.String strI2 = i(rVar, e60.C0805v.W);
        this.c = strI2;
        if (strI2 == null) {
            this.c = g();
            this.g = true;
        }
        java.lang.String strH2 = h(rVar, e60.C0805v.X);
        this.d = strH2;
        if (strH2 == null) {
            this.d = f();
            this.h = true;
        }
    }

    public static /* synthetic */ e60.D0 a(e60.r rVar) {
        return new e60.D0(rVar);
    }

    public static java.lang.String f() {
        return java.lang.String.valueOf(g()) + "@" + o().h();
    }

    public static java.lang.String g() {
        java.lang.String strM = o().m(e60.C0805v.T);
        return strM == null ? e60.C0805v.g0 : strM;
    }

    public static java.lang.String h(e60.r rVar, java.lang.String str) {
        java.lang.String strT = o().t(str);
        if (strT == null) {
            strT = rVar.G(e60.C0802s.g, null, e60.C0802s.f0);
        }
        return n(strT);
    }

    public static java.lang.String i(e60.r rVar, java.lang.String str) {
        java.lang.String strT = o().t(str);
        if (strT == null) {
            strT = rVar.G(e60.C0802s.g, null, "name");
        }
        return n(strT);
    }

    public static java.lang.String n(java.lang.String str) {
        if (str == null) {
            return null;
        }
        return str.replaceAll("<|>|\n", "");
    }

    public static v60.g0 o() {
        return v60.g0.i();
    }

    public java.lang.String b() {
        return this.b;
    }

    public java.lang.String c() {
        return this.a;
    }

    public java.lang.String d() {
        return this.d;
    }

    public java.lang.String e() {
        return this.c;
    }

    public boolean j() {
        return this.f;
    }

    public boolean k() {
        return this.e;
    }

    public boolean l() {
        return this.h;
    }

    public boolean m() {
        return this.g;
    }
}
