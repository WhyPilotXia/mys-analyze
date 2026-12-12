package n40;

/* renamed from: n40.F, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1189F {
    public final y40.InterfaceC1893i a;
    public final y40.C1894j b;
    public final n40.C1188E c;
    public final n40.C1185B d;
    public final R30.h e;
    public final R30.f f;
    public final P30.InterfaceC0302b g;
    public final w40.i h;

    /* renamed from: n40.F$a */
    public static class a extends l40.C1105d implements a40.p {
        public final c40.C0547b k;

        public a(c40.C0547b c0547b) {
            this.k = c0547b;
        }

        @Override // l40.k
        public java.net.Socket H0() {
            return super.H0();
        }

        @Override // a40.p
        public boolean h() {
            return false;
        }

        @Override // a40.p
        public c40.C0547b n() {
            return this.k;
        }

        @Override // a40.p
        public javax.net.ssl.SSLSession q() {
            return null;
        }
    }

    public C1189F(w40.i iVar) {
        if (iVar == null) {
            throw new java.lang.IllegalArgumentException("HTTP parameters may not be null");
        }
        this.a = new y40.q(new P30.v[]{new y40.s(), new y40.v(), new X30.g(), new y40.w(), new X30.i()});
        this.b = new y40.C1894j();
        this.c = new n40.C1188E();
        this.d = new n40.C1185B();
        this.e = new R30.h();
        R30.f fVar = new R30.f();
        this.f = fVar;
        fVar.c(W30.b.c, new m40.C1127c());
        fVar.c(W30.b.b, new m40.C1129e());
        fVar.c(W30.b.a, new m40.n());
        fVar.c(W30.b.d, new m40.s());
        fVar.c(W30.b.e, new m40.C1133i());
        this.g = new l40.C1104c();
        this.h = iVar;
    }

    public R30.f a() {
        return this.f;
    }

    public w40.i b() {
        return this.h;
    }

    public java.net.Socket c(P30.q qVar, P30.q qVar2, R30.m mVar) throws P30.C0315o, java.io.IOException {
        P30.w wVarE;
        n40.C1189F.a aVar = new n40.C1189F.a(new c40.C0547b(qVar));
        y40.InterfaceC1890f c1885a = new y40.C1885a();
        while (true) {
            if (!aVar.isOpen()) {
                aVar.B(new java.net.Socket(qVar.a(), qVar.b()), this.h);
            }
            java.lang.String strA = qVar2.a();
            int iB = qVar2.b();
            if (iB < 0) {
                iB = 80;
            }
            java.lang.StringBuilder sb = new java.lang.StringBuilder(strA.length() + 6);
            sb.append(strA);
            sb.append(f40.C0860a.d);
            sb.append(java.lang.Integer.toString(iB));
            v40.C1660i c1660i = new v40.C1660i("CONNECT", sb.toString(), w40.l.f(this.h));
            c1660i.u(this.h);
            n40.C1200i c1200i = new n40.C1200i();
            c1200i.b(new R30.g(qVar), mVar);
            c1885a.a(y40.InterfaceC1888d.d, qVar2);
            c1885a.a(y40.InterfaceC1888d.e, qVar);
            c1885a.a(y40.InterfaceC1888d.a, aVar);
            c1885a.a(y40.InterfaceC1888d.b, c1660i);
            c1885a.a(X30.a.j, this.e);
            c1885a.a(X30.a.g, c1200i);
            c1885a.a(X30.a.f, this.f);
            this.b.g(c1660i, this.a, c1885a);
            wVarE = this.b.e(c1660i, aVar, c1885a);
            wVarE.u(this.h);
            this.b.f(wVarE, this.a, c1885a);
            if (wVarE.r().getStatusCode() < 200) {
                throw new P30.C0315o("Unexpected response to CONNECT request: " + wVarE.r());
            }
            if (W30.f.c(this.h)) {
                if (!this.d.b(qVar, wVarE, this.c, this.e, c1885a) || !this.d.a(qVar, wVarE, this.c, this.e, c1885a)) {
                    break;
                }
                if (this.g.a(wVarE, c1885a)) {
                    z40.d.a(wVarE.c());
                } else {
                    aVar.close();
                }
            }
        }
        if (wVarE.r().getStatusCode() <= 299) {
            return aVar.H0();
        }
        P30.InterfaceC0313m interfaceC0313mC = wVarE.c();
        if (interfaceC0313mC != null) {
            wVarE.b(new i40.C1015c(interfaceC0313mC));
        }
        aVar.close();
        throw new n40.N("CONNECT refused by proxy: " + wVarE.r(), wVarE);
    }

    public C1189F() {
        this(new w40.C1777b());
    }
}
