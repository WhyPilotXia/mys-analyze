package I60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class a {
    public final I60.b a;

    public final class b implements J60.g {
        public int a;
        public final H60.j b;
        public H60.j c;

        @Override // J60.g
        public void a(H60.p pVar, int i) {
            if (!(pVar instanceof H60.j)) {
                if (pVar instanceof H60.t) {
                    this.c.x0(new H60.t(((H60.t) pVar).u0()));
                    return;
                } else if (!(pVar instanceof H60.e) || !I60.a.this.a.i(pVar.T().M())) {
                    this.a++;
                    return;
                } else {
                    this.c.x0(new H60.e(((H60.e) pVar).t0()));
                    return;
                }
            }
            H60.j jVar = (H60.j) pVar;
            if (!I60.a.this.a.i(jVar.d2())) {
                if (pVar != this.b) {
                    this.a++;
                }
            } else {
                I60.a.c cVarE = I60.a.this.e(jVar);
                H60.j jVar2 = cVarE.a;
                this.c.x0(jVar2);
                this.a += cVarE.b;
                this.c = jVar2;
            }
        }

        @Override // J60.g
        public void b(H60.p pVar, int i) {
            if ((pVar instanceof H60.j) && I60.a.this.a.i(pVar.M())) {
                this.c = this.c.T();
            }
        }

        public b(H60.j jVar, H60.j jVar2) {
            this.a = 0;
            this.b = jVar;
            this.c = jVar2;
        }
    }

    public static class c {
        public H60.j a;
        public int b;

        public c(H60.j jVar, int i) {
            this.a = jVar;
            this.b = i;
        }
    }

    public a(I60.b bVar) {
        F60.f.m(bVar);
        this.a = bVar;
    }

    public H60.f c(H60.f fVar) {
        F60.f.m(fVar);
        H60.f fVarX2 = H60.f.X2(fVar.l());
        d(fVar.Q2(), fVarX2.Q2());
        fVarX2.h3(fVar.g3().clone());
        return fVarX2;
    }

    public final int d(H60.j jVar, H60.j jVar2) {
        I60.a.b bVar = new I60.a.b(jVar, jVar2);
        J60.f.c(bVar, jVar);
        return bVar.a;
    }

    public final I60.a.c e(H60.j jVar) {
        java.lang.String strF2 = jVar.F2();
        H60.b bVar = new H60.b();
        H60.j jVar2 = new H60.j(org.jsoup.parser.h.p(strF2), jVar.l(), bVar);
        java.util.Iterator<H60.a> it = jVar.j().iterator();
        int i = 0;
        while (it.hasNext()) {
            H60.a next = it.next();
            if (this.a.h(strF2, jVar, next)) {
                bVar.K(next);
            } else {
                i++;
            }
        }
        bVar.k(this.a.g(strF2));
        if (jVar.k0().c()) {
            jVar.k0().f(jVar2, true);
        }
        if (jVar.d1().c()) {
            jVar.d1().f(jVar2, false);
        }
        return new I60.a.c(jVar2, i);
    }

    public boolean f(H60.f fVar) {
        F60.f.m(fVar);
        return d(fVar.Q2(), H60.f.X2(fVar.l()).Q2()) == 0 && fVar.a3().q().isEmpty();
    }

    public boolean g(java.lang.String str) {
        H60.f fVarX2 = H60.f.X2("");
        H60.f fVarX22 = H60.f.X2("");
        org.jsoup.parser.e eVarH = org.jsoup.parser.e.h(1);
        fVarX22.Q2().P1(0, org.jsoup.parser.g.k(str, fVarX22.Q2(), "", eVarH));
        return d(fVarX22.Q2(), fVarX2.Q2()) == 0 && eVarH.isEmpty();
    }
}
