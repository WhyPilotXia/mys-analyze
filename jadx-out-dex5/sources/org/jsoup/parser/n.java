package org.jsoup.parser;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class n extends org.jsoup.parser.m {
    public static final int m = 256;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[org.jsoup.parser.i.j.values().length];
            a = iArr;
            try {
                iArr[org.jsoup.parser.i.j.StartTag.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                a[org.jsoup.parser.i.j.EndTag.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            try {
                a[org.jsoup.parser.i.j.Comment.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
            try {
                a[org.jsoup.parser.i.j.Character.ordinal()] = 4;
            } catch (java.lang.NoSuchFieldError unused4) {
            }
            try {
                a[org.jsoup.parser.i.j.Doctype.ordinal()] = 5;
            } catch (java.lang.NoSuchFieldError unused5) {
            }
            try {
                a[org.jsoup.parser.i.j.EOF.ordinal()] = 6;
            } catch (java.lang.NoSuchFieldError unused6) {
            }
        }
    }

    public H60.f A(java.io.Reader reader, java.lang.String str) {
        return k(reader, str, new org.jsoup.parser.g(this));
    }

    public H60.f B(java.lang.String str, java.lang.String str2) {
        return k(new java.io.StringReader(str), str2, new org.jsoup.parser.g(this));
    }

    public java.util.List<H60.p> C(java.lang.String str, java.lang.String str2, org.jsoup.parser.g gVar) {
        f(new java.io.StringReader(str), str2, gVar);
        q();
        return this.d.q();
    }

    public void D(org.jsoup.parser.i.g gVar) {
        H60.j jVar;
        java.lang.String strD = this.h.d(gVar.e);
        int size = this.e.size();
        int i = size + (-1) >= 256 ? size - 257 : 0;
        int size2 = this.e.size() - 1;
        while (true) {
            if (size2 < i) {
                jVar = null;
                break;
            }
            jVar = this.e.get(size2);
            if (jVar.M().equals(strD)) {
                break;
            } else {
                size2--;
            }
        }
        if (jVar == null) {
            return;
        }
        for (int size3 = this.e.size() - 1; size3 >= 0; size3--) {
            H60.j jVar2 = this.e.get(size3);
            this.e.remove(size3);
            if (jVar2 == jVar) {
                i(jVar2, gVar);
                return;
            }
        }
    }

    @Override // org.jsoup.parser.m
    public org.jsoup.parser.f c() {
        return org.jsoup.parser.f.d;
    }

    @Override // org.jsoup.parser.m
    @javax.annotation.ParametersAreNonnullByDefault
    public void f(java.io.Reader reader, java.lang.String str, org.jsoup.parser.g gVar) {
        super.f(reader, str, gVar);
        this.e.add(this.d);
        this.d.g3().r(H60.f.a.EnumC0028a.xml).f(H60.k.c.xhtml).o(false);
    }

    @Override // org.jsoup.parser.m
    public java.util.List<H60.p> l(java.lang.String str, H60.j jVar, java.lang.String str2, org.jsoup.parser.g gVar) {
        return C(str, str2, gVar);
    }

    @Override // org.jsoup.parser.m
    public boolean m(org.jsoup.parser.i iVar) {
        switch (org.jsoup.parser.n.a.a[iVar.a.ordinal()]) {
            case 1:
                t(iVar.e());
                break;
            case 2:
                D(iVar.d());
                break;
            case 3:
                v(iVar.b());
                break;
            case 4:
                u(iVar.a());
                break;
            case 5:
                w(iVar.c());
                break;
            case 6:
                break;
            default:
                F60.f.c("Unexpected token type: " + iVar.a);
                break;
        }
        return true;
    }

    @Override // org.jsoup.parser.m
    public /* bridge */ /* synthetic */ boolean p(java.lang.String str, H60.b bVar) {
        return super.p(str, bVar);
    }

    public H60.j t(org.jsoup.parser.i.h hVar) {
        org.jsoup.parser.h hVarR = r(hVar.H(), this.h);
        if (hVar.F()) {
            hVar.o.u(this.h);
        }
        H60.j jVar = new H60.j(hVarR, null, this.h.c(hVar.o));
        y(jVar, hVar);
        if (!hVar.G()) {
            this.e.add(jVar);
        } else if (!hVarR.i()) {
            hVarR.o();
        }
        return jVar;
    }

    public void u(org.jsoup.parser.i.c cVar) {
        java.lang.String strU = cVar.u();
        y(cVar.h() ? new H60.c(strU) : new H60.t(strU), cVar);
    }

    public void v(org.jsoup.parser.i.d dVar) {
        H60.u uVarS0;
        H60.d dVar2 = new H60.d(dVar.w());
        if (dVar.g && dVar2.v0() && (uVarS0 = dVar2.s0()) != null) {
            dVar2 = uVarS0;
        }
        y(dVar2, dVar);
    }

    public void w(org.jsoup.parser.i.e eVar) {
        H60.g gVar = new H60.g(this.h.d(eVar.t()), eVar.v(), eVar.w());
        gVar.v0(eVar.u());
        y(gVar, eVar);
    }

    public void x(H60.p pVar) {
        a().x0(pVar);
        j(pVar, null);
    }

    public void y(H60.p pVar, org.jsoup.parser.i iVar) {
        a().x0(pVar);
        j(pVar, iVar);
    }

    @Override // org.jsoup.parser.m
    /* renamed from: z, reason: merged with bridge method [inline-methods] */
    public org.jsoup.parser.n h() {
        return new org.jsoup.parser.n();
    }
}
