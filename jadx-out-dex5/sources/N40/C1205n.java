package n40;

/* renamed from: n40.n, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1205n implements T30.j {
    public T30.j a;
    public P30.v b;
    public P30.y c;

    public C1205n(T30.j jVar) {
        this(jVar, new X30.c(), new X30.l());
    }

    public P30.q a(V30.l lVar) {
        return Y30.h.b(lVar.k());
    }

    @Override // T30.j
    public P30.w execute(V30.l lVar) throws java.io.IOException {
        return execute(a(lVar), lVar, (y40.InterfaceC1890f) null);
    }

    @Override // T30.j
    public a40.InterfaceC0495c getConnectionManager() {
        return this.a.getConnectionManager();
    }

    @Override // T30.j
    public w40.i getParams() {
        return this.a.getParams();
    }

    public C1205n(T30.j jVar, P30.v vVar, P30.y yVar) {
        this.a = jVar;
        this.b = vVar;
        this.c = yVar;
    }

    @Override // T30.j
    public P30.w execute(V30.l lVar, y40.InterfaceC1890f interfaceC1890f) throws java.io.IOException {
        return execute(a(lVar), lVar, interfaceC1890f);
    }

    @Override // T30.j
    public P30.w execute(P30.q qVar, P30.t tVar) throws java.io.IOException {
        return execute(qVar, tVar, (y40.InterfaceC1890f) null);
    }

    @Override // T30.j
    public P30.w execute(P30.q qVar, P30.t tVar, y40.InterfaceC1890f interfaceC1890f) throws P30.C0315o, java.io.IOException {
        P30.t c1191h;
        if (interfaceC1890f == null) {
            try {
                interfaceC1890f = new y40.C1885a();
            } catch (P30.C0315o e) {
                throw new T30.f(e);
            }
        }
        if (tVar instanceof P30.InterfaceC0314n) {
            c1191h = new n40.C1184A((P30.InterfaceC0314n) tVar);
        } else {
            c1191h = new n40.C1191H(tVar);
        }
        this.b.process(c1191h, interfaceC1890f);
        P30.w wVarExecute = this.a.execute(qVar, c1191h, interfaceC1890f);
        try {
            try {
                try {
                    this.c.g(wVarExecute, interfaceC1890f);
                    if (java.lang.Boolean.TRUE.equals(interfaceC1890f.b(X30.l.a))) {
                        wVarExecute.A("Content-Length");
                        wVarExecute.A("Content-Encoding");
                        wVarExecute.A(P30.p.o);
                    }
                    return wVarExecute;
                } catch (P30.C0315o e2) {
                    z40.d.a(wVarExecute.c());
                    throw e2;
                }
            } catch (java.lang.RuntimeException e3) {
                z40.d.a(wVarExecute.c());
                throw e3;
            }
        } catch (java.io.IOException e4) {
            z40.d.a(wVarExecute.c());
            throw e4;
        }
    }

    @Override // T30.j
    public <T> T execute(V30.l lVar, T30.r<? extends T> rVar) throws java.io.IOException {
        return (T) execute(a(lVar), lVar, rVar);
    }

    @Override // T30.j
    public <T> T execute(V30.l lVar, T30.r<? extends T> rVar, y40.InterfaceC1890f interfaceC1890f) throws java.io.IOException {
        return (T) execute(a(lVar), lVar, rVar, interfaceC1890f);
    }

    @Override // T30.j
    public <T> T execute(P30.q qVar, P30.t tVar, T30.r<? extends T> rVar) throws java.io.IOException {
        return (T) execute(qVar, tVar, rVar, null);
    }

    @Override // T30.j
    public <T> T execute(P30.q qVar, P30.t tVar, T30.r<? extends T> rVar, y40.InterfaceC1890f interfaceC1890f) throws P30.C0315o, java.io.IOException {
        P30.w wVarExecute = execute(qVar, tVar, interfaceC1890f);
        try {
            return rVar.a(wVarExecute);
        } finally {
            P30.InterfaceC0313m interfaceC0313mC = wVarExecute.c();
            if (interfaceC0313mC != null) {
                z40.d.a(interfaceC0313mC);
            }
        }
    }
}
