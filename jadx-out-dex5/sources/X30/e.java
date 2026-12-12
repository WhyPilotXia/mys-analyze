package X30;

@Q30.b
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class e implements P30.v {
    public final N30.a a = N30.i.q(getClass());

    public final void a(P30.q qVar, R30.d dVar, R30.h hVar, T30.i iVar) {
        java.lang.String strD = dVar.d();
        if (this.a.f()) {
            this.a.o("Re-using cached '" + strD + "' auth scheme for " + qVar);
        }
        R30.m mVarA = iVar.a(new R30.g(qVar, R30.g.g, strD));
        if (mVarA == null) {
            this.a.o("No credentials for preemptive authentication");
            return;
        }
        if ("BASIC".equalsIgnoreCase(dVar.d())) {
            hVar.m(R30.c.CHALLENGED);
        } else {
            hVar.m(R30.c.SUCCESS);
        }
        hVar.n(dVar, mVarA);
    }

    @Override // P30.v
    public void process(P30.t tVar, y40.InterfaceC1890f interfaceC1890f) throws P30.C0315o, java.io.IOException {
        R30.d dVarB;
        R30.d dVarB2;
        if (tVar == null) {
            throw new java.lang.IllegalArgumentException("HTTP request may not be null");
        }
        if (interfaceC1890f == null) {
            throw new java.lang.IllegalArgumentException("HTTP context may not be null");
        }
        T30.a aVar = (T30.a) interfaceC1890f.b(X30.a.h);
        if (aVar == null) {
            this.a.o("Auth cache not set in the context");
            return;
        }
        T30.i iVar = (T30.i) interfaceC1890f.b(X30.a.g);
        if (iVar == null) {
            this.a.o("Credentials provider not set in the context");
            return;
        }
        P30.q qVar = (P30.q) interfaceC1890f.b(y40.InterfaceC1888d.d);
        if (qVar.b() < 0) {
            qVar = new P30.q(qVar.a(), ((d40.j) interfaceC1890f.b(X30.a.a)).b(qVar).f(qVar.b()), qVar.c());
        }
        R30.h hVar = (R30.h) interfaceC1890f.b(X30.a.i);
        if (hVar != null && hVar.e() == R30.c.UNCHALLENGED && (dVarB2 = aVar.b(qVar)) != null) {
            a(qVar, dVarB2, hVar, iVar);
        }
        P30.q qVar2 = (P30.q) interfaceC1890f.b(y40.InterfaceC1888d.e);
        R30.h hVar2 = (R30.h) interfaceC1890f.b(X30.a.j);
        if (qVar2 == null || hVar2 == null || hVar2.e() != R30.c.UNCHALLENGED || (dVarB = aVar.b(qVar2)) == null) {
            return;
        }
        a(qVar2, dVarB, hVar2, iVar);
    }
}
