package org.jsoup.parser;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class g {
    public org.jsoup.parser.m a;
    public org.jsoup.parser.e b;
    public org.jsoup.parser.f c;
    public boolean d;

    public g(org.jsoup.parser.m mVar) {
        this.d = false;
        this.a = mVar;
        this.c = mVar.c();
        this.b = org.jsoup.parser.e.g();
    }

    public static org.jsoup.parser.g c() {
        return new org.jsoup.parser.g(new org.jsoup.parser.b());
    }

    public static H60.f h(java.lang.String str, java.lang.String str2) {
        org.jsoup.parser.b bVar = new org.jsoup.parser.b();
        return bVar.k(new java.io.StringReader(str), str2, new org.jsoup.parser.g(bVar));
    }

    public static H60.f i(java.lang.String str, java.lang.String str2) {
        H60.f fVarX2 = H60.f.X2(str2);
        H60.j jVarQ2 = fVarX2.Q2();
        java.util.List<H60.p> listJ = j(str, jVarQ2, str2);
        H60.p[] pVarArr = (H60.p[]) listJ.toArray(new H60.p[0]);
        for (int length = pVarArr.length - 1; length > 0; length--) {
            pVarArr[length].X();
        }
        for (H60.p pVar : pVarArr) {
            jVarQ2.x0(pVar);
        }
        return fVarX2;
    }

    public static java.util.List<H60.p> j(java.lang.String str, H60.j jVar, java.lang.String str2) {
        org.jsoup.parser.b bVar = new org.jsoup.parser.b();
        return bVar.l(str, jVar, str2, new org.jsoup.parser.g(bVar));
    }

    public static java.util.List<H60.p> k(java.lang.String str, H60.j jVar, java.lang.String str2, org.jsoup.parser.e eVar) {
        org.jsoup.parser.b bVar = new org.jsoup.parser.b();
        org.jsoup.parser.g gVar = new org.jsoup.parser.g(bVar);
        gVar.b = eVar;
        return bVar.l(str, jVar, str2, gVar);
    }

    public static java.util.List<H60.p> o(java.lang.String str, java.lang.String str2) {
        org.jsoup.parser.n nVar = new org.jsoup.parser.n();
        return nVar.C(str, str2, new org.jsoup.parser.g(nVar));
    }

    public static java.lang.String u(java.lang.String str, boolean z) {
        return new org.jsoup.parser.k(new org.jsoup.parser.a(str), org.jsoup.parser.e.g()).C(z);
    }

    public static org.jsoup.parser.g v() {
        return new org.jsoup.parser.g(new org.jsoup.parser.n());
    }

    public org.jsoup.parser.e a() {
        return this.b;
    }

    public org.jsoup.parser.m b() {
        return this.a;
    }

    public boolean d(java.lang.String str) {
        return b().g(str);
    }

    public boolean e() {
        return this.b.d() > 0;
    }

    public boolean f() {
        return this.d;
    }

    public org.jsoup.parser.g g() {
        return new org.jsoup.parser.g(this);
    }

    public java.util.List<H60.p> l(java.lang.String str, H60.j jVar, java.lang.String str2) {
        return this.a.l(str, jVar, str2, this);
    }

    public H60.f m(java.io.Reader reader, java.lang.String str) {
        return this.a.k(reader, str, this);
    }

    public H60.f n(java.lang.String str, java.lang.String str2) {
        return this.a.k(new java.io.StringReader(str), str2, this);
    }

    public org.jsoup.parser.g p(int i) {
        this.b = i > 0 ? org.jsoup.parser.e.h(i) : org.jsoup.parser.e.g();
        return this;
    }

    public org.jsoup.parser.g q(boolean z) {
        this.d = z;
        return this;
    }

    public org.jsoup.parser.g r(org.jsoup.parser.m mVar) {
        this.a = mVar;
        mVar.a = this;
        return this;
    }

    public org.jsoup.parser.f s() {
        return this.c;
    }

    public org.jsoup.parser.g t(org.jsoup.parser.f fVar) {
        this.c = fVar;
        return this;
    }

    public g(org.jsoup.parser.g gVar) {
        this.d = false;
        this.a = gVar.a.h();
        this.b = new org.jsoup.parser.e(gVar.b);
        this.c = new org.jsoup.parser.f(gVar.c);
        this.d = gVar.d;
    }
}
