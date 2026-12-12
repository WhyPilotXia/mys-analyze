package org.jsoup.parser;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class m {
    public org.jsoup.parser.g a;
    public org.jsoup.parser.a b;
    public org.jsoup.parser.k c;
    public H60.f d;
    public java.util.ArrayList<H60.j> e;
    public java.lang.String f;
    public org.jsoup.parser.i g;
    public org.jsoup.parser.f h;
    public java.util.Map<java.lang.String, org.jsoup.parser.h> i;
    public org.jsoup.parser.i.h j = new org.jsoup.parser.i.h();
    public org.jsoup.parser.i.g k = new org.jsoup.parser.i.g();
    public boolean l;

    public H60.j a() {
        int size = this.e.size();
        return size > 0 ? this.e.get(size - 1) : this.d;
    }

    public boolean b(java.lang.String str) {
        H60.j jVarA;
        return (this.e.size() == 0 || (jVarA = a()) == null || !jVarA.d2().equals(str)) ? false : true;
    }

    public abstract org.jsoup.parser.f c();

    public void d(java.lang.String str) {
        e(str, null);
    }

    public void e(java.lang.String str, java.lang.Object... objArr) {
        org.jsoup.parser.e eVarA = this.a.a();
        if (eVarA.c()) {
            eVarA.add(new org.jsoup.parser.d(this.b, str, objArr));
        }
    }

    @javax.annotation.ParametersAreNonnullByDefault
    public void f(java.io.Reader reader, java.lang.String str, org.jsoup.parser.g gVar) {
        F60.f.o(reader, "input");
        F60.f.o(str, "baseUri");
        F60.f.m(gVar);
        H60.f fVar = new H60.f(str);
        this.d = fVar;
        fVar.i3(gVar);
        this.a = gVar;
        this.h = gVar.s();
        this.b = new org.jsoup.parser.a(reader);
        this.l = gVar.f();
        this.b.V(gVar.e() || this.l);
        this.g = null;
        this.c = new org.jsoup.parser.k(this.b, gVar.a());
        this.e = new java.util.ArrayList<>(32);
        this.i = new java.util.HashMap();
        this.f = str;
    }

    public boolean g(java.lang.String str) {
        return false;
    }

    public abstract org.jsoup.parser.m h();

    public void i(H60.p pVar, org.jsoup.parser.i iVar) {
        s(pVar, iVar, false);
    }

    public void j(H60.p pVar, @javax.annotation.Nullable org.jsoup.parser.i iVar) {
        s(pVar, iVar, true);
    }

    @javax.annotation.ParametersAreNonnullByDefault
    public H60.f k(java.io.Reader reader, java.lang.String str, org.jsoup.parser.g gVar) {
        f(reader, str, gVar);
        q();
        this.b.d();
        this.b = null;
        this.c = null;
        this.e = null;
        this.i = null;
        return this.d;
    }

    public abstract java.util.List<H60.p> l(java.lang.String str, H60.j jVar, java.lang.String str2, org.jsoup.parser.g gVar);

    public abstract boolean m(org.jsoup.parser.i iVar);

    public boolean n(java.lang.String str) {
        org.jsoup.parser.i iVar = this.g;
        org.jsoup.parser.i.g gVar = this.k;
        return iVar == gVar ? m(new org.jsoup.parser.i.g().I(str)) : m(gVar.o().I(str));
    }

    public boolean o(java.lang.String str) {
        org.jsoup.parser.i.h hVar = this.j;
        return this.g == hVar ? m(new org.jsoup.parser.i.h().I(str)) : m(hVar.o().I(str));
    }

    public boolean p(java.lang.String str, H60.b bVar) {
        org.jsoup.parser.i.h hVar = this.j;
        if (this.g == hVar) {
            return m(new org.jsoup.parser.i.h().O(str, bVar));
        }
        hVar.o();
        hVar.O(str, bVar);
        return m(hVar);
    }

    public void q() {
        org.jsoup.parser.i iVarA;
        org.jsoup.parser.k kVar = this.c;
        org.jsoup.parser.i.j jVar = org.jsoup.parser.i.j.EOF;
        do {
            iVarA = kVar.A();
            m(iVarA);
            iVarA.o();
        } while (iVarA.a != jVar);
    }

    public org.jsoup.parser.h r(java.lang.String str, org.jsoup.parser.f fVar) {
        org.jsoup.parser.h hVar = this.i.get(str);
        if (hVar != null) {
            return hVar;
        }
        org.jsoup.parser.h hVarQ = org.jsoup.parser.h.q(str, fVar);
        this.i.put(str, hVarQ);
        return hVarQ;
    }

    public final void s(H60.p pVar, @javax.annotation.Nullable org.jsoup.parser.i iVar, boolean z) {
        int iQ;
        if (!this.l || iVar == null || (iQ = iVar.q()) == -1) {
            return;
        }
        H60.s.a aVar = new H60.s.a(iQ, this.b.C(iQ), this.b.f(iQ));
        int iF = iVar.f();
        new H60.s(aVar, new H60.s.a(iF, this.b.C(iF), this.b.f(iF))).f(pVar, z);
    }
}
